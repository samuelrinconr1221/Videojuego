class Game {
  private boolean gameOn = false;
  int tries = 3;
  long score = 0;
  PImage background;
  int enemyNumber;
  private String title = "";

  //------------------------------------------------------
  Game(PImage background_, int enemyNumber_, int tries_) {
    this.tries = tries_;
    this.background = background_;
    this.enemyNumber = enemyNumber_;
  }

  // Métodos de clase
  void setTries(int tries_) {
    this.tries = tries_;
  }

  void setEnemyNumber(int enemyNumber_) {
    this.enemyNumber = enemyNumber_;
  }

  void setBackground(PImage background_, String title_) {
    this.background = background_;
    this.title = title_;
    this.showBackground();
  }

  void setTitle(String title_) {
    this.title = title_;
  }

  void showBackground() {
    // Fondo
    image(this.background, 0, 0, width, height);

    // Configuración del título
    textAlign(LEFT, TOP);
    PFont gameFont = createFont("Arial Black", 48);
    textFont(gameFont);

    // Efecto de sombra
    fill(0, 0, 0, 180);
    textSize(48);
    text(this.title, 22, 42);

    // Texto principal
    fill(255, 20, 20);
    textSize(48);
    text(this.title, 20, 40);

    // Información adicional
    textSize(22);
    fill(255);
    text("Score: " + this.score, 20, 100);
    text("Tries: " + this.tries, 20, 130);
  }
}
