
public class Main {
    public static void main(String[] args) {

        Fernseher tv = new Fernseher();
        DVDPlayer dvd = new DVDPlayer();
        Soundanlage sound = new Soundanlage();

        HomeCinemaFacade kino = new HomeCinemaFacade(tv, dvd, sound);

        kino.startMovie("Inception");
        kino.endMovie();
    }
}

