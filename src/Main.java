public class Main {
    public static void main(String[] args) {

        ParkingService parking = new ParkingServiceImpl(2); // Parking de 2 places

        Voiture v1 = new Voiture("123-A-456", "Toyota");
        Voiture v2 = new Voiture("789-B-222", "BMW");
        Voiture v3 = new Voiture("555-C-333", "Honda");

        parking.entrerVoiture(v1);
        parking.entrerVoiture(v2);
        parking.entrerVoiture(v3); // Parking plein

        parking.afficherParking();

        parking.sortirVoiture("123-A-456");
        parking.afficherParking();
    }
}