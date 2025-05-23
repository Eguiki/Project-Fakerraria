package Physics;

import GlobalVariables.globalVariables;
import Entity.*;

public class SquareCollision {
    int minX,maxX,minY,maxY;

    public SquareCollision(int minX, int minY, int size) {

        this.minX = minX;
        this.minY = minY;
        this.maxX = minX + size;
        this.maxY = minY + size;
    }


    //Checks if two AABBs share the same space
    public boolean intersects(SquareCollision otherAABB){
        return  !(otherAABB.getMaxX() < this.getMinX() || otherAABB.getMinX() > this.getMaxX() || otherAABB.getMaxY() < this.getMinY() || otherAABB.getMinY() > this.getMaxY() );
    }

    //TODO change int X and Y positions to an Position
    //Updates each node from the AABB based on a position
    public void updateAABB(SquareCollision aabb, int posX, int posY, int size){
        aabb.setMinX(posX);
        aabb.setMinY(posY);
        aabb.setMaxX(aabb.getMinX() + size);
        aabb.setMaxY(aabb.getMinY() + size);
    }

    //Checks if the player is outside the world border
    public void AABBWorldBorderCheck(PlayerEntity PlayerEntity, WorldManager worldManager){
        if (PlayerEntity.getHitBox().getMinX() < 0 || PlayerEntity.getHitBox().getMaxX() > worldManager.borderX || PlayerEntity.getHitBox().getMinY() < 0 || PlayerEntity.getHitBox().getMaxY() > worldManager.borderY){
            catchPlayer(PlayerEntity, worldManager);
        }
    }

    //Snaps back the player inside the world while also providing the grounded status if it is hitting the bottom of the world
    public void catchPlayer(PlayerEntity PlayerEntity, WorldManager worldManager){
        if(PlayerEntity.getHitBox().getMinX() < 0){
            PlayerEntity.setPosX(0);
        } else if (PlayerEntity.getHitBox().getMaxX() > worldManager.borderX) {
            PlayerEntity.setPosX(worldManager.borderX - 32);
        }

        if(PlayerEntity.getHitBox().getMinY() < 0){
            PlayerEntity.setPosY(0);
        } else if (PlayerEntity.getHitBox().getMaxY() > worldManager.borderY) {
            PlayerEntity.setPosY(worldManager.borderY - 32);
            PlayerEntity.setOnGround(true);
        }
    }

    //Checks the if postion of the player camera needs to be snapped to the world border
    public Position checkIfCameraNeedsOffset(PlayerEntity PlayerEntity, WorldManager worldManager, globalVariables gv){
        int offsetX = 0;
        int offsetY = 0;
        if ((PlayerEntity.getHitBox().getMinX() < gv.getScreenWidth() /2) || (PlayerEntity.getHitBox().getMaxX() > worldManager.getBorderX() - gv.getScreenWidth() /2) || ( PlayerEntity.getHitBox().getMinY() < gv.getScreenHeight()/2)|| (PlayerEntity.getHitBox().getMaxY() > worldManager.getBorderY() - gv.getScreenHeight()/2)){


            if (PlayerEntity.getHitBox().getMinX() < gv.getScreenWidth() /2) {
                offsetX = PlayerEntity.getHitBox().getMinX() - gv.getScreenWidth() /2;
            } else if (PlayerEntity.getHitBox().getMaxX() > worldManager.getBorderX() - gv.getScreenWidth() /2) {
                offsetX = PlayerEntity.getHitBox().getMaxX() - worldManager.getBorderX() + gv.getScreenWidth() /2 - gv.getScreenWidth()%gv.getTileSize();
            }

            if (PlayerEntity.getHitBox().getMinY() < gv.getScreenHeight()/2) {
                offsetY = PlayerEntity.getHitBox().getMinY() - gv.getScreenHeight()/2;
            } else if (PlayerEntity.getHitBox().getMaxY() > worldManager.getBorderY() - gv.getScreenHeight()/2) {
                offsetY = PlayerEntity.getHitBox().getMaxY() - worldManager.getBorderY()+ gv.getScreenHeight()/2 - gv.getScreenWidth()%gv.getTileSize();
            }


        }
        return new Position(offsetX,offsetY);
    }

