import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("leafStorm", "solarBeam", "leechSeed", "leaveBlade");

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "grass");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void leafStorm(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with leafStorm");

        int damage;

        if (enemy.getType().equals("electric")) {
            damage = 20;
        } else if (enemy.getType().equals("fire")) {
            damage = 15;
        } else if (enemy.getType().equals("water")) {
            damage = 10;
        } else {
            damage = 5;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void solarBeam(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with solarBeam");

        int damage;

        if (enemy.getType().equals("electric")) {
            damage = 30;
        } else if (enemy.getType().equals("fire")) {
            damage = 25;
        } else if (enemy.getType().equals("water")) {
            damage = 20;
        } else {
            damage = 10;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void leechSeed(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with leechSeed");

        int damage;

        if (enemy.getType().equals("electric")) {
            damage = 25;
        } else if (enemy.getType().equals("fire")) {
            damage = 20;
        } else if (enemy.getType().equals("water")) {
            damage = 15;
        } else {
            damage = 5;
        }

        enemy.setHp(enemy.getHp() - damage);
        attacker.setHp(attacker.getHp() + damage);
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        System.out.println(attacker.getName() + " gains " + damage + " hp");
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void leaveBlade(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with leaveBlade");

        int damage;

        if (enemy.getType().equals("electric")) {
            damage = 35;
        } else if (enemy.getType().equals("fire")) {
            damage = 28;
        } else if (enemy.getType().equals("water")) {
            damage = 22;
        } else {
            damage = 15;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}