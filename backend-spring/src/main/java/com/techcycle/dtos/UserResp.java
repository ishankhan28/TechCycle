package com.techcycle.dtos;

import com.techcycle.entities.Role;

// Response sent after registration. The password is never returned.
public record UserResp(Long id, String firstName, String lastName, String email, Role role) {
}
