package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class Reservation {

    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void confirmReservation() {
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update("Your car reservation is confirmed.");
        }
    }
}
