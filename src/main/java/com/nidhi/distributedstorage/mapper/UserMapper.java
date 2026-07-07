package com.nidhi.distributedstorage.mapper;

import com.nidhi.distributedstorage.dto.response.UserResponse;
import com.nidhi.distributedstorage.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user){

        if(user==null){
            return null;
        }

        UserResponse response=new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }

}