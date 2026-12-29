package pl.wsb.kregielnia.reservation.application;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kregielnia.alley.entity.BowlingAlley;
import pl.wsb.kregielnia.alley.repository.BowlingAlleyRepository;
import pl.wsb.kregielnia.clients.entity.Client;
import pl.wsb.kregielnia.clients.repository.ClientRepository;
import pl.wsb.kregielnia.reservation.dto.AlleyLoadResponseDTO;
import pl.wsb.kregielnia.reservation.dto.CreateReservationRequestDTO;
import pl.wsb.kregielnia.reservation.dto.ReservationResponseDTO;
import pl.wsb.kregielnia.reservation.entity.Reservation;
import pl.wsb.kregielnia.reservation.entity.ReservationPeriod;
import pl.wsb.kregielnia.reservation.entity.ReservationStatus;
import pl.wsb.kregielnia.reservation.repository.ReservationRepository;
import java.time.LocalDateTime;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BowlingAlleyRepository bowlingAlleyRepository;
    private final ClientRepository clientRepository;

    public class InvalidReservationPeriodException extends RuntimeException {
        public InvalidReservationPeriodException(LocalDateTime startTime, LocalDateTime endTime) {
            super("Niepoprawny okres rezerwacji: " + startTime + " - " + endTime);
        }
    }

    public ReservationService(
            ReservationRepository reservationRepository,
            BowlingAlleyRepository bowlingAlleyRepository,
            ClientRepository clientRepository
    ) {
        this.reservationRepository = reservationRepository;
        this.bowlingAlleyRepository = bowlingAlleyRepository;
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    public List<AlleyLoadResponseDTO> alleyLoad() {
        return reservationRepository.findMostReservedAlleys().stream()
                .map(row -> AlleyLoadResponseDTO.from(
                        row.getNumerAlejki(),
                        row.getNazwaToru(),
                        row.getLiczbaRezerwacji()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll().stream()
                .map(ReservationResponseDTO::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        return reservationRepository.findById(id)
                .map(ReservationResponseDTO::from)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @Transactional
    public ReservationResponseDTO create(CreateReservationRequestDTO request) {
        BowlingAlley bowlingAlley = bowlingAlleyRepository.findById(request.bowlingAlleyId())
                .orElseThrow(() -> new IllegalArgumentException("Bowling alley not found: " + request.bowlingAlleyId()));
        Client client = clientRepository.findById(request.clientId())
                .orElseThrow(() -> new IllegalArgumentException("Client not found: " + request.clientId()));

        ReservationPeriod period = new ReservationPeriod(request.startTime(), request.endTime());

        Reservation reservation = new Reservation(
                LocalDateTime.now(),
                request.clientDetails(),
                ReservationStatus.OCZEKUJACA,
                null,
                period,
                bowlingAlley,
                client
        );

        Reservation saved = reservationRepository.save(reservation);
        return ReservationResponseDTO.from(saved);
    }

    @Transactional
    public ReservationResponseDTO updateStatus(Long id, ReservationStatus status) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));
        reservation.updateStatus(status);
        return ReservationResponseDTO.from(reservation);
    }

    @Transactional
    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ReservationNotFoundException(id);
        }
        reservationRepository.deleteById(id);
    }
}

