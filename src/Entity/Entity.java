package Entity;

public class Entity {
    int posX,posY;
    int gravity = 1;
    int speedX,speedY,accelerationX,accelerationY,maxSpeedX,maxSpeedY,lastIntersectionX,lastIntersectionY;
    boolean collision,collisionXHasBeenCheckedThisTick, collisionYHasBeenCheckedThisTick, onGround,inside;

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getSpeedX() {
        return speedX;
    }

    public void setSpeedX(int speedX) {
        this.speedX = speedX;
    }

    public int getSpeedY() {
        return speedY;
    }

    public void setSpeedY(int speedY) {
        this.speedY = speedY;
    }

    public int getAccelerationX() {
        return accelerationX;
    }

    public void setAccelerationX(int accelerationX) {
        this.accelerationX = accelerationX;
    }

    public int getAccelerationY() {
        return accelerationY;
    }

    public void setAccelerationY(int accelerationY) {
        this.accelerationY = accelerationY;
    }

    public int getMaxSpeedY() {
        return maxSpeedY;
    }

    public void setMaxSpeedY(int maxSpeedY) {
        this.maxSpeedY = maxSpeedY;
    }

    public int getMaxSpeedX() {
        return maxSpeedX;
    }

    public void setMaxSpeedX(int maxSpeedX) {
        this.maxSpeedX = maxSpeedX;
    }

    public int getLastIntersectionX() {
        return lastIntersectionX;
    }

    public void setLastIntersectionX(int lastIntersectionX) {
        this.lastIntersectionX = lastIntersectionX;
    }

    public int getLastIntersectionY() {
        return lastIntersectionY;
    }

    public void setLastIntersectionY(int lastIntersectionY) {
        this.lastIntersectionY = lastIntersectionY;
    }

    public boolean isCollision() {
        return collision;
    }

    public void setCollision(boolean collision) {
        this.collision = collision;
    }

    public boolean isCollisionXHasBeenCheckedThisTick() {
        return collisionXHasBeenCheckedThisTick;
    }

    public void setCollisionXHasBeenCheckedThisTick(boolean collisionXHasBeenCheckedThisTick) {
        this.collisionXHasBeenCheckedThisTick = collisionXHasBeenCheckedThisTick;
    }

    public boolean isCollisionYHasBeenCheckedThisTick() {
        return collisionYHasBeenCheckedThisTick;
    }

    public void setCollisionYHasBeenCheckedThisTick(boolean collisionYHasBeenCheckedThisTick) {
        this.collisionYHasBeenCheckedThisTick = collisionYHasBeenCheckedThisTick;
    }

    public boolean isOnGround() {
        return onGround;
    }

    public void setOnGround(boolean onGround) {
        this.onGround = onGround;
    }

    public boolean isInside() {
        return inside;
    }

    public void setInside(boolean inside) {
        this.inside = inside;
    }

    public void applyGravity(){
        if(!this.onGround && speedY < 4){
            this.speedY = speedY + gravity;
        }
        this.posY = this.posY+speedY;
    }
}
