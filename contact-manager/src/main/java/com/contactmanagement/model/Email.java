package com.contactmanagement.model;

public class Email {
    private String email;
    private String label;

    public Email(String email, String label) {
        this.email = email;
        this.label = label;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label + ": " + email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Email that = (Email) obj;
        return email.equals(that.email) && label.equals(that.label);
    }

    @Override
    public int hashCode() {
        return (email + label).hashCode();
    }
}
