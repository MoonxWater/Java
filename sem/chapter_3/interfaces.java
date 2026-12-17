class ElectronicDevice {
    void turnOn() {
        System.out.println("Device turned on");
    }
}

interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

// notice that we can inherite and at the same time implement an interface.
// extends comes before implements
class Smartphone extends ElectronicDevice
                 implements Camera, MusicPlayer {

    public void takePhoto() {
        System.out.println("Taking photo");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }
}