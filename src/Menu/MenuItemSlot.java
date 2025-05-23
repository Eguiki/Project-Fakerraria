package Menu;

import Entity.PlayerEntity;
import assets.Inventory.Itemstack;

public class MenuItemSlot extends MenuComponent{
    Itemstack itemstack;
    int offsetX, offsetY;

    public MenuItemSlot(int id, int screenPosX, int screenPosY, int componentSizeX,int componentSizeY,int offsetX, int offsetY) {
        super(id, screenPosX + offsetX, screenPosY + offsetY, componentSizeX,componentSizeY);
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.itemstack = new Itemstack(1,"Air","None",1,20,false);
    }

    public void update(MenuBox menuBox, PlayerEntity playerEntity){
        this.screenPosX = offsetX + menuBox.getScreenPosX();
        this.screenPosY = offsetY + menuBox.getScreenPosY();
        this.getBoundingBox().updateBoundingBox(screenPosX,screenPosY);
        if(this.getBoundingBox().isHovered(playerEntity)){
            playerEntity.setClickOnMenu(true);
            if(this.getBoundingBox().isLeftHolding(playerEntity) || this.getBoundingBox().isRightHolding(playerEntity)){
                this.moveItemstack(playerEntity);
            }
        }
        if(this.itemstack.getCount() == 0){
            this.itemstack.destroyStack();
        }
    }

    public void moveItemstack(PlayerEntity playerEntity){

        if(this.getBoundingBox().isHovered(playerEntity) && this.getBoundingBox().isLeftClicked(playerEntity)) {
            if (itemstack.getId() != playerEntity.getItemStackCursor().getId()) {
                Itemstack hold = this.itemstack;
                this.itemstack = playerEntity.getItemStackCursor();
                playerEntity.setItemStackCursor(hold);
            } else if (itemstack.getId() == playerEntity.getItemStackCursor().getId()) {
                itemstack.setCount(itemstack.getCount() + playerEntity.getItemStackCursor().getCount());
                playerEntity.getItemStackCursor().setId(0);
                playerEntity.getItemStackCursor().setCount(0);
            }
        } else if(this.getBoundingBox().isHovered(playerEntity) && this.getBoundingBox().isRightHolding(playerEntity)){
            if((itemstack.getId() == playerEntity.getItemStackCursor().getId() || playerEntity.getItemStackCursor().getId() == 0) && itemstack.getCount() > 0){
                itemstack.setCount(itemstack.getCount()-1);
                playerEntity.getItemStackCursor().setId(itemstack.getId());
                playerEntity.getItemStackCursor().setCount(playerEntity.getItemStackCursor().getCount()+1);
            }
        }

        System.out.println("Cursor now holds: " + playerEntity.getItemStackCursor() + " itemstack now holds: " + this.itemstack);

    }


    public Itemstack getItemstack() {
        return itemstack;
    }

    public void setItemstack(Itemstack itemstack) {
        this.itemstack = itemstack;
    }


}
