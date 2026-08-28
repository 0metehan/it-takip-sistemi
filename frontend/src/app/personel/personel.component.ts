import { Component, inject } from '@angular/core';
import { PersonelService } from '../../service/personel.Service';
import { ConfirmationService, MessageService } from 'primeng/api';
@Component({
  selector: 'app-personel',
  templateUrl: './personel.component.html',
  styleUrl: './personel.component.css'
})
export class PersonelComponent {
  private service = inject(PersonelService)
  private confirmationService = inject(ConfirmationService);
  private messageService = inject(MessageService);

  seciliDepartman: string = '';
  arama: string = '';
  list: any[] = []
  formAcik = false;
  yeni: any = { adSoyad: '', departman: '', isNo: '', cepNo: '' };
  seciliPersonelId: any=null;
  departmanlar: string[]=[]

  ngOnInit() {
    this.getir();
    this.listele(); 
  }

  getir() {
    this.service.getir().subscribe(data => this.list = data)
  }

  ara() {
    const q = this.arama.trim();
    if (!q) { this.getir(); return; }
    this.service.ara(q).subscribe(data => this.list = data);
  }

  sil(id: number) {
    this.confirmationService.confirm({
      message: 'Bu kaydı silmek istediğinize emin misiniz?',
      header: 'Onay',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Evet',
      rejectLabel: 'Hayır',
      accept: () => {
        this.service.sil(id).subscribe(() => {
          this.getir();
          this.messageService.add({ severity: 'success', summary: 'Kayıt silindi' });
          this.listele();
        });
      }
    });
  }
  
  ekle() {
    this.service.ekle(this.yeni).subscribe(() => {
      this.getir();
      this.yeni = { adSoyad: '', departman: '', isNo: '', cepNo: '' };
      this.formAcik = false;
      this.messageService.add({ severity: 'success', summary: 'Kayıt eklendi' });
      this.listele();
    });
  }

  guncelle(){
  this.service.guncelle(this.yeni, this.seciliPersonelId).subscribe(()=>{
    this.getir();
    this.yeni = { adSoyad: '', departman: '', isNo: '', cepNo: '' };
    this.formAcik = false;
    this.seciliPersonelId = null;
    this.messageService.add({ severity: 'success', summary: 'Kayıt güncellendi' });
    this.listele();
  });
}

listele(){
  return this.service.liste().subscribe(data=>this.departmanlar=data)
}

departmanaGoreGetir() {
  if (!this.seciliDepartman) { this.getir(); return; }   
  this.service.departmanaGoreGetir(this.seciliDepartman).subscribe(data => this.list = data);
}
}
