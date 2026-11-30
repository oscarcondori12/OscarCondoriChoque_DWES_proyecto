package dwes.batallaspokemons.controller;


import dwes.batallaspokemons.model.Pokemon;
import dwes.batallaspokemons.PokemonLector;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BatallasPokemonsController {

    private  PokemonLector lector = new PokemonLector();

    @GetMapping("/")
    public String incio(){
        return "index";
    }

    @PostMapping("/")
    public String procesarNombre(@RequestParam String trainer, Model model){
        if(trainer == null || trainer.trim().length() < 3 || trainer.trim().length() > 15){
            model.addAttribute("error", "El nombre debe de tener un minimo de 3 caracteres" +
                    "y un maximo de 15 caracteres");
            return "index";
        }
        return "redirect:/pokemons";
    }
    @GetMapping ("/pokemons")
    public String listar(Model model){
    model.addAttribute("pokemons", lector.getPokemons());
    return "pokemons";
    }

    @GetMapping ("/pokemons/{id}")
    public String detallesPokemons(@PathVariable int id, Model model){
        List <Pokemon> lista = lector.cargarPokemon();

        Pokemon encontrado = null;
        boolean hayPokemon = false;
        for(Pokemon pokemon : lista){
            if (pokemon.getId() == id){
               encontrado = pokemon;
               hayPokemon = true;
               break;
            }
        }

        if (encontrado != null) {
            model.addAttribute("pokemon", encontrado);
            return "detalle";
        } else{
            return "redirect:/notfound";
        }

    }
    @GetMapping ("/notfound")
    public String noEncontrado(){
            return "notfound";
    }

}
