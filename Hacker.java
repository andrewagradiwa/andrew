// Hacker adalah turunan Agent dan implements Hackable
public class Hacker extends Agent implements Hackable {

    // Constructor
    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // Override ultimate skill
    @Override
    public void ultimateSkill() {
        System.out.println(name + ": Menyebarkan Virus EMP!");
    }

    // Override method interface
    @Override
    public void bypassFirewall() {
        System.out.println(name + ": Firewall jebol dalam 3 detik.");
    }
}
