package org.example;


public class Reservations {
    private int reservationId;
    private int equipmentTag;
    private int studentEmail;
    private int reservationDate;
    private int startHour;
    private int durationHours;

    public Reservations() {
        System.out.println("Type any computer id number of available slots. (1 - 10)");

    }

    public void reservationId() {
        if(reservationId == reservationId) {
            System.out.println("Your reservation id is: " + this.reservationId);
        }

        if(reservationId == reservationId ) {
            System.out.println("Computer is booked, please choose another computer.");
        }
        else {
            System.out.println("Invalid computer id.");
        }
    }

    public void studentEmail() {
        if(studentEmail == studentEmail) {
            System.out.println("Enter your email address.");
        }
        if(studentEmail == studentEmail) {
            System.out.println("Invalid email address.");
            System.out.println("Enter your email address.");
        }
    }

    public void reservationDate() {
        System.out.println("Enter your reservation date." + this.reservationDate);

        if (reservationDate == reservationDate) {
            System.out.println("Reservation time is taken, please choose another date.");
        } else {
            System.out.println("Invalid computer id.");
            System.out.println("Enter your reservation date." + this.reservationDate);
        }
    }

    public void startHour() {
        System.out.println("Enter your starting hour." + this.startHour);

        if (startHour == startHour) {
            System.out.println("This hour is taken, choose another starting hour." + this.startHour);
        } else {
            System.out.println("Invalid start hour.");
            System.out.println("Enter your starting hour." + this.startHour);
        }
    }

    public void durationHours() {
        System.out.println("Choose a duration of use. (1 - 3 hours)" + this.durationHours);

        if (durationHours == (1 | 2 | 3)) {
            System.out.println("Duration is accepted.");
        } else if(durationHours == (1 | 2 | 3)) {
            System.out.println("Invalid duration.");
            System.out.println("Choose a duration of use. (1 - 3 hours)" + this.durationHours);
        }
    }
}