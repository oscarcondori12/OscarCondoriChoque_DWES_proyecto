package dwes.batallaspokemons.repository;

import dwes.batallaspokemons.model.Battle;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class BattleRepositoryImpl implements BattleRepository{
    private final Map<Integer, Battle> batallas = new HashMap<>();
    private int contador = 1;

    @Override
    public Battle save(Battle battle) {
        battle.setId(contador);
        batallas.put(contador, battle);
        contador++;
        return battle;
    }

    @Override
    public Battle findById(int id) {
        return batallas.get(id);
    }
}

