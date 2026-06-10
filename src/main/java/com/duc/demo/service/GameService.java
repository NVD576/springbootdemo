package com.duc.demo.service;

import org.springframework.stereotype.Service;

import com.duc.demo.model.GameState;

@Service
public class GameService {

  private final GameState gameState;

  public GameService() {
    gameState = new GameState();
    gameState.setPlayerHp(100);
    gameState.setZombieHp(100);
    gameState.setMessage("Game Started");
  }

  public GameState getState() {
    return gameState;
  }

  public GameState attack() {
    int playerDamage = 10;
    int zombieDamage = 5;
    gameState.setZombieHp(
        Math.max(0, gameState.getZombieHp() - playerDamage));
    if (gameState.getZombieHp() > 0) {
      gameState.setPlayerHp(Math.max(0, gameState.getPlayerHp() - zombieDamage));
    }
    gameState.setMessage("Player dealt 10 damage");
    return gameState;
  }

  public GameState heal() {
    gameState.setPlayerHp(Math.min(100, gameState.getPlayerHp() + 15));
    gameState.setMessage("Player healed 15 HP");
    return gameState;
  }
}
