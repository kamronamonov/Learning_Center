# 1-o'quvchi — Talabalar (`/students`)

Sizning papkalaringiz: `uz/pdp/student`, `templates/student`, `i18n/student`
Branch: `feature/student`

## Model: `Student`

| Maydon | Tip | Misol |
|--------|-----|-------|
| `id` | `Integer` | 1 |
| `fullName` | `String` | Ali Valiyev |
| `phone` | `String` | +998901234567 |
| `age` | `Integer` | 19 |
| `active` | `Boolean` | true |
| `photo` | `String` | talaba rasmi nomi (README 7-band), papka: `learning-center-uploads/student` |

## 1. Majburiy qism

README'dagi "Hamma uchun MAJBURIY qism" ni bajaring:
`StudentService`, `StudentController`, `StudentNotFoundException`, `StudentExceptionHandler`,
sahifalar: `student/list.html`, `student/view.html`, `student/add.html`, `student/not-found.html`.

## 2. O'ziga xos qism — Thymeleaf shartlari va filter

1. Ro'yxatda `active` ustuni: `th:if` bilan **"Faol"**, `th:unless` bilan **"Faol emas"** yozuvi chiqsin (i18n bilan).
2. Yoshi 18 dan kichik talabalar qatori yonida `(voyaga yetmagan)` yozuvi chiqsin — `th:if="*{age < 18}"`.
3. Filter: `GET /students?active=true` — faqat faol talabalar,
   `GET /students?active=false` — faqat faol emaslar, parametrsiz — hammasi.
   (`@RequestParam(value = "active", required = false) Boolean active`)
4. Ro'yxat tepasida 3 ta link: **Hammasi | Faollar | Faol emaslar**
   (`th:href="@{/students(active=true)}"`).

## Tekshirish

- Rasm bilan yangi element qo'shiladi, rasm ro'yxatda va ko'rish sahifasida ko'rinadi
- `/students` → 4 ta talaba
- `/students?active=true` → faqat faollar
- `/students/1` → bitta talaba
- `/students/100` → `not-found.html`, xabarda `Student not found by id '100'`
- `/students?lang=en` → hamma yozuvlar inglizcha
