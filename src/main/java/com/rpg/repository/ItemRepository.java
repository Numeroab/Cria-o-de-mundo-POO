package com.rpg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rpg.model.Item;

public interface ItemRepository
        extends JpaRepository<Item, Long> {
}
