package uz.pdp.payment.service;

import org.springframework.stereotype.Component;
import uz.pdp.payment.entity.Payment;
import uz.pdp.payment.dao.PaymentDAO;
import uz.pdp.payment.entity.PaymentType;
import uz.pdp.payment.excetption.PaymentNotFoundException;

import java.util.List;
import java.util.Objects;

@Component
public class PaymentService {
    private final PaymentDAO paymentDAO;

    public PaymentService(PaymentDAO paymentDAO) {
        this.paymentDAO = paymentDAO;
    }

    public void createPayment(Payment payment) {
        paymentDAO.savePayment(payment);
    }

    public Payment getPaymentById(int id) {
        Payment byID = paymentDAO.findByID(id);
        if (byID == null) {
            throw new PaymentNotFoundException();
        }
        return byID;
    }

    public List<Payment> getAllPayments() {
        List<Payment> allPayment = paymentDAO.findAllPayment();
        if (allPayment.isEmpty()) {
            throw new PaymentNotFoundException();
        }
        return allPayment;
    }

    public List<Payment> getPaymentsByPaymentType(PaymentType paymentType) {
        List<Payment> paymentByType = paymentDAO.findPaymentByType(paymentType);
        if (paymentByType.isEmpty()) {
            throw new PaymentNotFoundException();
        }
        return paymentByType;
    }

    public Payment getByName(String name) {
        Payment byOrgName = paymentDAO.findByOrgName(name);
        if (Objects.isNull(byOrgName)) {
            throw new PaymentNotFoundException();
        }
        return byOrgName;
    }

    public double getTotalPayments() {
        return paymentDAO.getTotal();
    }

    public double getTotalPayments(PaymentType paymentType) {
        return paymentDAO.getTotal(paymentType);
    }



}
