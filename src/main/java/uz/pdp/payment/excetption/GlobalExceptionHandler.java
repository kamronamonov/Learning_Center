package uz.pdp.payment.excetption;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PaymentNotFoundException.class)
    public ModelAndView handlePaymentNotFoundException(HttpServletRequest req, PaymentNotFoundException ex) {
        ModelAndView mav = new ModelAndView();
        mav.addObject("exception", ex.getMessage());
        mav.addObject("url", req.getRequestURL());
        mav.setViewName("payment/payment-not-found");
        return mav;
    }

    @ExceptionHandler(InvalidPaymentAmountException.class)
    public ModelAndView invalidPaymentAmountException(HttpServletRequest req, InvalidPaymentAmountException ex) {
        ModelAndView mav = new ModelAndView();
        mav.addObject("exception", ex.getMessage());
        mav.addObject("url", req.getRequestURL());
        mav.setViewName("payment/invalid");
        return mav;
    }

}
