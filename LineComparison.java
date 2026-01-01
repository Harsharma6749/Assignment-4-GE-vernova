public class LineComparison {

    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Line {
        Point start;
        Point end;

        Line(Point start, Point end) {
            this.start = start;
            this.end = end;
        }

        Double length() {
            int xDiff = end.x - start.x;
            int yDiff = end.y - start.y;
            return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
        }
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Line Comparison Program");

        Point p1 = new Point(1, 1);
        Point p2 = new Point(4, 5);

        Point p3 = new Point(2, 2);
        Point p4 = new Point(6, 6);

        Line line1 = new Line(p1, p2);
        Line line2 = new Line(p3, p4);

        Double len1 = line1.length();
        Double len2 = line2.length();

        if (len1.equals(len2)) {
            System.out.println("Both lines are equal");
        } else if (len1.compareTo(len2) > 0) {
            System.out.println("Line 1 is greater than Line 2");
        } else {
            System.out.println("Line 1 is less than Line 2");
        }
    }
}
