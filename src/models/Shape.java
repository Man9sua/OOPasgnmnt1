package models;
import java.util.ArrayList;



public class Shape {
	private ArrayList<Point> points = new ArrayList<>(); // container of Points (e.g. ArrayList<Point>)
	
	public void addpoint(Point point) { // addPoint(Point) - adds to the container
		points.add(point);
	}





	

	public double calculatePerimeter() { // calculatePerimeter()
		double perimetr = 0;
		for (int i=0; i < points.size(); i++) {
			Point nowp = points.get(i); // To declare the current point
			Point sequentp = points.get((i+1)%points.size()); // Because that current point looks toward to next point(i+1)
			perimetr = nowp.distance(sequentp); // типа 1 -> 2; 2 -> 3; 3 -> 1(%points.size)
		}
	return perimetr;
	}





	public double getAverageSide() {// getAverageSide()
  	if (points.isEmpty()) {
      return 0;
    }
    return calculatePerimeter() / points.size(); // S / 3
  }






  public double getLongestSide() {// getLongestSide()
  	double longest = 0;
		for (int i=0; i < points.size(); i++) {
      double side = points.get(i).distance(points.get((i + 1) % points.size())); // A мен B нын узындыгы
			if (side > longest) longest = side;
    }
		return longest;
  }
}
