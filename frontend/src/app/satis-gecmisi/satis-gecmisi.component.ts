import { Component, OnInit, inject } from '@angular/core';
import { SatisService } from '../../service/satis-gecmisi.Service';
import { ConfirmationService, MessageService } from 'primeng/api';

@Component({
  selector: 'app-satis-gecmisi',
  templateUrl: './satis-gecmisi.component.html',
  styleUrl: './satis-gecmisi.component.css'
})
export class SatisGecmisiComponent {
  constructor(private service: SatisService) { }
  private confirmationService = inject(ConfirmationService);
  private messageService = inject(MessageService);

  satis: any[] = []
  seciliTur: string = ''
  yeni: any = { tarih: '', departman: '', malzemeAdi: '', malzemeOzellik: '', miktar: '', birimFiyat: '' }
  formAcik = false;
  seciliSatisId: any = null
  malzemeTurleri: string[] = [];

  ngOnInit() {
    this.getir();
    this.filtre();
  }

  filtre() {
    return this.service.filtre().subscribe(data => this.malzemeTurleri = data)
  }

  liste() {
    if (!this.seciliTur) { this.getir(); return; }
    this.service.liste(this.seciliTur).subscribe(data => this.satis = data);
  }

  getir() {
    return this.service.getir().subscribe(data => this.satis = data)
  }

  ekle() {
    return this.service.ekle(this.yeni).subscribe(() => {
      this.getir()
      this.yeni = { tarih: '', departman: '', malzemeAdi: '', malzemeOzellik: '', miktar: '', birimFiyat: '' }
      this.formAcik = false;
      this.messageService.add({ severity: 'success', summary: 'Kayıt eklendi' });
      this.filtre();
    })
  }

  sil(id: number) {
    return this.service.sil(id).subscribe(() => {
      this.getir();
      this.messageService.add({ severity: 'success', summary: 'Kayıt silindi' });
      this.filtre();
    })
  }

  guncelle() {
    return this.service.guncelle(this.seciliSatisId, this.yeni).subscribe(() => {
      this.getir()
      this.yeni = { tarih: '', departman: '', malzemeAdi: '', malzemeOzellik: '', miktar: '', birimFiyat: '' }
      this.formAcik = false;
      this.seciliSatisId = null
      this.messageService.add({ severity: 'success', summary: 'Kayıt güncellendi' });
      this.filtre();
    })
  }
}
