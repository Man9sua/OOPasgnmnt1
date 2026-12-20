package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) { //zdes fixiruyu s this
			this.x = x; this.y = y;
		}





		public double distance(Point dest) { // prosta uzindik
			return Math.sqrt(Math.pow(this.x - dest.x, 2) + Math.pow(this.y - dest.y, 2));
		}


		@Override
		public String toString() { //coordinate alike form
			return "(" + x + ", " + y + ")";
		}
}
