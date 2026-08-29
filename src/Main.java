import controller.TalentShowController;
import model.TalentShowModel;
import view.TalentShowView;

public class Main {
    public static void main(String[] args) {
        TalentShowModel model = new TalentShowModel();
        TalentShowView view = new TalentShowView();
        TalentShowController controller = new TalentShowController(model, view);
        controller.start();
    }
}
