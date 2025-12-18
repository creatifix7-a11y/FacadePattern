
class HomeCinemaFacade {

    private Fernseher tv;
    private DVDPlayer dvd;
    private Soundanlage sound;

    HomeCinemaFacade(Fernseher tv, DVDPlayer dvd, Soundanlage sound) {
        this.tv = tv;
        this.dvd = dvd;
        this.sound = sound;
    }

    void startMovie(String film) {
        tv.on();
        sound.on();
        sound.setVolume(20);
        dvd.on();
        dvd.play(film);
    }

    void endMovie() {
        dvd.off();
        sound.off();
        tv.off();
    }
}
