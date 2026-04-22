import java.util.ArrayList;
import java.util.List;

public class Game {

    private List<GameCharacter> characters = new ArrayList<>();

    public List<GameCharacter> getAll() {
        return new ArrayList<>(characters);
    }
    public void add(GameCharacter c) {
        characters.add(c);
    }

    public void showAll() {
        System.out.println("===showAll===");
        for (GameCharacter c : characters) {
            c.showInfo();
        }
    }
}