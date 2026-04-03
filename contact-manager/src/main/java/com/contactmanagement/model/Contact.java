package com.contactmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class Contact {
    private String firstName;
    private String lastName;
    private String company;
    private String jobTitle;
    private List<PhoneNumber> phoneNumbers;
    private List<Email> emails;

    public Contact(String firstName, String lastName, String company, String jobTitle) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.company = company;
        this.jobTitle = jobTitle;
        this.phoneNumbers = new ArrayList<>();
        this.emails = new ArrayList<>();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public List<PhoneNumber> getPhoneNumbers() {
        return phoneNumbers;
    }

    public List<Email> getEmails() {
        return emails;
    }

    public void addPhoneNumber(PhoneNumber phoneNumber) {
        if (phoneNumber != null && !phoneNumbers.contains(phoneNumber)) {
            phoneNumbers.add(phoneNumber);
        }
    }

    public void removePhoneNumber(PhoneNumber phoneNumber) {
        phoneNumbers.remove(phoneNumber);
    }

    public void addEmail(Email email) {
        if (email != null && !emails.contains(email)) {
            emails.add(email);
        }
    }

    public void removeEmail(Email email) {
        emails.remove(email);
    }

    public String getDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(firstName).append(" ").append(lastName).append("\n");
        sb.append("Company: ").append(company).append("\n");
        sb.append("Job Title: ").append(jobTitle).append("\n");
        
        if (!phoneNumbers.isEmpty()) {
            sb.append("Phone Numbers:\n");
            for (PhoneNumber phone : phoneNumbers) {
                sb.append("  - ").append(phone).append("\n");
            }
        }
        
        if (!emails.isEmpty()) {
            sb.append("Emails:\n");
            for (Email email : emails) {
                sb.append("  - ").append(email).append("\n");
            }
        }
        
        return sb.toString();
    }

    public void mergeContact(Contact other) {
        if (other == null) return;
        for (PhoneNumber phone : other.getPhoneNumbers()) {
            this.addPhoneNumber(phone);
        }
        for (Email email : other.getEmails()) {
            this.addEmail(email);
        }
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + company + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contact that = (Contact) obj;
        return firstName.equals(that.firstName) && 
               lastName.equals(that.lastName) &&
               company.equals(that.company);
    }

    @Override
    public int hashCode() {
        return (firstName + lastName + company).hashCode();
    }
}
