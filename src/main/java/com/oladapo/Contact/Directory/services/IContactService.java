package com.oladapo.Contact.Directory.services;

import com.oladapo.Contact.Directory.dto.ContactDto;

import java.util.List;

public interface IContactService {

    List<ContactDto> getContacts();
    ContactDto  getContactById(int id);
    ContactDto  getContactByName(String name);
    ContactDto createContact(ContactDto contactDto);
    ContactDto updateContact(ContactDto contactDto);
    void deleteContact(int id);
}
