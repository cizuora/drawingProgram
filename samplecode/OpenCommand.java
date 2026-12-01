public class OpenCommand extends Command {
  private String fileName;
  public OpenCommand(String fileName) {
    this.fileName = fileName;
  }
  @Override
  public void execute() {
    model.retrieve(fileName);
    // The old commands refer to items from the previous drawing.
    manager.clearHistory();
  }
  @Override
  public  boolean undo() {
    return false;
  }
  @Override
  public  boolean redo() {
    return false;
  }
  // Opening can't be undone, so it is never put on the undo history.
  @Override
  public boolean end() {
    return false;
  }
}
