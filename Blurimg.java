import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.ForkJoinPool;

public class Blurimg {
    public static void main(String[] args) {
        try {
            File input = new File("upsc.jpg");
            BufferedImage image = ImageIO.read(input);

            ForkJoinPool pool = new ForkJoinPool();
            BlurTask blurTask = new BlurTask(image, 0, image.getWidth(), 0, image.getHeight());
            pool.invoke(blurTask);
            File output = new File("upsc2.jpg");
            ImageIO.write(image, "jpg", output);

            System.out.println("Image blurred successfully");

        } catch (Exception e) {
            System.out.println("message" + e);
        }
    }

    static class BlurTask extends RecursiveAction {
        private static final int area = 100;
        private BufferedImage image;
        private int startX, endX, startY, endY;

        public BlurTask(BufferedImage image, int startX, int endX, int startY, int endY) {
            this.image = image;
            this.startX = startX;
            this.endX = endX;
            this.startY = startY;
            this.endY = endY;
        }

        protected void compute() {
            if ((endX - startX) * (endY - startY) <= area) {
                blurArea(startX, endX, startY, endY);
            } else {
                int midX = (endX + startX) / 2;
                int midY = (endY + startY) / 2;

                invokeAll(
                        new BlurTask(image, startX, midX, startY, midY),
                        new BlurTask(image, midX, endX, startY, midY),
                        new BlurTask(image, startX, midX, midY, endY),
                        new BlurTask(image, midX, endX, midY, endY));
            }
        }

        private void blurArea(int startX, int endX, int startY, int endY) {
            int totalRed = 0, totalBlue = 0, totalGreen = 0;
            int allpexels = (endX - startX) * (endY - startY);

            for (int y = startY; y < endY; y++) {
                for (int x = startX; x < endX; x++) {
                    int rgb = image.getRGB(x, y);

                    totalRed += (rgb >> 16) & 0xFF;
                    totalGreen += (rgb >> 8) & 0xFF;
                    totalBlue += (rgb) & 0xFF;
                }
            }

            int averageRed = totalRed / allpexels;
            int averageGreen = totalGreen / allpexels;
            int averageBlue = totalBlue / allpexels;

            for (int y = startY; y < endY; ++y) {
                for (int x = startX; x < endX; ++x) {
                    int blurredimage = (averageRed << 16) | (averageGreen << 8) | (averageBlue);
                    image.setRGB(x, y, blurredimage);

                }
            }
        }
    }
}