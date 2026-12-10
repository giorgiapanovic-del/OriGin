package com.betacom.origin.mapper;

import java.util.List;
import com.betacom.origin.DTO.output.UserRes;
import com.betacom.origin.models.User;

public class UserMap {
    public static List<UserRes> buildUserRes(List<User> items) {
        return items.stream().map(UserMap::buildUserRes).toList();
    }

    public static UserRes buildUserRes(User item) {
        return UserRes.builder()
                .id(item.getId())
                .userName(item.getUserName())
                .birthDate(item.getBirthDate())
                .createdAt(item.getCreatedAt())
                .email(item.getEmail())
                .firstName(item.getFirstName())
                .lastName(item.getLastName())
                .isActive(item.getIsActive())
                .role(item.getRole())
                .build();
    }
}
