package system_design.backend_low_level_design.object_oriented_programming.interfaces;

// A completely independent class honoring the exact same MusicSystem contract.
class BoseMusicSystem implements MusicSystem {
    @Override
    public void play() {
        IO.println("Bose: Playing song with Noise Cancellation.");
    }

    @Override
    public void pause() {
        IO.println("Bose: Song paused.");
    }

    @Override
    public void forward(int x) {
        IO.println("Bose: Forwarding song by " + x + " seconds.");
    }

    @Override
    public void rewind(int x) {
        IO.println("Bose: Rewinding song by " + x + " seconds.");
    }

    @Override
    public void setVol(int x) {
        IO.println("Bose: Volume set to " + x + "%.");
    }
}
