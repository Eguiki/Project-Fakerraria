package Game;

import GlobalVariables.globalVariables;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Run on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {

            globalVariables g = new globalVariables();

            int frameWidth = g.getScreenWidth();
            int frameHeight = g.getScreenHeight();

            JFrame frame = new JFrame("Fakerraria");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(true);

            GamePanel p = new GamePanel();
            frame.add(p);

            frame.pack(); // Optional - if GamePanel has preferred size
            frame.setSize(frameWidth, frameHeight);
            frame.setLocationRelativeTo(null);

            frame.setFocusable(true);
            frame.setVisible(true);

            p.startGameThread();



        });
    }
}