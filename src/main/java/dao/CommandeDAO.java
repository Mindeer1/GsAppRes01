package dao;

import model.Commande;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class CommandeDAO {

  private SessionFactory factory;

  public CommandeDAO() {
    factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
  }

  public void createCommande(Commande commande) {
    Session session = factory.openSession();
    Transaction tx = session.beginTransaction();

    session.save(commande);

    tx.commit();
    session.close();
  }

  public List<Commande> getAllCommandes() {
    Session session = factory.openSession();

    String hql = "select distinct c from Commande c left join fetch c.details";
    List<Commande> commandes = session.createQuery(hql, Commande.class).list();

    session.close();
    return commandes;
  }
}
