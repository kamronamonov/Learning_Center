# 4-o'quvchi — Guruhlar (`/groups`)

Sizning papkalaringiz: `uz/pdp/group`, `templates/group`, `i18n/group`
Branch: `feature/group`

## Model: `Group`

| Maydon | Tip | Misol |
|--------|-----|-------|
| `id` | `Integer` | 1 |
| `name` | `String` | G64 |
| `courseName` | `String` | Java Backend |
| `capacity` | `Integer` | 20 (maksimal o'rin) |
| `studentCount` | `Integer` | 18 (hozir nechta) |
| `image` | `String` | guruh rasmi nomi (README 7-band), papka: `learning-center-uploads/group` |

## 1. Majburiy qism

README'dagi "Hamma uchun MAJBURIY qism" ni bajaring:
`GroupService`, `GroupController`, `GroupNotFoundException`, `GroupExceptionHandler`,
sahifalar: `group/list.html`, `group/view.html`, `group/add.html`, `group/not-found.html`.

## 2. O'ziga xos qism — Cookie va bo'sh o'rinlar

1. Ro'yxatda "Bo'sh o'rin" ustuni: `capacity - studentCount` (Thymeleaf ichida hisoblang).
   Agar `studentCount >= capacity` bo'lsa — qizil rangda "To'lgan" yozuvi
   (`th:if` + `th:style` yoki `th:classappend`).
2. `GET /groups/{id}/join` — guruhga 1 ta talaba qo'shadi (`studentCount++`) va `redirect:/groups/{id}`.
   Guruh to'lgan bo'lsa `GroupIsFullException` tashlansin → handler'da `group/full.html` sahifasi.
3. **Cookie**: `GET /groups/{id}` ochilganda javobga `lastGroup` cookie yozilsin
   (`HttpServletResponse` + `new Cookie("lastGroup", ...)`).
   `GET /groups` sahifasida `@CookieValue(value = "lastGroup", required = false)` orqali o'qib,
   tepada "Oxirgi ko'rilgan guruh: G64" deb chiqarilsin (`th:if` — cookie bo'lsa).

## Tekshirish

- Rasm bilan yangi element qo'shiladi, rasm ro'yxatda va ko'rish sahifasida ko'rinadi
- `/groups/1` ni oching → `/groups` ga qayting → "Oxirgi ko'rilgan guruh" chiqadi
- To'lgan guruhda `/groups/{id}/join` → `full.html`
- `/groups/100` → `not-found.html`
- `/groups?lang=en` → hamma yozuvlar inglizcha
