import { Component, inject } from '@angular/core';
import { ZimmetService } from '../../service/zimmet.Service';
import { ConfirmationService, MessageService } from 'primeng/api';

@Component({
  selector: 'app-zimmet',
  templateUrl: './zimmet.component.html',
  styleUrl: './zimmet.component.css'
})
export class ZimmetComponent {
  private service = inject(ZimmetService);
  private confirmationService = inject(ConfirmationService);
  private messageService = inject(MessageService);

  seciliTur: string = '';
  arama: string = '';
  list: any[] = [];
  seciliPersonelId: any = null;
  formAcik = false;
  yeni: any = { adSoyad: '', cihazTuru: '', cihazAciklama: '' };
  cihazTuru: string[]=[];

  ngOnInit() {
    this.getir();
    this.listele(); 
  }

  getir() {
    this.service.getir().subscribe(data => this.list = data);
  }

  ara() {
    const q = this.arama.trim();
    if (!q) { this.getir(); return; }
    this.service.ara(q).subscribe(data => this.list = data);
  }

  ekle() {
    this.service.ekle(this.yeni).subscribe(() => {
      this.getir();
      this.yeni = { adSoyad: '', cihazTuru: '', cihazAciklama: '' };
      this.formAcik = false;
      this.messageService.add({ severity: 'success', summary: 'Kayıt eklendi' });
      this.listele(); 
    });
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

  guncelle() {
    this.service.guncelle(this.yeni, this.seciliPersonelId).subscribe(() => {
      this.getir();
      this.yeni = { adSoyad: '', cihazTuru: '', cihazAciklama: '' };
      this.formAcik = false;
      this.seciliPersonelId = null;
      this.messageService.add({ severity: 'success', summary: 'Kayıt güncellendi' });
      this.listele(); 
    });
  }

  listele(){
    this.service.liste().subscribe(data=> this.cihazTuru =data)
  }

  filtre(){
 if (!this.seciliTur) { this.getir(); return; }   
  this.service.filtre(this.seciliTur).subscribe(data => this.list = data);
  }
}