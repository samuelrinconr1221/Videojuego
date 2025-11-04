class Entity {
  // Atributos
  private int energy;
  private PImage skin;
  private float xPos;
  private float yPos;
  private float xVel;
  private float yVel;
  private float size;

  // Constructor
  Entity(PImage skin_, float xPos_, float yPos_, float size_) {
    this.energy = 100;
    this.skin = skin_;
    this.xPos = xPos_;
    this.yPos = yPos_;
    this.size = size_;
    this.xVel = 0;
    this.yVel = 0;
  }

  // --- Métodos de comportamiento ---
  void move() {
    this.xPos += this.xVel;
    this.yPos += this.yVel;
  }

  void show() {
    float xScale = this.skin.width * size;
    float yScale = this.skin.height * size;
    image(this.skin, this.xPos, this.yPos, xScale, yScale);
  }

  void energize(int delta) {
    this.energy += delta;
    this.energy = constrain(this.energy, 0, 100);
  }

  void hit(int damage) {
    this.energy -= damage;
    this.energy = constrain(this.energy, 0, 100);
  }

  boolean isAlive() {
    return this.energy > 0;
  }

  // --- Getters y Setters ---
  int getEnergy() { return this.energy; }
  void setEnergy(int e) { this.energy = e; }

  float getX() { return this.xPos; }
  float getY() { return this.yPos; }
  void setX(float x_) { this.xPos = x_; }
  void setY(float y_) { this.yPos = y_; }

  float getVX() { return this.xVel; }
  float getVY() { return this.yVel; }
  void setVX(float vx_) { this.xVel = vx_; }
  void setVY(float vy_) { this.yVel = vy_; }

  float getSize() { return this.size; }
  void setSize(float s_) { this.size = s_; }

  PImage getSkin() { return this.skin; }
  void setSkin(PImage img_) { this.skin = img_; }
}
