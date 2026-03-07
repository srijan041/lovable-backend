package com.buildwithgenie.lovable.service;

import com.buildwithgenie.lovable.dto.auth.UserProfileResponse;
import org.jspecify.annotations.Nullable;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
