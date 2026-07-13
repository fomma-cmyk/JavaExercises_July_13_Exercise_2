
import java.util.ArrayList;

public class FavoriteActors {
    private ArrayList<String> favoriteActors;

    public FavoriteActors() {
        this.favoriteActors = new ArrayList<>();
    }

    public void addActor(String actor) {
        this.favoriteActors.add(actor);
    }
    
    public void removeActor(String actor) {
        this.favoriteActors.remove(actor);
    }

    public void insertActorInIndex(int index, String actor) {
        this.favoriteActors.add(index, actor);
    }

    public void printList() {
        for (String actor : this.favoriteActors) {
            System.out.println("- " + actor);
        }
    }
}
