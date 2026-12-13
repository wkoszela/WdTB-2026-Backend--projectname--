package pl.wsb.foodloop.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.foodloop.account.domain.UserAccount;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;
import pl.wsb.foodloop.foodoffer.repository.FoodOfferRepository;
import pl.wsb.foodloop.reservation.entity.Reservation;
import pl.wsb.foodloop.reservation.entity.ReservationStatus;
import pl.wsb.foodloop.reservation.repository.ReservationRepository;
import pl.wsb.foodloop.reservation.web.dto.CreateReservationRequest;
import pl.wsb.foodloop.reservation.web.dto.ReservationResponse;
import pl.wsb.foodloop.account.repository.UserAccountRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservations;
    private final FoodOfferRepository offers;
    private final UserAccountRepository accounts;

    public ReservationService(ReservationRepository reservations,
                              FoodOfferRepository offers,
                              UserAccountRepository accounts) {
        this.reservations = reservations;
        this.offers = offers;
        this.accounts = accounts;
    }

    @Transactional(readOnly = true)
    public List<ReservationResponse> findAll() {
        return reservations.findAll().stream()
                .map(ReservationResponse::from)
                .toList();
    }

    @Transactional
    public ReservationResponse create(CreateReservationRequest request) {
        FoodOffer offer = offers.findById(request.foodOfferId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nie znaleziono oferty o id " + request.foodOfferId()));
        UserAccount account = accounts.findById(request.userAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nie znaleziono konta o id " + request.userAccountId()));

        // reguła biznesowa: nie zarezerwujesz więcej, niż jest w ofercie
        if (request.quantity() > offer.getQuantity()) {
            throw new NotEnoughQuantityException(
                    offer.getName(), offer.getQuantity(), request.quantity());
        }

        Reservation saved = reservations.save(new Reservation(
                request.customerName(),
                request.customerEmail(),
                request.quantity(),
                LocalDateTime.now(),
                ReservationStatus.CONFIRMED,
                offer,
                account));
        return ReservationResponse.from(saved);
    }
}