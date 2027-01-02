package pl.wsb.biblioteka.room.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pl.wsb.biblioteka.room.entity.RoomType;

public record CreateRoomRequest(
        @NotBlank(message = "Nazwa salki jest wymagana")
        @Size(max = 60, message = "Nazwa może mieć maksymalnie 60 znaków")
        String name,

        @Min(value = 1, message = "Pojemność musi wynosić minimum 1")
        int capacity,

        @Min(value = 0, message = "Piętro nie może być ujemne")
        int floor,

        @NotNull(message = "Typ salki jest wymagany")
        RoomType type,

        @NotNull(message = "Budynek jest wymagany")
        Long buildingId
) {
}
