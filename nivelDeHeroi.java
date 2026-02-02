
public class nivelDeHeroi {

    public static void main(String[] args) {

        String nome = "Florentina de Jesus";
        int xp = 6500;
        String nivel;

        if (xp <= 1000) {
            System.out.println("Ferro");
            nivel = "Ferro";

        } else if (xp <= 2000) {
            System.out.println("Bronze");
            nivel = "Bronze";

        } else if (xp <= 5000) {
            System.out.println("Prata");
            nivel = "Prata";

        } else if (xp <= 7000) {
            System.out.println("Ouro");
            nivel = "Ouro";

        } else if (xp <= 8000) {
            System.out.println("Platina");
            nivel = "Platina";

        } else if (xp <= 9000) {
            System.out.println("Ascendente");
            nivel = "Ascendente";

        } else if (xp <= 10000) {
            System.out.println("Imortal");
            nivel = "Imortal";

        } else {
            System.out.println("Radiante");
            nivel = "Radiante";
        }

        System.out.println("O Heroina de nome " + nome + " está no nível " + nivel);

    }
}
