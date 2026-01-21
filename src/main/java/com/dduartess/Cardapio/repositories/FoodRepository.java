package com.dduartess.Cardapio.repositories;

import com.dduartess.Cardapio.entities.food.Food;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Long> {

}
