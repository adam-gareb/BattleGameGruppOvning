public class Weapon {

    private String weaponName;
    private int attack;
    private int price;

    public Weapon(String weaponName, int attack, int price) {
        this.weaponName = weaponName;
        this.attack = attack;
        this.price = price;
    }
    
    public String getWeaponName(){
        return weaponName;
    }

    public int getAttack(){
        return attack;
    }
    
    public int getPrice(){
        return price;
    }

    @Override
    public String toString() {
        return "Weapon [weaponName=" + weaponName + ", attack=" + attack + ", price=" + price + "]";
    }
}

