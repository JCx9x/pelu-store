package com.pelustore.user.infrastructure.adapter.in.rest;

import com.pelustore.user.application.port.in.GetUserUseCase;
import com.pelustore.user.application.port.in.UpdateUserUseCase;
import com.pelustore.user.domain.model.Address;
import com.pelustore.user.domain.model.User;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.UpdateUserRequest;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.UserResponse;
import com.pelustore.user.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final GetUserUseCase getUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final UserRestMapper userRestMapper;

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id.toString() == authentication.principal.username")
    public ResponseEntity<UserResponse> getById(@PathVariable UUID id) {
        User user = getUserUseCase.getById(id);
        return ResponseEntity.ok(userRestMapper.toResponse(user));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or authentication.name == @userPersistenceAdapter.findById(#id).map(u -> u.getEmail()).orElse('')")
    public ResponseEntity<UserResponse> update(@PathVariable UUID id,
                                               @Valid @RequestBody UpdateUserRequest request) {
        Address address = null;
        if (request.street() != null) {
            address = new Address(request.street(), request.city(), request.postalCode(), request.country());
        }

        UpdateUserUseCase.UpdateUserCommand command = new UpdateUserUseCase.UpdateUserCommand(
                request.firstName(), request.lastName(), address
        );

        User updated = updateUserUseCase.update(id, command);
        return ResponseEntity.ok(userRestMapper.toResponse(updated));
    }
}
