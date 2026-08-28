import { Component, inject } from '@angular/core';
import { KameraService } from '../../service/kamera.Service';
import { ConfirmationService, MessageService } from 'primeng/api';

@Component({
  selector: 'app-kamera',
  templateUrl: './kamera.component.html',
  styleUrl: './kamera.component.css'
})
export class KameraComponent {

  private service = inject(KameraService)
  private confirmationService = inject(ConfirmationService);
  private messageService = inject(MessageService);

  kameraListesi: any[] = [];
  seciliKamera: number | null = null;
  yeni: any = { kameraNo: null, kameraAdi: '', kameraIp: '', kameraDurum: '' }
  formAcik = false;
  durumSecenekleri: string[] = ['Aktif', 'Pasif'];
  seciliDurum: string | null = null;
  ngOnInit() {
    this.getir();
  }

  getir() {
    return this.service.getir().subscribe(data => this.kameraListesi = data)
  }

  sil() {
    if (this.seciliKamera == null) return;

    this.confirmationService.confirm({
      message: 'Bu kaydı silmek istediğinize emin misiniz?',
      header: 'Onay',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Evet',
      rejectLabel: 'Hayır',
      accept: () => {
        this.service.sil(this.seciliKamera!).subscribe(() => {
          this.getir();
          this.messageService.add({ severity: 'success', summary: 'Kayıt silindi' });
        });
      }
    });
  }

  ekle() {
    this.service.ekle(this.yeni).subscribe(() => {
      this.getir()
      this.yeni = { kameraNo: null, kameraAdi: '', kameraIp: '', kameraDurum: '' }
      this.formAcik = false;
      this.messageService.add({ severity: 'success', summary: 'Kayıt Eklendi' });
    }
    )
  }

  guncelle() {
    if (this.seciliKamera == null) return;
    this.service.guncelle(this.seciliKamera, this.yeni).subscribe(() => {
      this.getir()
      this.yeni = { kameraNo: null, kameraAdi: '', kameraIp: '', kameraDurum: '' }
      this.formAcik = false;
      this.messageService.add({ severity: 'success', summary: 'Kayıt Güncellendi' });
    })
  }

  ara(metin: string) {
  let temiz = '';
  if (metin) {
    temiz = metin.trim();
  }

  if (temiz) {
    this.service.filtrele(temiz).subscribe(data => this.kameraListesi = data);
  } else {
    this.service.getir().subscribe(data => this.kameraListesi = data);
  }
}

durumFiltrele(durum: string | null) {
  if (durum) {
    this.service.durumGetir(durum).subscribe(data => this.kameraListesi = data);
  } else {
    this.getir();   
  }
}
}
