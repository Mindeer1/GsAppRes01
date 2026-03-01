package model;

import javax.persistence.*;

@Entity
@Table(name = "plats")
public class Plat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    // Constructors
    public Plat() {}
    public Plat(String nom) { this.nom = nom; }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    @Override
    public String toString() { return nom; } // Useful for JavaFX ComboBoxes
}
