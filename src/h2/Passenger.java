package h2;

public class Passenger {
    // Attribute gemäß Aufgabenstellung
    public String name;
    public int planned; // Anzahl der geplanten Stationen
    public int visited; // Bereits angefahrene Stationen
    public boolean ticket; // Fahrschein vorhanden

    // Konstruktor setzt Attribute und initialisiert visited mit 0
    public Passenger(String name, int planned, boolean ticket) {
        this.name = name;
        this.planned = planned;
        this.ticket = ticket;
        this.visited = 0;
    }
}
