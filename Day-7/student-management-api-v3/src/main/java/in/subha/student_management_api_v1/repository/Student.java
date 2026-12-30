package in.subha.student_management_api_v1.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;
    private String email;
    private Integer rollNo;
    private String subject;
    private Boolean deleted;

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getRollNo() {
        return rollNo;
    }

    public void setRollNo(Integer rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}

/*
* ─────────┬───────────────────────────────────────────────────────┬─────────────────────────────────────────────────────────────────┐
│ Strategy │                   Who makes the id                    │                         When it's used                          │
├──────────┼───────────────────────────────────────────────────────┼─────────────────────────────────────────────────────────────────┤
│ IDENTITY │ The table's own AUTO_INCREMENT column                 │ MySQL, so your project                                          │
├──────────┼───────────────────────────────────────────────────────┼─────────────────────────────────────────────────────────────────┤
│ SEQUENCE │ A separate counter in the database, called a sequence │ PostgreSQL, Oracle                                              │
├──────────┼───────────────────────────────────────────────────────┼─────────────────────────────────────────────────────────────────┤
│ TABLE    │ An extra table that stores the last used number       │ Rare, because it's slow                                         │
├──────────┼───────────────────────────────────────────────────────┼─────────────────────────────────────────────────────────────────┤
│ UUID     │ Hibernate makes a long random id, like 3f2a9c1e-...   │ When ids shouldn't be guessable, or several systems create them │
├──────────┼───────────────────────────────────────────────────────┼─────────────────────────────────────────────────────────────────┤
│ AUTO     │ Hibernate picks one of the others for you             │ The default if you don't write a strategy*/
