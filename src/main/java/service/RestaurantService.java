package service;

import dao.PlatDAO;
import dao.CommandeDAO;
import model.Plat;
import model.Commande;

import java.time.LocalDateTime;
import java.util.List;

public class RestaurantService {

  private PlatDAO platDAO;
  private CommandeDAO commandeDAO;

  public RestaurantService() {
    this.platDAO = new PlatDAO();
    this.commandeDAO = new CommandeDAO();
  }

  public void ajouterPlat(Plat plat) {
    platDAO.createPlat(plat);
  }

  public void modifierPlat(Plat plat) {
    platDAO.updatePlat(plat);
  }

  public void supprimerPlat(Plat plat) {
    platDAO.deletePlat(plat);
  }

  public List<Plat> listerPlats() {
    return platDAO.getAllPlats();
  }

  public void enregistrerCommande(Commande commande) {

    String numeroTicket = "TICKET-" + System.currentTimeMillis();
    commande.setNumeroTicket(numeroTicket);

    commande.setDate(LocalDateTime.now());

    commandeDAO.createCommande(commande);
  }

  public List<Commande> historiqueCommandes() {
    return commandeDAO.getAllCommandes();
  }
}
