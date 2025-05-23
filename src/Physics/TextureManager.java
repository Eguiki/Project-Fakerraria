package Physics;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;


public class TextureManager {
    BufferedImage[] blockTexture = new BufferedImage[20];
    BufferedImage[] itemTexture = new BufferedImage[20];
    BufferedImage[] hudTexture = new BufferedImage[20];

    public TextureManager(){
        this.setTextureId();
        this.setItemTextureId();
        this.setHudTextureId();
    }


    public void setTextureId(){

        try {
            blockTexture[1] = ImageIO.read(new File("src/assets/textures/blocks/Grass_block.png"));
            blockTexture[2] = ImageIO.read(new File("src/assets/textures/blocks/Stone_block.png"));
            blockTexture[3] = ImageIO.read(new File("src/assets/textures/blocks/Dirt_block.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void setItemTextureId(){

        try {
            itemTexture[1] = ImageIO.read(new File("src/assets/textures/items/Grass_item.png"));
            itemTexture[2] = ImageIO.read(new File("src/assets/textures/items/Stone_item.png"));
            itemTexture[3] = ImageIO.read(new File("src/assets/textures/items/Dirt_item.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void setHudTextureId(){

        try {
            hudTexture[1] = ImageIO.read(new File("src/assets/textures/huds/InventoryTile.png"));
            hudTexture[2] = ImageIO.read(new File("src/assets/textures/huds/InventoryBackground.png"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public BufferedImage getHudTexture(int id){
        return hudTexture[id];
    }


    public BufferedImage getBlockTexture(int id){
        return blockTexture[id];
    }

    public BufferedImage getItemTexture(int id){
        return itemTexture[id];
    }
}
