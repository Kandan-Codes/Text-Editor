package com.mani.textEditor;

import javax.swing.*;
import java.awt.*;

public class ThemeManager {
    private final JTextArea textArea;
    private boolean darkMode = false;

    //constructor
    public ThemeManager(JTextArea textArea) {
        this.textArea = textArea;
    }

    //method to apply theme(light/dark) to a current working file
    public void toggleTheme() {
        //light theme
        if(this.darkMode) {
            textArea.setBackground(Color.WHITE);
            textArea.setForeground(Color.BLACK);
            this.darkMode = false;
        } else {
            //dark theme
            textArea.setBackground(Color.BLACK);
            textArea.setForeground(Color.WHITE);
            this.darkMode = true;
        }
    }
}
