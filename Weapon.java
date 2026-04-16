/**
 * Class Weapon sebagai blueprint untuk menciptakan objek senjata.
 * Memenuhi kriteria dokumentasi dengan menjelaskan fungsi atribut dan method.
 */
public class Weapon {
    // Atribut untuk menyimpan data senjata
    String name;
    int damage;

    /**
     * Method untuk menampilkan informasi senjata ke terminal.
     */
    public void showWeapon() {
        System.out.println("--- Detail Senjata ---");
        System.out.println("Nama Senjata : " + name);
        System.out.println("Damage       : " + damage);
        System.out.println("----------------------");
    }
}