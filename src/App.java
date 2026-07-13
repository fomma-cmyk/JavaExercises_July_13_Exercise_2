public class App {
    public static void main(String[] args) throws Exception {
        FavoriteActors myActors = new FavoriteActors();

        // Popolazione della lista
        myActors.addActor("Brad Pitt");
        myActors.addActor("Johnny Depp");
        myActors.addActor("Leonardo DiCaprio");

        // Prima stampa
        myActors.printList();

        // Rimozione di una voce
        myActors.removeActor("Johnny Depp");

        // Reinserimento in posizione diversa
        myActors.insertActorInIndex(0, "Johnny Depp");

        // Seconda stampa
        myActors.printList();
    }
}
