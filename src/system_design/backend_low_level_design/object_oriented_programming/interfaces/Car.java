    package system_design.backend_low_level_design.object_oriented_programming.interfaces;

// The MusicSystem interface defines the contract. SonyMusicSystem and BoseMusicSystem implement it.
// Car holds a MusicSystem reference ( ms ) acting as a socket, allowing different music systems to be plugged
// in or swapped without changing the Car class.

// Car does NOT know or care about Sony or Bose. It only knows about the MusicSystem interface.
public class Car {
    // An interface reference variable (the "socket").
    // Interfaces cannot be instantiated (new MusicSystem() is illegal),
    // but they can hold a reference to ANY object that implements them.
    // Initially null until a concrete music system is plugged in.
    private MusicSystem ms;

    // putting a music system into the "socket" (interface reference variable)
    public void setMusicSystem(MusicSystem ms) {
        this.ms = ms;
    }

    void startEngine() {
        System.out.println("Car: Engine started.");
    }

    void stopEngine() {
        System.out.println("Car: Engine stopped.");
    }

    // Delegation: The Car doesn't play the music itself; it forwards the request to whatever object is currently plugged into the 'ms' socket.
    // Note: Calling these while 'ms' is null will throw a NullPointerException.
    void playSong() {
        if (ms == null) {
            System.out.println("No music system plugged in!");
            return;
        }
        ms.play();
    }

    void pauseSong() {
        if (ms == null) {
            System.out.println("No music system plugged in!");
            return;
        }
        ms.pause();
    }

    void forward(int x) {
        if (ms == null) {
            System.out.println("No music system plugged in!");
            return;

        }
        ms.forward(x);
    }

    void rewind(int x) {
        if (ms == null) {
            System.out.println("No music system plugged in!");
            return;
        }
        ms.rewind(x);
    }

    void setVolume(int x) {
        if (ms == null) {
            System.out.println("No music system plugged in!");
            return;
        }
        ms.setVol(x);
    }
}
