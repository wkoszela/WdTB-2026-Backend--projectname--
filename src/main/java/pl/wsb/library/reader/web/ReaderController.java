package pl.wsb.library.reader.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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

    // POST /api/readers: dodanie czytelnika; złe dane dają 400, sukces 201 z adresem nowego elementu
    @PostMapping
    public ResponseEntity<ReaderResponseDTO> register(@Valid @RequestBody NewReaderRequestDTO request) {
        ReaderResponseDTO saved = service.register(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
