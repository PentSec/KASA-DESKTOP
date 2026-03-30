package re0;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;

/* JADX INFO: compiled from: AutoFocusCallback.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Camera.AutoFocusCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88016c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f88017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f88018b;

    public void a(Handler handler, int i11) {
        this.f88017a = handler;
        this.f88018b = i11;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z11, Camera camera) {
        Handler handler = this.f88017a;
        if (handler == null) {
            Log.d(f88016c, "Got auto-focus callback, but no handler for it");
            return;
        }
        this.f88017a.sendMessageDelayed(handler.obtainMessage(this.f88018b, Boolean.valueOf(z11)), 1500L);
        this.f88017a = null;
    }
}
