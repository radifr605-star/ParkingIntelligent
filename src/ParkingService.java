    public interface ParkingService {

        // Entrée d'une voiture et attribution d'une place libre
        void entrerVoiture(Voiture voiture);

        // Sortie d'une voiture et libération de sa place
        void sortirVoiture(String matricule);

        // Affichage des voitures présentes dans le parking
        void afficherParking();

        // Calcul du prix d'une voiture selon la durée passée
        double calculerPrix(Voiture voiture);
    }

