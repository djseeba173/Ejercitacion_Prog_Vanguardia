// Dado Escribe un programa que, dado un punto de referencia y un conjunto de puntos, devuelva
// un nuevo vector que contenga las distancias euclidianas de cada punto del conjunto al punto de
// referencia. La distancia euclidiana entre dos puntos P
// P1(x1,y1) y P2(x2,y2) se calcula como Raiz((x2 −x1)^2 +(y2−y1)^2)

public class Main {
    public static void main(String[] args) {
        int refX = 0;
        int refY = 0;

        int[][] puntos = {
            {1, 2},
            {3, 4},
            {5, 6},
            {-1, -2}
        };

        double[] distancias = new double[puntos.length];

        for(int i = 0; i < puntos.length; i++){
            int dx = puntos[i][0] - refX;
            int dy = puntos[i][1] - refY;
            distancias[i] = Math.sqrt(dx*dx + dy*dy);
        }

        System.out.println("Distancias al punto de referencia:");
        for(double d : distancias){
            System.out.println(" - " + d + " -");
        }
    }
}
