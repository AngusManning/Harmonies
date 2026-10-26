package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.transform.Affine;
import javafx.scene.transform.Rotate;
import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.hexgrid.HexGridIterator;

import java.util.Random;

public class BoardView extends Canvas {
    private HexGrid<Space> board;
    private BoardClickHandler boardClickHandler;
    private double scale;
    private Point2D origin = new Point2D(0,0);
    private Paint backgroundFill;

    public BoardView(@NamedArg("scale") double scale) {
        this.scale = scale;
        board = null;
        boardClickHandler = null;
        origin = new Point2D(0,0);
        backgroundFill = null;
        addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            if (boardClickHandler != null) {
                HexCoord coord = HexCoord.fromCartesian(new Point2D(e.getX() - origin.getX(), e.getY() - origin.getY()).multiply(1 / scale).add(-0.5, -0.5));
                if (board.isInGrid(coord)) {
                    System.out.println("Board clicked at " + coord);
                    boardClickHandler.handleClick(coord);
                }
            }
        });
    }

    public BoardView(double scale, HexGrid<Space> board) {
        this(scale);
        this.board = board;
    }

    public void redraw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.setFont(new Font("Comic Sans MS", 20));
        HexGridIterator<Space> iterator = board.iterator();
        while (iterator.hasNext()) {
            HexCoord coord = iterator.nextCoord();
            Space space = board.getCell(coord);
            Point2D spaceLoc = coord.toCartesian();
            spaceLoc = spaceLoc.multiply(scale);
            spaceLoc = spaceLoc.add(origin);
            if (backgroundFill != null) {
                gc.setFill(backgroundFill);
                gc.fillOval(spaceLoc.getX(), spaceLoc.getY(), scale, scale);
            }
            if (!space.isEmpty()) {
                SpaceContents contents = space.getContents();
                gc.save();
                gc.setTransform(new Affine(new Rotate(getPseudoRandomAngle(spaceLoc), spaceLoc.getX() + scale * 0.5, spaceLoc.getY() + scale * 0.5)));
//                gc.drawImage(TileGraphics.getImage(contents.getType()), spaceLoc.getX() + scale * 0.1, spaceLoc.getY() + scale * 0.1, scale * 0.8, scale * 0.8);
                gc.setFill(TileGraphics.getColor(contents.getType()));
                gc.fillOval(spaceLoc.getX() + scale * 0.1, spaceLoc.getY() + scale * 0.1, scale * 0.8, scale * 0.8);
                gc.restore();
                if (space.hasCube()) {
                    gc.setFill(Color.BROWN);
                    gc.fillRect(spaceLoc.getX() + scale * 0.3, spaceLoc.getY() + scale * 0.3, scale * 0.4, scale * 0.4);
                }
                gc.setFill(Color.BLACK);
                gc.fillText(Integer.toString(contents.getHeight()), spaceLoc.getX() + scale * 0.4, spaceLoc.getY() + scale * 0.6);
            }
        }
    }

    public double getScale() {
        return scale;
    }

    public void setScale(double scale) {
        this.scale = scale;
    }

    public void setBoard(HexGrid<Space> board) {
        this.board = board;
    }

    public void setBoardClickHandler(BoardClickHandler handler) {
        boardClickHandler = handler;
    }

    public void setOrigin(Point2D origin) {
        this.origin = origin;
    }

    public void setBackgroundFill(Paint backgroundFill) {
        this.backgroundFill = backgroundFill;
    }

    private double getPseudoRandomAngle(Point2D location) {
        Random random = new Random(Double.doubleToLongBits(Math.pow(2, location.getX() % 23) + Math.pow(3, location.getY() % 17)));
        random.nextInt();
        random.nextInt();
        return ((double) random.nextInt() / Integer.MAX_VALUE) * 180;
    }
}
