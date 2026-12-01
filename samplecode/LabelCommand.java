import java.awt.*;
import java.text.*;
public class LabelCommand extends Command {
  private Label label;
  public LabelCommand(Point point) {
    label = new Label(point);
  }
  public void addCharacter(char character) {
    label.addCharacter(character);
    model.setChanged();
  }
  public void removeCharacter() {
    label.removeCharacter();
    model.setChanged();
  }
  public void execute() {
    model.addItem(label);
  }
  public boolean undo() {
    model.removeItem(label);
    return true;
  }
  public boolean redo() {
    execute();
    return true;
  }
  // Typing is over: hide the "_" cursor. A label with no text is discarded
  // (removed from the drawing and kept off the undo history).
  @Override
  public boolean end() {
    label.stopEditing();
    if (label.getText().length() == 0) {
      undo();
      return false;
    }
    return true;
  }
}
