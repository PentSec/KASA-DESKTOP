package com.tplink.hellotp.features.device.camera.twowaytalk;

import android.content.Context;
import com.tplink.hellotp.features.media.player.AudioRecorder;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;

/* JADX INFO: compiled from: TwoWayTalkContract.java */
/* JADX INFO: loaded from: classes3.dex */
interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void A6();

    void B6(int i11, int i12);

    void C5();

    AudioRecorder.ConnectionState L1();

    void Q7();

    boolean T0();

    void m1();

    void n1(byte[] bArr, long j11);

    boolean o2();

    void o3(Context context, TPStreamingContext tPStreamingContext, IOTContext iOTContext);
}
