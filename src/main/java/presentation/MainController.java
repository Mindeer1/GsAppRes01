package presentation;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import service.RestaurantService;
import model.Plat;
import java.util.List;

public class MainController {

  @FXML
  private ListView<String> listePlats;

  private RestaurantService service;

  public MainController() {

    this.service = new RestaurantService();
  }

  @FXML
  public void handleLoadPlats() {

    List<Plat> plats = service.listerPlats();

    listePlats.getItems().clear();

    for (Plat p : plats) {
      listePlats.getItems().add(p.getNom() + " (" + p.getId() + ")");
    }
  }
}
