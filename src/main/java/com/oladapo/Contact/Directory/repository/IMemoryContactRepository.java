package com.oladapo.Contact.Directory.repository;

import com.oladapo.Contact.Directory.entity.Contact;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class IMemoryContactRepository implements ContactRepository{

    private final Map<Long, Contact> contacts = new HashMap<>();

    @Override
    public Contact save(Contact contact) {
        contacts.put(contact.getId(), contact);
        return contact;
    }

    @Override
    public Contact findById(Long id) {
        return contacts.get(id);
    }

    @Override
    public List<Contact> findAll() {
        return new ArrayList<>(contacts.values());
    }

    @Override
    public void deleteById(Long id) {
        contacts.remove(id);
    }

    @Override
    public Contact findByName(String name) {
        return contacts.values()
                .stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
