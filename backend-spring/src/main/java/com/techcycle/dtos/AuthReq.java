package com.techcycle.dtos;

import jakarta.validation.constraints.NotBlank;

public record AuthReq(@NotBlank String email,
		@NotBlank String password
		) {

}
