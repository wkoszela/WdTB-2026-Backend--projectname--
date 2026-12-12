package pl.wsb.lolstats.match.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.lolstats.match.application.MatchService;
import pl.wsb.lolstats.match.dto.MatchResponseDTO;

import java.util.List;

/** REST API meczów. Kontroler tylko przyjmuje żądanie i oddaje wynik serwisu; nie zna repozytorium ani encji. */
@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchService service;

    // Spring przy starcie wstrzyknie tu serwis
    public MatchController(MatchService service) {
        this.service = service;
    }

    // GET /api/matches: lista wszystkich meczów
    @GetMapping
    public List<MatchResponseDTO> all() {
        return service.all();
    }

    // GET /api/matches/3: jeden mecz
    @GetMapping("/{id}")
    public MatchResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/matches/search?champion=Ahri: mecze rozegrane danym bohaterem
    @GetMapping("/search")
    public List<MatchResponseDTO> search(@RequestParam String champion) {
        return service.byChampion(champion);
    }
}
