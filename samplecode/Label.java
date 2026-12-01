import java.awt.*;
public class Label extends Item {
  // Same ID the class had before 'editing' was added, so drawings saved
  // earlier still open (they load with editing = false: no "_" cursor).
  private static final long serialVersionUID = -5256326205515304865L;
  private Point startingPoint;
  private String text = "";
  private boolean editing = true;   // true while the user is still typing
  public Label(Point point) {
    startingPoint = point;
  }
  public void addCharacter(char character) {
    text += character;
  }
  public void removeCharacter() {
    if (text.length() > 0) {
      text = text.substring(0, text.length() - 1);
    }
  }
  public boolean includes(Point point) {
    return distance(point, startingPoint) < 10.0;
  }
  public void stopEditing() {
    editing = false;
  }
 public void render(UIContext uiContext) {
   // Show a "_" typing cursor only while the label is being typed.
   uiContext.drawLabel(editing ? text + "_" : text, startingPoint);
  }
  public void translate(int dx, int dy) {
    startingPoint = new Point(startingPoint.x + dx, startingPoint.y + dy);
  }
  public String getText() {
    return text;
  }
  public Point getStartingPoint() {
    return startingPoint;
  }
}
