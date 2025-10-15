package entity;

public class Seat {
    private int SeatId;
    private int showId;
    private String seatNumber;
    private boolean IsBooked;

    public Seat(int seatId, int showId, String seatNumber, boolean isBooked) {
        SeatId = seatId;
        this.showId = showId;
        this.seatNumber = seatNumber;
        IsBooked = isBooked;
    }

    public int getSeatId() {
        return SeatId;
    }

    public void setSeatId(int seatId) {
        SeatId = seatId;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isBooked() {
        return IsBooked;
    }

    public void setBooked(boolean booked) {
        IsBooked = booked;
    }
}
