public class Mage extends GameCharacter implements Healable {

    public Mage(String name) {
        super(name, 80);
    }

    @Override
    public void attack(GameCharacter target) {
        int damage = 30;
        System.out.println(name + " casts spell on " + target.getName());
        target.takeDamage(damage);
    }

    @Override
    public void heal(int amount) {
        health += amount;
        System.out.println(name + " heals +" + amount + " HP. HP = " + health);
    }
}