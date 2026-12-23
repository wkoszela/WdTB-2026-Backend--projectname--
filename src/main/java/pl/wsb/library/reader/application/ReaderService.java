package pl.wsb.library.reader.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.library.reader.dto.NewReaderRequestDTO;
import pl.wsb.library.reader.dto.ReaderResponseDTO;
import pl.wsb.library.reader.entity.Address;
import pl.wsb.library.reader.entity.Reader;
import pl.wsb.library.reader.repository.ReaderRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReaderService {

    private final ReaderRepository readers;

    public ReaderService(ReaderRepository readers) {
        this.readers = readers;
    }

    public List<ReaderResponseDTO> all() {
        // encje z bazy → DTO; poza serwis wychodzą tylko DTO
        return readers.findAll().stream().map(ReaderResponseDTO::from).toList();
    }

    public ReaderResponseDTO byId(Long id) {
        return ReaderResponseDTO.from(find(id));
    }

    // zmiana w encji zarządzanej zapisze się sama przy końcu transakcji
    @Transactional
    public ReaderResponseDTO deactivate(Long id) {
        Reader reader = find(id);
        reader.deactivate();
        return ReaderResponseDTO.from(reader);
    }

    private Reader find(Long id) {
        return readers.findById(id).orElseThrow(() -> new ReaderNotFoundException(id));
    }

    @Transactional
    public ReaderResponseDTO register(NewReaderRequestDTO request) {
        if (readers.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyUsedException(request.getEmail());
        }
        // nowy czytelnik jest aktywny, zarejestrowany dziś i bez konta użytkownika (konto dojdzie z logowaniem)
        Reader saved = readers.save(new Reader(request.getFullName(), request.getEmail(),
                LocalDate.now(), true, addressOf(request), null));
        return ReaderResponseDTO.from(saved);
    }

    // adres powstaje tylko wtedy, gdy klient podał choć jedno jego pole
    private Address addressOf(NewReaderRequestDTO request) {
        if (request.getStreet() == null && request.getCity() == null && request.getPostalCode() == null) {
            return null;
        }
        return new Address(request.getStreet(), request.getCity(), request.getPostalCode());
    }
}
