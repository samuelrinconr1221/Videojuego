String[] imageFiles = new String[2];
Game zombies;
ArrayList<Enemy> horda = new ArrayList<>();
Player jugador;

void setup() {
  size(1000, 800);
  imageFiles[0] = "zombi1.png";
  imageFiles[1] = "zombi2.png";

  PImage fondo = loadImage("fondo.png");
  zombies = new Game(fondo, 20, 3);
  zombies.setTitle("Zombie Killer");

  // Crear horda de zombis
  for (int i = 0; i < 10; i++) {
    int imagen = (int)random(0, 2);
    horda.add(new Enemy(loadImage(imageFiles[imagen]), random(0, width), random(0, height), 0.2));
  }

  jugador = new Player(loadImage("soldado.png"), width/2, height/2, 0.2);
}

void draw() {
  zombies.showBackground();

  // Actualizar jugador
  jugador.move();
  jugador.show();

  // Actualizar y mostrar zombis
  for (Enemy zombi : horda) {
    zombi.follow(jugador);
    zombi.show();
  }
}

// Movimiento del jugador con teclado
void keyPressed() {
  if ((key == 'w') || (key == 'W')) jugador.setVY(-1);
  if ((key == 's') || (key == 'S')) jugador.setVY(1);
  if ((key == 'a') || (key == 'A')) jugador.setVX(-1);
  if ((key == 'd') || (key == 'D')) jugador.setVX(1);
}
