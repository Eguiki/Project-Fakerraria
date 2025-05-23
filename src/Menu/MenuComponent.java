package Menu;

import Entity.PlayerEntity;

public class MenuComponent {
    int id;
    int screenPosX,screenPosY;
    int componentSizeX,componentSizeY;
    boolean selected = false;
    boundingBox boundingBox;

    public class boundingBox {
        int minX,minY,maxX,maxY;

        public boundingBox(int screenPosX, int screenPosY,int componentSizeX,int componentSizeY) {
            this.minX = screenPosX;
            this.minY = screenPosY;
            this.maxX = minX + componentSizeX;
            this.maxY = minY + componentSizeY;
        }



        public void updateBoundingBox(int screenPosX, int screenPosY){
            minX = screenPosX;
            minY = screenPosY;
            maxX = minX + componentSizeX;
            maxY = minY + componentSizeY;
        }

        public boolean isHovered(PlayerEntity playerEntity){
            return  !(playerEntity.getAimRelativeToScreenX() < this.minX || playerEntity.getAimRelativeToScreenX() > this.maxX || playerEntity.getAimRelativeToScreenY() < this.minY || playerEntity.getAimRelativeToScreenY() > this.maxY );
        }

        public boolean isLeftHolding(PlayerEntity playerEntity){
            return (playerEntity.isMousePressedL());
        }

        public boolean isRightHolding(PlayerEntity playerEntity){
            return  (playerEntity.isMousePressedR());
        }

        public boolean isLeftClicked(PlayerEntity playerEntity){
            return (playerEntity.isMouseClickedL());
        }

        public boolean isRightClicked(PlayerEntity playerEntity){
            return (playerEntity.isMouseClickedR());
        }



    }

    public MenuComponent(int id, int screenPosX, int screenPosY, int componentSizeX, int componentSizeY) {
        this.id = id;
        this.screenPosX = screenPosX;
        this.screenPosY = screenPosY;
        this.componentSizeX = componentSizeX;
        this.componentSizeY = componentSizeY;
        this.boundingBox = new boundingBox(screenPosX,screenPosY, componentSizeX,componentSizeY);
    }

    public void update(PlayerEntity playerEntity){
//        this.boundingBox.updateBoundingBox(this.screenPosX,this.screenPosY);
//        if (this.boundingBox.isHovered(playerEntity)){
//                System.out.println("Hover"+this.id);
//            if(this.boundingBox.isClicked(playerEntity)) {
//                    System.out.println("Click"+this.id);
//            }
//        }

    }


    public int getScreenPosX() {
        return screenPosX;
    }

    public void setScreenPosX(int screenPosX) {
        this.screenPosX = screenPosX;
    }

    public int getScreenPosY() {
        return screenPosY;
    }

    public void setScreenPosY(int screenPosY) {
        this.screenPosY = screenPosY;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getComponentSizeX() {
        return componentSizeX;
    }

    public void setComponentSizeX(int componentSizeX) {
        this.componentSizeX = componentSizeX;
    }

    public MenuComponent.boundingBox getBoundingBox() {
        return boundingBox;
    }

    public int getComponentSizeY() {
        return componentSizeY;
    }

    public void setComponentSizeY(int componentSizeY) {
        this.componentSizeY = componentSizeY;
    }

    public void setBoundingBox(MenuComponent.boundingBox boundingBox) {
        this.boundingBox = boundingBox;


    }
}


