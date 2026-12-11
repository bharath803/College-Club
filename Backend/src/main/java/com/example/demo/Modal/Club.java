package com.example.demo.Modal;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="club")

public class Club{

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)

    private Long id;
    private String coordinator;
    private String contact;
    private String email;
    private String category;

    public Club(){

    }

    public Long getId() {
        return id;
    }

    public Club(Long id, String coordinator, String contact, String email, String category) {
        this.id = id;
        this.coordinator = coordinator;
        this.contact = contact;
        this.email = email;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Club [id=" + id + ", coordinator=" + coordinator + ", contact=" + contact + ", email=" + email
                + ", category=" + category + "]";
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(String coordinator) {
        this.coordinator = coordinator;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    

}