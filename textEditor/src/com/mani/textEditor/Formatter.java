package com.mani.textEditor;

import javax.swing.*;
import java.awt.*;

public class Formatter {
    private final JFrame parent;
    private final JTextArea textArea;
    boolean isWordWrapEnabled = false;

    //constructor
    public Formatter(JFrame parent, JTextArea textArea) {
        this.parent = parent;
        this.textArea = textArea;
    }

    //method to set a selected font family to current working file
    public void setFontFamily(String fontFamily) {
        Font current = textArea.getFont();
        textArea.setFont(new Font(fontFamily, current.getStyle(), current.getSize()));
    }

    //method to set a selected font style to current working file
    public void setFontStyle(int style) {
        Font current = textArea.getFont();
        textArea.setFont(new Font(current.getName(), style, current.getSize()));
    }

    //method to set a selected font size to current working file
    public void setFontSize(int size) {
        Font current = textArea.getFont();
        textArea.setFont(new Font(current.getName(), current.getStyle(), size));
    }

    //method to apply a font color to a current working file
    public void chooseFontColor() {
        Color selectedColor = JColorChooser.showDialog(parent, "Choose Font Color", textArea.getForeground());
        if(selectedColor != null) {
            textArea.setForeground(selectedColor);
        }
    }

    //method to apply background color to current working file
    public void chooseBackgroundColor() {
        Color selectedColor = JColorChooser.showDialog(parent, "Choose Background Color", textArea.getBackground());
        if(selectedColor != null) {
            textArea.setBackground(selectedColor);
        }
    }

    //method to enable word wrap functionality
    public void toggleWordWrap(boolean enable) {
        isWordWrapEnabled = enable;
        textArea.setLineWrap(enable);
        textArea.setWrapStyleWord(enable);
    }
}
