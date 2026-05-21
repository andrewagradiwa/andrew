public class GuildMain {

    public static void main(String[] args) {

        // Upcasting object ke dalam array Agent
        Agent[] agents = {
            new Hacker("Zero", 100),
            new Cyborg("Titan", 150)
        };

        System.out.println("=== ULTIMATE SKILL ===");

        // Polymorphism: memanggil method sesuai object aslinya
        for (Agent agent : agents) {
            agent.ultimateSkill();

            // Mengecek apakah object merupakan Hacker / Hackable
            if (agent instanceof Hackable) {

                // Downcasting agar bisa mengakses method bypassFirewall()
                Hackable hacker = (Hackable) agent;
                hacker.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== SIMULASI DAMAGE ===");

        try {

            // Menampilkan HP awal
            System.out.println("HP Awal Zero: " + agents[0].getHp());

            // Mengurangi HP
            agents[0].setHp(50);
            System.out.println("HP Setelah diserang: " + agents[0].getHp());

            // HP dibuat minus untuk memicu exception
            agents[0].setHp(-10);

        } catch (DeadAgentException e) {

            // Menangkap custom exception agar program tidak crash
            System.out.println("Exception Tertangkap: " + e.getMessage());
        }

        System.out.println("\nProgram selesai tanpa crash.");
    }
}