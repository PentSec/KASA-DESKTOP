package com.tplink.hellotp.features.media.hls.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.ui.x0;
import com.google.android.exoplayer2.util.f0;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import u7.h;
import u7.p;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class TPPlayerControlView extends FrameLayout {
    private final String A;
    private final String B;
    private final String H;
    protected i1 I;
    private j L;
    protected d M;
    protected long[] M1;
    protected boolean P;
    private boolean Q;
    protected boolean[] V1;
    protected boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f18493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f18494b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f18495b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected long[] f18496b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f18497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final View f18498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final View f18499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f18500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View f18501g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ImageView f18502i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f18503i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    protected boolean[] f18504i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f18505k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final TextView f18506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final TextView f18507p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected boolean f18508p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f18509p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    protected final Runnable f18510p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final x0 f18511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final StringBuilder f18512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final Formatter f18513s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final u1.b f18514v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f18515v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    protected final Runnable f18516v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final u1.c f18517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Drawable f18518x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f18519x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Drawable f18520y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected long f18521y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Drawable f18522z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPPlayerControlView.this.M();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TPPlayerControlView.this.v();
        }
    }

    private final class c implements x0.a, View.OnClickListener, i1.e {
        private c() {
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void B(x0 x0Var, long j11) {
            TPPlayerControlView tPPlayerControlView = TPPlayerControlView.this;
            TextView textView = tPPlayerControlView.f18507p;
            if (textView != null) {
                textView.setText(s0.a0(tPPlayerControlView.f18512r, tPPlayerControlView.f18513s, j11));
            }
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void C(x0 x0Var, long j11) {
            TPPlayerControlView tPPlayerControlView = TPPlayerControlView.this;
            tPPlayerControlView.removeCallbacks(tPPlayerControlView.f18516v2);
            TPPlayerControlView.this.f18508p0 = true;
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void c0(int i11) {
            TPPlayerControlView.this.K();
            TPPlayerControlView.this.M();
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void d(x0 x0Var, long j11, boolean z11) {
            TPPlayerControlView tPPlayerControlView = TPPlayerControlView.this;
            tPPlayerControlView.f18508p0 = false;
            if (!z11 && tPPlayerControlView.I != null) {
                tPPlayerControlView.G(j11);
            }
            TPPlayerControlView.this.w();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void f(u1 u1Var, int i11) {
            TPPlayerControlView.this.K();
            TPPlayerControlView.this.P();
            TPPlayerControlView.this.M();
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void g0(boolean z11, int i11) {
            TPPlayerControlView.this.L();
            TPPlayerControlView.this.M();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void h(boolean z11) {
            TPPlayerControlView.this.O();
            TPPlayerControlView.this.K();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TPPlayerControlView tPPlayerControlView = TPPlayerControlView.this;
            if (tPPlayerControlView.I != null) {
                if (tPPlayerControlView.f18497c == view) {
                    TPPlayerControlView.this.A();
                } else if (TPPlayerControlView.this.f18494b == view) {
                    TPPlayerControlView.this.B();
                } else if (TPPlayerControlView.this.f18500f == view) {
                    TPPlayerControlView.this.t();
                } else if (TPPlayerControlView.this.f18501g == view) {
                    TPPlayerControlView.this.D();
                } else {
                    TPPlayerControlView tPPlayerControlView2 = TPPlayerControlView.this;
                    if (tPPlayerControlView2.f18498d == view) {
                        if (tPPlayerControlView2.I.getPlaybackState() == 1) {
                            TPPlayerControlView.this.I.prepare();
                        } else if (TPPlayerControlView.this.I.getPlaybackState() == 4) {
                            j jVar = TPPlayerControlView.this.L;
                            i1 i1Var = TPPlayerControlView.this.I;
                            jVar.b(i1Var, i1Var.G(), -9223372036854775807L);
                        }
                        TPPlayerControlView.this.L.j(TPPlayerControlView.this.I, true);
                    } else if (tPPlayerControlView2.f18499e == view) {
                        tPPlayerControlView2.L.j(TPPlayerControlView.this.I, false);
                    } else if (tPPlayerControlView2.f18502i == view) {
                        j jVar2 = TPPlayerControlView.this.L;
                        i1 i1Var2 = TPPlayerControlView.this.I;
                        jVar2.d(i1Var2, f0.a(i1Var2.getRepeatMode(), TPPlayerControlView.this.f18515v1));
                    } else if (TPPlayerControlView.this.f18505k == view) {
                        TPPlayerControlView.this.L.c(TPPlayerControlView.this.I, !r0.Z());
                    }
                }
            }
            TPPlayerControlView.this.w();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void onRepeatModeChanged(int i11) {
            TPPlayerControlView.this.N();
            TPPlayerControlView.this.K();
        }

        /* synthetic */ c(TPPlayerControlView tPPlayerControlView, a aVar) {
            this();
        }
    }

    public interface d {
        void d(int i11);
    }

    static {
        t0.a("goog.exo.ui");
    }

    public TPPlayerControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        u1 u1VarL = this.I.L();
        if (u1VarL.q()) {
            return;
        }
        int iG = this.I.G();
        int iY = this.I.Y();
        if (iY != -1) {
            E(iY, -9223372036854775807L);
        } else if (u1VarL.o(iG, this.f18517w, 0L).f5995i) {
            E(iG, -9223372036854775807L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r1.f5994h == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B() {
        /*
            r5 = this;
            com.google.android.exoplayer2.i1 r0 = r5.I
            com.google.android.exoplayer2.u1 r0 = r0.L()
            boolean r1 = r0.q()
            if (r1 == 0) goto Ld
            return
        Ld:
            com.google.android.exoplayer2.i1 r1 = r5.I
            int r1 = r1.G()
            com.google.android.exoplayer2.u1$c r2 = r5.f18517w
            r0.n(r1, r2)
            com.google.android.exoplayer2.i1 r0 = r5.I
            int r0 = r0.W()
            r1 = -1
            if (r0 == r1) goto L40
            com.google.android.exoplayer2.i1 r1 = r5.I
            long r1 = r1.getCurrentPosition()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L37
            com.google.android.exoplayer2.u1$c r1 = r5.f18517w
            boolean r2 = r1.f5995i
            if (r2 == 0) goto L40
            boolean r1 = r1.f5994h
            if (r1 != 0) goto L40
        L37:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.E(r0, r1)
            goto L45
        L40:
            r0 = 0
            r5.F(r0)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView.B():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (this.f18495b1 <= 0) {
            return;
        }
        F(Math.max(this.I.getCurrentPosition() - ((long) this.f18495b1), 0L));
    }

    private void E(int i11, long j11) {
        if (this.L.b(this.I, i11, j11)) {
            return;
        }
        M();
    }

    private void F(long j11) {
        E(this.I.G(), j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(long j11) {
        int iG;
        u1 u1VarL = this.I.L();
        if (this.W && !u1VarL.q()) {
            int iP = u1VarL.p();
            iG = 0;
            while (true) {
                long jD = u1VarL.n(iG, this.f18517w).d();
                if (j11 < jD) {
                    break;
                }
                if (iG == iP - 1) {
                    j11 = jD;
                    break;
                } else {
                    j11 -= jD;
                    iG++;
                }
            }
        } else {
            iG = this.I.G();
        }
        E(iG, j11);
    }

    private void H(boolean z11, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z11);
        view.setAlpha(z11 ? 1.0f : 0.3f);
        view.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        boolean z11;
        boolean z12;
        boolean z13;
        if (z() && this.P) {
            i1 i1Var = this.I;
            u1 u1VarL = i1Var != null ? i1Var.L() : null;
            if (!((u1VarL == null || u1VarL.q()) ? false : true) || this.I.h()) {
                z11 = false;
                z12 = false;
                z13 = false;
            } else {
                u1VarL.n(this.I.G(), this.f18517w);
                u1.c cVar = this.f18517w;
                z12 = cVar.f5994h;
                z11 = (!z12 && cVar.f5995i && this.I.W() == -1) ? false : true;
                z13 = this.f18517w.f5995i || this.I.Y() != -1;
            }
            H(z11, this.f18494b);
            H(z13, this.f18497c);
            H(this.f18503i1 > 0 && z12, this.f18500f);
            H(this.f18495b1 > 0 && z12, this.f18501g);
            x0 x0Var = this.f18511q;
            if (x0Var != null) {
                x0Var.setEnabled(z12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        ImageView imageView;
        if (z() && this.P && (imageView = this.f18502i) != null) {
            if (this.f18515v1 == 0) {
                imageView.setVisibility(8);
                return;
            }
            if (this.I == null) {
                H(false, imageView);
                return;
            }
            H(true, imageView);
            int repeatMode = this.I.getRepeatMode();
            if (repeatMode == 0) {
                this.f18502i.setImageDrawable(this.f18518x);
                this.f18502i.setContentDescription(this.A);
            } else if (repeatMode == 1) {
                this.f18502i.setImageDrawable(this.f18520y);
                this.f18502i.setContentDescription(this.B);
            } else if (repeatMode == 2) {
                this.f18502i.setImageDrawable(this.f18522z);
                this.f18502i.setContentDescription(this.H);
            }
            this.f18502i.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        View view;
        if (z() && this.P && (view = this.f18505k) != null) {
            if (!this.f18519x1) {
                view.setVisibility(8);
                return;
            }
            i1 i1Var = this.I;
            if (i1Var == null) {
                H(false, view);
                return;
            }
            view.setAlpha(i1Var.Z() ? 1.0f : 0.3f);
            this.f18505k.setEnabled(true);
            this.f18505k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        i1 i1Var = this.I;
        if (i1Var == null) {
            return;
        }
        this.W = this.Q && r(i1Var.L(), this.f18517w);
    }

    private static boolean r(u1 u1Var, u1.c cVar) {
        if (u1Var.p() > 100) {
            return false;
        }
        int iP = u1Var.p();
        for (int i11 = 0; i11 < iP; i11++) {
            if (u1Var.n(i11, cVar).f6000n == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.f18503i1 <= 0) {
            return;
        }
        long duration = this.I.getDuration();
        long currentPosition = this.I.getCurrentPosition() + ((long) this.f18503i1);
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        F(currentPosition);
    }

    private static int u(TypedArray typedArray, int i11) {
        return typedArray.getInt(r.PlayerControlView_repeat_toggle_modes, i11);
    }

    @SuppressLint({"InlinedApi"})
    private static boolean x(int i11) {
        return i11 == 90 || i11 == 89 || i11 == 85 || i11 == 126 || i11 == 127 || i11 == 87 || i11 == 88;
    }

    protected void C() {
        View view;
        View view2;
        boolean zY = y();
        if (!zY && (view2 = this.f18498d) != null) {
            view2.requestFocus();
        } else {
            if (!zY || (view = this.f18499e) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    public void I() {
        if (!z()) {
            setVisibility(0);
            d dVar = this.M;
            if (dVar != null) {
                dVar.d(getVisibility());
            }
            J();
            C();
        }
        w();
    }

    protected void J() {
        L();
        K();
        N();
        M();
    }

    protected void L() {
        boolean z11;
        if (z() && this.P) {
            boolean zY = y();
            View view = this.f18498d;
            if (view != null) {
                z11 = (zY && view.isFocused()) | false;
                this.f18498d.setVisibility(zY ? 8 : 0);
            } else {
                z11 = false;
            }
            View view2 = this.f18499e;
            if (view2 != null) {
                z11 |= !zY && view2.isFocused();
                this.f18499e.setVisibility(zY ? 0 : 8);
            }
            if (z11) {
                C();
            }
        }
    }

    protected void M() {
        long jU;
        long j11;
        long j12;
        int i11;
        u1.c cVar;
        int i12;
        if (getTimeBarView().getVisibility() == 0 && this.P) {
            i1 i1Var = this.I;
            long jE = 0;
            boolean z11 = true;
            if (i1Var != null) {
                u1 u1VarL = i1Var.L();
                if (u1VarL.q()) {
                    j12 = 0;
                    i11 = 0;
                } else {
                    int iG = this.I.G();
                    boolean z12 = this.W;
                    int i13 = z12 ? 0 : iG;
                    int iP = z12 ? u1VarL.p() - 1 : iG;
                    long j13 = 0;
                    j12 = 0;
                    i11 = 0;
                    while (true) {
                        if (i13 > iP) {
                            break;
                        }
                        if (i13 == iG) {
                            j12 = j13;
                        }
                        u1VarL.n(i13, this.f18517w);
                        u1.c cVar2 = this.f18517w;
                        int i14 = iP;
                        if (cVar2.f6000n == -9223372036854775807L) {
                            com.google.android.exoplayer2.util.a.g(this.W ^ z11);
                            break;
                        }
                        int i15 = cVar2.f6001o;
                        while (true) {
                            cVar = this.f18517w;
                            if (i15 <= cVar.f6002p) {
                                u1VarL.f(i15, this.f18514v);
                                int iC = this.f18514v.c();
                                int i16 = 0;
                                while (i16 < iC) {
                                    long jF = this.f18514v.f(i16);
                                    if (jF == Long.MIN_VALUE) {
                                        i12 = iG;
                                        long j14 = this.f18514v.f5979d;
                                        if (j14 == -9223372036854775807L) {
                                            i16++;
                                            iG = i12;
                                        } else {
                                            jF = j14;
                                        }
                                    } else {
                                        i12 = iG;
                                    }
                                    long jN = jF + this.f18514v.n();
                                    if (jN >= 0 && jN <= this.f18517w.f6000n) {
                                        long[] jArr = this.M1;
                                        if (i11 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.M1 = Arrays.copyOf(jArr, length);
                                            this.V1 = Arrays.copyOf(this.V1, length);
                                        }
                                        this.M1[i11] = i.e(j13 + jN);
                                        this.V1[i11] = this.f18514v.p(i16);
                                        i11++;
                                    }
                                    i16++;
                                    iG = i12;
                                }
                                i15++;
                            }
                        }
                        j13 += cVar.f6000n;
                        i13++;
                        iP = i14;
                        iG = iG;
                        z11 = true;
                    }
                    jE = j13;
                }
                jE = i.e(jE);
                long jE2 = i.e(j12);
                if (this.I.h()) {
                    jU = jE2 + this.I.U();
                    j11 = jU;
                } else {
                    long currentPosition = this.I.getCurrentPosition() + jE2;
                    long jX = jE2 + this.I.X();
                    jU = currentPosition;
                    j11 = jX;
                }
                if (this.f18511q != null) {
                    int length2 = this.f18496b2.length;
                    int i17 = i11 + length2;
                    long[] jArr2 = this.M1;
                    if (i17 > jArr2.length) {
                        this.M1 = Arrays.copyOf(jArr2, i17);
                        this.V1 = Arrays.copyOf(this.V1, i17);
                    }
                    System.arraycopy(this.f18496b2, 0, this.M1, i11, length2);
                    System.arraycopy(this.f18504i2, 0, this.V1, i11, length2);
                    this.f18511q.setAdGroupTimesMs(this.M1, this.V1, i17);
                }
            } else {
                jU = 0;
                j11 = 0;
            }
            TextView textView = this.f18506o;
            if (textView != null) {
                textView.setText(s0.a0(this.f18512r, this.f18513s, jE));
            }
            TextView textView2 = this.f18507p;
            if (textView2 != null && !this.f18508p0) {
                textView2.setText(s0.a0(this.f18512r, this.f18513s, jU));
            }
            x0 x0Var = this.f18511q;
            if (x0Var != null) {
                x0Var.setPosition(jU);
                this.f18511q.setBufferedPosition(j11);
                this.f18511q.setDuration(jE);
            }
            removeCallbacks(this.f18510p2);
            i1 i1Var2 = this.I;
            int playbackState = i1Var2 == null ? 1 : i1Var2.getPlaybackState();
            if (playbackState == 1 || playbackState == 4) {
                return;
            }
            long j15 = 1000;
            if (this.I.v() && playbackState == 3) {
                float f11 = this.I.e().f4672a;
                if (f11 > 0.1f) {
                    if (f11 <= 5.0f) {
                        long jMax = 1000 / Math.max(1, Math.round(1.0f / f11));
                        long j16 = jMax - (jU % jMax);
                        if (j16 < jMax / 5) {
                            j16 += jMax;
                        }
                        if (f11 != 1.0f) {
                            j16 = (long) (j16 / f11);
                        }
                        j15 = j16;
                    } else {
                        j15 = 200;
                    }
                }
            }
            postDelayed(this.f18510p2, j15);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return s(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public i1 getPlayer() {
        return this.I;
    }

    public int getRepeatToggleModes() {
        return this.f18515v1;
    }

    public boolean getShowShuffleButton() {
        return this.f18519x1;
    }

    public int getShowTimeoutMs() {
        return this.f18509p1;
    }

    protected View getTimeBarView() {
        return (View) this.f18511q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        long j11 = this.f18521y1;
        if (j11 != -9223372036854775807L) {
            long jUptimeMillis = j11 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                v();
            } else {
                postDelayed(this.f18516v2, jUptimeMillis);
            }
        } else if (z()) {
            w();
        }
        J();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P = false;
        removeCallbacks(this.f18510p2);
        removeCallbacks(this.f18516v2);
    }

    public boolean s(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.I == null || !x(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                t();
            } else if (keyCode == 89) {
                D();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 85) {
                    this.L.j(this.I, !r0.v());
                } else if (keyCode == 87) {
                    A();
                } else if (keyCode == 88) {
                    B();
                } else if (keyCode == 126) {
                    this.L.j(this.I, true);
                } else if (keyCode == 127) {
                    this.L.j(this.I, false);
                }
            }
        }
        return true;
    }

    public void setControlDispatcher(@Nullable j jVar) {
        if (jVar == null) {
            jVar = new k();
        }
        this.L = jVar;
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        if (jArr == null) {
            this.f18496b2 = new long[0];
            this.f18504i2 = new boolean[0];
        } else {
            com.google.android.exoplayer2.util.a.a(jArr.length == zArr.length);
            this.f18496b2 = jArr;
            this.f18504i2 = zArr;
        }
        M();
    }

    public void setFastForwardIncrementMs(int i11) {
        this.f18503i1 = i11;
        K();
    }

    public void setPlayer(i1 i1Var) {
        i1 i1Var2 = this.I;
        if (i1Var2 == i1Var) {
            return;
        }
        if (i1Var2 != null) {
            i1Var2.l(this.f18493a);
        }
        this.I = i1Var;
        if (i1Var != null) {
            i1Var.V(this.f18493a);
        }
        J();
    }

    public void setRepeatToggleModes(int i11) {
        this.f18515v1 = i11;
        i1 i1Var = this.I;
        if (i1Var != null) {
            int repeatMode = i1Var.getRepeatMode();
            if (i11 == 0 && repeatMode != 0) {
                this.L.d(this.I, 0);
                return;
            }
            if (i11 == 1 && repeatMode == 2) {
                this.L.d(this.I, 1);
            } else if (i11 == 2 && repeatMode == 1) {
                this.L.d(this.I, 2);
            }
        }
    }

    public void setRewindIncrementMs(int i11) {
        this.f18495b1 = i11;
        K();
    }

    public void setShowMultiWindowTimeBar(boolean z11) {
        this.Q = z11;
        P();
    }

    public void setShowShuffleButton(boolean z11) {
        this.f18519x1 = z11;
        O();
    }

    public void setShowTimeoutMs(int i11) {
        this.f18509p1 = i11;
        if (z()) {
            w();
        }
    }

    public void setVisibilityListener(d dVar) {
        this.M = dVar;
    }

    public void v() {
        if (z()) {
            setVisibility(8);
            d dVar = this.M;
            if (dVar != null) {
                dVar.d(getVisibility());
            }
            removeCallbacks(this.f18510p2);
            removeCallbacks(this.f18516v2);
            this.f18521y1 = -9223372036854775807L;
        }
    }

    protected void w() {
        removeCallbacks(this.f18516v2);
        if (this.f18509p1 <= 0) {
            this.f18521y1 = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i11 = this.f18509p1;
        this.f18521y1 = jUptimeMillis + ((long) i11);
        if (this.P) {
            postDelayed(this.f18516v2, i11);
        }
    }

    protected boolean y() {
        i1 i1Var = this.I;
        return (i1Var == null || i1Var.getPlaybackState() == 4 || this.I.getPlaybackState() == 1 || !this.I.v()) ? false : true;
    }

    public boolean z() {
        return getVisibility() == 0;
    }

    public TPPlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPPlayerControlView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, attributeSet);
    }

    public TPPlayerControlView(Context context, AttributeSet attributeSet, int i11, AttributeSet attributeSet2) {
        super(context, attributeSet, i11);
        this.f18510p2 = new a();
        this.f18516v2 = new b();
        int resourceId = u7.j.exo_player_control_view;
        this.f18495b1 = 5000;
        this.f18503i1 = 15000;
        this.f18509p1 = 3000;
        this.f18515v1 = 0;
        this.f18521y1 = -9223372036854775807L;
        this.f18519x1 = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, r.PlayerControlView, 0, 0);
            try {
                this.f18495b1 = typedArrayObtainStyledAttributes.getInt(r.PlayerControlView_show_rewind_button, this.f18495b1);
                this.f18503i1 = typedArrayObtainStyledAttributes.getInt(r.PlayerControlView_show_fastforward_button, this.f18503i1);
                this.f18509p1 = typedArrayObtainStyledAttributes.getInt(r.PlayerControlView_show_timeout, this.f18509p1);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(r.PlayerControlView_controller_layout_id, resourceId);
                this.f18515v1 = u(typedArrayObtainStyledAttributes, this.f18515v1);
                this.f18519x1 = typedArrayObtainStyledAttributes.getBoolean(r.PlayerControlView_show_shuffle_button, this.f18519x1);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f18514v = new u1.b();
        this.f18517w = new u1.c();
        StringBuilder sb2 = new StringBuilder();
        this.f18512r = sb2;
        this.f18513s = new Formatter(sb2, Locale.getDefault());
        this.M1 = new long[0];
        this.V1 = new boolean[0];
        this.f18496b2 = new long[0];
        this.f18504i2 = new boolean[0];
        c cVar = new c(this, null);
        this.f18493a = cVar;
        this.L = new k();
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        this.f18506o = (TextView) findViewById(u7.i.exo_duration);
        this.f18507p = (TextView) findViewById(u7.i.exo_position);
        x0 x0Var = (x0) findViewById(u7.i.exo_progress);
        this.f18511q = x0Var;
        if (x0Var != null) {
            x0Var.a(cVar);
        }
        View viewFindViewById = findViewById(u7.i.exo_play);
        this.f18498d = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar);
        }
        View viewFindViewById2 = findViewById(u7.i.exo_pause);
        this.f18499e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar);
        }
        View viewFindViewById3 = findViewById(u7.i.exo_prev);
        this.f18494b = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar);
        }
        View viewFindViewById4 = findViewById(u7.i.exo_next);
        this.f18497c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(cVar);
        }
        View viewFindViewById5 = findViewById(u7.i.exo_rew);
        this.f18501g = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(cVar);
        }
        View viewFindViewById6 = findViewById(u7.i.exo_ffwd);
        this.f18500f = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(cVar);
        }
        ImageView imageView = (ImageView) findViewById(u7.i.exo_repeat_toggle);
        this.f18502i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar);
        }
        View viewFindViewById7 = findViewById(u7.i.exo_shuffle);
        this.f18505k = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(cVar);
        }
        Resources resources = context.getResources();
        this.f18518x = resources.getDrawable(h.exo_controls_repeat_off);
        this.f18520y = resources.getDrawable(h.exo_controls_repeat_one);
        this.f18522z = resources.getDrawable(h.exo_controls_repeat_all);
        this.A = resources.getString(p.exo_controls_repeat_off_description);
        this.B = resources.getString(p.exo_controls_repeat_one_description);
        this.H = resources.getString(p.exo_controls_repeat_all_description);
    }
}
