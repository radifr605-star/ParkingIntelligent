 import javax.swing.*;
        import java.awt.*;

public class ParkingUI {

    public static void main(String[] args) {
        // Créer la fenêtre principale
        JFrame frame = new JFrame("Système de Parking Intelligent");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Créer un panneau pour les champs et boutons
        JPanel panelHaut = new JPanel();

        // Champ pour matricule
        JLabel labelMatricule = new JLabel("Matricule:");
        JTextField textMatricule = new JTextField(10);
        panelHaut.add(labelMatricule);
        panelHaut.add(textMatricule);

        // Bouton Ajouter voiture
        JButton btnAjouter = new JButton("Ajouter voiture");
        panelHaut.add(btnAjouter);

        // Ajouter le panneau en haut de la fenêtre
        frame.add(panelHaut, BorderLayout.NORTH);

        // Affichage des voitures dans un tableau
        String[] colonnes = {"Matricule", "Marque", "Place"};
        Object[][] donnees = {};
        JTable table = new JTable(donnees, colonnes);
        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane, BorderLayout.CENTER);

        // Afficher la fenêtre
        frame.setVisible(true);
    }
}
