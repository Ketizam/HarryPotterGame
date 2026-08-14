package wizard;

import spellBehavior.SpellBehavior;

public class Wizard {
    protected SpellBehavior spellBehavior;

    public void performSpell(){
        spellBehavior.spell();
    }

    public void setSpell(SpellBehavior spellBehavior){
        this.spellBehavior = spellBehavior;
    }
}
