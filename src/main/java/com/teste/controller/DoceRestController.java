package com.teste.controller;

import com.teste.DTO.DoceDTO;
import com.teste.service.DoceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doces")
public class DoceRestController {

    @Autowired
    private DoceService doceService;

    @GetMapping
    public List<DoceDTO> list() {
        return doceService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoceDTO> find(@PathVariable Long id) {
        return ResponseEntity.ok(doceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoceDTO create(@RequestBody DoceDTO dto) {
        return doceService.save(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoceDTO> update(@PathVariable Long id, @RequestBody DoceDTO dto) {
        return ResponseEntity.ok(doceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        doceService.deleteById(id);
    }
}
