package pl.wsb.biblioteka.room.web;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.wsb.biblioteka.room.application.RoomService;
import pl.wsb.biblioteka.room.web.dto.CreateRoomRequest;
import pl.wsb.biblioteka.room.web.dto.RoomDTO;

import java.net.URI;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;


    @GetMapping
    public List<RoomDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public RoomDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/capacity/{capacity}")
    public ResponseEntity<List<RoomDTO>> getRoomsByCapacity(
            @PathVariable Long capacity
    ) {
        return ResponseEntity.ok(
                service.getRoomsByCapacity(capacity)
        );
    }

    @PostMapping
    public ResponseEntity<RoomDTO> create(
            @Valid @RequestBody CreateRoomRequest request
    ) {
        RoomDTO created = service.create(request);

        return ResponseEntity
                .created(URI.create("/rooms/" + created.id()))
                .body(created);
    }

    @PutMapping("/{id}")
    public RoomDTO update(
            @PathVariable Long id,
            @Valid @RequestBody CreateRoomRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
