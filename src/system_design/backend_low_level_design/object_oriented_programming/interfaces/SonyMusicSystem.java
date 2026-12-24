package system_design.backend_low_level_design.object_oriented_programming.interfaces;

// By using 'implements', Sony promises to provide bodies for all 5 contract methods.
public class SonyMusicSystem implements MusicSystem {
    // Must be declared 'public' because interface methods are public by default,
    // and Java doesn't allow reducing visibility when overriding.
    @Override
    public void play() {
        System.out.println("Sony: Playing song with Extra Bass.");
    }

    @Override
    public void pause() {
        System.out.println("Sony: Song paused.");
    }

    @Override
    public void forward(int x) {
        System.out.println("Sony: Forwarding song by " + x + " seconds.");
    }

    @Override
    public void rewind(int x) {
        System.out.println("Sony: Rewinding song by " + x + " seconds.");
    }

    @Override
    public void setVol(int x) {
        System.out.println("Sony: Volume set to " + x + "%.");
    }
}
