import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "water");
    }

    private final List<String> attacks = Arrays.asList("surf", "hydroPump", "hydroCanon", "rainDance");

    public List<String> getAttacks() {
        return attacks;
    }

    public void surf(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with surf");

        int damage;

        if (enemy.getType().equals("fire")) {
            damage = 20;
        } else if (enemy.getType().equals("electric")) {
            damage = 15;
        } else if (enemy.getType().equals("grass")) {
            damage = 10;
        } else {
            damage = 5;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void hydroPump(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with hydroPump");

        int damage;

        if (enemy.getType().equals("fire")) {
            damage = 40;
        } else if (enemy.getType().equals("electric")) {
            damage = 30;
        } else if (enemy.getType().equals("grass")) {
            damage = 20;
        } else {
            damage = 10;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void hydroCanon(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with hydroCanon");

        int damage;

        if (enemy.getType().equals("fire")) {
            damage = 38;
        } else if (enemy.getType().equals("electric")) {
            damage = 32;
        } else if (enemy.getType().equals("grass")) {
            damage = 26;
        } else {
            damage = 20;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void rainDance(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with rainDance");

        if (enemy.getType().equals("electric")) {
            System.out.println("has no effect on " + enemy.getName());
            return;
        } else if (enemy.getType().equals("grass")) {
            enemy.setHp(enemy.getHp() + 20);
            System.out.println(enemy.getName() + " gains 20 hp");
            System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
            return;
        }

        int damage;
        if (enemy.getType().equals("fire")) {
            damage = 38;
        } else {
            damage = 20;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}