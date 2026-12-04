package dwes.batallaspokemons.service;

import dwes.batallaspokemons.model.Battle;

public interface BattleService {
    Battle prepararBatalla(String nombrePokemon);
    Battle obtenerBatalla(int id);
}

