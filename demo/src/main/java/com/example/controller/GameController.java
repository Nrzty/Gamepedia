package com.example.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.GameRequestDTO;
import com.example.dto.GameResponseDTO;
import com.example.service.GameService;

@RestController
@RequestMapping("/games")
public class GameController {

    private static GameService gameService;

    public GameController(GameService gameService) {
        GameController.gameService = gameService;
    }

    @PostMapping
    public ResponseEntity<GameResponseDTO> createGame(@RequestBody GameRequestDTO dto) {

        return null;
    }

    @GetMapping
    public ResponseEntity<List<GameResponseDTO>> getAllGames() {
        return null;
    }

    @GetMapping
    public ResponseEntity<GameResponseDTO> getGameById() {
        return null;
    }

    @PutMapping

    @DeleteMapping
    public void deteleGameById() {

    }
}
