package Physics;

import assets.Inventory.Itemstack;

public class ItemstackManager {
    Itemstack[] ISM = new Itemstack[20];


    public ItemstackManager() {
        this.ISM[1] = new Itemstack(1,"Grass","Soil",1,20,true);
        this.ISM[2] = new Itemstack(2,"Stone","Soil",1,20,true);
        this.ISM[3] = new Itemstack(3,"Dirt","Soil",1,20,true);
    }

    public Itemstack getISM(int index) {
        return ISM[index];
    }

    public void setISM(Itemstack[] ISM) {
        this.ISM = ISM;
    }
}
