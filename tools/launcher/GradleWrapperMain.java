package org.gradle.wrapper;

import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Educational bootstrapper for offline project packaging, NOT Gradle's official
 * gradle-wrapper.jar. The distribution is downloaded over HTTPS, and validated
 * against the SHA-256 published by Gradle in gradle-wrapper.properties.
 * Replace this bootstrapper with Gradle's official wrapper when available.
 */
public final class GradleWrapperMain {
    private GradleWrapperMain() { }

    public static void main(String[] arguments) throws Exception {
        Path project = Paths.get(System.getProperty("user.dir")).toAbsolutePath();
        Path propertiesFile = project.resolve("gradle/wrapper/gradle-wrapper.properties");
        if (!Files.isRegularFile(propertiesFile)) {
            System.err.println("Cannot find gradle/wrapper/gradle-wrapper.properties. Run gradlew from project root.");
            System.exit(1);
        }
        Properties properties = new Properties();
        try (InputStream source = Files.newInputStream(propertiesFile)) { properties.load(source); }
        String distributionUrl = properties.getProperty("distributionUrl");
        String checksum = properties.getProperty("distributionSha256Sum");
        if (checksum == null || !checksum.matches("[0-9a-fA-F]{64}")) {
            throw new SecurityException("distributionSha256Sum is required");
        }
        URI uri = URI.create(distributionUrl);
        if (!"https".equalsIgnoreCase(uri.getScheme())) {
            throw new SecurityException("Only HTTPS Gradle distributions may be downloaded");
        }
        String zipName = Paths.get(uri.getPath()).getFileName().toString();
        if (!zipName.matches("gradle-[0-9][0-9A-Za-z.\\-]*-bin\\.zip")) {
            throw new SecurityException("Invalid Gradle distribution name");
        }
        String baseName = zipName.substring(0, zipName.length() - "-bin.zip".length());
        Path installRoot = Paths.get(System.getProperty("user.home"), ".gradle", "wrapper", "dists", "zelda-explorer", baseName);
        Path installation = installRoot.resolve(baseName);
        boolean windows = System.getProperty("os.name").toLowerCase().contains("win");
        Path executable = installation.resolve("bin").resolve(windows ? "gradle.bat" : "gradle");
        Files.createDirectories(installRoot);
        try (FileChannel lockChannel = FileChannel.open(installRoot.resolve(".bootstrap.lock"),
                StandardOpenOption.CREATE, StandardOpenOption.WRITE);
             FileLock lock = lockChannel.lock()) {
            if (!Files.isRegularFile(executable)) {
                System.out.println("Downloading and verifying " + zipName + " (first launch only)...");
                Path tempZip = Files.createTempFile(installRoot, "gradle-", ".zip");
                try {
                    URLConnection connection = uri.toURL().openConnection();
                    connection.setConnectTimeout(30_000);
                    connection.setReadTimeout(120_000);
                    try (InputStream in = connection.getInputStream()) {
                        Files.copy(in, tempZip, StandardCopyOption.REPLACE_EXISTING);
                    }
                    MessageDigest digest = MessageDigest.getInstance("SHA-256");
                    try (InputStream in = Files.newInputStream(tempZip)) {
                        byte[] buffer = new byte[65536];
                        int n;
                        while ((n = in.read(buffer)) != -1) digest.update(buffer, 0, n);
                    }
                    String actual = HexFormat.of().formatHex(digest.digest());
                    if (!actual.equalsIgnoreCase(checksum)) {
                        throw new SecurityException("Gradle ZIP SHA-256 verification failed");
                    }
                    try (ZipInputStream zip = new ZipInputStream(Files.newInputStream(tempZip))) {
                        ZipEntry entry;
                        while ((entry = zip.getNextEntry()) != null) {
                            Path destination = installRoot.resolve(entry.getName()).normalize();
                            if (!destination.startsWith(installRoot)) {
                                throw new SecurityException("Invalid Gradle ZIP path");
                            }
                            if (entry.isDirectory()) Files.createDirectories(destination);
                            else {
                                Files.createDirectories(destination.getParent());
                                Files.copy(zip, destination, StandardCopyOption.REPLACE_EXISTING);
                            }
                            zip.closeEntry();
                        }
                    }
                    if (!Files.isRegularFile(executable)) throw new IllegalStateException("Gradle executable not found after extraction");
                } finally { Files.deleteIfExists(tempZip); }
            }
        }
        if (!windows) executable.toFile().setExecutable(true);
        String[] command = new String[arguments.length + 1];
        command[0] = executable.toString();
        System.arraycopy(arguments, 0, command, 1, arguments.length);
        ProcessBuilder process = new ProcessBuilder(Arrays.asList(command));
        process.directory(project.toFile());
        process.inheritIO();
        int status = process.start().waitFor();
        System.exit(status);
    }
}
