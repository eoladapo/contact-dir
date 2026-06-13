package com.oladapo.Contact.Directory.controller;

import com.oladapo.Contact.Directory.dto.ContactDto;
import com.oladapo.Contact.Directory.services.IContactService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/contact")
@RequiredArgsConstructor
public class ContactController {

    private final IContactService contactService;

    @GetMapping
    public ResponseEntity<List<ContactDto>> getAllContact(){
        return ResponseEntity.ok(contactService.getContacts());
    }

    @GetMapping("/search")
    public ResponseEntity<ContactDto> getContactsByName(@RequestParam String name){
        return ResponseEntity.ok(contactService.getContactByName(name));
    }

    @PostMapping
    public ResponseEntity<ContactDto> contactDto(ContactDto contactDto){
        return  ResponseEntity.ok(contactService.createContact(contactDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactDto> getContactById(@RequestParam int id){
        return ResponseEntity.ok(contactService.getContactById(id));
    }

    @PutMapping
    public ResponseEntity<ContactDto> updateContact(@RequestBody ContactDto contactDto){
        return ResponseEntity.ok(contactService.updateContact(contactDto));
    }

    @DeleteMapping
    public void deleteContactById(@RequestParam int id){
        contactService.deleteContact(id);
    }

}
