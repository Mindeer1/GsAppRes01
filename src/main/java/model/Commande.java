package model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "commandes")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroTicket;

    @Column(nullable = false)
    private LocalDateTime date;

    // CascadeType.ALL means if we save the Commande, it automatically saves the CommandeDetails
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommandeDetail> details = new ArrayList<>();

    public Commande() {}

    public void addDetail(CommandeDetail detail) {
        details.add(detail);
        detail.setCommande(this);
    }

    // Getters and Setters... (Generate these in nvim or type them out)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumeroTicket() { return numeroTicket; }
    public void setNumeroTicket(String numeroTicket) { this.numeroTicket = numeroTicket; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public List<CommandeDetail> getDetails() { return details; }
    public void setDetails(List<CommandeDetail> details) { this.details = details; }
}
