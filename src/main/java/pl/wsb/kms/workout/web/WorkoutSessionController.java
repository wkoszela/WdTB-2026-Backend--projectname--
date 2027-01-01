package pl.wsb.kms.workout.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kms.workout.application.WorkoutSessionService;
import pl.wsb.kms.workout.dto.PlanTemplatePopularityDTO;
import pl.wsb.kms.workout.dto.UpdatePerceivedEffortRequestDTO;
import pl.wsb.kms.workout.dto.WorkoutSessionResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/workout-sessions")
public class WorkoutSessionController {

    private final WorkoutSessionService service;

    public WorkoutSessionController(WorkoutSessionService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkoutSessionResponse> all() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<WorkoutSessionResponse> create(@Valid @RequestBody CreateWorkoutSessionRequest request) {
        WorkoutSessionResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/workout-sessions/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public WorkoutSessionResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/report")
    public List<PlanTemplatePopularityDTO> planTemplatePopularity() {
        return service.planTemplatePopularity();
    }

    // GET /api/workout-sessions/search?traineeName=Michal Kowalczyk: 200 with a list (empty when nothing matches)
    @GetMapping("/search")
    public List<WorkoutSessionResponseDTO> search(@RequestParam String traineeName) {
        return service.searchByTraineeName(traineeName);
    }

    // PATCH /api/workout-sessions/1/perceived-effort: 200, 400 for a value outside 1-10, 404 for an unknown id
    @PatchMapping("/{id}/perceived-effort")
    public WorkoutSessionResponseDTO updatePerceivedEffort(@PathVariable Long id,
                                                           @Valid @RequestBody UpdatePerceivedEffortRequestDTO request) {
        return service.updatePerceivedEffort(id, request);
    }
}
