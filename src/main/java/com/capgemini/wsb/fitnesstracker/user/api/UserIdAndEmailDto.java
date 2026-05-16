package com.capgemini.wsb.fitnesstracker.user.api;

import jakarta.annotation.Nullable;

public record UserIdAndEmailDto(@Nullable Long id, String email) {

}
