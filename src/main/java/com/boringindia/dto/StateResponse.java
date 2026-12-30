package com.boringindia.dto;

import com.boringindia.entity.State;

import java.time.LocalDateTime;

public record StateResponse(
        Long id,
        String name,
        String code,
        boolean unionTerritory,
        LocalDateTime createdAt
) {

    public static StateResponse fromEntity(State state) {
        return new StateResponse(
                state.getId(),
                state.getName(),
                state.getCode(),
                state.isUnionTerritory(),
                state.getCreatedAt()
        );
    }
}
