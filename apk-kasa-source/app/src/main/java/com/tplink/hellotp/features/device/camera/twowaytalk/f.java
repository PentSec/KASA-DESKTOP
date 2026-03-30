package com.tplink.hellotp.features.device.camera.twowaytalk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tplink.hellotp.features.media.player.AudioRecorder;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import java.util.concurrent.atomic.AtomicLong;
import ji.r;

/* JADX INFO: compiled from: TwoWayTalkPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.camera.twowaytalk.b> implements com.tplink.hellotp.features.device.camera.twowaytalk.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static AudioRecorder f12701f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioRecorder.c f12704d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f12705e = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f12702b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AtomicLong f12703c = new AtomicLong(0);

    /* JADX INFO: compiled from: TwoWayTalkPresenter.java */
    class a implements AudioRecorder.c {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            if (f.this.C8()) {
                f.this.B8().setTwoWayTalkAvailable();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            if (f.this.C8()) {
                f.this.B8().setTwoWayTalkUnavailable();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i() {
            if (f.this.C8()) {
                f.this.B8().setTwoWayTalkOccupied();
            }
        }

        @Override // com.tplink.hellotp.features.media.player.AudioRecorder.c
        public void a() {
            f.this.F8(new Runnable() { // from class: com.tplink.hellotp.features.device.camera.twowaytalk.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12698a.h();
                }
            });
        }

        @Override // com.tplink.hellotp.features.media.player.AudioRecorder.c
        public void b() {
            f.this.F8(new Runnable() { // from class: com.tplink.hellotp.features.device.camera.twowaytalk.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12700a.i();
                }
            });
        }

        @Override // com.tplink.hellotp.features.media.player.AudioRecorder.c
        public void c() {
            f.this.F8(new Runnable() { // from class: com.tplink.hellotp.features.device.camera.twowaytalk.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12699a.g();
                }
            });
        }
    }

    /* JADX INFO: compiled from: TwoWayTalkPresenter.java */
    class b implements r {
        b() {
        }

        @Override // ji.r
        public void a(long j11) {
            if (f.this.f12703c.get() <= 0) {
                f.this.f12703c.set(j11);
            }
        }

        @Override // ji.r
        public void b(long j11) {
            f.this.f12703c.set(j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(Runnable runnable) {
        this.f12702b.post(runnable);
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void A6() {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder == null) {
            throw new InvalidRequestException("AudioRecorder not initialized");
        }
        audioRecorder.W();
        AtomicLong atomicLong = this.f12703c;
        if (atomicLong != null) {
            atomicLong.set(0L);
        }
        B8().setTalkState(false);
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void B6(int i11, int i12) {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder != null) {
            audioRecorder.P(i11, i12);
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void C5() {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder != null) {
            audioRecorder.s();
        }
        AtomicLong atomicLong = this.f12703c;
        if (atomicLong != null) {
            atomicLong.set(0L);
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public AudioRecorder.ConnectionState L1() {
        AudioRecorder audioRecorder = f12701f;
        return audioRecorder == null ? AudioRecorder.ConnectionState.DISCONNECTED : audioRecorder.t();
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void Q7() {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder != null) {
            audioRecorder.N(this.f12704d);
            f12701f.O(this.f12705e);
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public boolean T0() {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder != null) {
            return audioRecorder.y();
        }
        return false;
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void m1() {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder == null) {
            throw new InvalidRequestException("AudioRecorder not initialized");
        }
        audioRecorder.T();
        B8().setTalkState(true);
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void n1(byte[] bArr, long j11) {
        AudioRecorder audioRecorder = f12701f;
        if (audioRecorder == null || !audioRecorder.z()) {
            return;
        }
        long j12 = this.f12703c.get();
        if (j12 == 0) {
            return;
        }
        try {
            f12701f.H(j12, bArr);
            this.f12703c.set(j12 + j11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public boolean o2() {
        AudioRecorder audioRecorder = f12701f;
        return (audioRecorder == null || audioRecorder.x()) ? false : true;
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.a
    public void o3(Context context, TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        AudioRecorder audioRecorder = new AudioRecorder(context, tPStreamingContext, iOTContext);
        f12701f = audioRecorder;
        audioRecorder.v();
        f12701f.N(this.f12704d);
        f12701f.O(this.f12705e);
        if (C8()) {
            B8().setTwoWayTalkConnectProgress();
        }
    }
}
