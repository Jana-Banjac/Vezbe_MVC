package prototype;

import java.awt.Color;
import java.awt.Graphics;

import mvc.Point;
import mvc.Shape;

public class LineDeep extends Shape implements Cloneable {

	@Override
	public String toString() {
		return "Line [startPoint=" + startPoint + ", endPoint=" + endPoint + ", color=" + color + "]";
	}

	private Point startPoint = new Point();
	private Point endPoint = new Point();
	private Color color;
	
	public LineDeep() {
		
	}
	
	public LineDeep(Point startPoint, Point endPoint, Color color) {
		this.startPoint = startPoint;
		this.endPoint = endPoint;
		this.color = color;
	}


	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		g.setColor(color);
		g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());
	}

	public Point getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}

	public Point getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	// prototyoe obrzac
	public LineDeep clone() {
		LineDeep lineDeep = new LineDeep();
		
		// isto kao command obrazac
		lineDeep.getStartPoint().setX(this.getStartPoint().getX());
		lineDeep.getStartPoint().setY(this.getStartPoint().getY());
		lineDeep.getColor();
		lineDeep.getEndPoint().setX(this.getEndPoint().getX());
		lineDeep.getEndPoint().setY(this.getEndPoint().getY());
		lineDeep.getColor();
		lineDeep.setColor(color);
		
		return lineDeep;
	}
	
}