package com.re.session9_btth.controller;

import com.re.session9_btth.model.OrderDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/order")
@SessionAttributes("order")
public class OrderController {

    @ModelAttribute("order")
    public OrderDto initOrder() {
        return new OrderDto();
    }

    @GetMapping("/address")
    public String showAddress() {
        return "address";
    }

    @PostMapping("/address")
    public String saveAddress(@ModelAttribute("order") OrderDto order) {
        return "redirect:/order/voucher";
    }

    @GetMapping("/voucher")
    public String showVoucher() {
        return "voucher";
    }

    @PostMapping("/voucher")
    public String saveVoucher(@ModelAttribute("order") OrderDto order) {
        return "redirect:/order/checkout";
    }


    @GetMapping("/checkout")
    public String showCheckout() {
        return "checkout";
    }

    @PostMapping("/checkout")
    public String checkout(SessionStatus status, Model model) {
        status.setComplete();

        model.addAttribute("success", "Thanh toán thành công");
        return "checkout";
    }

}
