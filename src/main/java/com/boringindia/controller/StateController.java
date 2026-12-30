package com.boringindia.controller;

import com.boringindia.dto.StateRequest;
import com.boringindia.dto.StateResponse;
import com.boringindia.entity.State;
import com.boringindia.service.StateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/states")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @GetMapping
    public ResponseEntity<List<StateResponse>> getAllStates() {

        List<StateResponse> response = stateService.getAll()
                .stream()
                .map(StateResponse::fromEntity)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StateResponse> getStateById(
            @PathVariable Long id
    ) {

        return stateService.getById(id)
                .map(StateResponse::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StateResponse> createState(
            @Valid @RequestBody StateRequest request
    ) {

        State state = new State();

        state.setName(request.name());
        state.setCode(request.code());
        state.setUnionTerritory(request.unionTerritory());

        State savedState = stateService.save(state);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(StateResponse.fromEntity(savedState));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StateResponse> updateState(
            @PathVariable Long id,
            @Valid @RequestBody StateRequest request
    ) {

        return stateService.getById(id)
                .map(existingState -> {

                    existingState.setName(request.name());
                    existingState.setCode(request.code());
                    existingState.setUnionTerritory(request.unionTerritory());

                    State updatedState = stateService.save(existingState);

                    return ResponseEntity.ok(
                            StateResponse.fromEntity(updatedState)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteState(
            @PathVariable Long id
    ) {

        if (stateService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        stateService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
