class Enemy extends Entity {
  float speed = 1.5; // velocidad del zombi

  Enemy(PImage skin_, float xPos_, float yPos_, float size_) {
    super(skin_, xPos_, yPos_, size_);
  }

  void follow(Player objetivo) {
    // Calcular dirección hacia el jugador
    float dx = objetivo.getX() - this.getX();
    float dy = objetivo.getY() - this.getY();
    float distance = dist(this.getX(), this.getY(), objetivo.getX(), objetivo.getY());

    if (distance > 1) {
      this.setVX((dx / distance) * speed);
      this.setVY((dy / distance) * speed);
    } else {
      this.setVX(0);
      this.setVY(0);
    }

    // Mover zombi
    this.move();
  }
}
