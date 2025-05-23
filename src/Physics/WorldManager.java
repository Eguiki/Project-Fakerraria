package Physics;

import GlobalVariables.globalVariables;
import Entity.*;

import java.util.ArrayList;

public class WorldManager {
    int row = 168;
    int col = 48;
    int borderX = 32* row ,borderY = 32*col;
    Tile[][] tiles = new Tile[row][col];
    ArrayList<ItemEntity> items= new ArrayList<ItemEntity>();
    globalVariables g = new globalVariables();
    ItemstackManager ISM = new ItemstackManager();

    public WorldManager() {
        this.generateTiles(1);
        g.setTileSize(32);
    }

    public ArrayList<ItemEntity> getItems() {
        return items;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public void generateTiles(){
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                int r = (int)(Math.random() * 5 +1);
                int n = (int)(Math.random() * 5 +1);

                if (r > n){
                    r=1;
                } else if (r == n){
                    r=2;
                } else {
                    r=0;
                }

                tiles[i][j] = new Tile(r,i* g.getTileSize(),j* g.getTileSize());

                System.out.print(tiles[i][j].toString());
            }
            System.out.println();
        }

    }

    public void generateTiles(int x){
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                int r;
                if (j == 30){
                    r = 1;
                } else if (j > 30 && j < 35) {
                    r = 3;

                } else if (j > 30){
                    r =2;
                } else {
                    r=0;
                }

                tiles[i][j] = new Tile(r,i* g.getTileSize(),j* g.getTileSize());

                System.out.print(tiles[i][j].toString());
            }
            System.out.println();
        }

    }

    public void generateTiles(int x, int n){
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {


                tiles[i][j] = new Tile(0,i* g.getTileSize(),j* g.getTileSize());

                System.out.print(tiles[i][j].toString());
            }
            System.out.println();
        }

    }


    public void cursorAtBlock(PlayerEntity PlayerEntity) {
       if(!PlayerEntity.isClickOnMenu()) {
           Position tile = new Position(0, 0);
           for (int i = 0; i < row; i++) {
               for (int j = 0; j < col; j++) {
                   if ((PlayerEntity.getPosX() + PlayerEntity.getAimRelativeToWorldX() >= tiles[i][j].getPosX() && PlayerEntity.getPosX() + PlayerEntity.getAimRelativeToWorldX() <= tiles[i][j].posX + g.getTileSize()) && (PlayerEntity.getAimRelativeToWorldY() + PlayerEntity.getPosY() >= tiles[i][j].posY && PlayerEntity.getAimRelativeToWorldY() + PlayerEntity.getPosY() <= tiles[i][j].posY + g.getTileSize())) {
                       tile.setX(i);
                       tile.setY(j);
                       PlayerEntity.setBlockAtAim(tile);

                       if (tiles[i][j].getId() == 0 && PlayerEntity.isMousePressedR()) {

                           tiles[i][j].setId(PlayerEntity.getPlayerInventory().getItems(PlayerEntity.getActiveSlot()).getId());
                           PlayerEntity.getPlayerInventory().getItems(PlayerEntity.getActiveSlot()).subTractFromItemStack();


                       } else if (tiles[i][j].getId() != 0 && PlayerEntity.isMousePressedL()) {
                           if (tiles[i][j].hitPoints > 0) {
                               tiles[i][j].setHitPoints(tiles[i][j].hitPoints - 1);
                           } else {
                               items.add(new ItemEntity(tiles[i][j].getId(), tiles[i][j].posX - 4, tiles[i][j].posY - 4, 28, 2, ISM.getISM(tiles[i][j].getId())));
                               tiles[i][j].setId(0);
                           }
                       }

                   }

                   {
                   }


               }
           }


       }
    }

    public void colisionCheck(PlayerEntity PlayerEntity) {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if ((PlayerEntity.getHitBox().intersects(tiles[i][j].getAabb())) && tiles[i][j].getId() != 0) {
                    PlayerEntity.getHitBox().colide(tiles[i][j].getAabb(), PlayerEntity);
                }

            }
        }
    }

    public void colisionCheck(ItemEntity ItemEntity) {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if ((ItemEntity.getHitBox().intersects(tiles[i][j].getAabb())) && tiles[i][j].getId() != 0) {
                    ItemEntity.getHitBox().colide(tiles[i][j].getAabb(), ItemEntity);
                }

            }
        }
    }

    public int getBorderX() {
        return borderX;
    }

    public void setBorderX(int borderX) {
        this.borderX = borderX;
    }

    public int getBorderY() {
        return borderY;
    }

    public void setBorderY(int borderY) {
        this.borderY = borderY;
    }
}
