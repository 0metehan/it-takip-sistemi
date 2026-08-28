# IT Takip Sistemi

Şirket içi IT envanteri ve zimmet takip uygulaması. Personel, ekipman zimmeti,
kamera envanteri ve satış geçmişi gibi kayıtları görüntülemek için geliştirildi.

## Teknolojiler

**Backend**
- Java 21
- Spring Boot 4.1.0 (Spring Web MVC, Spring Data JPA)
- MySQL

**Frontend**
- Angular 17
- TypeScript 5.4

## Modüller
- **Personel** — personel kayıtları
- **Personel Hesap** — personel hesap bilgileri
- **Zimmet** — ekipman zimmet takibi
- **Kamera** — kamera envanteri
- **Satış Geçmişi** — departmanlara satın alınan ürünlerin kaydı

## Kurulum

### Gereksinimler
- Java 21
- Node.js + npm
- MySQL (çalışır durumda, `localhost:3306`)

### Backend

```
./mvnw spring-boot:run
```

Uygulama başlarken `it_takip` veritabanını otomatik oluşturur.
Veritabanı bağlantı ayarları: `src/main/resources/application.properties`

### Frontend

```
cd frontend
npm install
npm start
```

Uygulama varsayılan olarak http://localhost:4200 adresinde çalışır.

## Proje Yapısı

```
it-takip-sistemi/
├── src/            # Spring Boot backend
├── frontend/       # Angular uygulaması
└── pom.xml
```
