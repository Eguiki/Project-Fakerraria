package Physics;

import Entity.PlayerEntity;
import Menu.MenuComponent;

public class MenuManager {
    MenuComponent[] inventoryMenu = new MenuComponent[9];


    public MenuManager() {
        this.setupMenu();
    }

    public void setupMenu(){
        for(int i = 0; i < inventoryMenu.length; i++){
            inventoryMenu[i] = new MenuComponent(i,1500 + i*40,16,32,32);
        }
    }

    public void openMenu(PlayerEntity playerEntity){
        for(int i = 0; i < inventoryMenu.length; i++){
            inventoryMenu[i].update(playerEntity);
        }
    }

    public MenuComponent getMenuByIndex(int index){
        return inventoryMenu[index];
    }

    public MenuComponent[] getInventoryMenu() {
        return inventoryMenu;
    }

    public void setInventoryMenu(MenuComponent[] inventoryMenu) {
        this.inventoryMenu = inventoryMenu;
    }
}
