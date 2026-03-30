package za;

import android.net.Uri;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.camera.impl.MediaData;

/* JADX INFO: compiled from: CommonStreamContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f extends com.tplink.hellotp.ui.mvp.c {
    void B1(MediaStreamResponse mediaStreamResponse);

    void c5(boolean z11);

    void d1(long j11);

    void ka(MediaData mediaData);

    void m0(byte[] bArr, long j11);

    void r1(MediaStreamResponse mediaStreamResponse);

    void s1(Uri uri, String str);

    void y0(int i11, Uri uri, String str);
}
