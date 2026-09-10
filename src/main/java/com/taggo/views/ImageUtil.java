package com.taggo.views;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.io.File;
import java.io.InputStream;
import java.net.URL;

public class ImageUtil {

    /**
     * Loads an Image from resource path, file path, or URL safely with fallback placeholder.
     */
    public static Image loadImage(String path) {
        return loadImage(path, 0, 0, true, true);
    }

    /**
     * Loads an Image with specific dimensions safely.
     */
    public static Image loadImage(String path, double width, double height, boolean preserveRatio, boolean smooth) {
        if (path == null || path.trim().isEmpty()) {
            return createPlaceholder(width > 0 ? (int) width : 200, height > 0 ? (int) height : 150);
        }

        path = path.trim();

        // 1. Try URL / file URI if it starts with file: or http: or https:
        if (path.startsWith("http://") || path.startsWith("https://") || path.startsWith("file:")) {
            try {
                // If it's a file: URI pointing to relative path that doesn't exist, fix it
                if (path.startsWith("file:")) {
                    String cleanPath = path.substring(5).replace('\\', '/');
                    File f = new File(cleanPath);
                    if (f.exists()) {
                        return new Image(f.toURI().toString(), width, height, preserveRatio, smooth);
                    }
                    // Try without leading taggo/
                    if (cleanPath.startsWith("taggo/")) {
                        File f2 = new File(cleanPath.substring(6));
                        if (f2.exists()) {
                            return new Image(f2.toURI().toString(), width, height, preserveRatio, smooth);
                        }
                    }
                } else {
                    return new Image(path, width, height, preserveRatio, smooth);
                }
            } catch (Exception ignored) {
            }
        }

        // Clean relative path
        String resPath = path.replace('\\', '/');
        if (resPath.startsWith("taggo/src/main/resources")) {
            resPath = resPath.substring("taggo/src/main/resources".length());
        } else if (resPath.startsWith("src/main/resources")) {
            resPath = resPath.substring("src/main/resources".length());
        }
        if (!resPath.startsWith("/")) {
            resPath = "/" + resPath;
        }

        // 2. Try classpath resource stream
        try (InputStream is = ImageUtil.class.getResourceAsStream(resPath)) {
            if (is != null) {
                return (width > 0 && height > 0)
                        ? new Image(is, width, height, preserveRatio, smooth)
                        : new Image(is);
            }
        } catch (Exception ignored) {
        }

        // 3. Try classpath getResource
        try {
            URL url = ImageUtil.class.getResource(resPath);
            if (url != null) {
                return (width > 0 && height > 0)
                        ? new Image(url.toExternalForm(), width, height, preserveRatio, smooth)
                        : new Image(url.toExternalForm());
            }
        } catch (Exception ignored) {
        }

        // 4. Try relative filesystem locations
        String[] prefixes = {
                "",
                "taggo/",
                "src/main/resources/",
                "taggo/src/main/resources/",
                "target/classes/"
        };

        String rawClean = path.replace('\\', '/');
        if (rawClean.startsWith("/")) rawClean = rawClean.substring(1);

        for (String prefix : prefixes) {
            try {
                File f = new File(prefix + rawClean);
                if (f.exists() && f.isFile()) {
                    return (width > 0 && height > 0)
                            ? new Image(f.toURI().toString(), width, height, preserveRatio, smooth)
                            : new Image(f.toURI().toString());
                }
            } catch (Exception ignored) {
            }
        }

        System.out.println("⚠️ [ImageUtil] Image not found: " + path + " -> Using generated placeholder.");
        return createPlaceholder(width > 0 ? (int) width : 200, height > 0 ? (int) height : 150);
    }

    /**
     * Creates an ImageView with safe image loading.
     */
    public static ImageView createImageView(String path, double width, double height, boolean preserveRatio) {
        Image img = loadImage(path, width, height, preserveRatio, true);
        ImageView view = new ImageView(img);
        if (width > 0) view.setFitWidth(width);
        if (height > 0) view.setFitHeight(height);
        view.setPreserveRatio(preserveRatio);
        return view;
    }

    /**
     * Fallback generated image placeholder.
     */
    public static Image createPlaceholder(int width, int height) {
        width = Math.max(width, 60);
        height = Math.max(height, 60);
        WritableImage image = new WritableImage(width, height);
        PixelWriter writer = image.getPixelWriter();
        Color bg = Color.web("#BDC9A9");
        Color border = Color.web("#5E6D50");

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) {
                    writer.setColor(x, y, border);
                } else {
                    writer.setColor(x, y, bg);
                }
            }
        }
        return image;
    }
}
