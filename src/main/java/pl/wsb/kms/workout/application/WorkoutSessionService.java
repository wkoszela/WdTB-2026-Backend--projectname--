package pl.wsb.kms.workout.application;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kms.plan.entity.TrainingPlanTemplate;
import pl.wsb.kms.plan.repository.TrainingPlanTemplateRepository;
import pl.wsb.kms.trainee.entity.TraineeProfile;
import pl.wsb.kms.trainee.repository.TraineeProfileRepository;
import pl.wsb.kms.workout.dto.PlanTemplatePopularityDTO;
import pl.wsb.kms.workout.dto.UpdatePerceivedEffortRequestDTO;
import pl.wsb.kms.workout.dto.WorkoutSessionResponseDTO;
import pl.wsb.kms.workout.entity.WorkoutSession;
import pl.wsb.kms.workout.repository.WorkoutSessionRepository;
import pl.wsb.kms.workout.web.CreateWorkoutSessionRequest;
import pl.wsb.kms.workout.web.WorkoutSessionResponse;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkoutSessionService {

    private final WorkoutSessionRepository sessions;
    private final TraineeProfileRepository trainees;
    private final TrainingPlanTemplateRepository planTemplates;

    public WorkoutSessionService(WorkoutSessionRepository sessions,
                                 TraineeProfileRepository trainees,
                                 TrainingPlanTemplateRepository planTemplates) {
        this.sessions = sessions;
        this.trainees = trainees;
        this.planTemplates = planTemplates;
    }

    public List<WorkoutSessionResponse> findAll() {
        return sessions.findAll(Sort.by(Sort.Direction.DESC, "performedAt")).stream()
                .map(WorkoutSessionResponse::from)
                .toList();
    }

    @Transactional
    public WorkoutSessionResponse create(CreateWorkoutSessionRequest request) {
        TraineeProfile trainee = trainees.findById(request.getTraineeId())
                .orElseThrow(() -> new TraineeNotFoundException(request.getTraineeId()));

        TrainingPlanTemplate planTemplate = null;
        if (request.getPlanTemplateId() != null) {
            planTemplate = planTemplates.findById(request.getPlanTemplateId())
                    .orElseThrow(() -> new PlanTemplateNotFoundException(request.getPlanTemplateId()));
        }

        WorkoutSession session = new WorkoutSession(trainee, planTemplate, request.getPerformedAt(),
                request.getDurationMinutes(), request.getPerceivedEffort(), request.getNotes());
        return WorkoutSessionResponse.from(sessions.save(session));
    }

    public WorkoutSessionResponseDTO byId(Long id) {
        return WorkoutSessionResponseDTO.from(find(id));
    }

    public List<PlanTemplatePopularityDTO> planTemplatePopularity() {
        return sessions.planTemplatePopularity()
                .stream()
                .map(PlanTemplatePopularityDTO::from)
                .toList();
    }

    public List<WorkoutSessionResponseDTO> searchByTraineeName(String traineeName) {
        return sessions.findByTrainee_FullName(traineeName)
                .stream()
                .map(WorkoutSessionResponseDTO::from)
                .toList();
    }

    @Transactional
    public WorkoutSessionResponseDTO updatePerceivedEffort(Long id, UpdatePerceivedEffortRequestDTO request) {
        WorkoutSession session = find(id);
        // managed entity: Hibernate writes the change when the transaction commits
        session.changePerceivedEffort(request.getPerceivedEffort());
        return WorkoutSessionResponseDTO.from(session);
    }

    private WorkoutSession find(Long id) {
        return sessions.findById(id)
                .orElseThrow(() -> new WorkoutSessionNotFoundException(id));
    }
}
