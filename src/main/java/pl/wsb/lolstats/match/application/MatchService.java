package pl.wsb.lolstats.match.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.lolstats.match.dto.MatchResponseDTO;
import pl.wsb.lolstats.match.entity.MatchParticipation;
import pl.wsb.lolstats.match.repository.MatchParticipationRepository;

import java.util.List;

/** Logika meczów: czyta z repozytorium i oddaje kontrolerowi DTO (encje nie wychodzą poza serwis). */
@Service
@Transactional(readOnly = true)
public class MatchService {

    private final MatchParticipationRepository matches;

    // Spring przy starcie wstrzyknie tu repozytorium
    public MatchService(MatchParticipationRepository matches) {
        this.matches = matches;
    }

    /** Wszystkie mecze. */
    public List<MatchResponseDTO> all() {
        return matches.findAll().stream().map(MatchResponseDTO::from).toList();
    }

    /** Jeden mecz po id; brak meczu → MatchNotFoundException. */
    public MatchResponseDTO byId(Long id) {
        return MatchResponseDTO.from(find(id));
    }

    /** Mecze rozegrane danym bohaterem (zapytanie z LAB 04: findByChampion_Name). */
    public List<MatchResponseDTO> byChampion(String championName) {
        return matches.findByChampion_Name(championName).stream().map(MatchResponseDTO::from).toList();
    }

    private MatchParticipation find(Long id) {
        return matches.findById(id).orElseThrow(() -> new MatchNotFoundException(id));
    }
}
