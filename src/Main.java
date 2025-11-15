import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        System.out.println("Введите ширину изображения(на Ваш страх и риск): ");
        int width = s.nextInt();
        int height = width * 2 / 3;
        System.out.println("Высота изображения = " + height);
        System.out.println("Введите количество итераций(на Ваш страх и риск): ");
        int iterations = s.nextInt();
        if((double)width % 3 == (double)(1/3)) {
            width += 2;
        }
        if((double)width % 3 == (double)(2/3)) {
            width++;
        }
        if((double)height%2 == (double)(1/2)) {
            height++;
        }
        int xStart = -2*width/3;
        int xEnd = width + xStart;
        int yStart = -height/2;
        int yEnd = height/2;
        Image image = new Image(width, height);
        boolean in;
        ComplexNumber z = new ComplexNumber(0,0);
        ComplexNumber c = new ComplexNumber(0, 0);
        System.out.println("Ожидайте...");
        for(int x = xStart; x < xEnd; x++) {
            for(int y = yStart; y < yEnd; y++) {
                double a = x;
                double b = y;
                a /= xEnd;
                b /= yEnd;
                z.setValue(0,0);
                c.setValue(a,b);
                in = true;
                for(int i = 0; i < iterations; i++) {
                    z.square();
                    z.sum(c);
                    if(z.module() > 2.0D) {
                        in = false;
                        break;
                    }
                }
                if(in) {
                    image.setPixel(x,y, -16777216);
                }
                else {
                    image.setPixel(x,y, -1);
                }
            }
        }
        image.createImage();
        System.out.println("Готово!");
        System.out.println("Файл с получившимся изображением сохранён в директорию:");
        System.out.println(".../Mandelbrote/src/Mandelbrot.png");
    }
}