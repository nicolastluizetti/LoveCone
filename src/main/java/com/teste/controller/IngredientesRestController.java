package com.teste.controller;

import com.teste.DTO.IngredientesDTO;
import com.teste.service.IngredientesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredientesRestController {

    @Autowired
    private IngredientesService ingredientesService;

    @GetMapping
    public List<IngredientesDTO> list() {
        return ingredientesService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngredientesDTO> find(@PathVariable Long id) {
        return ResponseEntity.ok(ingredientesService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IngredientesDTO create(@RequestBody IngredientesDTO dto) {
        return ingredientesService.save(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<IngredientesDTO> update(@PathVariable Long id, @RequestBody IngredientesDTO dto) {
        return ResponseEntity.ok(ingredientesService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        ingredientesService.deleteById(id);
    }
}
