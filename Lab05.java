import java.util.List;

/** ตัวอย่างการทำงานร่วมกันของตัวละครและ accessory */
public class Lab05 {
    /**
     * รันตัวอย่าง
     * effects: พิมพ์ผลตัวอย่างออกทางหน้าจอ (standard output) และสร้างเฉพาะ
     * object ที่ใช้ภายใน method นี้เอง
     *
     * @param args ไม่ได้ใช้
     */
    public static void main(String[] args) {
        Knight arthur = new Knight("Arthur");
        BlackMage vivi = new BlackMage("Vivi");

        System.out.println("== Start ==");
        System.out.println(arthur);
        System.out.println(vivi);

        System.out.println("\n== Equip (max " + Character.MAX_ACCESSORIES + " accessories) ==");
        System.out.println("Arthur equips Power Gauntlet: " + arthur.equip(new PowerGauntlet()));
        System.out.println("Arthur equips Iron Ring: " + arthur.equip(new IronRing()));
        System.out.println("Arthur equips a 3rd accessory: " + arthur.equip(new PowerGauntlet()));
        System.out.println("Vivi equips Iron Ring: " + vivi.equip(new IronRing()));
        System.out.println(arthur);
        System.out.println(vivi);

        System.out.println("\n== Fight ==");
        System.out.println("Arthur attacks Vivi, damage " + arthur.attack(vivi) + " -> " + vivi);
        System.out.println("Vivi casts a spell on Arthur, damage " + vivi.castSpell(arthur) + " -> " + arthur);
        while (vivi.getMp() >= Mage.SPELL_COST) {
            vivi.castSpell(arthur);
        }
        System.out.println("Vivi casts until MP runs out -> " + vivi);
        System.out.println("Vivi casts with too little MP, damage " + vivi.castSpell(arthur)
                + " (MP still " + vivi.getMp() + ")");

        System.out.println("\n== Minimum damage is 1 ==");
        Knight tank = new Knight("Tank");
        tank.equip(new IronRing());
        System.out.println("Hit of 5 on Tank (DEF " + tank.getDefense() + "), damage " + tank.takeDamage(5));

        System.out.println("\n== Polymorphism: use objects through interface types ==");
        List<Character> party = List.of(arthur, vivi, tank);
        for (Character c : party) {
            String role = c instanceof Mage m ? "Mage, MP " + m.getMp() : "not a Mage";
            System.out.println(c.getName() + ": " + role);
        }
        List<Fighter> fighters = List.of(arthur, tank);
        for (Fighter f : fighters) {
            System.out.println(f.getName() + " attacks Vivi, damage " + f.attack(vivi));
        }

        System.out.println("\n== Death ==");
        while (vivi.isAlive()) {
            arthur.attack(vivi);
        }
        System.out.println(vivi.getName() + " alive: " + vivi.isAlive() + ", HP " + vivi.getHp());
        System.out.println("Attacking a dead target: " + arthur.attack(vivi));
        System.out.println("A dead mage casting: " + vivi.castSpell(arthur));
    }
}
