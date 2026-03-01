package model;

import javax.persistence.*;

@Entity
@Table(name = "commande_details")
public class CommandeDetail {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "idCommande", nullable = false)
  private Commande commande;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "idPlat", nullable = false)
  private Plat plat;

  @Column(nullable = false)
  private int quantite;

  public CommandeDetail() {
  }

  public CommandeDetail(Plat plat, int quantite) {
    this.plat = plat;
    this.quantite = quantite;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Commande getCommande() {
    return commande;
  }

  public void setCommande(Commande commande) {
    this.commande = commande;
  }

  public Plat getPlat() {
    return plat;
  }

  public void setPlat(Plat plat) {
    this.plat = plat;
  }

  public int getQuantite() {
    return quantite;
  }

  public void setQuantite(int quantite) {
    this.quantite = quantite;
  }
}
