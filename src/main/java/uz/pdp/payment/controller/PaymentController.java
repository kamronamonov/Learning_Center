
package uz.pdp.payment.controller;

import org.springframework.core.io.*;
import org.springframework.http.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.payment.entity.Payment;
import uz.pdp.payment.dto.PaymentDTO;
import uz.pdp.payment.entity.PaymentType;
import uz.pdp.payment.service.PaymentService;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.StandardCopyOption;
import java.util.*;


@Controller
@RequestMapping("/payments")
public class PaymentController {
    protected final String fileLocation =
            "/Users/bunyodomonov/Downloads/learning-center/files";

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public String list(Model model) {
        List<Payment> payments = paymentService.getAllPayments();
        model.addAttribute("payments", payments);
        model.addAttribute("getTotal", paymentService.getTotalPayments());
        return "payment/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "payment/add";
    }

    @PostMapping("/add")
    public String uploadFile(
            @ModelAttribute PaymentDTO dto
    ) throws IOException {
        MultipartFile multipartFile = dto.multipartFile();

        String fileOrgName = multipartFile.getOriginalFilename();
        String genName = UUID.randomUUID() + "." + StringUtils.getFilenameExtension(fileOrgName);

        Path path = Path.of(fileLocation, genName);
        Files.copy(dto.multipartFile().getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

        Payment payment = Payment.builder()
                .studentName(dto.studentName())
                .amount(dto.amount())
                .type(dto.type())
                .date(dto.date())
                .reseipt(fileOrgName)
                .genName(genName)
                .build();
        paymentService.createPayment(payment);
        return "redirect:/payments";
    }

    @GetMapping("/view/{type}")
    public String getPaymentType(
            @PathVariable("type") PaymentType paymentType,
            Model model
    ) {
        List<Payment> payments = paymentService.getPaymentsByPaymentType(paymentType);
        double totalPayments = paymentService.getTotalPayments(paymentType);
        model.addAttribute("payments", payments);
        model.addAttribute("type", paymentType);
        model.addAttribute("getTotal", totalPayments);
        return "payment/view";
    }

    @GetMapping("/{id}")
    public String getPayment(
            @PathVariable(name = "id") Integer id, Model model
    ) {
        Payment paymentById = paymentService.getPaymentById(id);
        model.addAttribute("payment", paymentById);
        return "payment/detail";
    }


    @GetMapping("/files/{name:.+}")
    @ResponseBody
    public ResponseEntity<Resource> getFile(@PathVariable("name") String name) throws IOException {

        Payment byName = paymentService.getByName(name);
        String genName = byName.getGenName();

        Path path = Path.of(fileLocation);
        FileSystemResource resource = new FileSystemResource(path.resolve(genName));

        String fileName = "";
        if ((Objects.nonNull(byName.getReseipt()))) {
            fileName = byName.getReseipt();
        } else {
            fileName = byName.getGenName();
        }


        MediaType mediaType = MediaTypeFactory.getMediaType(fileName)
                .orElseGet(() -> MediaTypeFactory.getMediaType(resource)
                        .orElse(MediaType.APPLICATION_OCTET_STREAM));

        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(resource);
    }

}
