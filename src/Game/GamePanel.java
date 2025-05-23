package Game;

import Menu.MenuBox;
import Entity.ItemEntity;
import Entity.PlayerEntity;
import Physics.*;
import GlobalVariables.globalVariables;
import Handlers.KeyHandler;
import Handlers.MouseHandler;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    globalVariables global = new globalVariables();

    KeyHandler KH = new KeyHandler();
    MouseHandler MH = new MouseHandler();
    PlayerEntity PlayerEntity = new PlayerEntity(500,500,0,0,0,0,1,1);
    TextureManager TextureManager = new TextureManager();
    MenuManager menuManager = new MenuManager();
    MenuBox menuBox = new MenuBox(1,600,600,48,464,226,48);

    public GamePanel() {
        this.setPreferredSize(new Dimension(global.getScreenWidth(), global.getScreenHeight()));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addMouseMotionListener(MH);
        this.addMouseListener(MH);
        this.addKeyListener(KH);
        this.setFocusable(true);
        menuBox.initItemSlots();
    }

    Thread gameThread;

    public void startGameThread() {

        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while(gameThread != null) {

            update();
            repaint();

            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


    public void update(){
        PlayerEntity.playerUpdate(KH,MH, WorldManager,global,menuBox);

        WorldManager.getItems().removeIf(itemEntity -> {
            itemEntity.updateItemEntity(WorldManager, PlayerEntity);
            return itemEntity.isRemove();
        });
    }
    WorldManager WorldManager = new WorldManager();


    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        requestFocus(true);

        g2.setColor(Color.CYAN);
        g2.fillRect(0,0,2000,2000);

        for (int row = PlayerEntity.shouldRenderOffsetOnX(PlayerEntity,global) - global.getRenderDistance(); row < global.getRenderDistance() + PlayerEntity.shouldRenderOffsetOnX(PlayerEntity,global) + 1; row++) {
            if (row <= WorldManager.getTiles().length-1 && row >= 0 ) {

                for (int col = PlayerEntity.shouldRenderOffsetOnY(PlayerEntity,global) - global.getRenderDistance(); col < global.getRenderDistance() + PlayerEntity.shouldRenderOffsetOnY(PlayerEntity,global) + 1; col++) {
                    if (col <= WorldManager.getTiles()[row].length-1 && col >= 0) {

                        g2.drawImage(TextureManager.getBlockTexture(WorldManager.getTiles()[row][col].getId()), WorldManager.getTiles()[row][col].getPosX() - PlayerEntity.getPosX() + global.getScreenWidth() /2 + PlayerEntity.getCameraOffset().getX(), WorldManager.getTiles()[row][col].getPosY() - PlayerEntity.getPosY() + global.getScreenHeight()/2 + PlayerEntity.getCameraOffset().getY(),global.getTileSize(),global.getTileSize(),null);


                    }

                }

            }
        }


        for(ItemEntity itemEntity : WorldManager.getItems()){
            g2.drawImage(TextureManager.getItemTexture(itemEntity.getItemId()), itemEntity.getPosX() - PlayerEntity.getPosX() + global.getScreenWidth() /2 + PlayerEntity.getCameraOffset().getX(), itemEntity.getPosY() - PlayerEntity.getPosY() + global.getScreenHeight()/2 + PlayerEntity.getCameraOffset().getY(),itemEntity.getSize(),itemEntity.getSize(),null);
        }

        g2.setColor(Color.GREEN);
        g2.fillRect(global.getScreenWidth() /2 + PlayerEntity.getCameraOffset().getX(), global.getScreenHeight()/2 + PlayerEntity.getCameraOffset().getY(), global.getTileSize(), global.getTileSize());

        if(!PlayerEntity.isClickOnMenu()) {
            g2.drawRect(PlayerEntity.getBlockAtAim().getX() * global.getTileSize() - PlayerEntity.getPosX() + global.getScreenWidth() / 2 + PlayerEntity.getCameraOffset().getX(), PlayerEntity.getBlockAtAim().getY() * global.getTileSize() - PlayerEntity.getPosY() + global.getScreenHeight() / 2 + PlayerEntity.getCameraOffset().getY(), global.getTileSize(), global.getTileSize());
        }

        g2.setColor(Color.black);

        if(PlayerEntity.isInventoryOpen()) {
            g.fillRect(menuBox.getScreenPosX(), menuBox.getScreenPosY(), menuBox.getComponentSizeX(), menuBox.getComponentSizeY());
            g.drawImage(TextureManager.getHudTexture(2),menuBox.getScreenPosX(),menuBox.getScreenPosY(),menuBox.getComponentSizeX(),menuBox.getComponentSizeY(), null);

            g2.setColor(Color.red);

            for (int i = 0; i < menuBox.getItemsSlots().length; i++) {
                for (int j = 0; j < menuBox.getItemsSlots()[i].length; j++) {

                    g.drawImage(TextureManager.getHudTexture(1),menuBox.getItemsSlots(i, j).getScreenPosX(), menuBox.getItemsSlots(i, j).getScreenPosY(), menuBox.getItemsSlots(i, j).getComponentSizeX(), menuBox.getItemsSlots(i, j).getComponentSizeX(),null);

                    //g.fillRect(menuBox.getItemsSlots(i, j).getScreenPosX(), menuBox.getItemsSlots(i, j).getScreenPosY(), menuBox.getItemsSlots(i, j).getComponentSizeX(), menuBox.getItemsSlots(i, j).getComponentSizeX());
                }

            }

            for (int i = 0; i < menuBox.getItemsSlots().length; i++) {
                for (int j = 0; j < menuBox.getItemsSlots()[i].length; j++) {
                    g.drawImage(TextureManager.getItemTexture(menuBox.getItemsSlots(i, j).getItemstack().getId()), menuBox.getItemsSlots(i, j).getScreenPosX(), menuBox.getItemsSlots(i, j).getScreenPosY(), menuBox.getItemsSlots(i, j).getComponentSizeX(), menuBox.getItemsSlots(i, j).getComponentSizeX(), null);
                    g.drawString("" + menuBox.getItemsSlots(i, j).getItemstack().getCount(), menuBox.getItemsSlots(i, j).getScreenPosX() + global.getTileSize(), menuBox.getItemsSlots(i, j).getScreenPosY() + global.getTileSize());
                }

            }

            if (PlayerEntity.getItemStackCursor().getId() != 0) {
                g.drawImage(TextureManager.getItemTexture(PlayerEntity.getItemStackCursor().getId()), PlayerEntity.getAimRelativeToScreenX(), PlayerEntity.getAimRelativeToScreenY(), 32, 32, null);
                g.drawString("" + PlayerEntity.getItemStackCursor().getCount(), PlayerEntity.getAimRelativeToScreenX() + global.getTileSize(), PlayerEntity.getAimRelativeToScreenY() + global.getTileSize());
            }
        }

        for (int i = 0; i < menuBox.getItemsSlots().length; i++){
            g.drawImage(TextureManager.getHudTexture(1),16 + i*64, 16,64,64,null);

            g.drawImage(TextureManager.getItemTexture(menuBox.getItemsSlots(i, 0).getItemstack().getId()),22 + i*64, 22,52,52,null);

        }

        g2.setColor(Color.RED);

        if(PlayerEntity.isDebug()) {
            g2.drawString("Player X: " + PlayerEntity.getPosX() + "Y: " + PlayerEntity.getPosY(), 0, 10);
            g2.drawString("Mouse X: " + PlayerEntity.getAimRelativeToWorldX() + "Y: " + PlayerEntity.getAimRelativeToWorldY(), 0, 25);

            g2.drawString("Speed X: " + PlayerEntity.getSpeedX() + "Y: " + PlayerEntity.getSpeedY(), 0, 40);
            g2.drawString("Acceleration X: " + PlayerEntity.getAccelerationX() + "Y: " + PlayerEntity.getAccelerationY(), 0, 55);
            g2.drawString("Colision: " + PlayerEntity.isCollision(), 0, 70);
            g2.drawString("MouseAtBlock: " + PlayerEntity.getBlockAtAim().toString(), 0, 85);
            g2.drawString("onAir: " + PlayerEntity.isOnGround(), 0, 100);
            g2.drawString("Out of bounds: " + PlayerEntity.isInside(), 0, 115);
            g2.drawString("Camera Offset X: " + PlayerEntity.getCameraOffset().getX() + "Y: " + PlayerEntity.getCameraOffset().getY(), 0, 130);
            g2.drawString("Mouse X: " + PlayerEntity.getAimRelativeToScreenX() + "Y: " + PlayerEntity.getAimRelativeToScreenY(), 0, 145);
        }


    }
}

