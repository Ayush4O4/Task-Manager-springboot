package com.ayush.task_manager.service;

import com.ayush.task_manager.entity.RefreshToken;
import com.ayush.task_manager.entity.User;
import com.ayush.task_manager.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshToken createRefreshToken(User user){
        if(refreshTokenRepository.findByUser(user).isPresent()){
            refreshTokenRepository.deleteByUser(user);
        }
        RefreshToken token=new RefreshToken();
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(LocalDateTime.now().plusDays(7));
        token.setUser(user);
        return  refreshTokenRepository.save(token);

    }

    public RefreshToken validateRefreshToken(String token){
        RefreshToken currToken=refreshTokenRepository.findByToken(token)
                .orElseThrow(()->new RuntimeException("token not found"));
        if(currToken.getExpiryDate().isBefore(LocalDateTime.now())){
            refreshTokenRepository.deleteByUser(currToken.getUser());
            throw new RuntimeException("token expired");
        }
        return currToken;

    }

    public void deleteRefreshToken(User user){
        refreshTokenRepository.deleteByUser(user);
    }


}
