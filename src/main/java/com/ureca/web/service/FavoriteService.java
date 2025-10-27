package com.ureca.web.service;

import com.ureca.web.model.dao.FavoriteRepository;
import com.ureca.web.model.dao.UserRepository;
import com.ureca.web.model.dto.FavoriteDto;
import com.ureca.web.model.entity.Favorite;
import com.ureca.web.model.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Favorite> getFavorites(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return favoriteRepository.findByUser(user);
    }

    public Favorite addFavorite(Long userId, FavoriteDto dto) {
        User user = userRepository.findById(userId).orElseThrow();
        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setItemType(dto.getItemType());
        favorite.setItemId(dto.getItemId());
        return favoriteRepository.save(favorite);
    }

    public void removeFavorite(Long favoriteId) {
        favoriteRepository.deleteById(favoriteId);
    }
}
