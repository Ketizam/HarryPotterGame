package launcher;

import spellBehavior.SpellOculusReparo;
import wizard.HarryPotterWizard;
import wizard.HermioneGrangerWizard;
import wizard.RonWeaslyWizard;
import wizard.Wizard;
public class launcher {
    public static void main(String[] args) {
        
        Wizard Harry = new HarryPotterWizard();
        Wizard Hermione = new HermioneGrangerWizard();
        Wizard Ron = new RonWeaslyWizard();


        System.out.println("Harry cast his spell: ");
        Harry.performSpell();

        System.out.println("\nRon cast his spell: ");
        Ron.performSpell();

        System.out.println("\nHermione cast her spell: ");
        Hermione.performSpell();

        System.out.println("\nRon glasses are broken!!");

        System.out.println("Hermione cast a new spell to save him!!: ");
        Hermione.setSpell(new SpellOculusReparo());
        Hermione.performSpell();
    }
}
