package Entity;


import GlobalVariables.globalVariables;
import Handlers.KeyHandler;
import Handlers.MouseHandler;
import Menu.MenuBox;
import Physics.*;
import assets.Inventory.Inventory;
import assets.Inventory.Itemstack;

public class PlayerEntity extends Entity {
    int aimRelativeToScreenX, aimRelativeToScreenY;
    int lastAimRelativeToScreenX, lastAimRelativeToScreenY;
    int aimRelativeToWorldX, aimRelativeToWorldY;
    int cameraOffsetInBlocks;
    boolean mousePressedL,mousePressedR,lockCamera,debug;
    int activeSlot = 0;
    int itemStackCursorCooldown;
    boolean mouseClickedR,mouseClickedL,clickOnMenu;
    boolean isInventoryOpen;
    Itemstack itemStackCursor;
    SquareCollision hitBox;
    Position blockAtAim;
    Position cameraOffset;
    Position aim;
    Inventory playerInventory;

    public PlayerEntity(int posX, int posY, int speedX, int speedY, int aimRelativeToWorldY, int aimRelativeToWorldX, int accelerationX, int accelerationY) {
        this.posX = posX;
        this.posY = posY;
        this.speedX = speedX;
        this.speedY = speedY;
        this.aimRelativeToWorldY = aimRelativeToWorldY;
        this.aimRelativeToWorldX = aimRelativeToWorldX;
        this.accelerationX = accelerationX;
        this.accelerationY = accelerationY;
        this.maxSpeedX = 10;
        this.maxSpeedY = 10;
        this.lockCamera = false;
        this.hitBox = new SquareCollision(posX,posY,30);
        this.cameraOffset = new Position(0,0);
        this.playerInventory = new Inventory();
        this.playerInventory.inventoryInit();
        this.activeSlot = 0;
        this.itemStackCursor = new Itemstack(0,"air","none",0,0,false);
    }


    public void playerUpdate(KeyHandler keyHandler, MouseHandler mouseHandler, WorldManager worldManager,globalVariables globalVariables,MenuBox menuBox){

        debug = keyHandler.isDebug();
        mousePressedL = mouseHandler.isMousePressedL();
        mousePressedR = mouseHandler.isMousePressedR();
        mouseClickedL = mouseHandler.isMouseClickedL();
        mouseClickedR = mouseHandler.isMouseClickedR();
        collisionXHasBeenCheckedThisTick = false;
        collisionYHasBeenCheckedThisTick = false;
        lastIntersectionX = 0;
        lastIntersectionY = 0;
        this.isInventoryOpen = keyHandler.isInvetory();

        if (keyHandler.isRightPress()){
            if (speedX < maxSpeedX){
                speedX=speedX+accelerationX;
            }
        } else if (keyHandler.isLeftPress()){
            if (speedX > -maxSpeedX){
                speedX=speedX-accelerationX;
            }
        } else {
            if (speedX > 0){
                speedX--;
            } else if (speedX < 0){
                speedX++;
            }
        }

        if (keyHandler.downPress){
            if (speedY < maxSpeedY){
                speedY=speedY+accelerationY;
            }
        } else if (keyHandler.upPress && onGround){
            speedY = -10;
        }
        this.applyGravity();
        onGround = false;
        posY = posY + speedY;
        posX = posX + speedX;
        hitBox.updateAABB(hitBox,posX,posY,32);
        worldManager.colisionCheck(this);
        hitBox.AABBWorldBorderCheck(this, worldManager);
        if(itemStackCursorCooldown > 0){
            itemStackCursorCooldown--;
        }
        posX = posX + lastIntersectionX;
        posY = posY + lastIntersectionY;
        cameraOffset = hitBox.checkIfCameraNeedsOffset(this, worldManager, new globalVariables());
        activeSlot = keyHandler.getLastNumpressed();
        lastAimRelativeToScreenX = aimRelativeToScreenX;
        lastAimRelativeToScreenY = aimRelativeToScreenY;
        aimRelativeToScreenX = mouseHandler.getMouseX();
        aimRelativeToScreenY = mouseHandler.getMouseY();
        menuBox.update(this);

        aimRelativeToWorldX = mouseHandler.getMouseX() - globalVariables.getScreenWidth()/2 - cameraOffset.getX();
        aimRelativeToWorldY = mouseHandler.getMouseY() - globalVariables.getScreenHeight()/2 - cameraOffset.getY();
        worldManager.cursorAtBlock(this);

        mouseHandler.resetMouse();
        clickOnMenu = false;
    }
    //Calculates the render offset on each axis.
    public int shouldRenderOffsetOnX(PlayerEntity PlayerEntity, globalVariables g){

        if(cameraOffset.getX() == 0){
            return (PlayerEntity.posX/g.getTileSize() );
        }

        return (PlayerEntity.posX/g.getTileSize() - PlayerEntity.cameraOffset.getX() /g.getTileSize());
    }

    public int shouldRenderOffsetOnY(PlayerEntity PlayerEntity, globalVariables g){

        if(cameraOffset.getY() == 0){
            return (PlayerEntity.posY/g.getTileSize() );
        }

        return (PlayerEntity.posY/g.getTileSize() - PlayerEntity.cameraOffset.getY() /g.getTileSize());
    }