    //TODO fix some bugs relating to the grounded status and add behaviours based of wich side the player has collided
    //Repositions player when its AABB intersects with an AABB of a tile
    public void colide(SquareCollision TileAABB, PlayerEntity PlayerEntity){
        byte dirX = 0;
        byte dirY = 0;

        int intersectionX=0;
        int intersectionY=0;



        if (TileAABB.getMinX() <= PlayerEntity.getHitBox().getMaxX() && ( -(TileAABB.getMinX() - PlayerEntity.getHitBox().getMaxX()) <= TileAABB.getMinX() - PlayerEntity.getHitBox().getMaxX() +64)){
            intersectionX = TileAABB.getMinX() - PlayerEntity.getHitBox().getMaxX();
            PlayerEntity.setCollisionXHasBeenCheckedThisTick(true);
            dirX = 0;


        } else  if (TileAABB.getMinX() <= PlayerEntity.getHitBox().getMinX()){
            intersectionX = TileAABB.getMinX() - PlayerEntity.getHitBox().getMaxX() +64;
            PlayerEntity.setCollisionXHasBeenCheckedThisTick(true);
            dirX = 1;
        }



        if (TileAABB.getMinY() <= PlayerEntity.getHitBox().getMaxY() && ( -(TileAABB.getMinY() - PlayerEntity.getHitBox().getMaxY()) <= TileAABB.getMinY() - PlayerEntity.getHitBox().getMaxY() +64)){
            intersectionY = TileAABB.getMinY() - PlayerEntity.getHitBox().getMaxY();

            dirY = 0;

        } else  if (TileAABB.getMinY() <= PlayerEntity.getHitBox().getMinY()){
            intersectionY = TileAABB.getMinY() - PlayerEntity.getHitBox().getMaxY() +64;

            dirY = 1;


        }

        PlayerEntity.setOnGround(dirY != 1);



        if (Math.abs(intersectionY) <= Math.abs(intersectionX)){
            PlayerEntity.setLastIntersectionY(intersectionY);
            //System.out.println("Colision X: " + intersectionY + " dir: " + dirX);
            PlayerEntity.setSpeedY(0);



        } else if(Math.abs(intersectionY) >= Math.abs(intersectionX)) {
            PlayerEntity.setLastIntersectionX(intersectionX);
            //System.out.println("Colision Y: " + intersectionX  + " dir: " + dirY);
            PlayerEntity.setSpeedX(0);



        } else {
            PlayerEntity.setPosY(PlayerEntity.getPosY() + intersectionY);
            PlayerEntity.setPosX(PlayerEntity.getPosX() + intersectionX);
        }

    }

    public void colide(SquareCollision TileAABB, ItemEntity itemEntity){
        byte dirX = 0;
        byte dirY = 0;

        int intersectionX=0;
        int intersectionY=0;



        if (TileAABB.getMinX() <= itemEntity.getHitBox().getMaxX() && ( -(TileAABB.getMinX() - itemEntity.getHitBox().getMaxX()) <= TileAABB.getMinX() - itemEntity.getHitBox().getMaxX() +64)){
            intersectionX = TileAABB.getMinX() - itemEntity.getHitBox().getMaxX();
            itemEntity.setCollisionXHasBeenCheckedThisTick(true);
            dirX = 0;


        } else  if (TileAABB.getMinX() <= itemEntity.getHitBox().getMinX()){
            intersectionX = TileAABB.getMinX() - itemEntity.getHitBox().getMaxX() +64;
            itemEntity.setCollisionXHasBeenCheckedThisTick(true);
            dirX = 1;
        }



        if (TileAABB.getMinY() <= itemEntity.getHitBox().getMaxY() && ( -(TileAABB.getMinY() - itemEntity.getHitBox().getMaxY()) <= TileAABB.getMinY() - itemEntity.getHitBox().getMaxY() +64)){
            intersectionY = TileAABB.getMinY() - itemEntity.getHitBox().getMaxY();

            dirY = 0;

        } else  if (TileAABB.getMinY() <= itemEntity.getHitBox().getMinY()){
            intersectionY = TileAABB.getMinY() - itemEntity.getHitBox().getMaxY() +64;

            dirY = 1;


        }

        itemEntity.setOnGround(dirY != 1);



        if (Math.abs(intersectionY) <= Math.abs(intersectionX)){
            itemEntity.setLastIntersectionY(intersectionY);
            itemEntity.setSpeedY(0);



        } else if(Math.abs(intersectionY) >= Math.abs(intersectionX)) {
            itemEntity.setLastIntersectionX(intersectionX);
            itemEntity.setSpeedX(0);



        } else {
            itemEntity.setPosY(itemEntity.getPosY() + intersectionY);
            itemEntity.setPosX(itemEntity.getPosX() + intersectionX);
        }

    }


    public int getMinX() {
        return minX;
    }

    public void setMinX(int minX) {
        this.minX = minX;
    }

    public int getMaxX() {
        return maxX;
    }

    public void setMaxX(int maxX) {
        this.maxX = maxX;
    }

    public int getMinY() {
        return minY;
    }

    public void setMinY(int minY) {
        this.minY = minY;
    }

    public int getMaxY() {
        return maxY;
    }

    public void setMaxY(int maxY) {
        this.maxY = maxY;
    }

    @Override
    public String toString() {
        return "AABB{" +
                "minX=" + minX +
                ", maxX=" + maxX +
                ", minY=" + minY +
                ", maxY=" + maxY +
                '}';
    }


}

