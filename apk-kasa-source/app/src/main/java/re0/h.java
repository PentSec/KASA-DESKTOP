package re0;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;

/* JADX INFO: compiled from: PreviewCallback.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f88057e = "h";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f88058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f88059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f88060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f88061d;

    h(b bVar, boolean z11) {
        this.f88058a = bVar;
        this.f88059b = z11;
    }

    public void a(Handler handler, int i11) {
        this.f88060c = handler;
        this.f88061d = i11;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Point pointC = this.f88058a.c();
        if (!this.f88059b) {
            camera.setPreviewCallback(null);
        }
        Handler handler = this.f88060c;
        if (handler == null) {
            Log.d(f88057e, "Got preview callback, but no handler for it");
        } else {
            handler.obtainMessage(this.f88061d, pointC.x, pointC.y, bArr).sendToTarget();
            this.f88060c = null;
        }
    }
}
