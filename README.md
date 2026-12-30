# Parking Intelligent

Application Java de gestion d'un parking : entrée et sortie des véhicules,
attribution automatique d'une place libre et calcul du prix selon la durée
de stationnement (tarif horaire, heure entamée facturée).

## Structure

- `src/Voiture.java` — véhicule (matricule, marque, heure d'entrée, place)
- `src/PlaceParking.java` — place de parking (libre / occupée)
- `src/ParkingService.java` — interface du service de parking
- `src/ParkingServiceImpl.java` — implémentation (places, entrées/sorties, tarification)
- `src/ParkingUI.java` — interface utilisateur
- `src/Main.java` — démonstration en console

## Lancer le projet

```bash
javac -d out src/*.java
java -cp out Main
```

## Concepts mis en pratique

Programmation orientée objet, interfaces, collections (`ArrayList`),
séparation modèle / service / interface.
