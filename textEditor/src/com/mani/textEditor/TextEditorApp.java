package com.mani.textEditor;

import javax.swing.*;
import javax.swing.undo.UndoManager;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class TextEditorApp extends JFrame{

    private final JTextArea textArea;
    private final JMenu recentFilesMenu;
    private final FileManager fileManager;
    private final EditManager editManager;
    private final Formatter formatter;
    private final ThemeManager themeManager;
    private final WindowManager windowManager;
    final UndoManager undoManager;

    public TextEditorApp() {
        //set frame related functionalities
        super("Text Editor");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        undoManager = new UndoManager();
        textArea.getDocument().addUndoableEditListener(undoManager);
        recentFilesMenu = new JMenu("Recent Files");
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        //initialize managers
        fileManager = new FileManager(this, textArea, recentFilesMenu);
        editManager = new EditManager(this, textArea, undoManager);
        formatter = new Formatter(this, textArea);
        themeManager = new ThemeManager(textArea);
        windowManager = new WindowManager();

        //set up menus to frame
        setJMenuBar(createMenuBar());
    }


    /*
     * Method to handle all menus and its menu items in a top menu bar
     */
    private JMenuBar createMenuBar() {
        //menu bar and it's menus
        JMenuBar menuBar = new JMenuBar();

        //file menu and it's items
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(createItem("New", e -> textArea.setText("")), KeyEvent.VK_N);
        fileMenu.add(createItem("Open", e -> fileManager.openFile(this)), KeyEvent.VK_O);
        fileMenu.add(createItem("Save", e -> fileManager.saveFile(this)), KeyEvent.VK_S);
        fileMenu.add(createItem("Save As", e -> fileManager.saveAsFile(this)), KeyEvent.VK_S);
        fileMenu.add(createItem("Import", e -> fileManager.importFile(this)));
        fileMenu.add(createItem("Export", e -> fileManager.exportFile(this)));
        fileMenu.add(createItem("Print", e -> fileManager.printFile(this)));
        fileMenu.add(createItem("Exit", e -> System.exit(0)));
        fileMenu.add(recentFilesMenu);

        //edit menu and it's items
        JMenu editMenu = new JMenu("Edit");
        editMenu.add(createItem("Cut", e -> textArea.cut()), KeyEvent.VK_X);
        editMenu.add(createItem("Copy", e -> textArea.copy()), KeyEvent.VK_C);
        editMenu.add(createItem("Paste", e -> textArea.paste()), KeyEvent.VK_V);
        editMenu.add(createItem("Find/Replace",e -> editManager.openFindReplaceDialog()), KeyEvent.VK_F);
        editMenu.add(createItem("Undo", e -> editManager.doUndo()), KeyEvent.VK_Z);
        editMenu.add(createItem("Redo", e -> editManager.doRedo()), KeyEvent.VK_Y);
        editMenu.add(createItem("Zoom In", e -> editManager.zoomIn()), KeyEvent.VK_EQUALS);
        editMenu.add(createItem("Zoom Out", e -> editManager.zoomOut()), KeyEvent.VK_MINUS);
        editMenu.add(createItem("Reset Zoom", e -> editManager.resetZoom()), -1);

        //font menu and it's items
        JMenu fontMenu = new JMenu("Font");
        JMenu fontFamilyMenu = new JMenu("Font Family");
        GraphicsEnvironment gEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] fonts = gEnvironment.getAvailableFontFamilyNames();
        for(String fontFamily : fonts) {
           fontFamilyMenu.add(createItem(fontFamily, e -> formatter.setFontFamily(fontFamily)));
        }
        fontMenu.add(fontFamilyMenu);

        //sub-menu and it's items inside font menu for setting font style
        JMenu fontStyleMenu = new JMenu("Font Style");
        fontStyleMenu.add(createItem("Bold", e -> formatter.setFontStyle(Font.BOLD)));
        fontStyleMenu.add(createItem("Italic", e -> formatter.setFontStyle(Font.ITALIC)));
        fontStyleMenu.add(createItem("Plain", e -> formatter.setFontStyle(Font.PLAIN)));
        fontMenu.add(fontStyleMenu);

        //sub-menu and it's items inside font menu for setting font size
        JMenu fontSizeMenu = new JMenu("Font Size");
        for(int size : new int[]{12, 14, 16, 18, 20, 22, 24}) {
            fontSizeMenu.add(createItem(size + " pt", e -> formatter.setFontSize(size)));
        }
        fontMenu.add(fontSizeMenu);

        //sub-menu and it's items inside font menu for setting text color and background color
        fontMenu.add(createItem("Font color", e -> formatter.chooseFontColor()));
        fontMenu.add(createItem("Background", e -> formatter.chooseBackgroundColor()));

        //format menu and it's items
        JMenu formatMenu = new JMenu("Format");
        JCheckBoxMenuItem wordWrapItem = new JCheckBoxMenuItem("Word Wrap");
        wordWrapItem.addActionListener(e -> formatter.toggleWordWrap(wordWrapItem.isSelected()));
        formatMenu.add(wordWrapItem);

        //view menu and it's items
        JMenu viewMenu = new JMenu("View");
        viewMenu.add(createItem("Toggle Light/Dark", e -> themeManager.toggleTheme()));

        //window menu and it's items
        JMenu windowMenu = new JMenu("Window");
        windowMenu.add(createItem("Minimize", e -> windowManager.minimizeItem(this)));
        windowMenu.add(createItem("Maximize", e -> windowManager.maximizeItem(this)));
        windowMenu.add(createItem("Restore", e -> windowManager.restoreItem(this)));
        windowMenu.add(createItem("Hide", e -> windowManager.hideItem(this)));
        windowMenu.add(createItem("Show", e -> windowManager.showItem(this)));

        //setting all menus into a menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(fontMenu);
        menuBar.add(formatMenu);
        menuBar.add(viewMenu);
        menuBar.add(windowMenu);

        return menuBar;
    }

    //handling and setting all menu item names and it's actions
    private JMenuItem createItem(String title, ActionListener listener) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(listener);
        return item;
    }

    //main method starting point of the application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TextEditorApp editorApp = new TextEditorApp();
            editorApp.setVisible(true);
        });
    }
}
