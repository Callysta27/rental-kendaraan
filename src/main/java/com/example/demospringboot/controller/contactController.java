package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Contact;
import com.example.demospringboot.repository.contactRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contact")
public class contactController {

    @Autowired
    private contactRepository contactRepository;

    // Optional: menampilkan halaman contact (tidak wajib jika sudah HTML statis)
    @GetMapping
    public String showContactPage() {
        return "contact"; // contact.html
    }

    // Handle form submit
    @PostMapping("/send")
    public String sendContact(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message,
            RedirectAttributes redirectAttributes
    ) {
        Contact contact = new Contact();
        contact.setName(name);
        contact.setEmail(email);
        contact.setMessage(message);

        contactRepository.save(contact);

        redirectAttributes.addFlashAttribute("successMessage", "Pesan berhasil dikirim!");
        return "redirect:/contact"; // redirect ke halaman contact
    }

    @GetMapping("/pesan")
    public String showAllMessages(Model model) {
        model.addAttribute("messages", contactRepository.findAll());
        return "pesan"; // nama file html tanpa ekstensi
    }

}
