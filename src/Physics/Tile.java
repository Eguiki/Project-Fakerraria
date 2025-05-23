package Physics;
import GlobalVariables.globalVariables;
import java.awt.image.BufferedImage;

public class Tile {
    int id;
    int posX,posY;
    int hitPoints;
    BufferedImage image;
    SquareCollision aabb;

    globalVariables g = new globalVariables();

    public Tile(int id, int posX, int posY) {


        this.id = id;
        this.posX = posX;
        this.posY = posY;
        this.aabb = new SquareCollision(posX,posY, g.getTileSize());
        this.hitPoints = 3;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    @Override
    public String toString() {
        return "Tile{" +
                "id=" + id +
                ", posX=" + posX +
                ", posY=" + posY +
                "} {" + this.aabb.toString();


    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public SquareCollision getAabb() {
        return aabb;
    }

    public void setAabb(SquareCollision aabb) {
        this.aabb = aabb;
    }
}
