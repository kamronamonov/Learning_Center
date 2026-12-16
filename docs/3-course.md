# 3-o'quvchi — Kurslar (`/courses`)

Sizning papkalaringiz: `uz/pdp/course`, `templates/course`, `i18n/course`
Branch: `feature/course`

## Model: `Course`

| Maydon | Tip | Misol |
|--------|-----|-------|
| `id` | `Integer` | 1 |
| `name` | `String` | Java Backend |
| `level` | `String` | `BEGINNER` / `INTERMEDIATE` / `ADVANCED` |
| `price` | `Double` | 1200000 |
| `durationMonths` | `Integer` | 8 |
| `image` | `String` | kurs muqovasi rasmi nomi (README 7-band), papka: `learning-center-uploads/course` |

## 1. Majburiy qism

README'dagi "Hamma uchun MAJBURIY qism" ni bajaring:
`CourseService`, `CourseController`, `CourseNotFoundException`, `CourseExceptionHandler`,
sahifalar: `course/list.html`, `course/view.html`, `course/add.html`, `course/not-found.html`.

## 2. O'ziga xos qism — qidiruv va `th:switch`

1. Qidiruv: `GET /courses?search=java` — nomida `java` bor kurslar (katta-kichik harfga qaramay).
   Ro'yxat tepasida qidiruv formasi: `<form method="get"><input name="search" th:value="${search}">`.
2. Narx filtri: `GET /courses?maxPrice=1000000` — narxi shundan oshmaganlar.
   Ikkala parametr ham `@RequestParam(value = "search", required = false)` ko'rinishida, birga ham ishlasin.
3. `level` ustuni `th:switch` / `th:case` bilan: `BEGINNER` → "Boshlang'ich", `INTERMEDIATE` → "O'rta",
   `ADVANCED` → "Yuqori" (i18n bilan).
4. Narx chiroyli ko'rinsin: `th:text="${#numbers.formatDecimal(course.price, 0, 'WHITESPACE', 0, 'POINT')}"`
   → `1 200 000`.
5. Hech narsa topilmasa jadval o'rniga "Kurs topilmadi" yozuvi — `th:if="${#lists.isEmpty(courses)}"`.

## Tekshirish

- Rasm bilan yangi element qo'shiladi, rasm ro'yxatda va ko'rish sahifasida ko'rinadi
- `/courses?search=java`, `/courses?maxPrice=1000000`, `/courses?search=a&maxPrice=1000000`
- `/courses/100` → `not-found.html`
- `/courses?lang=en` → hamma yozuvlar inglizcha
