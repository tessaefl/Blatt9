package h2;

import java.util.ArrayList;

public class Bus {
    public ArrayList<Passenger> passengers;

    public Bus() {
        this.passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            if (passengers.get(i).visited == passengers.get(i).planned) {
                passengers.remove(i);
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visited++;
        }
        exitBus();
        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    public void nextStop() {
        nextStop(new Passenger[0]);
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> offenders = new ArrayList<>();
        for (int i = 0; i < passengers.size(); i++) {
            if (!passengers.get(i).ticket) {
                offenders.add(passengers.remove(i));
                i--;
            }
        }
        return offenders;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (String name : passengerNames) {
            for (int i = 0; i < passengers.size(); i++) {
                if (passengers.get(i).name.equals(name)) {
                    otherBus.enterBus(passengers.remove(i));
                    break;
                }
            }
        }
    }
}