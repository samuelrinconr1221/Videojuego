class Player extends Entity {
  Player(PImage skin_, float xPos_, float yPos_, float size_) {
    super(skin_, xPos_, yPos_, size_);
  }

  void move() {
    super.move();

    // Desaceleración suave
    setVX(getVX() * 0.9);
    setVY(getVY() * 0.9);

    // Mantener al jugador dentro de la pantalla
    setX(constrain(getX(), 0, width - 40));
    setY(constrain(getY(), 0, height - 40));
  }
}
