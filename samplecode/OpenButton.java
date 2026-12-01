import java.awt.event.*;
import javax.swing.*;
public class OpenButton  extends JButton implements ActionListener {
  protected final View view;
  private final UndoManager undoManager;
  public OpenButton(UndoManager undoManager, View jFrame) {
    super("Open");
    setToolTipText("Open a saved drawing from a file");
    this.undoManager = undoManager;
    addActionListener(this);
    this.view = jFrame;
  }
  @Override
  public void actionPerformed(ActionEvent e){
    String string = JOptionPane.showInputDialog(view, "Please type new file name");
    if (string == null || string.trim().isEmpty()) {
      return;  // dialog cancelled or left blank: nothing to open
    }
    OpenCommand command = new OpenCommand(string);
    view.setFileName(string);
    undoManager.beginCommand(command);
    undoManager.endCommand(command);
  }
}
