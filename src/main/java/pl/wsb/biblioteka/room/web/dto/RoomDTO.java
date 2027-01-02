package pl.wsb.biblioteka.room.web.dto;

import pl.wsb.biblioteka.room.entity.RoomType;

public record RoomDTO(Long id,
                      String name,
                      int capacity,
                      int floor,
                      RoomType type,
                      Long buildingId) {
}
