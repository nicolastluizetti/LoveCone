package com.teste.controller;

import com.teste.DTO.DoceDTO;
import com.teste.service.DoceService;
import com.teste.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Telas internas: todas as rotas desta classe são protegidas pelo SecurityConfig. */
@Controller
public class AdminController {

    private final DoceService doceService;
    private final OrderService orderService;

    public AdminController(DoceService doceService, OrderService orderService) {
        this.doceService = doceService;
        this.orderService = orderService;
    }

    @GetMapping("/admin")
    public String dashboard(Model model) {
        model.addAttribute("totalDoces", doceService.findAll().size());
        model.addAttribute("totalPedidos", orderService.findAll().size());
        return "admin/dashboard";
    }

    @GetMapping("/admin/doces")
    public String doces(Model model) {
        model.addAttribute("doces", doceService.findAll());
        return "admin/doces";
    }

    @GetMapping("/admin/doces/novo")
    public String novoDoce(Model model) {
        model.addAttribute("doce", new DoceDTO());
        return "admin/doce-form";
    }

    @PostMapping("/admin/doces")
    public String salvarDoce(@ModelAttribute("doce") DoceDTO doce, RedirectAttributes redirectAttributes) {
        doceService.save(doce);
        redirectAttributes.addFlashAttribute("mensagem", "Doce cadastrado com sucesso.");
        return "redirect:/admin/doces";
    }

    @GetMapping("/admin/pedidos")
    public String pedidos(Model model) {
        model.addAttribute("pedidos", orderService.findAll());
        return "admin/pedidos";
    }
}
