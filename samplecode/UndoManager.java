import java.util.*;
public class UndoManager {
  private static Model model;
  private final Stack history;
  private final Stack redoStack;
  private Command currentCommand;
  public UndoManager() {
    history = new Stack();
    redoStack = new Stack();
  }
  public static void setModel(Model model) {
    UndoManager.model = model;
  }
  public void beginCommand(Command command) {
    if (currentCommand != null) {
      if (currentCommand.end()) {
        history.push(currentCommand);
      }
    }
    currentCommand = command;
    redoStack.clear();
    command.execute();
  }
  public void endCommand(Command command) {
    // end() returning false means "discard me": don't put it on the history.
    if (command.end()) {
      history.push(command);
    }
    currentCommand = null;
    model.setChanged();
  }
  
  public void cancelCommand() {
    currentCommand = null;
    model.setChanged();
  }
  
  // Forget all undo/redo history (used after opening a different drawing,
  // whose items the old commands no longer refer to).
  public void clearHistory() {
    history.clear();
    redoStack.clear();
  }

  public void undo() {
    if (!(history.empty())) {
      Command command = (Command) (history.peek());
      if (command.undo()) {
        history.pop();
        redoStack.push(command);
      }
    }
  }
  public void redo() {
    if (!(redoStack.empty())) {
      Command command = (Command)(redoStack.peek());
      if (command.redo()) {
        redoStack.pop();
        history.push(command);
      }
    }
  }
}