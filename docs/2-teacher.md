# 2-o'quvchi — O'qituvchilar (`/teachers`)

Sizning papkalaringiz: `uz/pdp/teacher`, `templates/teacher`, `i18n/teacher`
Branch: `feature/teacher`

## Model: `Teacher`

| Maydon | Tip | Misol |
|--------|-----|-------|
| `id` | `Integer` | 1 |
| `fullName` | `String` | Shoxrux Ergashev |
| `subject` | `String` | Java |
| `experience` | `Integer` | 5 (yil) |
| `photo` | `String` | o'qituvchi rasmi nomi (README 7-band), papka: `learning-center-uploads/teacher` |
| `cv` | `String` | rezyume PDF fayli nomi, bo'sh bo'lishi mumkin |

## 1. Majburiy qism

README'dagi "Hamma uchun MAJBURIY qism" ni bajaring (rasm yuklash bilan birga):
`TeacherService`, `TeacherController`, `TeacherNotFoundException`, `TeacherExceptionHandler`,
sahifalar: `teacher/list.html`, `teacher/view.html`, `teacher/add.html`, `teacher/not-found.html`.

## 2. O'ziga xos qism — PDF rezyume yuklash va yuklab olish

1. `add.html` formasiga ikkinchi fayl input: `<input type="file" name="cvFile" accept=".pdf">`.
   Controller'da: `@RequestParam(value = "cvFile", required = false) MultipartFile cvFile`.
2. Faqat PDF qabul qilinadi: `"application/pdf".equals(cvFile.getContentType())` bo'lmasa
   `InvalidFileTypeException` tashlanadi.
3. Fayl 2 MB dan katta bo'lsa (`cvFile.getSize() > 2 * 1024 * 1024`) `FileTooLargeException` tashlanadi.
4. Ikkala exception `TeacherExceptionHandler`'da ushlanadi va `teacher/file-error.html` sahifasida xabar chiqadi.
5. `GET /teachers/cv/{name:.+}` — faylni yuklab berish: `ResponseEntity<Resource>` + `MediaType.APPLICATION_PDF`
   + header `Content-Disposition: attachment; filename="<name>"`. Shunda brauzer faylni ochmaydi, yuklab oladi.
6. `view.html` da "Rezyumeni yuklab olish" linki (`th:if="*{cv}"`).

## Tekshirish

- Rasm va PDF bilan yangi o'qituvchi qo'shiladi
- Rasm ro'yxatda va ko'rish sahifasida ko'rinadi
- "Rezyumeni yuklab olish" bosilsa PDF yuklab olinadi
- PDF o'rniga `.jpg` tanlansa → `file-error.html`
- `/teachers/100` → `not-found.html`
- `/teachers?lang=en` → hamma yozuvlar inglizcha
