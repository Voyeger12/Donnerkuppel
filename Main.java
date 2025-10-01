import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Fighter f1 = new Fighter();
        Fighter f2 = new Fighter();

        System.out.println("\n--- Der Kampf beginnt! ---");
        System.out.println(f1);
        System.out.println(f2);
        System.out.println("--------------------------\n");

        // NEU: Logik für einen zufälligen Start
        Random rand = new Random();
        Fighter attacker = rand.nextBoolean() ? f1 : f2; // Wählt zufällig f1 oder f2
        Fighter defender = (attacker == f1) ? f2 : f1;

        System.out.println("Die Münze entscheidet... " + attacker.getName() + " darf anfangen!\n");

        // Die Kampfschleife, solange beide Kämpfer mehr als 0 HP haben.
        while (f1.getHp() > 0 && f2.getHp() > 0) {
            attacker.punch(defender);
            
            // Rollen tauschen für den nächsten Angriff
            Fighter temp = attacker;
            attacker = defender;
            defender = temp;

            // Kurze Pause für bessere Lesbarkeit
            try {
                Thread.sleep(500); // 0.5 Sekunden Pause
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\n--- Der Kampf ist vorbei! ---");

        // NEU: Logik zur Ermittlung des Gewinners
        Fighter winner;
        if (f1.getHp() > 0) {
            winner = f1;
        } else {
            winner = f2;
        }
        
        System.out.println("\nSIEGER: " + winner.getName() + " hat den Kampf gewonnen!\n");
        
        // Endstatus der Kämpfer ausgeben
        System.out.println("--- Endstand ---");
        System.out.println(f1);
        System.out.println(f2);
    }
}