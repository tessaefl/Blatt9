package h1;

import java.util.ArrayList;

public class PrioListe {
    // ArrayList-Attribut für Patient-Objekte
    public ArrayList<Patient> myList = new ArrayList<>();

    // Fügt Patienten sortiert nach Priorität ein (kleine Prio weiter vorne)
    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(p); // Erste Zelle, wenn Liste leer
            return;
        }

        // Suche die richtige Stelle zum Einsortieren
        for (int i = 0; i < myList.size(); i++) {
            if (p.prio < myList.get(i).prio) {
                myList.add(i, p);
                return;
            }
        }

        // Wenn Prio größer als alle vorhandenen, am Ende anfügen
        myList.add(p);
    }

    // Gibt den vordersten Patienten zurück und löscht ihn aus der Liste
    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        return myList.remove(0);
    }

    // Gibt den Index eines Patienten zurück oder -1, falls nicht gefunden
    public int getPosition(Patient p) {
        return myList.indexOf(p);
    }
}
