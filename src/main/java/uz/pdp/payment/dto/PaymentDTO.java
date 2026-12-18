package uz.pdp.payment.dto;

import org.springframework.web.multipart.MultipartFile;
import uz.pdp.payment.entity.PaymentType;

import java.time.LocalDate;

public record PaymentDTO(String studentName,
                         double amount,
                         PaymentType type,
                         LocalDate date,
                         String reseipt,
                         String genName,
                         MultipartFile multipartFile) {}
