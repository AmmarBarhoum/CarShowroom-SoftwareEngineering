package behavioral.observer;

public class ObserverDemo {

    public static void main(String[] args) {
        Reservation reservation = new Reservation();

        User user1 = new User("Ahmed");
        User user2 = new User("Sara");

        reservation.addObserver(user1);
        reservation.addObserver(user2);

        reservation.confirmReservation();
    }
}
