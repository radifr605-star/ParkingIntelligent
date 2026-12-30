public class Voiture {
    private String matricule;
    private String marque;
    private long heureEntree;  // heure d'entrée en millisecondes
    private PlaceParking place; // place attribuée

    public Voiture(String matricule, String marque) {
        this.matricule = matricule;
        this.marque = marque;
        this.heureEntree = System.currentTimeMillis();
        this.place = null; // la place sera attribuée plus tard
    }

    // Getters et setters
    public String getMatricule() {
        return matricule;
    }

    public String getMarque() {
        return marque;
    }

    public long getHeureEntree() {
        return heureEntree;
    }

    public PlaceParking getPlace() {
        return place;
    }

    public void setPlace(PlaceParking place) {
        this.place = place;
    }
}