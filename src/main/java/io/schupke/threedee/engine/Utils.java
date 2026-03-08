package io.schupke.threedee.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class Utils {
    private Utils() {
        // Utility class
    }

    public static String readFile(String filePath) {
        String str;
        try {
            str = new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException excp) {
            throw new RuntimeException("Error reading file [" + filePath + "]", excp);
        }
        return str;
    }

    /**
     * Load a resource from the classpath (works when packaged in JAR).
     * Path is relative to classpath root, e.g. "shaders/scene.vert".
     */
    public static String readResource(String resourcePath) {
        try (InputStream in = Utils.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException excp) {
            throw new RuntimeException("Error reading resource [" + resourcePath + "]", excp);
        }
    }

    /**
     * Load a resource as raw bytes from the classpath (works when packaged in JAR).
     * Path is relative to classpath root, e.g. "models/default/default.png".
     */
    public static byte[] readResourceBytes(String resourcePath) {
        try (InputStream in = Utils.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }
            return in.readAllBytes();
        } catch (IOException excp) {
            throw new RuntimeException("Error reading resource [" + resourcePath + "]", excp);
        }
    }
}
