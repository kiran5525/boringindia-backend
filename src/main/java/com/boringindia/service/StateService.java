package com.boringindia.service;

import com.boringindia.entity.State;
import com.boringindia.repository.StateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StateService {

    private final StateRepository stateRepository;

    public StateService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    public List<State> getAll() {
        return stateRepository.findAll();
    }

    public Optional<State> getById(Long id) {
        return stateRepository.findById(id);
    }

    public State save(State state) {
        return stateRepository.save(state);
    }

    public void delete(Long id) {
        stateRepository.deleteById(id);
    }
}
