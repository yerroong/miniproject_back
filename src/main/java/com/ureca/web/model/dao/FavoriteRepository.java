package com.ureca.web.model.dao;

import com.ureca.web.model.entity.Favorite;
import com.ureca.web.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
}
