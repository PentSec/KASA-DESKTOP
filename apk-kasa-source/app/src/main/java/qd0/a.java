package qd0;

import android.app.Application;
import android.os.Trace;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: CloudConfigHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f87101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Application f87102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.tplink.common.b f87103c;

    private a(Application application) {
        Trace.beginSection("CloudConfigHelper#<init>");
        f87102b = application;
        f87103c = (com.tplink.common.b) new Gson().l(c("services_config.json"), com.tplink.common.b.class);
        Trace.endSection();
    }

    public static com.tplink.common.b a() {
        return f87103c;
    }

    public static a b(Application application) {
        if (f87101a == null) {
            f87101a = new a(application);
        }
        return f87101a;
    }

    public String c(String str) {
        Trace.beginSection("CloudConfigHelper#loadJSONFromAsset");
        try {
            InputStream inputStreamOpen = f87102b.getAssets().open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            String str2 = new String(bArr, "UTF-8");
            Trace.endSection();
            return str2;
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
