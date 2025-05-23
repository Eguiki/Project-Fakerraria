package assets.Inventory;

public class Inventory {
    Itemstack[] items = new Itemstack[36];
    boolean full = false;

    public void inventoryInit(){
        for (int i =0; i < items.length; i++){
            items[i] = new Itemstack(0,"Air","Air",0,0,false);
        }
    }

    public void addItemstack(Inventory inventory,Itemstack itemstack,int index){


        for (int i = index; i < items.length; i++){
            if (items[i].id == itemstack.id && items[i].count + 1 <= 20){
                System.out.println("Ic1: " + items[i].count + " Ic2: " + itemstack.count);
                items[i].setCount(1 + items[i].getCount());
                System.out.println("Ic1: " + items[i].count + " Ic2: " + itemstack.count);
                return;
            }
        }

        for (int i = index; i < items.length; i++){
            if (items[i].getId() == 0){
                items[i].setCount(1);
                items[i].setId(itemstack.getId());
                System.out.println("Added 3");
                return;
            }
        }
        this.full = true;
        System.out.println("Full");
    }

    public Itemstack getItems(int slot) {
        return items[slot];
    }

    public void setItems(Itemstack[] items) {
        this.items = items;
    }

    public void showInventory(){
        for (int i =0; i < items.length; i++){

               System.out.println("Slot: "+i+" "+items[i].toString());

        }
    }
}


