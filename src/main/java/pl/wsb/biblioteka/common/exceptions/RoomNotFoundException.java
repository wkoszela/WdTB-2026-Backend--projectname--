package pl.wsb.biblioteka.common.exceptions;

public class RoomNotFoundException extends RuntimeException {

    public RoomNotFoundException(Long id) {
        super("Nie znaleziono salki o ID: " + id);
    }
}