package com.tplink.zxing.decoding;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.tplink.zxing.activity.CaptureFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class CaptureActivityHandler extends Handler {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f72036d = "CaptureActivityHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureFragment f72037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f72038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private State f72039c;

    private enum State {
        PREVIEW,
        SUCCESS,
        DONE
    }

    public CaptureActivityHandler(CaptureFragment captureFragment) {
        this.f72037a = captureFragment;
        d dVar = new d(captureFragment);
        this.f72038b = dVar;
        dVar.start();
        this.f72039c = State.SUCCESS;
        re0.c.c().p();
        b();
    }

    private void b() {
        if (this.f72039c == State.SUCCESS) {
            this.f72039c = State.PREVIEW;
            re0.c.c().n(this.f72038b.a(), pe0.d.decode);
            re0.c.c().m(this, pe0.d.auto_focus);
            this.f72037a.Jc();
        }
    }

    public void a() {
        this.f72039c = State.DONE;
        re0.c.c().q();
        Message.obtain(this.f72038b.a(), pe0.d.quit).sendToTarget();
        try {
            this.f72038b.join();
        } catch (InterruptedException unused) {
        }
        removeMessages(pe0.d.decode_succeeded);
        removeMessages(pe0.d.decode_failed);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i11 = message.what;
        int i12 = pe0.d.auto_focus;
        if (i11 == i12) {
            if (this.f72039c == State.PREVIEW) {
                try {
                    re0.c.c().m(this, i12);
                    return;
                } catch (Exception unused) {
                    Log.e(f72036d, "RuntimeException: autoFocus failed");
                    return;
                }
            }
            return;
        }
        if (i11 == pe0.d.restart_preview) {
            Log.d(f72036d, "Got restart preview message");
            b();
            return;
        }
        if (i11 == pe0.d.decode_succeeded) {
            Log.d(f72036d, "Got decode succeeded message");
            this.f72039c = State.SUCCESS;
            Bundle data = message.getData();
            this.f72037a.Pc((String) message.obj, data == null ? null : (Bitmap) data.getParcelable("barcode_bitmap"));
            return;
        }
        if (i11 == pe0.d.decode_failed) {
            this.f72039c = State.PREVIEW;
            re0.c.c().n(this.f72038b.a(), pe0.d.decode);
            return;
        }
        if (i11 == pe0.d.return_scan_result) {
            Log.d(f72036d, "Got return scan result message");
            this.f72037a.getActivity().setResult(-1, (Intent) message.obj);
            this.f72037a.getActivity().finish();
        } else if (i11 == pe0.d.launch_product_query) {
            Log.d(f72036d, "Got product query message");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String) message.obj));
            intent.addFlags(524288);
            this.f72037a.getActivity().startActivity(intent);
        }
    }
}
