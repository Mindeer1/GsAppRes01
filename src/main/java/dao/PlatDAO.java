package dao;

import model.Plat;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class PlatDAO {

  private SessionFactory factory;

  public PlatDAO() {
    factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
  }

  public void createPlat(Plat plat) {
    Session session = factory.openSession();
    Transaction tx = session.beginTransaction();

    session.save(plat);

    tx.commit();
    session.close();
  }

  public List<Plat> getAllPlats() {
    Session session = factory.openSession();

    List<Plat> plats = session.createQuery("from Plat", Plat.class).list();

    session.close();
    return plats;
  }

  public void deletePlat(Plat plat) {
    Session session = factory.openSession();
    Transaction tx = session.beginTransaction();

    session.delete(plat);

    tx.commit();
    session.close();
  }

  public void updatePlat(Plat plat) {
    Session session = factory.openSession();
    Transaction tx = session.beginTransaction();

    session.update(plat); // Hibernate does the UPDATE SQL automatically!

    tx.commit();
    session.close();
  }
}
