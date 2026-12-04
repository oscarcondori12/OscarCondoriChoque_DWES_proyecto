package dwes.batallaspokemons.repository;

import dwes.batallaspokemons.model.Battle;

public interface BattleRepository {
    Battle save(Battle battle);
    Battle findById(int id);
}

