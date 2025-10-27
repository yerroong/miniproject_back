package com.ureca.web.service;

import com.ureca.web.model.dao.UserRepository;
import com.ureca.web.model.dto.SignupRequestDto;
import com.ureca.web.model.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 회원가입
    @Transactional
    public void register(SignupRequestDto dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("이미 존재하는 아이디입니다.");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("이미 존재하는 이메일입니다.");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // 실제 프로젝트에서는 암호화 필요
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setBirthDate(Date.valueOf(dto.getBirthDate()));
        user.setForeignerId(dto.getForeignerId());

        userRepository.save(user);
    }

    // 아이디 중복 체크
    public boolean isUsernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    // 로그인용
    public Optional<User> findByUserId(String username) {
        return userRepository.findByUsername(username);
    }
}
