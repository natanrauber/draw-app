package gui;

import javax.swing.JPanel;

import models.Circle;
import models.Line;
import models.Point;
import models.Quadrilateral;
import models.Rectangle;
import models.Triangle;

import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import java.util.List;

public class Panel extends JPanel {

    private int typeController = 0;
    public int stateController = 0;

    /// shape currently being drawn (reset to an off-screen dummy once finished)
    private Line line = new Line(new Point(-10, -10), new Point(-10, -10));
    private Circle circ = new Circle(new Point(-10, -10), new Point(-10, -10));
    private Rectangle rect = new Rectangle(new Point(-10, -10), new Point(-10, -10));
    private Triangle triang = new Triangle(new Point(-10, -10), new Point(-10, -10), new Point(-10, -10));
    private Quadrilateral quadri = new Quadrilateral(new Point(-10, -10), new Point(-10, -10), new Point(-10, -10),
            new Point(-10, -10));

    /// every finished shape, kept so earlier shapes stay on the canvas
    private final List<Point> points = new ArrayList<>();
    private final List<Line> lines = new ArrayList<>();
    private final List<Circle> circles = new ArrayList<>();
    private final List<Rectangle> rectangles = new ArrayList<>();
    private final List<Triangle> triangles = new ArrayList<>();
    private final List<Quadrilateral> quadrilaterals = new ArrayList<>();

    public void selectType(int type) {
        this.typeController = type;
    }

