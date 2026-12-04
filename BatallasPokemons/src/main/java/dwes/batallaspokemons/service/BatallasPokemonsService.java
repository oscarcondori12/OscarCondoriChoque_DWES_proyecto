package dwes.batallaspokemons.service;

import dwes.batallaspokemons.model.Pokemon;

import java.util.List;

public interface BatallasPokemonsService {
    List<Pokemon> findAll();
    Pokemon findById(int id);
    Pokemon findByNameIgnoreCase(String name);
}

