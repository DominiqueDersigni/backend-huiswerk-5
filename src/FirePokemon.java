import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon {

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "fire");
    }

    private final List<String> attacks = Arrays.asList("inferno", "pyroBall", "fireLash", "flameThrower");

    public List<String> getAttacks() {
        return attacks;
    }

    public void inferno(Pokemon attacker, Pokemon enemy) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with inferno");

        int damage;

        if (enemy.getType().equals("grass")) {
            damage = 20;
        } else if (enemy.getType().equals("water")) {
            damage = 15;
        } else if (enemy.getType().equals("electric")) {
            damage = 10;
        } else {
            damage = 5;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void pyroBall(Pokemon attacker, Pokemon enemy){
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with pyroBall");

        int damage;

        if (enemy.getType().equals("grass")) {
            damage = 28;
        } else if (enemy.getType().equals("water")) {
            damage = 20;
        } else if (enemy.getType().equals("electric")) {
            damage = 12;
        } else {
            damage = 4;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void fireLash(Pokemon attacker, Pokemon enemy){
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with fireLash");

        int damage;

        if (enemy.getType().equals("grass")) {
            damage = 30;
        } else if (enemy.getType().equals("water")) {
            damage = 25;
        } else if (enemy.getType().equals("electric")) {
            damage = 20;
        } else {
            damage = 10;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void flameThrower(Pokemon attacker, Pokemon enemy){
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with flameThrower");

        int damage;

        if (enemy.getType().equals("grass")) {
            damage = 36;
        } else if (enemy.getType().equals("water")) {
            damage = 30;
        } else if (enemy.getType().equals("electric")) {
            damage = 24;
        } else {
            damage = 18;
        }

        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

}
