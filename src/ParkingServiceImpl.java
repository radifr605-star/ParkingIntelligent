import java.util.ArrayList;
import java.util.List;

public class ParkingServiceImpl implements ParkingService {

    private List<Voiture> voitures;
    private List<PlaceParking> places;
    private double tarifHoraire = 5.0; // 5 DH par heure

    public ParkingServiceImpl(int nbPlaces) {
        voitures = new ArrayList<>();
        places = new ArrayList<>();
        // Création des places disponibles
        for (int i = 1; i <= nbPlaces; i++) {
            places.add(new PlaceParking(i));
        }
    }

    @Override
    public void entrerVoiture(Voiture voiture) {
        // Chercher une place libre
        for (PlaceParking place : places) {
            if (place.estLibre()) {
                place.occupe();
                voiture.setPlace(place);
                voitures.add(voiture);
                System.out.println("Voiture " + voiture.getMatricule() + " entrée, place : " + place.getNumeroPlace());
                return;
            }
        }
        System.out.println("Parking plein ! Impossible d'entrer " + voiture.getMatricule());
    }

    @Override
    public void sortirVoiture(String matricule) {
        for (Voiture v : voitures) {
            if (v.getMatricule().equals(matricule)) {
                // Calculer le prix
                double prix = calculerPrix(v);
                // Libérer la place
                v.getPlace().libere();
                // Retirer la voiture
                voitures.remove(v);
                System.out.println("Voiture " + matricule + " sortie. Prix à payer : " + prix + " DH");
                return;
            }
        }
        System.out.println("Voiture " + matricule + " non trouvée dans le parking !");
    }

    @Override
    public void afficherParking() {
        System.out.println("=== Parking Actuel ===");
        for (Voiture v : voitures) {
            System.out.println(v.getMatricule() + " - " + v.getMarque() + " - Place : " + v.getPlace().getNumeroPlace());
        }
    }

    @Override
    public double calculerPrix(Voiture voiture) {
        long dureeMillis = System.currentTimeMillis() - voiture.getHeureEntree();
        double dureeHeures = dureeMillis / (1000.0 * 60 * 60); // convertir en heures
        return Math.ceil(dureeHeures) * tarifHoraire;
    }
}
