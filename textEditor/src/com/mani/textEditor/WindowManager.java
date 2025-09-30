package com.mani.textEditor;

import javax.swing.*;
import java.awt.*;

/*
 * Class to handle all window related functionalities
 * Supported Functionalities: Minimize, Maximize, Restore, Hide and Show.
 */
public class WindowManager {

    //method to minimize the window
    public void minimizeItem(JFrame parent) {
        parent.setState(Frame.ICONIFIED);
    }

    //method to maximize the window
    public void maximizeItem(JFrame parent) {
        parent.setExtendedState(Frame.MAXIMIZED_BOTH);
    }

    //method to restore the window in its normal position
    public void restoreItem(JFrame parent) {
        parent.setExtendedState(Frame.NORMAL);
    }

    //method to hide the window
    public void hideItem(JFrame parent) {
        parent.setVisible(false);
    }

    //method to handle show the window
    public void showItem(JFrame parent) {
        parent.setVisible(true);
    }
}
