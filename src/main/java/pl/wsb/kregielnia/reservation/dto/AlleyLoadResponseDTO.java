package pl.wsb.kregielnia.reservation.dto;

public class AlleyLoadResponseDTO {

    private final Integer alleyNumber;
    private final String alleyName;
    private final Long reservationCount;

    public AlleyLoadResponseDTO(Integer alleyNumber, String alleyName, Long reservationCount) {
        this.alleyNumber = alleyNumber;
        this.alleyName = alleyName;
        this.reservationCount = reservationCount;
    }

    public static AlleyLoadResponseDTO from(Integer alleyNumber, String alleyName, Long reservationCount) {
        return new AlleyLoadResponseDTO(alleyNumber, alleyName, reservationCount);
    }

    public Integer getAlleyNumber() {
        return alleyNumber;
    }

    public String getAlleyName() {
        return alleyName;
    }

    public Long getReservationCount() {
        return reservationCount;
    }
}