# O'quv markazi — jamoaviy loyiha (Spring MVC)

5 o'quvchi bitta loyiha ustida ishlaydi. Har kim **o'z moduli**ni yozadi:

| # | Modul | URL | Sizning papkalaringiz | Topshiriq |
|---|-------|-----|------------------------|-----------|
| 1 | Talabalar | `/students` | `uz/pdp/student`, `templates/student`, `i18n/student` | [docs/1-student.md](docs/1-student.md) |
| 2 | O'qituvchilar | `/teachers` | `uz/pdp/teacher`, `templates/teacher`, `i18n/teacher` | [docs/2-teacher.md](docs/2-teacher.md) |
| 3 | Kurslar | `/courses` | `uz/pdp/course`, `templates/course`, `i18n/course` | [docs/3-course.md](docs/3-course.md) |
| 4 | Guruhlar | `/groups` | `uz/pdp/group`, `templates/group`, `i18n/group` | [docs/4-group.md](docs/4-group.md) |
| 5 | To'lovlar | `/payments` | `uz/pdp/payment`, `templates/payment`, `i18n/payment` | [docs/5-payment.md](docs/5-payment.md) |

Vaqt: **1–2 soat**.

👀 **Tayyor loyiha qanday ko'rinishi kerak:** [docs/preview.html](docs/preview.html) faylini brauzerda oching
(ikki marta bosing). U yerda har bir sahifa ishlaydi: linklar, formalar, filterlar, xato sahifalari, til almashtirish.
Har bir sahifa ostida qaysi fayl, qaysi metod va qaysi Thymeleaf atributlari ishlatilgani yozilgan.

---

## ⚠️ Asosiy qoida: faqat O'Z papkangizga tegasiz

Git'da conflict bo'lmasligi uchun har kim faqat shu 3 ta papkada ishlaydi:

```
src/main/java/uz/pdp/<modul>/          ← Java kodlar (controller, model, service, exception, handler)
src/main/resources/templates/<modul>/  ← HTML sahifalar
src/main/resources/i18n/<modul>/       ← messages.properties, messages_uz.properties, messages_en.properties
```

