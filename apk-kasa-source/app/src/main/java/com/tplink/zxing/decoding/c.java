package com.tplink.zxing.decoding;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.tplink.zxing.activity.CaptureFragment;
import e4.b;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import re0.e;
import re0.g;

/* JADX INFO: compiled from: DecodeHandler.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends Handler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f72044c = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureFragment f72045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BarcodeScanner f72046b = e4.c.a(new b.a().a());

    c(CaptureFragment captureFragment) {
        this.f72045a = captureFragment;
    }

    private void c(byte[] bArr, int i11, int i12) {
        System.currentTimeMillis();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i13 = 0; i13 < i12; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                bArr2[(((i14 * i12) + i12) - i13) - 1] = bArr[(i13 * i11) + i14];
            }
        }
        final g gVarA = re0.c.c().a(bArr2, i12, i11);
        try {
            e eVarA = new e.b().d(i12).b(i11).c(0).a();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
            byteBufferAllocate.put(bArr2);
            this.f72046b.x(g4.a.a(byteBufferAllocate, eVarA.c(), eVarA.a(), eVarA.b(), 17)).addOnSuccessListener(new OnSuccessListener() { // from class: com.tplink.zxing.decoding.a
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.f72041a.d(gVarA, (List) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.tplink.zxing.decoding.b
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    this.f72043a.e(exc);
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
            if (this.f72045a.Lc() != null) {
                Message.obtain(this.f72045a.Lc(), pe0.d.decode_failed).sendToTarget();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(g gVar, List list) {
        if (list == null || list.size() <= 0) {
            if (this.f72045a.Lc() != null) {
                Log.d(f72044c, "onSuccess not barcode");
                Message.obtain(this.f72045a.Lc(), pe0.d.decode_failed).sendToTarget();
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            e4.a aVar = (e4.a) it.next();
            Log.d(f72044c, "decode=" + aVar.b());
            if (this.f72045a.Lc() != null) {
                Message messageObtain = Message.obtain(this.f72045a.Lc(), pe0.d.decode_succeeded, aVar.b());
                Bundle bundle = new Bundle();
                bundle.putParcelable("barcode_bitmap", gVar.d());
                messageObtain.setData(bundle);
                messageObtain.sendToTarget();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Exception exc) {
        Log.d(f72044c, "onFailure ----");
        if (this.f72045a.Lc() != null) {
            Message.obtain(this.f72045a.Lc(), pe0.d.decode_failed).sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == pe0.d.decode) {
            c((byte[]) message.obj, message.arg1, message.arg2);
        } else if (i11 == pe0.d.quit) {
            this.f72046b.close();
            Looper.myLooper().quit();
        }
    }
}
