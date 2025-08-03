package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.model.Game;
import com.example.repository.GameRepository;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game createGame(Game game) {
        boolean gameAlreadyExsits = gameRepository.existsByTitle(game.getTitle());

        if (gameAlreadyExsits) {
            throw new IllegalArgumentException("O jogo já está cadastrado");
        }

        return gameRepository.save(game);
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game findGameById(Long id) {
        return gameRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo com o ID: " + id + " não encontrado!"));
    }

    public Game updateGameById(Game gameDetails, Long id) {
        Game existingGame = findGameById(id);

        existingGame.setTitle(gameDetails.getTitle());
        existingGame.setPlatform(gameDetails.getPlatform());
        existingGame.setDescription(gameDetails.getDescription());
        existingGame.setReleaseYear(gameDetails.getReleaseYear());
        existingGame.setGenre(gameDetails.getGenre());
        existingGame.setStatus(gameDetails.getStatus());

        return gameRepository.save(existingGame);
    }

    public void deteleById(Long id) {
        if (!gameRepository.existsById(id)) {
            throw new RuntimeException("Jogo com o ID: " + id + " não encontrado!");
        }

        gameRepository.deleteById(id);
    }
}
