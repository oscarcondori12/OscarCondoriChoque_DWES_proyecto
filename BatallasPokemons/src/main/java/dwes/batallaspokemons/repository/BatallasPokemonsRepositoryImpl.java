package dwes.batallaspokemons.repository;

import dwes.batallaspokemons.model.Battle;
import dwes.batallaspokemons.model.Pokemon;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.*;

@Repository
public class BatallasPokemonsRepositoryImpl implements BatallasPokemonsRepository {
    private final List<Pokemon> pokemons;

    public BatallasPokemonsRepositoryImpl() {
        this.pokemons = cargarPokemon();
    }

    private List<Pokemon> cargarPokemon() {
        ClassPathResource recurso = new ClassPathResource("data/pokemon.json");
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream entrada = recurso.getInputStream()) {
            return mapper.readValue(entrada, new TypeReference<List<Pokemon>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<Pokemon> findAll() {
        return pokemons;
    }

    @Override
    public Pokemon findByNameIgnoreCase(String name) {
        String limpio = name.trim().toLowerCase();
        for (Pokemon p : pokemons) {
            if (p.getName().toLowerCase().equals(limpio)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public Pokemon findById(int id) {
        for (Pokemon p : pokemons) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}