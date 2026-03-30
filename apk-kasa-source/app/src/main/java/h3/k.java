package h3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.w;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TextRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class k extends com.google.android.exoplayer2.g implements Handler.Callback {
    private int A;

    @Nullable
    private Format B;

    @Nullable
    private f H;

    @Nullable
    private h I;

    @Nullable
    private i L;

    @Nullable
    private i M;
    private int P;
    private long Q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final Handler f77023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j f77024s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f77025v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final u0 f77026w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f77027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f77028y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f77029z;

    public k(j output, @Nullable Looper outputLooper) {
        this(output, outputLooper, g.f77019a);
    }

    private void Q() {
        Z(Collections.emptyList());
    }

    private long R() {
        if (this.P == -1) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        com.google.android.exoplayer2.util.a.e(this.L);
        return this.P >= this.L.b() ? LocationRequestCompat.PASSIVE_INTERVAL : this.L.a(this.P);
    }

    private void S(SubtitleDecoderException e11) {
        String strValueOf = String.valueOf(this.B);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Subtitle decoding failed. streamFormat=");
        sb2.append(strValueOf);
        s.d("TextRenderer", sb2.toString(), e11);
        Q();
        X();
    }

    private void T() {
        this.f77029z = true;
        this.H = this.f77025v.b((Format) com.google.android.exoplayer2.util.a.e(this.B));
    }

    private void U(List<a> cues) {
        this.f77024s.t(cues);
    }

    private void V() {
        this.I = null;
        this.P = -1;
        i iVar = this.L;
        if (iVar != null) {
            iVar.release();
            this.L = null;
        }
        i iVar2 = this.M;
        if (iVar2 != null) {
            iVar2.release();
            this.M = null;
        }
    }

    private void W() {
        V();
        ((f) com.google.android.exoplayer2.util.a.e(this.H)).release();
        this.H = null;
        this.A = 0;
    }

    private void X() {
        W();
        T();
    }

    private void Z(List<a> cues) {
        Handler handler = this.f77023r;
        if (handler != null) {
            handler.obtainMessage(0, cues).sendToTarget();
        } else {
            U(cues);
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void H() {
        this.B = null;
        this.Q = -9223372036854775807L;
        Q();
        W();
    }

    @Override // com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) {
        Q();
        this.f77027x = false;
        this.f77028y = false;
        this.Q = -9223372036854775807L;
        if (this.A != 0) {
            X();
        } else {
            V();
            ((f) com.google.android.exoplayer2.util.a.e(this.H)).flush();
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void N(Format[] formats, long startPositionUs, long offsetUs) {
        this.B = formats[0];
        if (this.H != null) {
            this.A = 1;
        } else {
            T();
        }
    }

    public void Y(long streamEndPositionUs) {
        com.google.android.exoplayer2.util.a.g(k());
        this.Q = streamEndPositionUs;
    }

    @Override // com.google.android.exoplayer2.n1
    public int a(Format format) {
        if (this.f77025v.a(format)) {
            return n1.u(format.Z == null ? 4 : 2);
        }
        return w.p(format.f4038q) ? n1.u(1) : n1.u(0);
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean c() {
        return this.f77028y;
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 0) {
            throw new IllegalStateException();
        }
        U((List) msg.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.m1
    public void m(long positionUs, long elapsedRealtimeUs) throws DecoderException {
        boolean z11;
        if (k()) {
            long j11 = this.Q;
            if (j11 != -9223372036854775807L && positionUs >= j11) {
                V();
                this.f77028y = true;
            }
        }
        if (this.f77028y) {
            return;
        }
        if (this.M == null) {
            ((f) com.google.android.exoplayer2.util.a.e(this.H)).b(positionUs);
            try {
                this.M = ((f) com.google.android.exoplayer2.util.a.e(this.H)).c();
            } catch (SubtitleDecoderException e11) {
                S(e11);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.L != null) {
            long jR = R();
            z11 = false;
            while (jR <= positionUs) {
                this.P++;
                jR = R();
                z11 = true;
            }
        } else {
            z11 = false;
        }
        i iVar = this.M;
        if (iVar != null) {
            if (iVar.isEndOfStream()) {
                if (!z11 && R() == LocationRequestCompat.PASSIVE_INTERVAL) {
                    if (this.A == 2) {
                        X();
                    } else {
                        V();
                        this.f77028y = true;
                    }
                }
            } else if (iVar.timeUs <= positionUs) {
                i iVar2 = this.L;
                if (iVar2 != null) {
                    iVar2.release();
                }
                this.P = iVar.c(positionUs);
                this.L = iVar;
                this.M = null;
                z11 = true;
            }
        }
        if (z11) {
            com.google.android.exoplayer2.util.a.e(this.L);
            Z(this.L.d(positionUs));
        }
        if (this.A == 2) {
            return;
        }
        while (!this.f77027x) {
            try {
                h hVarA = this.I;
                if (hVarA == null) {
                    hVarA = ((f) com.google.android.exoplayer2.util.a.e(this.H)).a();
                    if (hVarA == null) {
                        return;
                    } else {
                        this.I = hVarA;
                    }
                }
                if (this.A == 1) {
                    hVarA.setFlags(4);
                    ((f) com.google.android.exoplayer2.util.a.e(this.H)).d(hVarA);
                    this.I = null;
                    this.A = 2;
                    return;
                }
                int iO = O(this.f77026w, hVarA, 0);
                if (iO == -4) {
                    if (hVarA.isEndOfStream()) {
                        this.f77027x = true;
                        this.f77029z = false;
                    } else {
                        Format format = this.f77026w.f5972b;
                        if (format == null) {
                            return;
                        }
                        hVarA.f77020i = format.f4042w;
                        hVarA.h();
                        this.f77029z &= !hVarA.isKeyFrame();
                    }
                    if (!this.f77029z) {
                        ((f) com.google.android.exoplayer2.util.a.e(this.H)).d(hVarA);
                        this.I = null;
                    }
                } else if (iO == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e12) {
                S(e12);
                return;
            }
        }
    }

    public k(j output, @Nullable Looper outputLooper, g decoderFactory) {
        super(3);
        this.f77024s = (j) com.google.android.exoplayer2.util.a.e(output);
        this.f77023r = outputLooper == null ? null : s0.v(outputLooper, this);
        this.f77025v = decoderFactory;
        this.f77026w = new u0();
        this.Q = -9223372036854775807L;
    }
}
