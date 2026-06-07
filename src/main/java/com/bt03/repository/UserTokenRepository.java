package com.bt03.repository;

import com.bt03.model.entity.AppUser;
import com.bt03.model.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    List<UserToken> findByUser(AppUser user);
}