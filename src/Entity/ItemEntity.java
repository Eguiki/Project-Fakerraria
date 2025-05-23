package Entity;

import Physics.SquareCollision;
import Physics.WorldManager;
import assets.Inventory.Itemstack;

public class ItemEntity extends Entity {
    int itemId;
    int size;
    boolean remove = false;
    Itemstack a;

    public boolean isRemove() {
        return remove;
    }

    public void setRemove(boolean remove) {
        this.remove = remove;
    }

    SquareCollision hitBox;
//AABB PickUpBox;


    public ItemEntity(int itemId, int posX ,int posY, int size,int speedY,Itemstack itemstack) {
        this.itemId = itemId;
        this.posX = posX;
        this.posY = posY;
        this.size = size;
        this.speedY = speedY;
        this.hitBox = new SquareCollision(posX,posY,size);
        this.a = itemstack;
    }

    public void updateItemEntity(WorldManager worldManager, PlayerEntity playerEntity){
        collisionXHasBeenCheckedThisTick = false;
        collisionYHasBeenCheckedThisTick = false;
        lastIntersectionX = 0;
        lastIntersectionY = 0;

        this.applyGravity();
        this.hitBox.updateAABB(this.hitBox,this.posX,this.posY,this.size);
        worldManager.colisionCheck(this);
        onGround = false;
        posX = posX + lastIntersectionX;
        posY = posY + lastIntersectionY;
        if (playerEntity.getHitBox().intersects(this.getHitBox())){
            playerEntity.pickupItem(this);
            this.remove = true;
        }

    }

    @Override
    public String toString() {
        return "ItemEntity{" +
                "itemId=" + itemId +
                ", HitBox=" + hitBox +
                ", posX=" + posX +
                ", posY=" + posY +
                '}'+a.toString();
    }

    public SquareCollision getHitBox() {
        return hitBox;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setHitBox(SquareCollision hitBox) {
        this.hitBox = hitBox;
    }

    public Itemstack getA() {
        return a;
    }

    public void setA(Itemstack a) {
        this.a = a;
    }
}
