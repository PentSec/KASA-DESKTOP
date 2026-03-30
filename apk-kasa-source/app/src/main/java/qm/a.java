package qm;

import android.app.Application;
import androidx.annotation.WorkerThread;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.tplink.appserver.TokenExpiryHandler;

/* JADX INFO: compiled from: TPTokenExpiryHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements TokenExpiryHandler {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f87243d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f87245b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87244a = a.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f87246c = false;

    public a(Application application) {
        this.f87245b = application;
    }

    public static a b(Application application) {
        if (f87243d == null) {
            f87243d = new a(application);
        }
        return f87243d;
    }

    @Override // com.tplinkra.tplink.appserver.TokenExpiryHandler
    @WorkerThread
    public String a(IOTRequest iOTRequest) {
        return "";
    }
}
