package me.abdelaziz.tasks.utils.util.resource;

import me.abdelaziz.tasks.utils.Utils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

public final class ResourceUtil {

    private ResourceUtil() {
    }

    public static void createIfNotExists(final String resourceName, final File file) {
        if (file.exists())
            return;

        try {
            final File parent = file.getParentFile();
            if (parent != null)
                parent.mkdirs();

            try (final InputStream in = Utils.getInstance().getResource(resourceName)) {
                if (in == null) {
                    file.createNewFile();
                    return;
                }

                Files.copy(in, file.toPath());
            }
        } catch (final IOException e) {
            throw new RuntimeException("Could not create " + resourceName, e);
        }
    }

}
