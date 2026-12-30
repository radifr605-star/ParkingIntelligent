public class PlaceParking    {
        private int numeroPlace;
        private boolean libre;

        public PlaceParking(int numeroPlace) {
            this.numeroPlace = numeroPlace;
            this.libre = true; // la place est libre au départ
        }

        public int getNumeroPlace() {
            return numeroPlace;
        }

        public boolean estLibre() {
            return libre;
        }

        public void occupe() {
            this.libre = false;
        }

        public void libere() {
            this.libre = true;
        }

        @Override
        public String toString() {
            return "Place " + numeroPlace + (libre ? " (Libre)" : " (Occupée)");
        }
    }

