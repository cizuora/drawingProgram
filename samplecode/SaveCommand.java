public class SaveCommand extends Command {
  private final String fileName;
  public SaveCommand(String fileName) {
    this.fileName = fileName;
  }
  @Override
  public void execute() {
    model.save(fileName);
  }
  @Override
  public  boolean undo() {
    return false;
  }
  @Override
  public  boolean redo() {
    return false;
  }
  // Saving can't be undone, so it is never put on the undo history;
  // otherwise it would sit on top and block every earlier undo.
  @Override
  public boolean end() {
    return false;
  }
}
