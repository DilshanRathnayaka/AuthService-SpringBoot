package com.project.authService.controller;

import com.project.authService.dto.PrivilegeDTO;
import com.project.authService.service.PrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth/privilege/")
@RequiredArgsConstructor
public class PrivilegeController {

    private final PrivilegeService privilegeService;

    @PostMapping("save")
    @PreAuthorize("hasAnyAuthority('WRITE_PRIVILEGE')")
    public ResponseEntity<?> savePrivilege(@RequestBody PrivilegeDTO privilegeDTO){
        return new ResponseEntity<>(privilegeService.addPrivilege(privilegeDTO), HttpStatus.OK);
    }

}
