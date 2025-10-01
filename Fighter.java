import java.util.Random;

public class Fighter {

    Random rand = new Random();
    private String name;
    private int str;   // Stärke
    private int dex;   // Geschicklichkeit
    private double hp = 100;  // Gesundheit

    // Konstruktoren bleiben unverändert...
    public Fighter(String name, int str, int dex) {
        this.name = name;
        this.str = str;
        this.dex = dex;
        System.out.println("Ein neuer Gegner betritt die Arena! (" + name + ")");
    }

    public Fighter(String name) {
        Random rand = new Random();
        this.name = name;
        this.str = rand.nextInt(5, 16);
        this.dex = rand.nextInt(5, 16);
    }

    public Fighter() {
        String[] names = {"Masterblaster", "Lex Luther", "Gronkho Der Barbar", "Emorilos", "Hanso", "Este Muerto", "The Death"};
        Random rand = new Random();
        int randomIndex = rand.nextInt(names.length);
        this.name = names[randomIndex];
        this.str = rand.nextInt(5, 16);
        this.dex = rand.nextInt(5, 16);
    }

    @Override
    public String toString() {
        // Runde die HP für eine schönere Anzeige
        String hpStatus = this.hp > 0 ? String.format("%.1f", this.hp) : "K.O.";
        
        StringBuilder sb = new StringBuilder();
        sb.append("====== ").append(name).append(" ======\n");
        sb.append("  Lebenspunkte (HP): ").append(hpStatus).append("\n");
        sb.append("  Stärke     (STR): ").append(str).append("\n");
        sb.append("  Geschick   (DEX): ").append(dex).append("\n");
        sb.append("========================");
        return sb.toString();
    }

    public double calcDmg() {
        return this.str * 1.5 + rand.nextInt(2, 10);
    }

    public void takeDmg(double dmg) {
        this.hp -= dmg;
    }

    /**
     * Führt einen Schlag auf einen Gegner aus.
     * NEU: Der Gegner hat jetzt eine Chance, basierend auf seinem Geschick (dex) auszuweichen.
     * @param opponent Der Kämpfer, der angegriffen wird.
     */
    public void punch(Fighter opponent) {
        // NEUE AUSWEICH-LOGIK
        // Pro Punkt Geschick gibt es 1.5% Ausweich-Chance.
        double dodgeChance = opponent.getDex() * 1.5; 
        if (rand.nextDouble() * 100 < dodgeChance) {
            System.out.printf("-> %s weicht dem Angriff von %s geschickt aus!\n", opponent.getName(), this.name);
            return; // Angriff verfehlt, Methode wird hier beendet.
        }

        // Wenn der Angriff nicht ausgewichen wurde, wird Schaden berechnet und zugefügt.
        double dmg = this.calcDmg();
        opponent.takeDmg(dmg);
        
        // Bessere Ausgabe mit printf für saubere Kommazahlen
        System.out.printf("%s schlägt zu und verursacht %.1f Schaden! (%s hat noch %.1f HP)\n",
                this.name, dmg, opponent.getName(), Math.max(0, opponent.getHp()));
    }

    // Getter und Setter bleiben unverändert...
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getStr() { return str; }
    public void setStr(int str) { this.str = str; }
    public int getDex() { return dex; }
    public void setDex(int dex) { this.dex = dex; }
    public double getHp() { return hp; }
    public void setHp(double hp) { this.hp = hp; }
}