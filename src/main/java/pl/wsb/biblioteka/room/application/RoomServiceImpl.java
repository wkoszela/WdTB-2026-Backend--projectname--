package pl.wsb.biblioteka.room.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.http.HttpStatus;

import pl.wsb.biblioteka.common.exceptions.RoomNotFoundException;
import pl.wsb.biblioteka.room.entity.Room;
import pl.wsb.biblioteka.room.repository.BuildingRepository;
import pl.wsb.biblioteka.room.repository.RoomRepository;
import pl.wsb.biblioteka.room.web.dto.CreateRoomRequest;
import pl.wsb.biblioteka.room.web.dto.RoomDTO;

import java.util.List;

@Service
@Transactional
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final BuildingRepository buildingRepository;

    public RoomServiceImpl(
            RoomRepository roomRepository,
            BuildingRepository buildingRepository
    ) {
        this.roomRepository = roomRepository;
        this.buildingRepository = buildingRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> findAll() {
        return roomRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomDTO findById(Long id) {
        Room room = getRoom(id);
        return toDto(room);
    }

    @Transactional(readOnly = true)
    public List<RoomDTO> getRoomsByCapacity(Long capacity) {
        return roomRepository.findByCapacityGreaterThan(capacity)
                .stream()
                .map(room -> new RoomDTO(
                        room.getId(),
                        room.getName(),
                        room.getCapacity(),
                        room.getFloor(),
                        room.getType(),
                        room.getBuilding().getId()
                ))
                .toList();
    }

    @Override
    public RoomDTO create(CreateRoomRequest request) {

        var building = buildingRepository.findById(request.buildingId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nie znaleziono budynku o ID: " + request.buildingId()
                ));

        Room room = new Room(
                request.name(),
                request.capacity(),
                request.floor(),
                request.type()
        );

        room.setBuilding(building);

        Room savedRoom = roomRepository.save(room);

        return toDto(savedRoom);
    }

    @Override
    public RoomDTO update(Long id, CreateRoomRequest request) {

        Room room = getRoom(id);

        var building = buildingRepository.findById(request.buildingId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nie znaleziono budynku o ID: " + request.buildingId()
                ));

        room.update(
                request.name(),
                request.capacity(),
                request.floor(),
                request.type()
        );

        room.setBuilding(building);

        return toDto(room);
    }

    @Override
    public void delete(Long id) {
        Room room = getRoom(id);
        roomRepository.delete(room);
    }

    private Room getRoom(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException(id));
    }

    private RoomDTO toDto(Room room) {
        return new RoomDTO(
                room.getId(),
                room.getName(),
                room.getCapacity(),
                room.getFloor(),
                room.getType(),
                room.getBuildingId()
        );
    }
}