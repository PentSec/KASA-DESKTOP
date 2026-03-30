package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import v2.b;
import v2.c;
import v2.d;

/* JADX INFO: compiled from: MetadataRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends g implements Handler.Callback {
    private long A;
    private long B;

    @Nullable
    private Metadata H;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f4884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f4885s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final Handler f4886v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f4887w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private v2.a f4888x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f4889y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f4890z;

    public a(d output, @Nullable Looper outputLooper) {
        this(output, outputLooper, b.f91130a);
    }

    private void Q(Metadata metadata, List<Metadata.Entry> decodedEntries) {
        for (int i11 = 0; i11 < metadata.d(); i11++) {
            Format formatE = metadata.c(i11).E();
            if (formatE == null || !this.f4884r.a(formatE)) {
                decodedEntries.add(metadata.c(i11));
            } else {
                v2.a aVarB = this.f4884r.b(formatE);
                byte[] bArr = (byte[]) com.google.android.exoplayer2.util.a.e(metadata.c(i11).z());
                this.f4887w.clear();
                this.f4887w.g(bArr.length);
                ((ByteBuffer) s0.j(this.f4887w.f4383b)).put(bArr);
                this.f4887w.h();
                Metadata metadataA = aVarB.a(this.f4887w);
                if (metadataA != null) {
                    Q(metadataA, decodedEntries);
                }
            }
        }
    }

    private void R(Metadata metadata) {
        Handler handler = this.f4886v;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            S(metadata);
        }
    }

    private void S(Metadata metadata) {
        this.f4885s.r(metadata);
    }

    private boolean T(long positionUs) {
        boolean z11;
        Metadata metadata = this.H;
        if (metadata == null || this.B > positionUs) {
            z11 = false;
        } else {
            R(metadata);
            this.H = null;
            this.B = -9223372036854775807L;
            z11 = true;
        }
        if (this.f4889y && this.H == null) {
            this.f4890z = true;
        }
        return z11;
    }

    private void U() {
        if (this.f4889y || this.H != null) {
            return;
        }
        this.f4887w.clear();
        u0 u0VarD = D();
        int iO = O(u0VarD, this.f4887w, 0);
        if (iO != -4) {
            if (iO == -5) {
                this.A = ((Format) com.google.android.exoplayer2.util.a.e(u0VarD.f5972b)).f4042w;
                return;
            }
            return;
        }
        if (this.f4887w.isEndOfStream()) {
            this.f4889y = true;
            return;
        }
        c cVar = this.f4887w;
        cVar.f91131i = this.A;
        cVar.h();
        Metadata metadataA = ((v2.a) s0.j(this.f4888x)).a(this.f4887w);
        if (metadataA != null) {
            ArrayList arrayList = new ArrayList(metadataA.d());
            Q(metadataA, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.H = new Metadata(arrayList);
            this.B = this.f4887w.f4385d;
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void H() {
        this.H = null;
        this.B = -9223372036854775807L;
        this.f4888x = null;
    }

    @Override // com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) {
        this.H = null;
        this.B = -9223372036854775807L;
        this.f4889y = false;
        this.f4890z = false;
    }

    @Override // com.google.android.exoplayer2.g
    protected void N(Format[] formats, long startPositionUs, long offsetUs) {
        this.f4888x = this.f4884r.b(formats[0]);
    }

    @Override // com.google.android.exoplayer2.n1
    public int a(Format format) {
        if (this.f4884r.a(format)) {
            return n1.u(format.Z == null ? 4 : 2);
        }
        return n1.u(0);
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean c() {
        return this.f4890z;
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 0) {
            throw new IllegalStateException();
        }
        S((Metadata) msg.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.m1
    public void m(long positionUs, long elapsedRealtimeUs) {
        boolean zT = true;
        while (zT) {
            U();
            zT = T(positionUs);
        }
    }

    public a(d output, @Nullable Looper outputLooper, b decoderFactory) {
        super(5);
        this.f4885s = (d) com.google.android.exoplayer2.util.a.e(output);
        this.f4886v = outputLooper == null ? null : s0.v(outputLooper, this);
        this.f4884r = (b) com.google.android.exoplayer2.util.a.e(decoderFactory);
        this.f4887w = new c();
        this.B = -9223372036854775807L;
    }
}
