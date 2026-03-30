package net.jpountz.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes8.dex */
public enum Native {
    ;

    private static boolean loaded = false;

    private enum OS {
        WINDOWS("win32", "so"),
        LINUX("linux", "so"),
        MAC("darwin", "dylib"),
        SOLARIS("solaris", "so");

        public final String libExtension;
        public final String name;

        OS(String str, String str2) {
            this.name = str;
            this.libExtension = str2;
        }
    }

    private static String arch() {
        return System.getProperty("os.arch");
    }

    private static void cleanupOldTempLibs() {
        File[] fileArrListFiles = new File(new File(System.getProperty("java.io.tmpdir")).getAbsolutePath()).listFiles(new FilenameFilter() { // from class: net.jpountz.util.Native.1
            private final String searchPattern = "liblz4-java-";

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("liblz4-java-") && !str.endsWith(".lck");
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!new File(file.getAbsolutePath() + ".lck").exists()) {
                    try {
                        file.delete();
                    } catch (SecurityException e11) {
                        System.err.println("Failed to delete old temp lib" + e11.getMessage());
                    }
                }
            }
        }
    }

    public static synchronized boolean isLoaded() {
        return loaded;
    }

    public static synchronized void load() {
        File fileCreateTempFile;
        if (loaded) {
            return;
        }
        cleanupOldTempLibs();
        try {
            System.loadLibrary("lz4-java");
            loaded = true;
        } catch (UnsatisfiedLinkError unused) {
            String strResourceName = resourceName();
            InputStream resourceAsStream = Native.class.getResourceAsStream(strResourceName);
            if (resourceAsStream == null) {
                throw new UnsupportedOperationException("Unsupported OS/arch, cannot find " + strResourceName + ". Please try building from source.");
            }
            File file = null;
            try {
                fileCreateTempFile = File.createTempFile("liblz4-java-", "." + os().libExtension + ".lck");
                try {
                    try {
                        File file2 = new File(fileCreateTempFile.getAbsolutePath().replaceFirst(".lck$", ""));
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i11 = resourceAsStream.read(bArr);
                                    if (i11 == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i11);
                                    }
                                }
                                fileOutputStream.close();
                                System.load(file2.getAbsolutePath());
                                loaded = true;
                                String str = System.getenv("LZ4JAVA_KEEP_TEMP_JNI_LIB");
                                String property = System.getProperty("lz4java.jnilib.temp.keep");
                                if ((str == null || !str.equals("true")) && (property == null || !property.equals("true"))) {
                                    file2.deleteOnExit();
                                }
                                fileCreateTempFile.deleteOnExit();
                            } finally {
                            }
                        } catch (IOException e11) {
                            e = e11;
                            file = file2;
                            throw new ExceptionInInitializerError("Cannot unpack liblz4-java: " + e);
                        } catch (Throwable th2) {
                            th = th2;
                            file = file2;
                            if (loaded) {
                                String str2 = System.getenv("LZ4JAVA_KEEP_TEMP_JNI_LIB");
                                String property2 = System.getProperty("lz4java.jnilib.temp.keep");
                                if ((str2 == null || !str2.equals("true")) && (property2 == null || !property2.equals("true"))) {
                                    file.deleteOnExit();
                                }
                                fileCreateTempFile.deleteOnExit();
                            } else {
                                if (file != null && file.exists() && !file.delete()) {
                                    throw new ExceptionInInitializerError("Cannot unpack liblz4-java / cannot delete a temporary native library " + file);
                                }
                                if (fileCreateTempFile != null && fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                                    throw new ExceptionInInitializerError("Cannot unpack liblz4-java / cannot delete a temporary lock file " + fileCreateTempFile);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (IOException e13) {
                e = e13;
                fileCreateTempFile = null;
            } catch (Throwable th4) {
                th = th4;
                fileCreateTempFile = null;
            }
        }
    }

    private static OS os() {
        String property = System.getProperty("os.name");
        if (property.contains("Linux")) {
            return OS.LINUX;
        }
        if (property.contains("Mac")) {
            return OS.MAC;
        }
        if (property.contains("Windows")) {
            return OS.WINDOWS;
        }
        if (property.contains("Solaris") || property.contains("SunOS")) {
            return OS.SOLARIS;
        }
        throw new UnsupportedOperationException("Unsupported operating system: " + property);
    }

    private static String resourceName() {
        OS os2 = os();
        return MqttTopic.TOPIC_LEVEL_SEPARATOR + Native.class.getPackage().getName().replace('.', '/') + MqttTopic.TOPIC_LEVEL_SEPARATOR + os2.name + MqttTopic.TOPIC_LEVEL_SEPARATOR + arch() + "/liblz4-java." + os2.libExtension;
    }
}
