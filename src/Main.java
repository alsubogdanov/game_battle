import java.util.List;

public class Main {

    public static void main(String[] args) {

        Warrior w = new Warrior("Thor");
        Mage m = new Mage("Merlin");
        Robot r = new Robot("X-99");

        Game game = new Game();

        game.add(w);
        game.add(m);
        game.add(r);

        System.out.println("=== START ===");
//        game.showAll();

//        System.out.println("\n=== BATTLE ===");
//
//        w.attack(m);
//        m.attack(r);
//        r.attack(w);

//        System.out.println("\n=== AFTER FIGHT ===");
//        game.showAll();
//
//        m.heal(20);
//
//        simulateFight(w, m);
//        simulateFight(r, w);

        game.add(new Warrior("Thor2"));
        game.add(new Warrior("Thor3"));
        game.add(new Mage("Merlin2"));
        game.showAll();

//        healAllMages(game.getAll());
        simulateFight(m,r);
        simulateFight(m,r);
        simulateFight(m,r);
        simulateFight(m,r);
//        runTournament(game.getAll());
        game.showAll();
        attackWeakest(game, r);
        printBattleReport(game);

    }

    // task#1
    public static void simulateFight(GameCharacter a, GameCharacter b) {
        if (!a.isAlive() || !b.isAlive()) {
            System.out.println("Fight cancelled: dead fighter");
            return;
        }
        System.out.println("\nFight: " + a.getName() + " vs " + b.getName());

        a.attack(b);
        if (b.isAlive()) {
            b.attack(a);
        }

        System.out.println("Result:");
        a.showInfo();
        b.showInfo();
    }

    //task#2
    public static void healAllMages(List<GameCharacter>list){
        System.out.println("=== healAllMages ===");
        for(GameCharacter item: list){
            if(item instanceof Mage){
                ((Mage)item).heal(15);
            }
        }
    }

    //task#3
    public static void runTournament(List<GameCharacter>list){
        System.out.println("=== runTournament ===");
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).isAlive()){
                for (int j = i+1; j < list.size(); j++) {
                    simulateFight(list.get(i),list.get(j));
                }
            }
        }
    }

    //task#4
    public static void attackWeakest(Game game, GameCharacter attacker){
        System.out.println("===attackWeakest===");
        int minHP = Integer.MAX_VALUE;
        GameCharacter weakest = null;
        for(GameCharacter item: game.getAll()){
            if(item.isAlive()&&item!=attacker&&item.getHealth()<minHP){
                weakest=item;
                minHP=item.getHealth();
            }
        }
        if(weakest==null){
            System.out.println("No targets available");
        }else {
            System.out.println("Attacker attacks weakest target");
            attacker.attack(weakest);
        }
    }

    public static void printBattleReport(Game game) {
        List<GameCharacter> list = game.getAll();

        if (list.isEmpty()) {
            return;
        }

        System.out.println("=== BATTLE REPORT ===");

        int alive = 0;
        int dead = 0;

        GameCharacter strongest = list.get(0);
        GameCharacter weakest = null;

        for (GameCharacter item : list) {

            if (item.isAlive()) {
                alive++;

                if (weakest == null || item.getHealth() < weakest.getHealth()) {
                    weakest = item;
                }
            } else {
                dead++;
            }

            if (item.getHealth() > strongest.getHealth()) {
                strongest = item;
            }
        }

        System.out.println(String.format(
                "Alive: %d\nDead: %d\nStrongest: %s | HP: %d\nWeakest: %s | HP: %d",
                alive,
                dead,
                strongest.getName(),
                strongest.getHealth(),
                weakest != null ? weakest.getName() : "None",
                weakest != null ? weakest.getHealth() : 0
        ));
    }
}