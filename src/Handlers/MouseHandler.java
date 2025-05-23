package Handlers;

import java.awt.event.*;
import GlobalVariables.globalVariables;

public class MouseHandler implements MouseMotionListener,MouseListener {
    public int mouseX, mouseY; // Posição do mouse
    public volatile boolean mousePressedL,mousePressedR,mouseClickedL,mouseClickedR;
    globalVariables g = new globalVariables();

    //adds and offset based on the screen size;
    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();// - g.getScreenWidth()/2;
        mouseY = e.getY();// - g.getScreenHeight()/2;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mouseX = e.getX();// - g.getScreenWidth()/2;
        mouseY = e.getY();// - g.getScreenHeight()/2;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1){
            mousePressedL = true;
            mouseClickedL = true;
        } else if (e.getButton() == MouseEvent.BUTTON3){
            mousePressedR = true;
            mouseClickedR = true;
        }


    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1){
            mousePressedL = false;
        } else if (e.getButton() == MouseEvent.BUTTON3){
            mousePressedR = false;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    public void resetMouseButtons(){

    }

    public void resetMouse(){
        mouseClickedL = false;
        mouseClickedR = true;
    }

    public boolean isMouseClickedL() {
        return mouseClickedL;
    }

    public boolean isMouseClickedR() {
        return mouseClickedR;
    }

    public int getMouseY() {
        return mouseY;
    }

    public int getMouseX() {
        return mouseX;
    }

    public boolean isMousePressedL() {
        return mousePressedL;
    }

    public boolean isMousePressedR() {
        return mousePressedR;
    }
}