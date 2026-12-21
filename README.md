# Ev Aletleri ve Beyaz Eşya Mağaza Yönetim Sistemi

* BMT209 dersi kapsamında geliştirilmiş, nesne yönelimli programlama (OOP), dosya işlemleri ve çoklu iş parçacığı (multithreading) destekli konsol tabanlı stok, satış ve mağaza yönetim uygulamasıdır.

---

## Özellikler

Uygulama, mağaza operasyonlarını uçtan uca yönetebilmek için 15 temel menü seçeneği sunar:

* **Ürün Yönetimi:** Buzdolabı, Çamaşır Makinesi ve Televizyon kategorilerinde ürün ekleme/silme, teknik detay ve kurulum bilgisi görüntüleme.
* **Listeleme ve Sıralama:** Tüm ürünleri farklı kriterlere göre sıralı şekilde listeleme.
* **Stok ve Mal Kabul:** Mevcut ürünlerin stoklarını artırma ve kritik stok seviyesinin altına düşen ürünleri raporlama.
* **Satış ve Müşteri İşlemleri:** Satış gerçekleştirme, otomatik stok düşümü, müşteri kaydı tutma ve geçmiş satışları görüntüleme.
* **Fiyat ve Kampanya Yönetimi:** Ürün liste fiyatlarını güncelleme, belirli ürünlere indirim uygulama, indirimdeki ürünleri listeleme ve indirimi kaldırma.
* **Raporlama:** Kategori matrisi ve genel depo özet raporu oluşturma.
* **Eş Zamanlı Kasa Simülasyonu (*Multithreading*):** Aynı anda birden fazla kasanın satış yapmasını simüle ederek eşzamanlılık (*concurrency*) ve veri tutarlılığını test etme.
* **Kalıcı Veri Depolama:** Verileri manuel olarak veya çıkış sırasında otomatik olarak dosyaya kaydetme ve sistem başlangıcında geri yükleme.
* **Renkli Konsol:** Menü, istem, rapor, başarı ve hata mesajları ANSI renk kodlarıyla gösterilir. Renklerin görünmesi için ANSI destekleyen modern bir terminal kullanın.

## Kurulum ve Çalıştırma

Java Development Kit (JDK) 17 veya üzeri ve PowerShell gerekir. Proje ana klasöründe:

```powershell
$javaDosyalari = Get-ChildItem -Recurse .\src -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -cp ".\lib\gson-2.11.0.jar" -d .\out $javaDosyalari
java -cp ".\out;.\lib\gson-2.11.0.jar" app.Main
```

`out` klasöründeki derlenmiş `.class` dosyalarını teslim ZIP'ine eklemeyin.

---

## Kullanılan Teknolojiler ve Kavramlar 🛠️

* **Programlama Dili:** *Java*
* **Mimari & Kavramlar:**
  * Nesne Yönelimli Programlama (Kalıtım, Polimorfizm, Kapsülleme)
  * Dosya Okuma / Yazma (File I/O)
  * Çoklu İş Parçacığı (*Multithreading* / *Thread Synchronization*)
  * Koleksiyon Yapıları ve Algoritmik Sıralama

---

---

## Planlanan Geliştirmeler (Roadmap) 🗺️

* [x] Temel stok, satış, indirim ve raporlama modülleri
* [x] Çoklu iş parçacığı (Multithreading) ile eş zamanlı kasa simülasyonu
* [x] **JSON Veri Entegrasyonu:** Ürünler `veri/urunler.json`, satışlar `veri/satislar.json` dosyalarında JSON olarak saklanır
* [ ] **Gelişmiş Raporlama:** Satış geçmişi ve stok raporlarının `.json` formatında dışa aktarılabilmesi
