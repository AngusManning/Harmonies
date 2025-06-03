package manning.angus.harmonies.view;

import javafx.beans.NamedArg;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.transform.Affine;
import javafx.scene.transform.Translate;
import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.Board;
import manning.angus.harmonies.gamelogic.Space;
import manning.angus.harmonies.gamelogic.SpaceContents;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import manning.angus.harmonies.gamelogic.hexgrid.HexGrid;
import manning.angus.harmonies.gamelogic.hexgrid.HexGridIterator;

public class BoardView extends Canvas {
    private HexGrid<Space> board;
    private BoardClickHandler boardClickHandler;
    private double scale;

    public BoardView(@NamedArg("scale") double scale) {
        this.scale = scale;
        board = null;
        boardClickHandler = null;
        addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            if (boardClickHandler != null) {
                HexCoord coord = HexCoord.fromCartesian(new Point2D(e.getX(), e.getY()).multiply(1 / scale).add(-0.5, -0.5));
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
            Pair<HexCoord, Space> space = iterator.nextKV();
            if (!space.getValue().isEmpty()) {
                SpaceContents contents = space.getValue().getContents();
                Point2D spaceLoc = space.getKey().toCartesian();
                spaceLoc = spaceLoc.multiply(scale);
                gc.setFill(TilePaints.getPaint(contents.getType()));
                gc.fillOval(spaceLoc.getX() + scale * 0.1, spaceLoc.getY() + scale * 0.1, scale * 0.8, scale * 0.8);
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
}
