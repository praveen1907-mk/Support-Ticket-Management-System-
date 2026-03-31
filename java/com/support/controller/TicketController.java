package com.support.controller;

import com.support.model.Ticket;
import com.support.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TicketController {

    @Autowired
    private TicketService service;

    // ✅ HOME → Redirect to ADD FORM (IMPORTANT FIX)
    @GetMapping("/")
    public String home() {
        return "redirect:/add";
    }

    // ✅ SHOW ADD FORM
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("ticket", new Ticket());
        return "add_ticket";
    }

    // ✅ SAVE TICKET
    @PostMapping("/save")
    public String saveTicket(@ModelAttribute("ticket") Ticket ticket) {
        service.save(ticket);
        return "redirect:/view";
    }

    // ✅ VIEW ALL TICKETS
    @GetMapping("/view")
    public String viewTickets(Model model) {
        model.addAttribute("tickets", service.getAll());
        return "view_tickets";
    }

    // ✅ DELETE TICKET
    @GetMapping("/delete/{id}")
    public String deleteTicket(@PathVariable("id") int id) {
        service.delete(id);
        return "redirect:/view";
    }

    // ✅ EDIT FORM
    @GetMapping("/edit/{id}")
    public String editTicket(@PathVariable("id") int id, Model model) {
        Ticket ticket = service.getById(id);
        model.addAttribute("ticket", ticket);
        return "update_ticket";
    }

    // ✅ UPDATE TICKET
    @PostMapping("/update")
    public String updateTicket(@ModelAttribute("ticket") Ticket ticket) {
        service.save(ticket);
        return "redirect:/view";
    }
}