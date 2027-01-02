package pl.wsb.biblioteka.room.application;

import pl.wsb.biblioteka.room.web.dto.CreateRoomRequest;
import pl.wsb.biblioteka.room.web.dto.RoomDTO;

import java.util.List;

public interface RoomService {
    List<RoomDTO> findAll();

    RoomDTO findById(Long id);

    RoomDTO create(CreateRoomRequest request);

    RoomDTO update(Long id, CreateRoomRequest request);

    void delete(Long id);
}
