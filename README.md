# Ev Aletleri ve Beyaz Eşya Mağaza Yönetim Sistemi

BMT209 dersi kapsamında geliştirilmiş; nesne yönelimli programlama (OOP), JSON tabanlı kalıcı veri depolama ve çoklu iş parçacığı (multithreading) destekli konsol tabanlı stok, satış ve mağaza yönetim uygulamasıdır.

## Özellikler

Uygulama, mağaza operasyonlarını uçtan uca yönetebilmek için 15 temel menü seçeneği sunar:

* **Ürün Yönetimi:** Buzdolabı, Çamaşır Makinesi, Bulaşık Makinesi, Televizyon ve Fırın kategorilerinde ürün ekleme/silme, teknik detay ve kurulum bilgisi görüntüleme.
* **Listeleme ve Sıralama:** Tüm ürünleri varsayılan, fiyata göre artan veya stoğa göre azalan şekilde sıralı listeleme.
* **Stok ve Mal Kabul:** Mevcut ürünlerin stoklarını artırma ve kritik stok seviyesinin altına düşen ürünleri raporlama.
* **Satış ve Müşteri İşlemleri:** Satış gerçekleştirme, otomatik stok düşümü, müşteri kaydı tutma ve geçmiş satışları (tarihe, tutara veya son 7 güne göre) görüntüleme.
* **Fiyat ve Kampanya Yönetimi:** Ürün liste fiyatlarını güncelleme, belirli ürünlere (%1 - %95 arası) indirim uygulama, indirimdeki ürünleri listeleme ve indirimi kaldırma.
* **Raporlama:** Kategori bazlı stok/değer matrisi ve genel depo özet raporu oluşturma.
* **Eş Zamanlı Kasa Simülasyonu (Multithreading):** Aynı anda birden fazla kasanın tek bir ürün için satış yapmasını simüle ederek eşzamanlılık (concurrency) ve veri tutarlılığını test etme.
* **Kalıcı Veri Depolama (JSON):** Ürün ve satış verilerini `data/` dizini altında okunaklı JSON formatında saklama, çıkış sırasında otomatik yedekleme ve sistem başlangıcında geri yükleme.
* **Renkli Konsol:** Menü, istem, rapor, başarı ve hata mesajları ANSI renk kodlarıyla gösterilir.

## Kurulum ve Çalıştırma

Projeyi çalıştırmak için bilgisayarınızda **Java Development Kit (JDK) 17 veya üzeri** yüklü olmalıdır.

### 1. IDE ile Çalıştırma
1. Projeyi tercih ettiğiniz herhangi bir editör ile açın.
2. `lib/gson-2.11.0.jar` kütüphanesinin proje bağımlılıklarına (Referenced Libraries / Classpath) eklendiğinden emin olun.
3. `src/app/Main.java` dosyasını çalıştırın (`Run`).

### 2. Terminal (PowerShell) ile Çalıştırma
Proje ana dizininde terminali açarak kaynak kodları derleyip çalıştırabilirsiniz:

```powershell
\$javaDosyalari = Get-ChildItem -Recurse .\src -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -cp ".\lib\gson-2.11.0.jar" -d .\out \$javaDosyalari
java -cp ".\out;.\lib\gson-2.11.0.jar" app.Main
```

## Kullanılan Teknolojiler ve Kavramlar

* **Programlama Dili:** Java (JDK 17+)
* **Kütüphane:** Google Gson 2.11.0 (JSON)
* **Mimari & Kavramlar:**
  * Nesne Yönelimli Programlama (Soyut Sınıflar, Kalıtım, Polimorfizm, Arayüzler, Kapsülleme)
  * Dosya Okuma / Yazma (UTF-8 File I/O & JSON Persistence)
  * Çoklu İş Parçacığı (Multithreading & `synchronized` Thread Güvenliği)
  * Koleksiyon Yapıları (`HashMap`, `TreeSet`, `HashSet`) ve `Comparator` ile Sıralama

## Geliştirme Durumu (Roadmap)

* [x] Temel stok, satış, indirim ve kategori matrisi raporlama modülleri
* [x] Çoklu iş parçacığı (Multithreading) ile eş zamanlı kasa simülasyonu
* [x] JSON Veri Entegrasyonu: Ürünler `data/urunler.json`, satışlar `data/satislar.json` dosyalarında saklanır
* [ ] Gelişmiş Raporlama: Satış geçmişi ve stok raporlarının dışa aktarılabilmesi
