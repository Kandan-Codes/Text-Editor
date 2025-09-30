package com.mani.textEditor;

import javax.swing.*;
import java.awt.print.PrinterException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final JFrame parent;
    private final JMenu recentFilesMenu;
    private final JTextArea textArea;
    private final JFileChooser fileChooser;
    private final List<String> recentFiles;

    //constructor
    public FileManager(JFrame parent, JTextArea textArea, JMenu recentFilesMenu) {
        this.parent = parent;
        this.textArea = textArea;
        this.recentFilesMenu = recentFilesMenu;
        this.fileChooser = new JFileChooser();
        this.recentFiles = new ArrayList<>();
    }

    //method to handle opening an existing file with help of open dialog box in a file chooser class
    public void openFile(JFrame parent) {
        if (fileChooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            loadFileContent(parent, file);
            addRecentFile(file.getAbsolutePath());
        }
    }

    //method to handle save a file
    public void saveFile(JFrame parent) {
        saveAsFile(parent);
    }

    //method to handle save a current file with help of save dialog box in a file chooser class.
    public void saveAsFile(JFrame parent) {
        if (fileChooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter bWriter = new BufferedWriter(new FileWriter(file))) {
                bWriter.write(textArea.getText());
                addRecentFile(file.getAbsolutePath());
            } catch (IOException ioe) {
                showError(parent, "Error saving file: " + ioe.getMessage());
            }
        }
    }

    //method to handle import a file to current file
    public void importFile(JFrame parent) {
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text or CSV files", "txt", "csv"));
        if (fileChooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) {
            loadFileContent(parent, fileChooser.getSelectedFile());
        }
    }

    //method to export a particular file to some destination file
    public void exportFile(JFrame parent) {
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("HTML files", "html"));
        if (fileChooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            try (BufferedWriter bWriter = new BufferedWriter(new FileWriter(fileChooser.getSelectedFile()))) {
                bWriter.write("<!DOCTYPE html><html><head><title> Document </title></head><body><pre>" + textArea.getText() + " </pre></body><html>");
            } catch (IOException ioe) {
                showError(parent, "Error failed: " + ioe.getMessage());
            }
        }
    }

    //method to handle print a  file with help of printer
    public void printFile(JFrame parent) {
        try {
            boolean complete = textArea.print();
            if (complete) {
                JOptionPane.showMessageDialog(parent, "Printing complete", "Print", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(parent, "Printing cancelled", "Print", JOptionPane.WARNING_MESSAGE);
            }
        } catch (PrinterException pe) {
            showError(parent, "Print failed: " + pe.getMessage());
        }
    }

    //method to display a particular file content to a current file
    public void loadFileContent(JFrame parent, File file) {
        try (BufferedReader bReader = new BufferedReader(new FileReader(file))) {
            textArea.setText("");
            String line;
            while ((line = bReader.readLine()) != null) {
                textArea.append(line + "\n");
            }
        } catch (IOException ioe) {
            showError(parent, "Load failed: " + ioe.getMessage());
        }
    }

    //helping method for viewing recent files
    public void addRecentFile(String path) {
        recentFiles.remove(path);
        recentFiles.addFirst(path);
        if (recentFiles.size() > 5) {
            recentFiles.remove(5);
        }
        updateRecentFilesMenu();
    }

    //helping method for viewing recent files
    private void updateRecentFilesMenu() {
        recentFilesMenu.removeAll();
        for (String path : recentFiles) {
            JMenuItem menuItem = new JMenuItem(path);
            menuItem.addActionListener(e -> openRecentFile(path));
            recentFilesMenu.add(menuItem);
        }
    }

    //method to handle and view recently opened files
    private void openRecentFile(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            loadFileContent(parent, file);
        } else {
            showError(parent, "File not found: " + filePath);
        }
    }

    //method to show an error dialog box if something goes wrong
    private void showError(JFrame parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

}