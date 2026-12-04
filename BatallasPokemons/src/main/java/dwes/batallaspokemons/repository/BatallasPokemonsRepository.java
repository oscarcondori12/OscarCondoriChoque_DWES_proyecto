package dwes.batallaspokemons.repository;

import dwes.batallaspokemons.model.Battle;
import dwes.batallaspokemons.model.Pokemon;

import java.util.List;
import java.util.Optional;

public interface BatallasPokemonsRepository {
    List<Pokemon> findAll();
    Pokemon findByNameIgnoreCase(String name);
    Pokemon findById(int id);
}