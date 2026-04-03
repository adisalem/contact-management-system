package com.contactmanagement;

import com.contactmanagement.model.Contact;
import com.contactmanagement.model.Email;
import com.contactmanagement.model.PhoneNumber;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Contact> contacts = createSampleContacts();
        sortContactsByLastName(contacts);
        printContactsAsJson(contacts);
    }

    private static List<Contact> createSampleContacts() {
        List<Contact> contacts = new ArrayList<>();

        Contact david = new Contact("David", "Sanger", "Argos LLC", "Sales Manager");
        david.addPhoneNumber(new PhoneNumber("240-133-0011", "Home"));
        david.addPhoneNumber(new PhoneNumber("240-112-0123", "Mobile"));
        david.addEmail(new Email("dave.sang@gmail.com", "Home"));
        david.addEmail(new Email("dsanger@argos.com", "Work"));
        contacts.add(david);

        Contact carlos = new Contact("Carlos", "Jimenez", "Zappos", "Director");
        contacts.add(carlos);

        Contact ali = new Contact("Ali", "Gafar", "BMI Services", "HR Manager");
        ali.addPhoneNumber(new PhoneNumber("412-116-9988", "Work"));
        ali.addEmail(new Email("ali@bmi.com", "Work"));
        contacts.add(ali);

        return contacts;
    }

    private static void sortContactsByLastName(List<Contact> contacts) {
        Collections.sort(contacts, new Comparator<Contact>() {
            @Override
            public int compare(Contact c1, Contact c2) {
                return c1.getLastName().compareTo(c2.getLastName());
            }
        });
    }

    private static void printContactsAsJson(List<Contact> contacts) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(contacts);
        System.out.println(json);
    }
}
