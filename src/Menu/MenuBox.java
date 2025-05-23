package Menu;

import Entity.PlayerEntity;

public class MenuBox extends MenuComponent{
    int spacing;
    int childComponent;
    MenuItemSlot[][] itemsSlots;

    public MenuBox(int id, int screenPosX, int screenPosY,int childComponent, int componentSizeX,int componentSizeY,int spacing) {
        super(id,screenPosX,screenPosY,componentSizeX,componentSizeY);

        this.spacing = spacing;
        this.childComponent = childComponent;
    }

    public void moveBox(PlayerEntity playerEntity){
        if(this.getBoundingBox().isHovered(playerEntity) || this.selected){
            playerEntity.setClickOnMenu(true);
            if(this.getBoundingBox().isLeftHolding(playerEntity)){
                this.screenPosX = this.screenPosX + playerEntity.getAimRelativeToScreenX() - playerEntity.getLastAimRelativeToScreenX();
                this.screenPosY = this.screenPosY + playerEntity.getAimRelativeToScreenY() - playerEntity.getLastAimRelativeToScreenY();
                this.selected = true;

                return;
            }
        }
        this.selected = false;
    }

    public void initItemSlots(){
        itemsSlots = new MenuItemSlot[9][4];
        int id = 0;
        for(int i = 0; i < itemsSlots.length; i++){
            for(int j = 0; j < itemsSlots[i].length; j++){
                this.itemsSlots[i][j] = new MenuItemSlot(id,this.getScreenPosX(),this.getScreenPosY(),childComponent,childComponent,spacing*(i+1)-32,spacing*(j+1)-32);
                id++;
            }
        }
    }

    public void updateItemSlots(PlayerEntity playerEntity){
        for(int i = 0; i < itemsSlots.length; i++){
            for(int j = 0; j < itemsSlots[i].length; j++){
                this.itemsSlots[i][j].update(this,playerEntity);
            }
        }
    }

    public void getInventoryFromPlayer(PlayerEntity player){
        int h =0;

            for(int j = 0; j < itemsSlots[0].length; j++){
                for(int i = 0; i < itemsSlots.length; i++){
                this.itemsSlots[i][j].getItemstack().setId(player.getPlayerInventory().getItems(h).getId());
                this.itemsSlots[i][j].getItemstack().setCount(player.getPlayerInventory().getItems(h).getCount());
                h++;
            }
        }
    }

    public void setInventoryFromPlayer(PlayerEntity player){
        int h =0;

            for(int j = 0; j < itemsSlots[01].length; j++){
                for(int i = 0; i < itemsSlots.length; i++){
                player.getPlayerInventory().getItems(h).setId(this.itemsSlots[i][j].getItemstack().getId());
                player.getPlayerInventory().getItems(h).setCount(this.itemsSlots[i][j].getItemstack().getCount());
                h++;
            }
        }
    }




    public void update(PlayerEntity playerEntity){
        this.getInventoryFromPlayer(playerEntity);

        if (playerEntity.isInventoryOpen() ) {

            this.moveBox(playerEntity);
            this.getBoundingBox().updateBoundingBox(this.screenPosX, this.screenPosY);
            this.updateItemSlots(playerEntity);
        }

        this.setInventoryFromPlayer(playerEntity);
    }

    public MenuItemSlot[][] getItemsSlots() {
        return itemsSlots;
    }

    public MenuItemSlot getItemsSlots(int i,int j) {
        return itemsSlots[i][j];
    }

    public void setItemsSlots(MenuItemSlot[][] itemsSlots) {
        this.itemsSlots = itemsSlots;
    }

}
