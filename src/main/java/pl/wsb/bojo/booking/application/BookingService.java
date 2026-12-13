package pl.wsb.bojo.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pl.wsb.bojo.booking.dto.BookingResponseDTO;
import pl.wsb.bojo.booking.dto.NewBookingRequestDTO;
import pl.wsb.bojo.booking.entity.Booking;
import pl.wsb.bojo.booking.repository.BookingRepository;

import pl.wsb.bojo.customer.entity.Customer;
import pl.wsb.bojo.customer.repository.CustomerRepository;

import pl.wsb.bojo.facility.entity.SportsFacility;
import pl.wsb.bojo.facility.repository.SportsFacilityRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookings;
    private final CustomerRepository customers;
    private final SportsFacilityRepository facilities;

    public BookingService(
            BookingRepository bookings,
            CustomerRepository customers,
            SportsFacilityRepository facilities
    ) {
        this.bookings = bookings;
        this.customers = customers;
        this.facilities = facilities;
    }

    // Pobieranie wszystkich rezerwacji
    public List<BookingResponseDTO> all() {
        return bookings.findAll()
                .stream()
                .map(BookingResponseDTO::from)
                .toList();
    }

    // Dodawanie nowej rezerwacji
    @Transactional
    public BookingResponseDTO create(NewBookingRequestDTO request) {

        if (!request.getEndAt().isAfter(request.getStartAt())) {
            throw new InvalidBookingException(
                    "Koniec rezerwacji musi być późniejszy niż jej początek."
            );
        }

        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nie znaleziono klienta o ID: "
                                + request.getCustomerId()
                ));

        SportsFacility facility = facilities.findById(request.getFacilityId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nie znaleziono obiektu sportowego o ID: "
                                + request.getFacilityId()
                ));

        Booking booking = new Booking(
                customer.getFullName(),
                request.getStartAt(),
                request.getEndAt(),
                request.getTotalPrice(),
                false,
                facility,
                customer
        );

        Booking saved = bookings.save(booking);

        return BookingResponseDTO.from(saved);
    }
}