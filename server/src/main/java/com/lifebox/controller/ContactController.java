package com.lifebox.controller;

import com.lifebox.entity.Contact;
import com.lifebox.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {
    @Autowired
    private ContactRepository contactRepository;
    @GetMapping
    public List<Contact> listAll() { return contactRepository.findAllByOrderByNameAsc(); }
    @PostMapping
    public Contact create(@RequestBody Contact contact) { return contactRepository.save(contact); }
    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @RequestBody Contact contact) {
        Contact existing = contactRepository.findById(id).orElseThrow(() -> new RuntimeException("Contact not found: " + id));
        existing.setName(contact.getName()); existing.setRelationship(contact.getRelationship());
        existing.setLastContactDate(contact.getLastContactDate());
        return contactRepository.save(existing);
    }
    @PutMapping("/{id}/contact")
    public ResponseEntity<Void> recordContact(@PathVariable Long id) {
        Contact contact = contactRepository.findById(id).orElseThrow(() -> new RuntimeException("Contact not found: " + id));
        contact.setLastContactDate(LocalDate.now()); contactRepository.save(contact);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { contactRepository.deleteById(id); return ResponseEntity.ok().build(); }
    @GetMapping("/overdue")
    public List<Contact> getOverdueContacts(@RequestParam(defaultValue = "3") int months) {
        return contactRepository.findContactsByUncontactedMonths(months);
    }
}
