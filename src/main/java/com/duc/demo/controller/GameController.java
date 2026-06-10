package com.duc.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duc.demo.model.GameState;
import com.duc.demo.service.GameService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class GameController {

  private final GameService service;

  @GetMapping("/game")
  public GameState getGame() {
    return service.getState();
  }

  @PostMapping("/game/attack")
  public GameState attack() {
    return service.attack();
  }

  @PostMapping("/game/heal")
  public GameState heal() {
    return service.heal();
  }

}
