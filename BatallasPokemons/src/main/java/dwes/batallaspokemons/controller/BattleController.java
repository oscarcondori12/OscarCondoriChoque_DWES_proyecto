package dwes.batallaspokemons.controller;

import dwes.batallaspokemons.exception.NoEncontradoException;
import dwes.batallaspokemons.model.Battle;
import dwes.batallaspokemons.service.BattleService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

public class BattleController {
    private final BattleService battleService;

    public BattleController(BattleService battleService) {
        this.battleService = battleService;
    }

    @PostMapping("/battle")
    public String crearBatalla(@RequestParam String pokemonName) {
        Battle battle = battleService.prepararBatalla(pokemonName);
        return "redirect:/battle/" + battle.getId();
    }

    @GetMapping("/battle/{id}")
    public String verBatalla(@PathVariable int id, Model model) {
        Battle battle = battleService.obtenerBatalla(id);
        model.addAttribute("battle", battle);
        return "battle";
    }

}

