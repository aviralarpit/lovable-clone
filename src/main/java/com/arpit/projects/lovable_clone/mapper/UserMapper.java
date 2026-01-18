package com.arpit.projects.lovable_clone.mapper;

import com.arpit.projects.lovable_clone.dto.auth.SignupRequest;
import com.arpit.projects.lovable_clone.dto.auth.UserProfileResponse;
import com.arpit.projects.lovable_clone.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(SignupRequest signupRequest);

    //@Mapping(target = "username", source = "username")
    UserProfileResponse toUserProfileResponse(User user);
}
