//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String [] args){
        Hero fireFist = new Hero();
        fireFist.name = "Fire Fist";
        System.out.println("Name of the Hero: " + fireFist.name);

        int punchDmage = fireFist.calculatePunchDamage();
        System.out.println("Ouch, your punch caused " +
                + punchDmage + "% damage.");

        Hero frostBLIzzard = new Hero();
        frostBLIzzard.name = "Frost Blizzard";
        frostBLIzzard.strength = 35;

        int specialAttackDamage =
                frostBLIzzard.calculateSpecialAttackDamage(
                        "Ice Blast");
        System.out.println("Your Ice Blast Scorches for " +
                specialAttackDamage + "% damage. ");
    }
}