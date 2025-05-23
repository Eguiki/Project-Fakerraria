package Handlers;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    public boolean upPress,downPress,rightPress,leftPress,debug,invetory;
    int lastNumpressed = 0;

    public int getLastNumpressed() {
        return lastNumpressed;
    }

    public boolean isInvetory() {
        return invetory;
    }

    public void setInvetory(boolean invetory) {
        this.invetory = invetory;
    }

    public boolean isUpPress() {
        return upPress;
    }

    public void setUpPress(boolean upPress) {
        this.upPress = upPress;
    }

    public boolean isDownPress() {
        return downPress;
    }

    public void setDownPress(boolean downPress) {
        this.downPress = downPress;
    }

    public boolean isRightPress() {
        return rightPress;
    }

    public void setRightPress(boolean rightPress) {
        this.rightPress = rightPress;
    }

    public boolean isDebug() {
        return debug;
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }

    public boolean isLeftPress() {
        return leftPress;
    }

    public void setLeftPress(boolean leftPress) {
        this.leftPress = leftPress;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPress = true;
        }


        if(code == KeyEvent.VK_S){
            downPress = true;
        }


        if(code == KeyEvent.VK_A){
            leftPress = true;
        }


        if(code == KeyEvent.VK_D){
            rightPress = true;
        }

        if(code == KeyEvent.VK_ESCAPE){
            System.exit(0);
        }

        if (code == KeyEvent.VK_F1 && !debug){
            debug = true;
        } else if (code == KeyEvent.VK_F1){
            debug = false;
        }

        if (code == KeyEvent.VK_E && !invetory){
            invetory = true;
        } else if (code == KeyEvent.VK_E){
            invetory = false;
        }



        if (code == KeyEvent.VK_1){
            lastNumpressed = 0;
        }

        if (code == KeyEvent.VK_2){
            lastNumpressed = 1;
        }

        if (code == KeyEvent.VK_3){
            lastNumpressed = 2;
        }

        if (code == KeyEvent.VK_4){
            lastNumpressed = 3;
        }

        if (code == KeyEvent.VK_5){
            lastNumpressed = 4;
        }

        if (code == KeyEvent.VK_6){
            lastNumpressed = 5;
        }

        if (code == KeyEvent.VK_7){
            lastNumpressed = 6;
        }

        if (code == KeyEvent.VK_8){
            lastNumpressed = 7;
        }

        if (code == KeyEvent.VK_9){
            lastNumpressed = 8;
        }



    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPress = false;
        }


        if(code == KeyEvent.VK_S){
            downPress = false;
        }


        if(code == KeyEvent.VK_A){
            leftPress = false;
        }


        if(code == KeyEvent.VK_D){
            rightPress = false;
        }

    }

}
