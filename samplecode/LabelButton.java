import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class LabelButton  extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;
  private final KeyHandler keyHandler;
  private final MouseHandler mouseHandler;
  private LabelCommand labelCommand;   // the label being typed, or null
  private final UndoManager undoManager;
  public LabelButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
    super("Label");
    setToolTipText("Click where the text goes, type it, then press Enter");
    this.undoManager = undoManager;
    addActionListener(this);
    view = jFrame;
    drawingPanel = jPanel;
    keyHandler = new KeyHandler();
    mouseHandler = new MouseHandler();
  }
  public void actionPerformed(ActionEvent event) {
    labelCommand = null;
    view.setCursor(new Cursor(Cursor.TEXT_CURSOR));
    drawingPanel.addMouseListener(mouseHandler);
  }

  // Finish the label being typed (if any). This is the ONLY place a label
  // is ended, so it goes onto the undo history exactly once.
  private void finishLabel() {
    if (labelCommand != null) {
      LabelCommand finished = labelCommand;
      labelCommand = null;
      undoManager.endCommand(finished);
    }
  }

  // Finish the current label and leave label mode.
  private void exitLabelMode() {
    finishLabel();
    drawingPanel.removeMouseListener(mouseHandler);
    drawingPanel.removeKeyListener(keyHandler);
    drawingPanel.removeFocusListener(keyHandler);
    view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
  }

  private class MouseHandler extends MouseAdapter {
    @Override
    public void mousePressed(MouseEvent event) {
      finishLabel();  // clicking a new spot finishes the previous label
      labelCommand = new LabelCommand(View.mapPoint(event.getPoint()));
      undoManager.beginCommand(labelCommand);
      drawingPanel.addKeyListener(keyHandler);
      drawingPanel.addFocusListener(keyHandler);
      drawingPanel.requestFocusInWindow();
    }
  }

  private class KeyHandler extends KeyAdapter implements FocusListener {
    @Override
    public void keyTyped(KeyEvent event) {
      char character = event.getKeyChar();
      if (labelCommand != null && character >= 32 && character <= 126) {
        labelCommand.addCharacter(character);
      }
    }
    @Override
    public void keyPressed(KeyEvent event) {
      if (event.getKeyCode() == KeyEvent.VK_ENTER) {
        exitLabelMode();
      } else if (event.getKeyCode() == KeyEvent.VK_BACK_SPACE && labelCommand != null) {
        labelCommand.removeCharacter();
      }
    }
    @Override
    public void focusGained(FocusEvent event) {
    }
    @Override
    public void focusLost(FocusEvent event) {
      exitLabelMode();  // e.g. the user clicked another tool's button
    }
  }
}
