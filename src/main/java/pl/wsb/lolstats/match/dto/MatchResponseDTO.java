package pl.wsb.lolstats.match.dto;

import pl.wsb.lolstats.match.entity.MatchParticipation;

import java.time.LocalDateTime;

/** To, co klient API widzi o jednym meczu. Encja MatchParticipation nie wychodzi poza serwis. */
public class MatchResponseDTO {

    private final Long id;
    private final String summoner;      // Riot ID gracza, np. "Faker#KR1"
    private final String champion;     // nazwa bohatera, np. "Ahri"
    private final int kills;
    private final int deaths;
    private final int assists;
    private final boolean win;
    private final LocalDateTime playedAt;

    public MatchResponseDTO(Long id, String summoner, String champion, int kills, int deaths, int assists,
                            boolean win, LocalDateTime playedAt) {
        this.id = id;
        this.summoner = summoner;
        this.champion = champion;
        this.kills = kills;
        this.deaths = deaths;
        this.assists = assists;
        this.win = win;
        this.playedAt = playedAt;
    }

    /** Mapowanie encja → DTO w jednym miejscu; woła je serwis. */
    public static MatchResponseDTO from(MatchParticipation m) {
        return new MatchResponseDTO(
                m.getId(),
                m.getSummoner().getGameName() + "#" + m.getSummoner().getTagLine(),
                m.getChampion().getName(),
                m.getKills(),
                m.getDeaths(),
                m.getAssists(),
                m.getWin(),
                m.getPlayedAt());
    }

    public Long getId() {
        return id;
    }

    public String getSummoner() {
        return summoner;
    }

    public String getChampion() {
        return champion;
    }

    public int getKills() {
        return kills;
    }

    public int getDeaths() {
        return deaths;
    }

    public int getAssists() {
        return assists;
    }

    public boolean isWin() {
        return win;
    }

    public LocalDateTime getPlayedAt() {
        return playedAt;
    }
}
