# KTP API Specification

## Create KTP
Endpoint : POST /ktp

Request Body :

```json
{
  "nomorKtp": "11809097678780001",
  "namaLengkap": "Irza Yaumil Syahrar",
  "alamat": "Balikpapan",
  "tanggalLahir": "2005-03-15",
  "jenisKelamin": "Laki-laki"
}
```

Response Body (success) :

```json
{
  "data": {
    "id": 1,
    "nomorKtp": "1809097678780001",
    "namaLengkap": "Irza Yaumil Syahrar",
    "alamat": "Balikpapan",
    "tanggalLahir": "2005-03-15",
    "jenisKelamin": "Laki-laki"
  }
}
```

Response Body (failed) :

```json
{
  "error": "Invalid input data"
}
```

## Update KTP
Endpoint : PUT /ktp/{id}

Request Body :

```json
{
  "nomorKtp": "1809097678780001",
  "namaLengkap": "Irza Yaumil Syahrar",
  "alamat": "Yogyakarta",
  "tanggalLahir": "2005-03-15",
  "jenisKelamin": "Laki-laki"
}
```

Response Body (success) :

```json
{
  "data": {
    "id": 1,
    "nomorKtp": "1809097678780001",
    "namaLengkap": "Irza Yaumil Syahrar",
    "alamat": "Yogyakarta",
    "tanggalLahir": "2005-03-15",
    "jenisKelamin": "Laki-laki"
  }
}
```

Response Body (failed) :

```json
{
  "error": "Data KTP not found"
}
```

## Get All KTP
Endpoint : GET /ktp

Response Body (success) :

```json
{
  "data": [
    {
      "id": 1,
      "nomorKtp": "1809097678780001",
      "namaLengkap": "Irza Yaumil Syahrar",
      "alamat": "Balikpapan",
      "tanggalLahir": "2005-03-15",
      "jenisKelamin": "Laki-laki"
    }
  ]
}
```

Response Body (failed) :

```json
{
  "error": "Data not found"
}
```

## Get KTP by ID
Endpoint : GET /ktp/{id}

Response Body (success) :

```json
{
  "data": {
    "id": 1,
    "nomorKtp": "1809097678780001",
    "namaLengkap": "Irza Yaumil Syahrar",
    "alamat": "Balikpapan",
    "tanggalLahir": "2005-03-15",
    "jenisKelamin": "Laki-laki"
  }
}
```

Response Body (failed) :

```json
{
  "error": "Data KTP not found"
}
```

## Delete KTP
Endpoint : DELETE /ktp/{id}

Response Body (success) :

```json
{
  "message": "KTP deleted successfully"
}
```

Response Body (failed) :

```json
{
  "error": "Data KTP not found"
}
```

Dokumentasi Tampilan Web
![tampilan.jpeg](dokumentasiweek4.png)

Get All
![tampilan.jpeg](deployweek4getall.png)

Get By Id
![tampilan.jpeg](deployweek4getbyid.png)

Post
![tampilan.jpeg](deployweek4post.png)

Put
![tampilan.jpeg](deployweek4put.png)

Delete
![tampilan.jpeg](deployweek4delete.png)
