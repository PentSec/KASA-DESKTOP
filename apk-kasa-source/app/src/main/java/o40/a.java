package o40;

import android.media.AudioManager;
import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import java.io.File;
import t40.b;

/* JADX INFO: compiled from: FileMediaUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f83923a = "https://n-wap-dcipc.tplinkcloud.com";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f83924b;

    public static void a(String folder) {
        File file = new File(folder);
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    public static String b() {
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            return "";
        }
        File file = new File(strD, "panorama");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static String c() {
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            return "";
        }
        File file = new File(strD, UriStreamType.PREVIEW);
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    private static String d() {
        File externalFilesDir = b.f89910a.getExternalFilesDir("");
        return externalFilesDir != null ? externalFilesDir.getPath() : "";
    }

    public static String e() {
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            return "";
        }
        File file = new File(strD, "memory");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static String f() {
        String strE = e();
        if (TextUtils.isEmpty(strE)) {
            return "";
        }
        File file = new File(strE, "tmp");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static String g() {
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            return "";
        }
        File file = new File(strD, "usraudio");
        return !file.exists() ? file.mkdir() : true ? file.getAbsolutePath() : "";
    }

    public static void h(String path) {
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void i(String picSymbol, String exf) {
        File[] fileArrListFiles = new File(c()).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.contains(picSymbol) && !name.contains(exf)) {
                file.delete();
            }
        }
    }

    public static int j() {
        if (f83924b == 0) {
            f83924b = k(((AudioManager) b.f89910a.getApplicationContext().getSystemService("audio")).getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
        }
        int i11 = f83924b;
        if (i11 > 0) {
            return i11;
        }
        return 256;
    }

    private static int k(String value) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public static String l() {
        return f83923a;
    }

    public static void m(String url) {
        f83923a = url;
    }
}
