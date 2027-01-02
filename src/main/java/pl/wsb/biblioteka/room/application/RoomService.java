package pl.wsb.biblioteka.room.application;

import pl.wsb.biblioteka.room.web.dto.CreateRoomRequest;
import pl.wsb.biblioteka.room.web.dto.RoomDTO;

import java.util.List;

public interface RoomService {
    List<RoomDTO> findAll();

    RoomDTO findById(Long id);

    List<RoomDTO> getRoomsByCapacity(Long capacity);

    RoomDTO create(CreateRoomRequest request);

    RoomDTO update(Long id, CreateRoomRequest request);

    void delete(Long id);
}
