package pl.wsb.lolstats.match.repository;

/** Projekcja P3: jeden wiersz zestawienia popularności bohatera. Gettery pasują do aliasów po "as" w zapytaniu. */
public interface ChampionPopularity {

    String getChampionName();

    long getGames();

    Double getAvgKills();
}
