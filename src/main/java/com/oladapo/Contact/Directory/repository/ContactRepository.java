package com.oladapo.Contact.Directory.repository;

import com.oladapo.Contact.Directory.entity.Contact;

import java.util.List;

public interface ContactRepository {
    Contact save(Contact contact);
    Contact findById(Long id);
    List<Contact> findAll();
    void deleteById(Long id);
    Contact findByName(String name);
}
