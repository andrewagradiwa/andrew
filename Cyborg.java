// Cyborg hanya extends Agent
public class Cyborg extends Agent {

    // Constructor
    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    // Override ultimate skill
    @Override
    public void ultimateSkill() {
        System.out.println(name + ": Menembakkan Laser Plasma!");
    }
}