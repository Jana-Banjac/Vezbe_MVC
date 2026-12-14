package prototype;

import java.awt.Color;

import mvc.Point;

public class TestPrototype {

	public static void main(String[] args) {
		Point p1 = new Point(10, 10, Color.BLACK);
		Point p2 = new Point(20, 20, Color.BLACK);
		
		LineShallow line1 = new LineShallow(p1, p2, Color.BLACK);
		
		// SHALLOW COPY
		// pravimo klonirani objekat line
		LineShallow lineClone1 = line1.clone(); // The method clone() from the type Object is not visible -- private je --> moramo da je override na public u Line klasi
		// pitace odakle ova metoda i kako sm napravili da ne prijavljuje gresku!!!
		
		System.out.println(line1);
		System.out.println(lineClone1);
		
		Point p3 = new Point(50, 50, Color.BLACK);
		Point p4 = new Point(60, 60, Color.BLACK);
		
		LineDeep line2 = new LineDeep(p3, p4, Color.BLACK);
		
		// DEEP COPY
		LineDeep lineClone2 = line2.clone();
		
		System.out.println(line2);
		System.out.println(lineClone2);
	}

}
