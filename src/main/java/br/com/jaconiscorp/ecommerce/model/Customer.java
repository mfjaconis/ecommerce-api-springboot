package br.com.jaconiscorp.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Table(name="customer")
@JsonPropertyOrder({"id","name","email","document"} )
public class Customer {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name="id", length = 36)
    private UUID id;

    @Column(name="name", length = 100, nullable = false)
    private String name;

    @Column(name="email", length = 70, nullable = false, unique = true)
    private String email;

    /** Aceita senha no request; nunca serializa na resposta JSON. Hash BCrypt ~60 chars. */
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name="password", length = 60, nullable = false)
    private String password;

    @Column(name="document", length = 60, nullable = false, unique = true)
    private String document;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }


}
