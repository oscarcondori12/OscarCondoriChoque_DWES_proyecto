package dwes.batallaspokemons.controller;


import dwes.batallaspokemons.model.Pokemon;
import dwes.batallaspokemons.PokemonLector;
import dwes.batallaspokemons.service.BatallasPokemonsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BatallasPokemonsController {

    private final BatallasPokemonsService pokemonService;

    public BatallasPokemonsController(BatallasPokemonsService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @PostMapping("/")
    public String procesarNombre(@RequestParam String trainer, Model model) {
        if (trainer == null || trainer.trim().length() < 3 || trainer.trim().length() > 15) {
            model.addAttribute("error", "El nombre debe tener entre 3 y 15 caracteres");
            return "index";
        }
        return "redirect:/pokemons";
    }

    @GetMapping("/pokemons")
    public String listar(Model model) {
        model.addAttribute("pokemons", pokemonService.findAll());
        return "pokemons";
    }

    @GetMapping("/pokemons/{id}")
    public String detallesPokemons(@PathVariable int id, Model model) {
        Pokemon pokemon = pokemonService.findById(id);
        if (pokemon != null) {
            model.addAttribute("pokemon", pokemon);
            return "detalle";
        } else {
            return "redirect:/notfound";
        }
    }

    @GetMapping("/notfound")
    public String noEncontrado() {
        return "notfound";
    }
}
