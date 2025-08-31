public class ImageBlur {

    public static void main(String[] args) {
        int[] sourceImage = {
                0xFF0000
        };

        int width = 100;
        int height = 100;

        int[] blurredImage = blurImage(sourceImage, width, height);

        // You can now use the 'blurredImage' array for further processing or display.
    }

    public static int[] blurImage(int[] sourceImage, int width, int height) {
        int[] blurredImage = new int[sourceImage.length];

        // Apply a simple 3x3 average filter for blurring
        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {
                int pixelIndex = y * width + x;

                int red = 0, green = 0, blue = 0;

                // Iterate over the 3x3 kernel
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        int neighborX = x + j;
                        int neighborY = y + i;

                        // Check if neighbor coordinates are within bounds
                        if (neighborX >= 0 && neighborX < width && neighborY >= 0 && neighborY < height) {
                            int neighborIndex = neighborY * width + neighborX;
                            int neighborColor = sourceImage[neighborIndex];

                            // Extract RGB values
                            int neighborRed = (neighborColor >> 16) & 0xFF;
                            int neighborGreen = (neighborColor >> 8) & 0xFF;
                            int neighborBlue = neighborColor & 0xFF;

                            // Accumulate RGB values
                            red += neighborRed;
                            green += neighborGreen;
                            blue += neighborBlue;
                        }
                    }
                }

                // Average RGB values
                red /= 9;
                green /= 9;
                blue /= 9;

                // Combine RGB values into a new color
                int blurredColor = (red << 16) | (green << 8) | blue;
                blurredImage[pixelIndex] = blurredColor;
            }
        }

        return blurredImage;
    }
}
