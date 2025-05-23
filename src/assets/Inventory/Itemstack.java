package assets.Inventory;

public class Itemstack {
    int id;
    String name;
    String category;
    int count,maxCount;
    boolean consumable;


    public Itemstack(int id, String name, String category, int count, int maxCount, boolean consumable) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.count = count;
        this.maxCount = maxCount;
        this.consumable = consumable;
    }



    public void consumeItemStack(){
        this.count--;
        if (this.count <= 0){
            this.destroyStack();
        }
    }

    public void destroyStack(){
        id = 0;
        this.name = "Air";
        this.category = "Air";
        this.count = 0;
        this.maxCount = 0;
        this.consumable = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public void setMaxCount(int maxCount) {
        this.maxCount = maxCount;
    }

    public void subTractFromItemStack(){
        this.consumeItemStack();
    }

    @Override
    public String toString() {
        return "Itemstack{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", count=" + count +
                ", maxCount=" + maxCount +
                ", consumable=" + consumable +
                '}';
    }
}
