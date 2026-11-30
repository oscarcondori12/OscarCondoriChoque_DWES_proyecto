package dwes.batallaspokemons;


import dwes.batallaspokemons.model.Pokemon;
import org.springframework.core.io.ClassPathResource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;


import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class PokemonLector {

    private List<Pokemon> pokemons;

    public PokemonLector() {
        this.pokemons = cargarPokemon();
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }


    public List<Pokemon> cargarPokemon() {
        ClassPathResource recurso = new ClassPathResource("data/pokemon.json");
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream entrada = recurso.getInputStream()) {

            return mapper.readValue(entrada, new TypeReference<List<Pokemon>>() {
            });

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

    }

    public Pokemon getById(Long id){
       return pokemons.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

}


