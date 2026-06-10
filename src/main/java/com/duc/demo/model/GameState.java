package com.duc.demo.model;

import lombok.Data;

@Data
public class GameState {
  private int playerHp;
  private int zombieHp;
  private String message;

}
