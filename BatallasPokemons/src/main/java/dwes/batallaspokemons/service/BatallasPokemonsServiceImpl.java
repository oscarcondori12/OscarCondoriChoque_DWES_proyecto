package dwes.batallaspokemons.service;

import dwes.batallaspokemons.model.Pokemon;
import dwes.batallaspokemons.repository.BatallasPokemonsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatallasPokemonsServiceImpl implements BatallasPokemonsService{
    private  BatallasPokemonsRepository batallasPokemonsRepository;

    public BatallasPokemonsServiceImpl(BatallasPokemonsRepository batallasPokemonsRepository) {
        this.batallasPokemonsRepository = batallasPokemonsRepository;
    }

    @Override
    public List<Pokemon> findAll() {
        return batallasPokemonsRepository.findAll();
    }

    @Override
    public Pokemon findById(int id) {
        return batallasPokemonsRepository.findById(id);
    }

    @Override
    public Pokemon findByNameIgnoreCase(String name) {
        return batallasPokemonsRepository.findByNameIgnoreCase(name);
    }
}

