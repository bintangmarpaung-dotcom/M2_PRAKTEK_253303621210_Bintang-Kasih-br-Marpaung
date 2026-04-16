/**
 * Class Main sebagai titik awal eksekusi program.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Instansiasi objek Weapon (mencetak senjata)
        Weapon pedangSakti = new Weapon();

        // 2. Mengisi nilai atribut objek
        pedangSakti.name = "Pedang Excalibur";
        pedangSakti.damage = 150;

        // 3. Memanggil method untuk menampilkan output
        pedangSakti.showWeapon();
    }
}