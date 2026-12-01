package java3.design_patterns;

// 1. Interfaccia target — quella che il client conosce e usa
interface MediaPlayer {
    void riproduci(String tipoFile, String nomeFile);
}

// 2. Adaptee — la classe esistente, incompatibile
class LettoreAvanzato {
    void riproduciMp4(String nomeFile) {
        System.out.println("Riproduzione MP4: " + nomeFile);
    }

    void riproduciVlc(String nomeFile) {
        System.out.println("Riproduzione VLC: " + nomeFile);
    }
}

// 3. Adapter — implementa il target, delega all'adaptee
class MediaAdapter implements MediaPlayer {
    private LettoreAvanzato lettoreAvanzato;

    MediaAdapter() {
        this.lettoreAvanzato = new LettoreAvanzato();
    }

    @Override
    public void riproduci(String tipoFile, String nomeFile) {
        switch (tipoFile.toLowerCase()) {
            case "mp4" -> lettoreAvanzato.riproduciMp4(nomeFile);
            case "vlc" -> lettoreAvanzato.riproduciVlc(nomeFile);
            default -> System.out.println("Formato non supportato: " + tipoFile);
        }
    }
}

// 4. Client concreto — usa solo l'interfaccia MediaPlayer
class LettoreAudio implements MediaPlayer {
    private MediaAdapter mediaAdapter;

    @Override
    public void riproduci(String tipoFile, String nomeFile) {
        if (tipoFile.equalsIgnoreCase("mp3")) {
            System.out.println("Riproduzione MP3: " + nomeFile);
        } else if (tipoFile.equalsIgnoreCase("mp4") || tipoFile.equalsIgnoreCase("vlc")) {
            mediaAdapter = new MediaAdapter();
            mediaAdapter.riproduci(tipoFile, nomeFile);
        } else {
            System.out.println("Formato non supportato: " + tipoFile);
        }
    }
}

public class AdapterTest {
    static void main(String[] args) {
        LettoreAudio lettore = new LettoreAudio();

        lettore.riproduci("mp3", "canzone.mp3");
        lettore.riproduci("mp4", "video.mp4");
        lettore.riproduci("vlc", "film.vlc");
        lettore.riproduci("avi", "clip.avi");
    }
}