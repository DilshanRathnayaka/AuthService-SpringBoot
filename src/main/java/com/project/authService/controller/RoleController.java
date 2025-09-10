package com.project.authService.controller;

import com.project.authService.dto.RoleDTO;
import com.project.authService.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth/role/")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping("save")
    @PreAuthorize("hasAnyAuthority('WRITE_PRIVILEGE')")
    public ResponseEntity<?> addRole(@RequestBody RoleDTO roleDTO) {
        return new ResponseEntity<>(roleService.addRole(roleDTO), HttpStatus.OK);
    }
}