    public void selectHotbar(KeyHandler keyHandler){
        this.activeSlot = keyHandler.getLastNumpressed();
    }



    public void pickupItem(ItemEntity itemEntity){
        playerInventory.addItemstack(playerInventory,itemEntity.getA(),0);
    }

    public void updateMenu(MenuBox menuBox){
        menuBox.update(this);
    }

    public Inventory getPlayerInventory() {
        return playerInventory;
    }

    public int getAimRelativeToWorldX() {
        return aimRelativeToWorldX;
    }

    public void setAimRelativeToWorldX(int aimRelativeToWorldX) {
        this.aimRelativeToWorldX = aimRelativeToWorldX;
    }

    public int getAimRelativeToWorldY() {
        return aimRelativeToWorldY;
    }

    public void setAimRelativeToWorldY(int aimRelativeToWorldY) {
        this.aimRelativeToWorldY = aimRelativeToWorldY;
    }

    public int getCameraOffsetInBlocks() {
        return cameraOffsetInBlocks;
    }

    public void setCameraOffsetInBlocks(int cameraOffsetInBlocks) {
        this.cameraOffsetInBlocks = cameraOffsetInBlocks;
    }

    public boolean isMousePressedL() {
        return mousePressedL;
    }

    public void setMousePressedL(boolean mousePressedL) {
        this.mousePressedL = mousePressedL;
    }

    public boolean isMousePressedR() {
        return mousePressedR;
    }

    public void setMousePressedR(boolean mousePressedR) {
        this.mousePressedR = mousePressedR;
    }

    public boolean isLockCamera() {
        return lockCamera;
    }

    public void setLockCamera(boolean lockCamera) {
        this.lockCamera = lockCamera;
    }

    public boolean isDebug() {
        return debug;
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }

    public int getActiveSlot() {
        return activeSlot;
    }

    public void setActiveSlot(int activeSlot) {
        this.activeSlot = activeSlot;
    }

    public SquareCollision getHitBox() {
        return hitBox;
    }

    public void setHitBox(SquareCollision hitBox) {
        this.hitBox = hitBox;
    }

    public Position getBlockAtAim() {
        return blockAtAim;
    }

    public void setBlockAtAim(Position blockAtAim) {
        this.blockAtAim = blockAtAim;
    }

    public Position getCameraOffset() {
        return cameraOffset;
    }

    public void setCameraOffset(Position cameraOffset) {
        this.cameraOffset = cameraOffset;
    }

    public Position getAim() {
        return aim;
    }

    public void setAim(Position aim) {
        this.aim = aim;
    }

    public void setPlayerInventory(Inventory playerInventory) {
        this.playerInventory = playerInventory;
    }

    public int getAimRelativeToScreenY() {
        return aimRelativeToScreenY;
    }

    public void setAimRelativeToScreenY(int aimRelativeToScreenY) {
        this.aimRelativeToScreenY = aimRelativeToScreenY;
    }

    public int getAimRelativeToScreenX() {
        return aimRelativeToScreenX;
    }

    public void setAimRelativeToScreenX(int aimRelativeToScreenX) {
        this.aimRelativeToScreenX = aimRelativeToScreenX;
    }

    public int getLastAimRelativeToScreenX() {
        return lastAimRelativeToScreenX;
    }

    public void setLastAimRelativeToScreenX(int lastAimRelativeToScreenX) {
        this.lastAimRelativeToScreenX = lastAimRelativeToScreenX;
    }

    public int getLastAimRelativeToScreenY() {
        return lastAimRelativeToScreenY;
    }

    public void setLastAimRelativeToScreenY(int lastAimRelativeToScreenY) {
        this.lastAimRelativeToScreenY = lastAimRelativeToScreenY;
    }

    public Itemstack getItemStackCursor() {
        return itemStackCursor;
    }

    public void setItemStackCursor(Itemstack itemStackCursor) {
        this.itemStackCursor = itemStackCursor;
    }

    public int getItemStackCursorCooldown() {
        return itemStackCursorCooldown;
    }

    public void setItemStackCursorCooldown(int itemStackCursorCooldown) {
        this.itemStackCursorCooldown = itemStackCursorCooldown;
    }

    public boolean isMouseClickedR() {
        return mouseClickedR;
    }

    public void setMouseClickedR(boolean mouseClickedR) {
        this.mouseClickedR = mouseClickedR;
    }

    public boolean isMouseClickedL() {
        return mouseClickedL;
    }

    public void setMouseClickedL(boolean mouseClickedL) {
        this.mouseClickedL = mouseClickedL;
    }

    public boolean isClickOnMenu() {
        return clickOnMenu;
    }

    public void setClickOnMenu(boolean clickOnMenu) {
        this.clickOnMenu = clickOnMenu;
    }

    public boolean isInventoryOpen() {
        return isInventoryOpen;
    }

    public void setInventoryOpen(boolean inventoryOpen) {
        isInventoryOpen = inventoryOpen;
    }
}

