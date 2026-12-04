package dwes.batallaspokemons.service;

import dwes.batallaspokemons.exception.NoEncontradoException;
import dwes.batallaspokemons.model.Battle;
import dwes.batallaspokemons.model.Move;
import dwes.batallaspokemons.model.Pokemon;
import dwes.batallaspokemons.repository.BatallasPokemonsRepository;
import dwes.batallaspokemons.repository.BattleRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class BattleServiceImpl implements BattleService{
    private final BatallasPokemonsRepository pokemonRepository;
    private final BattleRepository battleRepository;
    private final Random random = new Random();

    public BattleServiceImpl(BatallasPokemonsRepository pokemonRepository, BattleRepository battleRepository) {
        this.pokemonRepository = pokemonRepository;
        this.battleRepository = battleRepository;
    }

    @Override
    public Battle prepararBatalla(String nombrePokemon) {
        if (nombrePokemon == null || nombrePokemon.trim().isEmpty()) {
            throw new NoEncontradoException("Debes elegir un Pokémon");
        }

        Pokemon usuario = pokemonRepository.findByNameIgnoreCase(nombrePokemon);
        if (usuario == null) {
            throw new NoEncontradoException("El Pokémon '" + nombrePokemon + "' no existe");
        }

        List<Pokemon> todos = pokemonRepository.findAll();
        Pokemon rival = todos.get(random.nextInt(todos.size()));

        List<Move> movimientosUsuario = new ArrayList<>(usuario.getMoves());
        Collections.shuffle(movimientosUsuario);
        List<Move> cuatroMovimientos = movimientosUsuario.subList(0, Math.min(4, movimientosUsuario.size()));

        int hpUsuario = 100;
        int hpRival = 100;
        for (var stat : usuario.getStats()) {
            if (stat.getName().equalsIgnoreCase("hp")) hpUsuario = stat.getValue();
        }
        for (var stat : rival.getStats()) {
            if (stat.getName().equalsIgnoreCase("hp")) hpRival = stat.getValue();
        }

        Battle battle = new Battle();
        battle.setFecha(LocalDateTime.now());
        battle.setUsuario(usuario);
        battle.setRival(rival);
        battle.setMovimientos(cuatroMovimientos);
        battle.setVidaUsuario(hpUsuario);
        battle.setVidaRival(hpRival);
        battle.setEstado("en curso");

        return battleRepository.save(battle);
    }

    @Override
    public Battle obtenerBatalla(int id) {
        Battle battle = battleRepository.findById(id);
        if (battle == null) {
            throw new NoEncontradoException("La batalla con id " + id + " no existe");
        }
        return battle;
    }
}
