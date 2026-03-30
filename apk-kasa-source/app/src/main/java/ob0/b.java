package ob0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static boolean b(File file, File file2) {
        if (!file.exists()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (file.isFile()) {
            c(file, file2);
        } else {
            String name = file.getName();
            File file3 = new File(file2, name);
            int i11 = 0;
            while (file3.exists()) {
                i11++;
                file3 = new File(file2, name + "-copy" + i11);
            }
            file3.mkdirs();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file4 : fileArrListFiles) {
                    b(file4, file3);
                }
            }
        }
        return true;
    }

    public static boolean c(File file, File file2) {
        String strSubstring;
        String strSubstring2;
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String name = file.getName();
        Matcher matcher = Pattern.compile("\\.\\w+").matcher(name);
        if (matcher.find()) {
            strSubstring2 = name.substring(0, matcher.start());
            strSubstring = name.substring(matcher.start());
        } else {
            strSubstring = "";
            strSubstring2 = name;
        }
        File file3 = new File(file2, name);
        int i11 = 0;
        while (file3.exists()) {
            i11++;
            file3 = new File(file2, strSubstring2 + "-copy" + i11 + strSubstring);
        }
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file3).getChannel();
                try {
                    channel.transferTo(0L, channel.size(), channel2);
                    if (channel2 != null) {
                        channel2.close();
                    }
                    channel.close();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean d(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (file.exists()) {
                    if (!file.isFile() && (fileArrListFiles = file.listFiles()) != null) {
                        for (File file2 : fileArrListFiles) {
                            d(file2);
                        }
                    }
                    return file.delete();
                }
            } catch (SecurityException unused) {
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return false;
        }
        return file.mkdirs();
    }

    public static long f(File file) {
        long jF = 0;
        if (file.exists()) {
            if (file.isFile()) {
                return file.length();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    jF += f(file2);
                }
            }
        }
        return jF;
    }

    public static List<File> g(File[] fileArr) {
        ArrayList arrayList = new ArrayList();
        if (fileArr != null && fileArr.length > 0) {
            arrayList.addAll(Arrays.asList(fileArr));
        }
        Collections.sort(arrayList, new Comparator() { // from class: ob0.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.h((File) obj, (File) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(File file, File file2) {
        if (file == null) {
            return -1;
        }
        if (file2 == null) {
            return 1;
        }
        return file.getName().compareTo(file2.getName());
    }
}
