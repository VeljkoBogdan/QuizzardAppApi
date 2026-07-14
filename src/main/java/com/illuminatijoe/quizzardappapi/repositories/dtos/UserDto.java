package com.illuminatijoe.quizzardappapi.repositories.dtos;

import com.illuminatijoe.quizzardappapi.domain.User;

public record UserDto(Long id, String firstName, String secondName, String username) {
    public static UserDto fromEntity(User user) {
        return new UserDto(
                user.getId(), user.getFirstName(), user.getLastName(), user.getUsername());
    }
}
