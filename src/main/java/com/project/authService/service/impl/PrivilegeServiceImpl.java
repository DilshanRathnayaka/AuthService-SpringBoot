package com.project.authService.service.impl;

import com.project.authService.dto.PrivilegeDTO;
import com.project.authService.exception.RoleException;
import com.project.authService.mapper.PrivilegeMapper;
import com.project.authService.repository.PrivilegeRepo;
import com.project.authService.service.PrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PrivilegeServiceImpl implements PrivilegeService {
    private final PrivilegeRepo privilegeRepo;
    private final PrivilegeMapper privilegeMapper;

    public String addPrivilege(PrivilegeDTO privilegeDTO) {
        try{
            if(privilegeRepo.findByName(privilegeDTO.getName()).isPresent()){
                throw new RoleException("Privilege already exists");
            }
            privilegeRepo.save( privilegeMapper.privilegeDTOToPrivilege(privilegeDTO));
            return "Privilege added successfully";
        }catch (Exception e){
            throw new RoleException(e.getMessage());
        }
    }
}
