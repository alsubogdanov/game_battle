public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 120);
    }

    @Override
    public void attack(GameCharacter target) {
        int damage = 25;
        System.out.println(name + " slashes " + target.getName());
        target.takeDamage(damage);
    }
}