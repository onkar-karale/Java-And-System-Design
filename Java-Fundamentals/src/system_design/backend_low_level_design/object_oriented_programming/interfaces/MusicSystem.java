package system_design.backend_low_level_design.object_oriented_programming.interfaces;

public interface MusicSystem {
    void play();
    void pause();
    void forward(int x);
    void rewind(int x);
    void setVol(int x);
}
