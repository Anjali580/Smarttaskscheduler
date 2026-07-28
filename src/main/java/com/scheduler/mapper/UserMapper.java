package com.scheduler.mapper;
import com.scheduler.models.User;
import com.scheduler.dto.UserDTO;
public class UserMapper implements Mapper<User, UserDTO> {
    @Override public UserDTO toDTO(User entity) {
        UserDTO dto = new UserDTO(); dto.setId(entity.getId()); dto.setUsername(entity.getUsername()); return dto;
    }
    @Override public User toEntity(UserDTO dto) {
        return new User(dto.getId(), dto.getUsername(), "");
    }
}