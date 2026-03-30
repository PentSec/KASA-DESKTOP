package li;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.network.common.URLBuilder;

/* JADX INFO: compiled from: CameraSnapshot.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f81910d = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f81911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f81912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f81913c;

    public a(Bitmap bitmap, long j11, String str) {
        this.f81912b = bitmap;
        this.f81911a = j11;
        this.f81913c = str;
    }

    @NonNull
    public static String a(String str, String str2, String str3, String str4, String str5) {
        try {
            URLBuilder uRLBuilder = new URLBuilder(SSLClient.HTTPS_PREFIX + str + str2 + ".jpg");
            uRLBuilder.a("token", str3);
            uRLBuilder.a("terminalId", str4);
            uRLBuilder.a("clientId", str5);
            return uRLBuilder.b().toString();
        } catch (Exception e11) {
            r.c(f81910d, "Get url fail", e11);
            return "";
        }
    }

    public Bitmap b() {
        return this.f81912b;
    }

    public String c() {
        return this.f81913c;
    }

    public long d() {
        return this.f81911a;
    }
}
