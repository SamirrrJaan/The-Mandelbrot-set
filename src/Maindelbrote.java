import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class Maindelbrote {
    public void initialization() throws IOException {
        int width, height;
        double xStart, xEnd, yStart, yEnd;
        int iterations;
        byte mode;
        String[] params = new String[8];

        System.out.println("Вас приветствует SamirrrJaan. С помощью этой программы Вы можете получить визуализацию \n" +
                "множества Мандельброта. Для справки: множество находится на комплексной плоскости, где \n" +
                "ось X - отображает вещественную часть, а ось Y - мнимую. Множество практически полностью лежит в \n" +
                "координатах по X: [-2,1] и по Y: [-1,1]. Нецелые значения задавайте используя запятую(1,76 а не 1.76)");

        Scanner s = new Scanner(System.in);
        System.out.println("Введите ширину изображения: ");
            width = s.nextInt();
            params[0] = "" + width;
        System.out.println("Введите высоту изображения:");
            height = s.nextInt();
            params[1] = "" + height;
        System.out.println("Введите начальную координату X(вещественную часть):");
            xStart = s.nextDouble();
            params[2] = "" + xStart;
        System.out.println("Введите конечную координату X:");
            xEnd = s.nextDouble();
            params[3] = "" + xEnd;
        System.out.println("Введите начальную координату Y(мнимую часть):");
            yStart = s.nextDouble();
            params[4] = "" + yStart;
        System.out.println("Введите конечную координату Y:");
            yEnd = s.nextDouble();
            params[5] = "" + yEnd;
        System.out.println("Введите Количество итераций:");
            iterations = s.nextInt();
            params[6] = "" + iterations;
        System.out.println("Включить чёрно-белый режим? 0 - нет, 1 - да.");
            mode = s.nextByte();
            params[7] = "" + mode;
        System.out.println("Ожидайте...");

        Image image = new Image(width, height);

        double xStep = (xEnd - xStart) / width;
        double yStep = (yEnd - yStart) / height;

        int red, green, blue, col;
        int colIndex = 0;
        boolean in;

        ComplexNumber z = new ComplexNumber(0,0);
        ComplexNumber c = new ComplexNumber(0,0);

        for(int x = 0; x < width; x++) {
            for(int y = 0; y < height; y++) {
                z.setValue(0,0);
                c.setValue(xStart + xStep * x, yEnd - yStep * y);
                in = true;
                colIndex = 0;
                for(int i = 0; i < iterations; i++) {
                    z.square();
                    z.sum(c);
                    if(z.module() > 2.0D) {
                        in = false;
                        if(mode == 0) {
                            colIndex = i * 255 * 3 / iterations;
                        }
                        break;
                    }
                }
                if(mode == 0) {
                    red = colIndex;
                    if (red > 255) {
                        red = 255;
                    }
                    colIndex -= red;
                    green = colIndex;
                    if (green > 255) {
                        green = 255;
                    }
                    colIndex -= green;
                    blue = colIndex;
                    if (blue > 255) {
                        blue = 255;
                    }
                    col = (red << 16) | (green << 8) | blue;
                }
                else {
                    if(in) {
                        col = - 16777216;
                    }
                    else {
                        col = - 1;
                    }
                }
                if(in) {
                    image.setPixel(x, y, col);
                }
                else {
                    image.setPixel(x, y, col);
                }

            }
        }
        image.createImage(params);
        System.out.println("Готово! Ваш файл сохранён в .../Mandelbrote/Mandelbrot" + Arrays.toString(params) + ".png + \n" +
                "Приходите ещё!");
    }
}
