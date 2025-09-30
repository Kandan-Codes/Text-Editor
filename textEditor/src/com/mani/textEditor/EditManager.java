package com.mani.textEditor;

import javax.swing.*;
import javax.swing.undo.UndoManager;
import java.awt.*;

public class EditManager {

    private final JFrame parent;
    private final JTextArea textArea;
    private final UndoManager undoManager;

    //constructor
    public EditManager(JFrame parent, JTextArea textArea, UndoManager undoManager) {
        this.parent = parent;
        this.textArea = textArea;
        this.undoManager = undoManager;
    }

    //method to handle find and replace words with help of dialog box
    public void openFindReplaceDialog() {
        JDialog dialog = new JDialog(parent, "Find/Replace", false);
        dialog.setLayout(new GridLayout(2, 2, 5, 5));

        JTextField findField = new JTextField();
        JTextField replaceField = new JTextField();

        JButton findNextBtn = new JButton("Find Next");
        JButton replaceBtn = new JButton("Replace");
        JButton replaceAllBtn = new JButton("Replace All");
        JButton closeBtn = new JButton("Close");

        dialog.add(new Label("Find: "));
        dialog.add(findField);
        dialog.add(new Label("Replace: "));
        dialog.add(replaceField);
        dialog.add(findNextBtn);
        dialog.add(replaceBtn);
        dialog.add(replaceAllBtn);
        dialog.add(closeBtn);

        dialog.setSize(500, 250);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);

        final int[] lastIndex = {0};

        //Action that find a specific word in a text area
        findNextBtn.addActionListener(e -> {
            String text = textArea.getText();
            String find = findField.getText();

            if(find.isEmpty()) return;

            int index = text.indexOf(find, lastIndex[0]);
            if(index != -1) {
                textArea.requestFocus();
                textArea.select(index, index + find.length());
                lastIndex[0] = index + find.length();
            } else {
                JOptionPane.showMessageDialog(parent, "Text not found. Restarting search.");
                lastIndex[0] = 0;
            }
        });

        //Action that going to replace a selected texts in a text area
        replaceBtn.addActionListener(e -> {
            if(textArea.getSelectedText() != null && textArea.getSelectedText().equals(findField.getText())) {
                textArea.replaceSelection(replaceField.getText());
            }
        });

        //Action and going to replace all specified word with replace word
        replaceAllBtn.addActionListener(e -> {
            String text = textArea.getText();
            String find = findField.getText();
            String replace = replaceField.getText();
            if(!find.isEmpty()) {
                textArea.setText(text.replace(find, replace));
            }
        });

        //close the find and replace dialog box
        closeBtn.addActionListener(e -> dialog.dispose());
    }

    //method to handle undo mechanism
    public void doUndo() {
        if(undoManager.canUndo()) {
            undoManager.undo();
        } else {
            JOptionPane.showMessageDialog(parent, "Nothing to undo");
        }
    }

    //method to handle redo mechanism
    public void doRedo() {
        if(undoManager.canRedo()) {
            undoManager.redo();
        } else {
            JOptionPane.showMessageDialog(parent, "Nothing to redo");
        }
    }

    //method to apply zoom in functionality
    public void zoomIn() {
        int currentFontSize = textArea.getFont().getSize();
        applyZoom(currentFontSize + 2);
    }

    //method to apply zoom out functionality
    public void zoomOut() {
        int currentFontSize = textArea.getFont().getSize();
        currentFontSize = Math.max(8, currentFontSize - 2);
        applyZoom(currentFontSize);
    }

    //method to handle and reset the zooming functionality
    public void resetZoom() {
        applyZoom(14);
    }

    //helping method to help for applying zooming mechanism
    private void applyZoom(int applyFontSize) {
        Font font = textArea.getFont();
        textArea.setFont(new Font(font.getFamily(), font.getStyle(), applyFontSize));
    }
}
