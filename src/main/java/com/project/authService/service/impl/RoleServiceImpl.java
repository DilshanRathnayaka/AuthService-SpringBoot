package com.project.authService.service.impl;

import com.project.authService.dto.PrivilegeDTO;
import com.project.authService.dto.RoleDTO;
import com.project.authService.exception.RoleException;
import com.project.authService.mapper.PrivilegeMapper;
import com.project.authService.mapper.RoleMapper;
import com.project.authService.model.Role;
import com.project.authService.repository.PrivilegeRepo;
import com.project.authService.repository.RoleRepo;
import com.project.authService.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {
    private final RoleRepo roleRepo;
    private final PrivilegeRepo privilegeRepo;
    private final RoleMapper roleMapper;
    private final PrivilegeMapper privilegeMapper;

    public String addRole(RoleDTO roleDTO) {
        try{
            if(roleRepo.findByName(roleDTO.getName()).isPresent()){
                throw new RoleException("Role already exists");
            }
            Role role = roleMapper.roleDTOToRole(roleDTO);
            for (PrivilegeDTO dto : roleDTO.getPrivileges()) {
                privilegeRepo.save(privilegeMapper.privilegeDTOToPrivilege(dto));
            }
            roleRepo.save(role);
            return "Role added successfully";
        }catch(Exception e){
            throw new RoleException(e.getMessage());
        }
    }
}
