import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("thunderPunch", "electroBall", "thunder", "voltTackle");

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "electric");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void thunderPunch(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with thunderPunch");

        int damage;

        if (enemy.getType().equals("water")) {
            damage = 20;
        } else if (enemy.getType().equals("grass")) {
            damage = 15;
        } else if (enemy.getType().equals("fire")) {
            damage = 10;
        } else {
            damage = 5;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void electroBall(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with electroBall");

        int damage;

        if (enemy.getType().equals("water")) {
            damage = 30;
        } else if (enemy.getType().equals("grass")) {
            damage = 25;
        } else if (enemy.getType().equals("fire")) {
            damage = 20;
        } else {
            damage = 10;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void thunder(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with thunder");

        if (enemy.getType().equals("electric")) {
            enemy.setHp(enemy.getHp() + 20);
            System.out.println(enemy.getName() + " gains 20 hp");
            System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
            return;
        }

        int damage;

        if (enemy.getType().equals("water")) {
            damage = 35;
        } else if (enemy.getType().equals("grass")) {
            damage = 28;
        } else {
            damage = 20;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void voltTackle(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with voltTackle");

        int damage;

        if (enemy.getType().equals("water")) {
            damage = 40;
        } else if (enemy.getType().equals("grass")) {
            damage = 32;
        } else if (enemy.getType().equals("fire")) {
            damage = 25;
        } else {
            damage = 15;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}