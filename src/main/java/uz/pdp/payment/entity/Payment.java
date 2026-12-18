package uz.pdp.payment.entity;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Payment {
    private Integer id;
    private String studentName;
    private double amount;
    private PaymentType type;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    private String reseipt;
    private String genName;
}
