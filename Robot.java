import java.util.Random;

public class Robot {
    private String name;
    private int health;
    // private int roundCounter;
    private int score;
    private Random random;

    //public static boolean dodge(){
    //    Random rand = new Random();
    //    return rand.nextBoolean();
    //}
    public Robot(String name) {
        this.name = name;
        this.health = 100;
        this.random = new Random();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void heal() {
        int healAmount = 5;
        
        boolean isCrit = random.nextInt(100) < 20;

        if (isCrit) {
            healAmount *= 4;
            System.out.println("Your heal was a critical!");
        }

        health += healAmount;
        if (health > 100) {
            health = 100;
        }
        System.out.println(name + " healed. Health is now " + health);
    }
    // public void attack(){

    // }

    // public void wound() {
    //     health -= 20;
    // }
    public void wound() {
    int damage = 20; 

   
    boolean isCrit = random.nextInt(100) < 20; 
    if (isCrit) {
        damage *= 2;
        System.out.println("Critical Hit!");
    }

    health -= damage;
    if (health < 0) {
        health = 0;
    }

    System.out.println(name + " took " + damage + " damage! Health is now " + health);
}

    public boolean isDead() {
        return health < 1;
    }
}
