package org.example.compare.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.compare.entity.AnonymousUser;
import org.example.compare.mapper.AnonymousUserMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserSessionService {

    private final AnonymousUserMapper userMapper;

    public UserSessionService(AnonymousUserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public String getOrCreateToken(String existingToken) {
        if (existingToken != null && !existingToken.isEmpty()) {
            AnonymousUser user = userMapper.selectOne(
                    new LambdaQueryWrapper<AnonymousUser>()
                            .eq(AnonymousUser::getUserToken, existingToken)
            );
            if (user != null) {
                return existingToken;
            }
        }
        String newToken = UUID.randomUUID().toString().replace("-", "");
        AnonymousUser user = new AnonymousUser();
        user.setUserToken(newToken);
        userMapper.insert(user);
        return newToken;
    }
}
