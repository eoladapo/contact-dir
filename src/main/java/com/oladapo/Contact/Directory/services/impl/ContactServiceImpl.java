package com.oladapo.Contact.Directory.services.impl;

import com.oladapo.Contact.Directory.dto.ContactDto;
import com.oladapo.Contact.Directory.entity.Contact;
import com.oladapo.Contact.Directory.exception.ContactException;
import com.oladapo.Contact.Directory.repository.ContactRepository;
import com.oladapo.Contact.Directory.services.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements IContactService {

    private final ContactRepository contactRepository;

    @Override
    public List<ContactDto> getContacts() {
        List<Contact> contacts = contactRepository.findAll();
        return contacts.stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public ContactDto getContactById(int id) {
        Contact contact = contactRepository.findById((long) id);
        if(contact == null) {
            throw new ContactException("Contact not found with id " + id);
        }
        return toDto(contact);
    }

    @Override
    public ContactDto getContactByName(String name) {
        Contact contact = contactRepository.findByName(name);
        if (contact == null) {
            throw new ContactException("Contact not found with name " + name);
        }
        return toDto(contact);
    }

    @Override
    public ContactDto createContact(ContactDto contactDto) {
        Contact contact = toEntity(contactDto);

        contact.setCreatedAt(Instant.now());
        contact.setUpdatedAt(Instant.now());

        Contact savedContact = contactRepository.save(contact);
        return toDto(savedContact);
    }

    @Override
    public ContactDto updateContact(ContactDto contactDto) {
        Contact existingContact = contactRepository.findById(contactDto.id());
        if(existingContact == null) {
            throw new ContactException("Contact not found with id " +  contactDto.id());
        }
        existingContact.setName(contactDto.name());
        existingContact.setEmail(contactDto.email());
        existingContact.setPhone(contactDto.phone());
        existingContact.setUpdatedAt(Instant.now());

        Contact updatedContact = contactRepository.save(existingContact);
        return toDto(updatedContact);
    }

    @Override
    public void deleteContact(int id) {
        contactRepository.deleteById((long) id);
    }

    private ContactDto toDto(Contact contact) {
        return new ContactDto(
                contact.getId(),
                contact.getName(),
                contact.getEmail(),
                contact.getPhone(),
                contact.getCreatedAt(),
                contact.getUpdatedAt()
        );
    }

    private Contact toEntity(ContactDto contactDto) {
        Contact contact = new Contact();
        contact.setId(contactDto.id());
        contact.setName(contactDto.name());
        contact.setEmail(contactDto.email());
        contact.setPhone(contactDto.phone());
        contact.setCreatedAt(contactDto.createdAt());
        contact.setUpdatedAt(contactDto.updatedAt());

        return contact;
    }
}
