import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PolygonButton extends JButton implements ActionListener {
    protected JPanel drawingPanel;
    protected View view;
    private MouseHandler mouseHandler;
    private PolygonCommand polygonCommand;
    private UndoManager undoManager;

    public PolygonButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
        super("Polygon");
        setToolTipText("Left-click each corner; right-click to finish");
        this.undoManager = undoManager;
        addActionListener(this);
        view = jFrame;
        drawingPanel = jPanel;
        mouseHandler = new MouseHandler();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        polygonCommand = null;  // forget any polygon abandoned halfway
        view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));
        // Change cursor when button is clicked
        drawingPanel.addMouseListener(mouseHandler);
        drawingPanel.addMouseMotionListener(mouseHandler);
        // Start listening for mouseclicks on the drawing panel
    }

    private class MouseHandler extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent event) {
        int button = event.getButton();
        if (button == MouseEvent.BUTTON3) {
            // Right click to finish the polygon
            if (polygonCommand != null) {
                drawingPanel.removeMouseListener(this);
                drawingPanel.removeMouseMotionListener(this);
                view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                undoManager.endCommand(polygonCommand);
                polygonCommand = null; // Reset for next polygon
            }
        } else if (button == MouseEvent.BUTTON1) {
            Point point = View.mapPoint(event.getPoint());
            if (polygonCommand == null) {
                polygonCommand = new PolygonCommand(point);
                undoManager.beginCommand(polygonCommand);
            } else {
                polygonCommand.addPoint(point);
            }
        }
        // Any other button is ignored
    }
}
}