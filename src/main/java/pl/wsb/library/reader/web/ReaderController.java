package pl.wsb.library.reader.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.library.reader.application.ReaderService;
import pl.wsb.library.reader.dto.NewReaderRequestDTO;
import pl.wsb.library.reader.dto.ReaderResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/readers")
public class ReaderController {

    private final ReaderService service;

    public ReaderController(ReaderService service) {
        this.service = service;
    }

    // GET /api/readers: lista czytelników
    @GetMapping
    public List<ReaderResponseDTO> all() {
        return service.all();
    }

    // GET /api/readers/1: jeden czytelnik; brak: 404
    @GetMapping("/{id}")
    public ReaderResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // PATCH /api/readers/1/deactivate: czytelnik przestaje być aktywny; brak: 404
    @PatchMapping("/{id}/deactivate")
    public ReaderResponseDTO deactivate(@PathVariable Long id) {
        return service.deactivate(id);
    }

    // POST /api/readers: dodanie czytelnika; złe dane dają 400, sukces 201 z adresem nowego elementu
    @PostMapping
    public ResponseEntity<ReaderResponseDTO> register(@Valid @RequestBody NewReaderRequestDTO request) {
        ReaderResponseDTO saved = service.register(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
