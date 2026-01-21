package com.dduartess.Cardapio.controller;

import com.dduartess.Cardapio.entities.food.Food;
import com.dduartess.Cardapio.entities.food.FoodRequestDTO;
import com.dduartess.Cardapio.entities.food.FoodResponseDTO;
import com.dduartess.Cardapio.repositories.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("food")
public class FoodController {

    @Autowired
    private FoodRepository repository;

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping
    public List<FoodResponseDTO> getAll(){
        return repository.findAll().stream().map(FoodResponseDTO::new).toList();
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping
    public void saveFood(@RequestBody FoodRequestDTO data){
        Food food = new Food(data);
        repository.save(food);
    }

}
