package com.project.authService.mapper;

import com.project.authService.dto.PrivilegeDTO;
import com.project.authService.model.Privilege;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PrivilegeMapper {
    PrivilegeDTO privilegeToPrivilegeDTO(Privilege privilege);

    Privilege privilegeDTOToPrivilege(PrivilegeDTO privilegeDTO);
}
