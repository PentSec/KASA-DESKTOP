package t40;

import android.app.Application;
import com.tplink.libtpappcommonmedia.utils.FdSanitizer;
import p40.d;

/* JADX INFO: compiled from: TPMediaSDKStore.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f89910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f89911b;

    public static void a(Application application, a callBack) {
        f89910a = application;
        f89911b = callBack;
        FdSanitizer.b(0);
        d.i().m(application);
    }
}
