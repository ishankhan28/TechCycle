package com.techcycle.service;

import com.techcycle.dtos.AuthReq;
import com.techcycle.dtos.AuthResp;
import com.techcycle.dtos.RegisterReq;
import com.techcycle.dtos.UserResp;

public interface UserService {

    UserResp register(RegisterReq request);

    AuthResp signIn(AuthReq request);
}
