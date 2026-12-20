import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("assignment1se2313\\src\\source"); //assignment1se2313\src\source

        Scanner sc = new Scanner(file);
        Shape shape = new Shape();

        while (sc.hasNext()) {
            double x = sc.nextDouble();
            double y = sc.nextDouble();

            Point point = new Point(x, y);
            shape.addpoint(point);
        }

        System.out.println("Perimeterio: " + shape.calculatePerimeter());
        System.out.println("Averagio: " + shape.getAverageSide());
        System.out.println("Longest sido: " + shape.getLongestSide());
				sc.close();
    }
}
