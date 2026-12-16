# 5-o'quvchi — To'lovlar (`/payments`)

Sizning papkalaringiz: `uz/pdp/payment`, `templates/payment`, `i18n/payment`
Branch: `feature/payment`

## Model: `Payment`

| Maydon | Tip | Misol |
|--------|-----|-------|
| `id` | `Integer` | 1 |
| `studentName` | `String` | Ali Valiyev |
| `amount` | `Double` | 1200000 |
| `type` | `String` | `CASH` / `CARD` |
| `date` | `LocalDate` | 2026-12-01 |
| `receipt` | `String` | to'lov cheki rasmi nomi (README 7-band), papka: `learning-center-uploads/payment` |

> Formadan `LocalDate` olish uchun maydon ustiga `@DateTimeFormat(pattern = "yyyy-MM-dd")` qo'ying,
> formada `<input type="date" name="date">`.

## 1. Majburiy qism

README'dagi "Hamma uchun MAJBURIY qism" ni bajaring:
`PaymentService`, `PaymentController`, `PaymentNotFoundException`, `PaymentExceptionHandler`,
sahifalar: `payment/list.html`, `payment/view.html`, `payment/add.html`, `payment/not-found.html`.

## 2. O'ziga xos qism — bir nechta exception va hisob-kitob

1. `InvalidPaymentAmountException` — `amount <= 0` bo'lsa `save` da tashlansin.
   Ustiga `@ResponseStatus(HttpStatus.BAD_REQUEST)` qo'ying.
   Handler'da alohida `@ExceptionHandler` → `payment/invalid.html` (xabar + "Orqaga" link).
2. Ro'yxat pastida **jami summa**: service'da `getTotal()` (stream + `mapToDouble().sum()`),
   controller'da `model.addAttribute("total", ...)`.
3. Filter: `GET /payments?type=CARD` — faqat karta orqali to'lovlar (`@RequestParam(value = "type", required = false)`).
   Jami summa ham filterga mos hisoblansin.
4. Sana chiroyli ko'rinsin: `th:text="${#temporals.format(payment.date, 'dd.MM.yyyy')}"`.
5. `type` ustunida `CASH` → "Naqd", `CARD` → "Karta" (i18n, `th:switch` yoki `th:if`).

## Tekshirish

- Rasm bilan yangi element qo'shiladi, rasm ro'yxatda va ko'rish sahifasida ko'rinadi
- `/payments` — pastda jami summa
- `/payments?type=CARD` — faqat kartalar va ularning jami summasi
- Formada `amount = -5` → `invalid.html`
- `/payments/100` → `not-found.html`
- `/payments?lang=en` → hamma yozuvlar inglizcha
