# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 (w tym tabele łączące @ManyToMany: office_room_equipment) · kolumny: 39 · relacje: 2 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 1 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| desk | Desk | 9 | — |
| desk_booking | DeskBooking | 8 | desk_id, user_account_id |
| employee | Employee | 6 | user_account_id |
| equipment | Equipment | 5 | — |
| office_room | OfficeRoom | 6 | — |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    desk {
        Long id PK
        Boolean active
        String code
        BigDecimal daily_fee
        DeskType desk_type
        Integer floor
        Boolean has_docking_station
        Boolean has_dual_monitor
        String zone
    }
    desk_booking {
        Long id PK
        LocalDate booking_date
        Long desk_id FK
        String notes
        String resource_code
        BookingStatus status
        Long user_account_id FK
        String user_email
    }
    employee {
        Long id PK
        String department
        String full_name
        String job_title
        String phone
        Long user_account_id FK
    }
    equipment {
        Long id PK
        String brand
        String category
        String description
        String name
    }
    office_room {
        Long id PK
        Integer capacity
        String description
        Integer floor
        Boolean has_video_conference
        String name
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    desk ||--o{ desk_booking : "desk_id"
    office_room }o--o{ equipment : "office_room_equipment"
    user_account |o--o| employee : "user_account_id"
    user_account ||--o{ desk_booking : "user_account_id"
```
