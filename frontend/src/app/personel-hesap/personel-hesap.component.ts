import { Component, OnInit, inject } from '@angular/core';
import { PersonelHesapService } from '../../service/personelHesap.Service';
import { ConfirmationService, MessageService } from 'primeng/api';
@Component({
  selector: 'app-personel-hesap',
  templateUrl: './personel-hesap.component.html',
  styleUrl: './personel-hesap.component.css'
})
export class PersonelHesapComponent implements OnInit {
  constructor(private service: PersonelHesapService) { }
  private confirmationService = inject(ConfirmationService);
  private messageService = inject(MessageService);

  hesapAdi: string[] = [];  
  seciliHesap: string='';
  seciliPersonelId: any=null;
  liste: any[] = [];
  arama: string = '';
  formAcik = false;
  yeni: any = { adSoyad: '', hesapAciklama: '', hesapAdi: '' };

  ngOnInit() {
    this.getir();
    this.listele();
  }

  getir() {
    this.service.getir().subscribe(data => this.liste = data)
  }

  ara() {
    const q = this.arama.trim();
    if (!q) { this.getir(); return; }
    this.service.ara(q).subscribe(data => this.liste = data);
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
      this.yeni = { adSoyad: '', hesapAdi: '', hesapAciklama: '' };
      this.formAcik = false;
      this.messageService.add({ severity: 'success', summary: 'Kayıt eklendi' });
      this.listele();
    });
  }

  guncelle(){
  this.service.guncelle(this.yeni, this.seciliPersonelId).subscribe(()=>{
    this.getir();
    this.yeni = { adSoyad: '', hesapAciklama: '', hesapAdi: '' };
    this.formAcik = false;
    this.seciliPersonelId = null;
    this.messageService.add({ severity: 'success', summary: 'Kayıt güncellendi' });
    this.listele();
  });
}

listele(){
  this.service.liste().subscribe(data => this.hesapAdi = data);
}

filtre(){
  if (!this.seciliHesap) { this.getir(); return; }
  this.service.filtre(this.seciliHesap).subscribe(data => this.liste = data);
}
}