    /// create panel
    public Panel() {

        /// mouse event listener - click
        addMouseListener(new MouseAdapter() {
            /// mouse clicked
            @Override
            public void mouseClicked(MouseEvent e) {
                if (typeController == 0) {
                    points.add(new Point(e.getX(), e.getY()));
                } else if (typeController == 1) {
                    if (stateController == 0) {
                        line.a = new Point(e.getX(), e.getY());
                        line.b = new Point(e.getX(), e.getY());
                        stateController++;
                    } else {
                        line.b = new Point(e.getX(), e.getY());
                        stateController++;
                        lines.add(new Line(line.a, line.b));
                        line = new Line(new Point(-10, -10), new Point(-10, -10));
                        stateController = 0;
                    }
                } else if (typeController == 3) {
                    if (stateController == 0) {
                        rect.a = new Point(e.getX(), e.getY());
                        rect.b = new Point(e.getX(), e.getY());
                        stateController++;
                    } else {
                        rect.b = new Point(e.getX(), e.getY());
                        stateController++;
                        rectangles.add(new Rectangle(rect.a, rect.b));
                        rect = new Rectangle(new Point(-10, -10), new Point(-10, -10));
                        stateController = 0;
                    }
                } else if (typeController == 4) {
                    if (stateController == 0) {
                        triang.a = new Point(e.getX(), e.getY());
                        triang.b = new Point(e.getX(), e.getY());
                        triang.c = new Point(e.getX(), e.getY());
                        stateController++;
                    } else if (stateController == 1) {
                        triang.b = new Point(e.getX(), e.getY());
                        stateController++;

                    } else if (stateController == 2) {
                        triang.c = new Point(e.getX(), e.getY());
                        stateController++;
                        triangles.add(new Triangle(triang.a, triang.b, triang.c));
                        triang = new Triangle(new Point(-10, -10), new Point(-10, -10), new Point(-10, -10));
                        stateController = 0;
                    }
                } else if (typeController == 5) {
                    if (stateController == 0) {
                        quadri.a = new Point(e.getX(), e.getY());
                        quadri.b = new Point(e.getX(), e.getY());
                        quadri.c = new Point(e.getX(), e.getY());
                        quadri.d = new Point(e.getX(), e.getY());
                        stateController++;
                    } else if (stateController == 1) {
                        quadri.b = new Point(e.getX(), e.getY());
                        stateController++;
                    } else if (stateController == 2) {
                        quadri.c = new Point(e.getX(), e.getY());
                        stateController++;
                    } else {
                        quadri.d = new Point(e.getX(), e.getY());
                        stateController++;
                        quadrilaterals.add(new Quadrilateral(quadri.a, quadri.b, quadri.c, quadri.d));
                        quadri = new Quadrilateral(new Point(-10, -10), new Point(-10, -10), new Point(-10, -10),
                                new Point(-10, -10));
                        stateController = 0;
                    }
                }
                repaint();
            }

            /// mouse pressed
            @Override
            public void mousePressed(MouseEvent e) {
                if (typeController == 2) {
                    circ.a = new Point(e.getX(), e.getY());
                    circ.radius = 0;
                }
                repaint();
            }

            /// mouse released
            @Override
            public void mouseReleased(MouseEvent e) {
                if (typeController == 2) {
                    circ.radius = circ.a.distance(e.getX(), e.getY());
                    Circle finished = new Circle(circ.a, circ.b);
                    finished.radius = circ.radius;
                    circles.add(finished);
                    circ = new Circle(new Point(-10, -10), new Point(-10, -10));
                    circ.radius = 0;
                }
                repaint();
            }
        });

        /// mouse event listener - motion
        addMouseMotionListener(new MouseMotionAdapter() {
            /// mouse dragged
            @Override
            public void mouseDragged(MouseEvent e) {
                if (typeController == 2) {
                    circ.radius = circ.a.distance(e.getX(), e.getY());
                }
                repaint();
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                if (typeController == 1 && stateController == 1) {
                    line.b = new Point(e.getX(), e.getY());
                } else if (typeController == 3) {
                    if (stateController == 1) {
                        rect.b = new Point(e.getX(), e.getY());
                    }
                } else if (typeController == 4) {
                    if (stateController == 1) {
                        triang.b = new Point(e.getX(), e.getY());
                    } else if (stateController == 2) {
                        triang.c = new Point(e.getX(), e.getY());
                    }
                } else if (typeController == 5) {
                    if (stateController == 1) {
                        quadri.b = new Point(e.getX(), e.getY());
                    } else if (stateController == 2) {
                        quadri.c = new Point(e.getX(), e.getY());
                    } else if (stateController == 3) {
                        quadri.d = new Point(e.getX(), e.getY());
                    }
                }
                repaint();
            }
        });
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        /// paint points
        for (Point p : points) {
            g.fillOval((int) p.x - 1, (int) p.y - 1, 3, 3);
        }

        /// paint lines
        for (Line l : lines) {
            g.drawLine((int) l.a.x, (int) l.a.y, (int) l.b.x, (int) l.b.y);
        }
        g.drawLine((int) line.a.x, (int) line.a.y, (int) line.b.x, (int) line.b.y);

        /// paint circles
        for (Circle c : circles) {
            g.drawOval((int) (c.a.x - c.radius), (int) (c.a.y - c.radius), (int) (c.radius * 2),
                    (int) (c.radius * 2));
        }
        g.drawOval((int) (circ.a.x - circ.radius), (int) (circ.a.y - circ.radius), (int) (circ.radius * 2),
                (int) (circ.radius * 2));

        /// paint rectangles
        for (Rectangle r : rectangles) {
            g.drawRect((int) r.a.x, (int) r.a.y, (int) (r.b.x - r.a.x), (int) (r.b.y - r.a.y));
        }
        g.drawRect((int) rect.a.x, (int) rect.a.y, (int) (rect.b.x - rect.a.x), (int) (rect.b.y - rect.a.y));

        /// paint triangles
        for (Triangle t : triangles) {
            g.drawPolygon(new int[] { (int) t.a.x, (int) t.b.x, (int) t.c.x },
                    new int[] { (int) t.a.y, (int) t.b.y, (int) t.c.y }, 3);
        }
        g.drawPolygon(new int[] { (int) triang.a.x, (int) triang.b.x, (int) triang.c.x },
                new int[] { (int) triang.a.y, (int) triang.b.y, (int) triang.c.y }, 3);

        /// paint quadrilaterals
        for (Quadrilateral q : quadrilaterals) {
            g.drawPolygon(new int[] { (int) q.a.x, (int) q.b.x, (int) q.c.x, (int) q.d.x },
                    new int[] { (int) q.a.y, (int) q.b.y, (int) q.c.y, (int) q.d.y }, 4);
        }
        g.drawPolygon(new int[] { (int) quadri.a.x, (int) quadri.b.x, (int) quadri.c.x, (int) quadri.d.x },
                new int[] { (int) quadri.a.y, (int) quadri.b.y, (int) quadri.c.y, (int) quadri.d.y }, 4);

        /// reset line controller
        if (typeController == 1 && stateController == 2) {
            stateController = 0;
        }

        /// reset rectangle controller
        if (typeController == 3 && stateController == 2) {
            stateController = 0;
        }

        /// reset triangle controller
        if (typeController == 4 && stateController == 3) {
            stateController = 0;
        }

        /// reset quadrilateral controller
        if (typeController == 5 && stateController == 4) {
            stateController = 0;
        }
    }
}