**Bu fayllarga TEGILMAYDI** (ular umumiy, ustoz tayyorlab qo'ygan):

- `pom.xml`
- `src/main/java/uz/pdp/config/*`
- `src/main/java/uz/pdp/home/*`
- `src/main/resources/templates/home.html`
- `src/main/resources/i18n/common/*`
- `.gitignore`, `README.md`, `docs/*`

Agar umumiy faylda nimadir o'zgarishi kerak bo'lsa — ustozga ayting.

**i18n kalitlari** modul nomi bilan boshlanadi: `student.title`, `student.name`, `teacher.title` ...
(aks holda boshqa o'quvchining kaliti bilan to'qnashadi). Umumiy kalitlardan foydalanish mumkin:
`#{app.home}`, `#{app.back}`.

---

## Git bilan ishlash

### 1. Bir marta: loyihani olish

```bash
git clone <REPO_URL>
cd learning-center
git checkout -b feature/<modul>        # masalan: feature/student
```

### 2. Ishlash davomida (har 15–20 daqiqada commit qiling)

```bash
git status                             # faqat o'z papkangizdagi fayllar ko'rinishi kerak!
git add src/main/java/uz/pdp/student src/main/resources/templates/student src/main/resources/i18n/student
git commit -m "student: list sahifasi qo'shildi"
git push -u origin feature/student     # birinchi marta -u bilan, keyin shunchaki: git push
```

> `git add .` ishlatmang — tasodifan `.idea` yoki boshqa umumiy faylni qo'shib yuborishingiz mumkin.

### 3. Boshqalarning ishini olish

```bash
git checkout main
git pull origin main
git checkout feature/student
git merge main
```

Har kim alohida papkada ishlagani uchun bu yerda conflict chiqmaydi.

### 4. Tugatgach

GitHub'da `feature/<modul>` → `main` ga **Pull Request** oching. Ustoz ko'rib chiqib merge qiladi.

---

## Ishga tushirish

1. IntelliJ'da loyihani oching (Maven proyekt sifatida).
2. Tomcat 11 konfiguratsiyasini qo'shing (artifact: `learning-center:war exploded`, context: `/`).
3. `http://localhost:8080/home` — bosh sahifa, u yerdan o'z modulingizga o'tasiz.
4. Til almashtirish: `?lang=uz` yoki `?lang=en`.

---

## Hamma uchun MAJBURIY qism (har bir modulda bir xil)

1. **Model** — Lombok bilan (`@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString`).
2. **Service** — `@Service`, ichida `List` (bazasiz, xotirada), boshida 3–4 ta ma'lumot bilan.
   Metodlar: `findAll()`, `findById(id)`, `save(obj)`, `delete(id)`.
3. **Controller** — `@Controller` + `@RequestMapping("/<url>")`:
   | Method | URL | Nima qiladi | Mavzu |
   |--------|-----|-------------|-------|
   | GET | `/<url>` | ro'yxat sahifasi | `Model`, `th:each` |
   | GET | `/<url>/{id}` | bitta element sahifasi | `@PathVariable`, `ModelAndView`, `th:object` + `*{...}` |
   | GET | `/<url>/add` | qo'shish formasi | |
   | POST | `/<url>/add` | saqlash va `redirect:/<url>` | `@ModelAttribute` |
   | GET | `/<url>/delete/{id}` | o'chirish va `redirect:/<url>` | `@PathVariable` |
4. **Error handling**:
   - `<Nom>NotFoundException extends RuntimeException` — `findById` topolmasa tashlaydi;
   - o'z `@ControllerAdvice(basePackages = "uz.pdp.<modul>")` klassingiz va `@ExceptionHandler`;
   - `templates/<modul>/not-found.html` sahifasi: xabar (`message`) va so'ralgan manzil (`path`) ko'rinsin.
5. **i18n** — sahifalardagi BARCHA yozuvlar (sarlavha, jadval ustunlari, tugmalar) `#{...}` orqali,
   `uz` va `en` tillarida.
6. **Linklar** — `th:href="@{/<url>/{id}(id=*{id})}"` ko'rinishida.
7. **Rasm yuklash (file upload)** — har bir elementga rasm biriktiriladi:
   - modelda rasm nomi uchun `String` maydon (`photo` / `image` / `receipt` — topshiriqda yozilgan);
   - `add.html` formasi `enctype="multipart/form-data"`, ichida `<input type="file" name="file" accept="image/*">`;
   - `POST /<url>/add` — `@RequestParam("file") MultipartFile file`, fayl nomi `UUID + kengaytma`,
     `System.getProperty("user.home") + "/learning-center-uploads/<modul>"` papkaga saqlanadi;
   - `GET /<url>/image/{name:.+}` — rasmni qaytaradi (`ResponseEntity<Resource>` + `FileSystemResource`);
   - `list.html` da kichik rasm (50px), `view.html` da katta rasm — `th:if` bilan, faqat rasm bo'lsa.

Keyin — har kimning **o'ziga xos qismi** (docs/ ichidagi faylda).

## BONUS (vaqt qolsa)

Service'ni `List` o'rniga **Spring JDBC** bilan qayta yozing. `spring-jdbc` va `postgresql` dependency'lari
`pom.xml` da bor, DB config'ni esa **o'zingiz yozasiz** — o'z package'ingizda, masalan `uz.pdp.student.StudentDbConfig`
(`@Configuration` + `@Bean`, `DriverManagerDataSource` va `JdbcTemplate`, xuddi spring-jdbc darsidagidek).

Conflict bo'lmasligi uchun:
- bean metod nomi modul nomi bilan boshlansin: `studentJdbcTemplate`, `courseJdbcTemplate` ...;
- 5 ta `JdbcTemplate` bo'lgani uchun service'da kerakligini nomi bilan oling:
  `@Qualifier("studentJdbcTemplate") JdbcTemplate jdbcTemplate`.

Baza: `jdbc:postgresql://localhost:5432/postgres`, user `postgres`. Jadval nomi: `<modul>s` (masalan `students`).
Jadvalni yaratish SQL'ini o'z papkangizdagi `src/main/java/uz/pdp/<modul>/schema.sql` fayliga yozib qo'ying
(boshqalar ham bazada jadvalni yarata olishi uchun).
