package br.com.jaconiscorp.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;

import java.util.List;

@Entity                                                     // Indica que e armazenavel no banco
@Table(name = "department")                                 // Torno explicito o nome da tabela
@JsonPropertyOrder({"id", "name", "description"})           // Indico a ordem que quero que retorne os dados
public class Department {

    @Id                                                     // Indico que este atributo corresponde a PK da tabela
    @Column(name = "id")                                    // Torno explicito o nome da coluna
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // Informo que e auto-increment
    private Integer id;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name="description", nullable = true, columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)                   //Listagem de um para muitos
    @JsonIgnoreProperties("department")
    private List<Product> listProducts;

    public List<Product> getListProducts() {
        return listProducts;
    }

    public void setListProducts(List<Product> listProducts) {
        this.listProducts = listProducts;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


}
