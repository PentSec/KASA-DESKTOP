package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.ui.x0;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {
    private final Runnable A;
    private final Drawable B;
    private final Drawable H;
    private final Drawable I;
    private final String L;
    private final String M;
    private boolean M1;
    private final String P;
    private final Drawable Q;
    private boolean V1;
    private boolean V2;
    private final Drawable W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<d> f6049b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final float f6050b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f6051b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final View f6052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final View f6053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final View f6054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View f6055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final View f6056g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View f6057i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final String f6058i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f6059i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final ImageView f6060k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private long f6061m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private long[] f6062n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final ImageView f6063o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean[] f6064o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View f6065p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final float f6066p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final String f6067p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f6068p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f6069p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private long[] f6070p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final TextView f6071q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean[] f6072q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final TextView f6073r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private long f6074r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final x0 f6075s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final StringBuilder f6076v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private i1 f6077v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f6078v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f6079v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Formatter f6080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final u1.b f6081x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private com.google.android.exoplayer2.j f6082x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f6083x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final u1.c f6084y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f6085y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f6086y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Runnable f6087z;

    private final class b implements i1.e, x0.a, View.OnClickListener {
        private b() {
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void B(x0 timeBar, long position) {
            if (PlayerControlView.this.f6073r != null) {
                PlayerControlView.this.f6073r.setText(com.google.android.exoplayer2.util.s0.a0(PlayerControlView.this.f6076v, PlayerControlView.this.f6080w, position));
            }
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void C(x0 timeBar, long position) {
            PlayerControlView.this.f6051b2 = true;
            if (PlayerControlView.this.f6073r != null) {
                PlayerControlView.this.f6073r.setText(com.google.android.exoplayer2.util.s0.a0(PlayerControlView.this.f6076v, PlayerControlView.this.f6080w, position));
            }
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void d(x0 timeBar, long position, boolean canceled) {
            PlayerControlView.this.f6051b2 = false;
            if (canceled || PlayerControlView.this.f6077v1 == null) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.N(playerControlView.f6077v1, position);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i1 i1Var = PlayerControlView.this.f6077v1;
            if (i1Var == null) {
                return;
            }
            if (PlayerControlView.this.f6053d == view) {
                PlayerControlView.this.f6082x1.i(i1Var);
                return;
            }
            if (PlayerControlView.this.f6052c == view) {
                PlayerControlView.this.f6082x1.h(i1Var);
                return;
            }
            if (PlayerControlView.this.f6056g == view) {
                if (i1Var.getPlaybackState() != 4) {
                    PlayerControlView.this.f6082x1.e(i1Var);
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f6057i == view) {
                PlayerControlView.this.f6082x1.k(i1Var);
                return;
            }
            if (PlayerControlView.this.f6054e == view) {
                PlayerControlView.this.D(i1Var);
                return;
            }
            if (PlayerControlView.this.f6055f == view) {
                PlayerControlView.this.C(i1Var);
            } else if (PlayerControlView.this.f6060k == view) {
                PlayerControlView.this.f6082x1.d(i1Var, com.google.android.exoplayer2.util.f0.a(i1Var.getRepeatMode(), PlayerControlView.this.f6078v2));
            } else if (PlayerControlView.this.f6063o == view) {
                PlayerControlView.this.f6082x1.c(i1Var, !i1Var.Z());
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void x(i1 player, i1.d events) {
            if (events.b(5, 6)) {
                PlayerControlView.this.T();
            }
            if (events.b(5, 6, 8)) {
                PlayerControlView.this.U();
            }
            if (events.a(9)) {
                PlayerControlView.this.V();
            }
            if (events.a(10)) {
                PlayerControlView.this.W();
            }
            if (events.b(9, 10, 12, 0)) {
                PlayerControlView.this.S();
            }
            if (events.b(12, 0)) {
                PlayerControlView.this.X();
            }
        }
    }

    public interface c {
    }

    public interface d {
        void d(int visibility);
    }

    static {
        com.google.android.exoplayer2.t0.a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    private static boolean A(u1 timeline, u1.c window) {
        if (timeline.p() > 100) {
            return false;
        }
        int iP = timeline.p();
        for (int i11 = 0; i11 < iP; i11++) {
            if (timeline.n(i11, window).f6000n == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(i1 player) {
        this.f6082x1.j(player, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(i1 player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1) {
            this.f6082x1.g(player);
        } else if (playbackState == 4) {
            M(player, player.G(), -9223372036854775807L);
        }
        this.f6082x1.j(player, true);
    }

    private void E(i1 player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !player.v()) {
            D(player);
        } else {
            C(player);
        }
    }

    private static int F(TypedArray a11, int defaultValue) {
        return a11.getInt(t.PlayerControlView_repeat_toggle_modes, defaultValue);
    }

    private void H() {
        removeCallbacks(this.A);
        if (this.f6059i2 <= 0) {
            this.f6061m4 = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i11 = this.f6059i2;
        this.f6061m4 = jUptimeMillis + ((long) i11);
        if (this.f6085y1) {
            postDelayed(this.A, i11);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static boolean I(int keyCode) {
        return keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88;
    }

    private void L() {
        View view;
        View view2;
        boolean zO = O();
        if (!zO && (view2 = this.f6054e) != null) {
            view2.requestFocus();
        } else {
            if (!zO || (view = this.f6055f) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private boolean M(i1 player, int windowIndex, long positionMs) {
        return this.f6082x1.b(player, windowIndex, positionMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(i1 player, long positionMs) {
        int iG;
        u1 u1VarL = player.L();
        if (this.V1 && !u1VarL.q()) {
            int iP = u1VarL.p();
            iG = 0;
            while (true) {
                long jD = u1VarL.n(iG, this.f6084y).d();
                if (positionMs < jD) {
                    break;
                }
                if (iG == iP - 1) {
                    positionMs = jD;
                    break;
                } else {
                    positionMs -= jD;
                    iG++;
                }
            }
        } else {
            iG = player.G();
        }
        M(player, iG, positionMs);
        U();
    }

    private boolean O() {
        i1 i1Var = this.f6077v1;
        return (i1Var == null || i1Var.getPlaybackState() == 4 || this.f6077v1.getPlaybackState() == 1 || !this.f6077v1.v()) ? false : true;
    }

    private void Q() {
        T();
        S();
        V();
        W();
        X();
    }

    private void R(boolean visible, boolean enabled, @Nullable View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(enabled);
        view.setAlpha(enabled ? this.f6066p0 : this.f6050b1);
        view.setVisibility(visible ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        boolean z11;
        boolean zQ;
        boolean z12;
        boolean z13;
        if (J() && this.f6085y1) {
            i1 i1Var = this.f6077v1;
            boolean z14 = false;
            if (i1Var != null) {
                boolean zQ2 = i1Var.q(4);
                boolean zQ3 = i1Var.q(6);
                z13 = i1Var.q(10) && this.f6082x1.f();
                if (i1Var.q(11) && this.f6082x1.l()) {
                    z14 = true;
                }
                zQ = i1Var.q(8);
                z11 = z14;
                z14 = zQ3;
                z12 = zQ2;
            } else {
                z11 = false;
                zQ = false;
                z12 = false;
                z13 = false;
            }
            R(this.V2, z14, this.f6052c);
            R(this.f6083x2, z13, this.f6057i);
            R(this.f6086y2, z11, this.f6056g);
            R(this.f6069p3, zQ, this.f6053d);
            x0 x0Var = this.f6075s;
            if (x0Var != null) {
                x0Var.setEnabled(z12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        boolean z11;
        if (J() && this.f6085y1) {
            boolean zO = O();
            View view = this.f6054e;
            if (view != null) {
                z11 = (zO && view.isFocused()) | false;
                this.f6054e.setVisibility(zO ? 8 : 0);
            } else {
                z11 = false;
            }
            View view2 = this.f6055f;
            if (view2 != null) {
                z11 |= !zO && view2.isFocused();
                this.f6055f.setVisibility(zO ? 0 : 8);
            }
            if (z11) {
                L();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        long jU;
        long jD;
        if (J() && this.f6085y1) {
            i1 i1Var = this.f6077v1;
            if (i1Var != null) {
                jU = this.f6074r4 + i1Var.U();
                jD = this.f6074r4 + i1Var.D();
            } else {
                jU = 0;
                jD = 0;
            }
            TextView textView = this.f6073r;
            if (textView != null && !this.f6051b2) {
                textView.setText(com.google.android.exoplayer2.util.s0.a0(this.f6076v, this.f6080w, jU));
            }
            x0 x0Var = this.f6075s;
            if (x0Var != null) {
                x0Var.setPosition(jU);
                this.f6075s.setBufferedPosition(jD);
            }
            removeCallbacks(this.f6087z);
            int playbackState = i1Var == null ? 1 : i1Var.getPlaybackState();
            if (i1Var == null || !i1Var.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f6087z, 1000L);
                return;
            }
            x0 x0Var2 = this.f6075s;
            long jMin = Math.min(x0Var2 != null ? x0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (jU % 1000));
            float f11 = i1Var.e().f4672a;
            postDelayed(this.f6087z, com.google.android.exoplayer2.util.s0.r(f11 > 0.0f ? (long) (jMin / f11) : 1000L, this.f6068p2, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        ImageView imageView;
        if (J() && this.f6085y1 && (imageView = this.f6060k) != null) {
            if (this.f6078v2 == 0) {
                R(false, false, imageView);
                return;
            }
            i1 i1Var = this.f6077v1;
            if (i1Var == null) {
                R(true, false, imageView);
                this.f6060k.setImageDrawable(this.B);
                this.f6060k.setContentDescription(this.L);
                return;
            }
            R(true, true, imageView);
            int repeatMode = i1Var.getRepeatMode();
            if (repeatMode == 0) {
                this.f6060k.setImageDrawable(this.B);
                this.f6060k.setContentDescription(this.L);
            } else if (repeatMode == 1) {
                this.f6060k.setImageDrawable(this.H);
                this.f6060k.setContentDescription(this.M);
            } else if (repeatMode == 2) {
                this.f6060k.setImageDrawable(this.I);
                this.f6060k.setContentDescription(this.P);
            }
            this.f6060k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        ImageView imageView;
        if (J() && this.f6085y1 && (imageView = this.f6063o) != null) {
            i1 i1Var = this.f6077v1;
            if (!this.f6079v3) {
                R(false, false, imageView);
                return;
            }
            if (i1Var == null) {
                R(true, false, imageView);
                this.f6063o.setImageDrawable(this.W);
                this.f6063o.setContentDescription(this.f6067p1);
            } else {
                R(true, true, imageView);
                this.f6063o.setImageDrawable(i1Var.Z() ? this.Q : this.W);
                this.f6063o.setContentDescription(i1Var.Z() ? this.f6058i1 : this.f6067p1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X() {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.X():void");
    }

    public boolean B(KeyEvent event) {
        int keyCode = event.getKeyCode();
        i1 i1Var = this.f6077v1;
        if (i1Var == null || !I(keyCode)) {
            return false;
        }
        if (event.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (i1Var.getPlaybackState() == 4) {
                return true;
            }
            this.f6082x1.e(i1Var);
            return true;
        }
        if (keyCode == 89) {
            this.f6082x1.k(i1Var);
            return true;
        }
        if (event.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            E(i1Var);
            return true;
        }
        if (keyCode == 87) {
            this.f6082x1.i(i1Var);
            return true;
        }
        if (keyCode == 88) {
            this.f6082x1.h(i1Var);
            return true;
        }
        if (keyCode == 126) {
            D(i1Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        C(i1Var);
        return true;
    }

    public void G() {
        if (J()) {
            setVisibility(8);
            Iterator<d> it = this.f6049b.iterator();
            while (it.hasNext()) {
                it.next().d(getVisibility());
            }
            removeCallbacks(this.f6087z);
            removeCallbacks(this.A);
            this.f6061m4 = -9223372036854775807L;
        }
    }

    public boolean J() {
        return getVisibility() == 0;
    }

    public void K(d listener) {
        this.f6049b.remove(listener);
    }

    public void P() {
        if (!J()) {
            setVisibility(0);
            Iterator<d> it = this.f6049b.iterator();
            while (it.hasNext()) {
                it.next().d(getVisibility());
            }
            Q();
            L();
        }
        H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        return B(event) || super.dispatchKeyEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 0) {
            removeCallbacks(this.A);
        } else if (ev2.getAction() == 1) {
            H();
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Nullable
    public i1 getPlayer() {
        return this.f6077v1;
    }

    public int getRepeatToggleModes() {
        return this.f6078v2;
    }

    public boolean getShowShuffleButton() {
        return this.f6079v3;
    }

    public int getShowTimeoutMs() {
        return this.f6059i2;
    }

    public boolean getShowVrButton() {
        View view = this.f6065p;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6085y1 = true;
        long j11 = this.f6061m4;
        if (j11 != -9223372036854775807L) {
            long jUptimeMillis = j11 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                G();
            } else {
                postDelayed(this.A, jUptimeMillis);
            }
        } else if (J()) {
            H();
        }
        Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6085y1 = false;
        removeCallbacks(this.f6087z);
        removeCallbacks(this.A);
    }

    @Deprecated
    public void setControlDispatcher(com.google.android.exoplayer2.j controlDispatcher) {
        if (this.f6082x1 != controlDispatcher) {
            this.f6082x1 = controlDispatcher;
            S();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] extraAdGroupTimesMs, @Nullable boolean[] extraPlayedAdGroups) {
        if (extraAdGroupTimesMs == null) {
            this.f6070p4 = new long[0];
            this.f6072q4 = new boolean[0];
        } else {
            boolean[] zArr = (boolean[]) com.google.android.exoplayer2.util.a.e(extraPlayedAdGroups);
            com.google.android.exoplayer2.util.a.a(extraAdGroupTimesMs.length == zArr.length);
            this.f6070p4 = extraAdGroupTimesMs;
            this.f6072q4 = zArr;
        }
        X();
    }

    public void setPlayer(@Nullable i1 player) {
        boolean z11 = true;
        com.google.android.exoplayer2.util.a.g(Looper.myLooper() == Looper.getMainLooper());
        if (player != null && player.M() != Looper.getMainLooper()) {
            z11 = false;
        }
        com.google.android.exoplayer2.util.a.a(z11);
        i1 i1Var = this.f6077v1;
        if (i1Var == player) {
            return;
        }
        if (i1Var != null) {
            i1Var.l(this.f6048a);
        }
        this.f6077v1 = player;
        if (player != null) {
            player.V(this.f6048a);
        }
        Q();
    }

    public void setRepeatToggleModes(int repeatToggleModes) {
        this.f6078v2 = repeatToggleModes;
        i1 i1Var = this.f6077v1;
        if (i1Var != null) {
            int repeatMode = i1Var.getRepeatMode();
            if (repeatToggleModes == 0 && repeatMode != 0) {
                this.f6082x1.d(this.f6077v1, 0);
            } else if (repeatToggleModes == 1 && repeatMode == 2) {
                this.f6082x1.d(this.f6077v1, 1);
            } else if (repeatToggleModes == 2 && repeatMode == 1) {
                this.f6082x1.d(this.f6077v1, 2);
            }
        }
        V();
    }

    public void setShowFastForwardButton(boolean showFastForwardButton) {
        this.f6086y2 = showFastForwardButton;
        S();
    }

    public void setShowMultiWindowTimeBar(boolean showMultiWindowTimeBar) {
        this.M1 = showMultiWindowTimeBar;
        X();
    }

    public void setShowNextButton(boolean showNextButton) {
        this.f6069p3 = showNextButton;
        S();
    }

    public void setShowPreviousButton(boolean showPreviousButton) {
        this.V2 = showPreviousButton;
        S();
    }

    public void setShowRewindButton(boolean showRewindButton) {
        this.f6083x2 = showRewindButton;
        S();
    }

    public void setShowShuffleButton(boolean showShuffleButton) {
        this.f6079v3 = showShuffleButton;
        W();
    }

    public void setShowTimeoutMs(int showTimeoutMs) {
        this.f6059i2 = showTimeoutMs;
        if (J()) {
            H();
        }
    }

    public void setShowVrButton(boolean showVrButton) {
        View view = this.f6065p;
        if (view != null) {
            view.setVisibility(showVrButton ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int minUpdateIntervalMs) {
        this.f6068p2 = com.google.android.exoplayer2.util.s0.q(minUpdateIntervalMs, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f6065p;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            R(getShowVrButton(), onClickListener != null, this.f6065p);
        }
    }

    public void z(d listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f6049b.add(listener);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, attrs);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, @Nullable AttributeSet playbackAttrs) {
        super(context, attrs, defStyleAttr);
        int resourceId = p.exo_player_control_view;
        this.f6059i2 = 5000;
        this.f6078v2 = 0;
        this.f6068p2 = 200;
        this.f6061m4 = -9223372036854775807L;
        this.f6083x2 = true;
        this.f6086y2 = true;
        this.V2 = true;
        this.f6069p3 = true;
        this.f6079v3 = false;
        if (playbackAttrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(playbackAttrs, t.PlayerControlView, 0, 0);
            try {
                this.f6059i2 = typedArrayObtainStyledAttributes.getInt(t.PlayerControlView_show_timeout, this.f6059i2);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(t.PlayerControlView_controller_layout_id, resourceId);
                this.f6078v2 = F(typedArrayObtainStyledAttributes, this.f6078v2);
                this.f6083x2 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerControlView_show_rewind_button, this.f6083x2);
                this.f6086y2 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerControlView_show_fastforward_button, this.f6086y2);
                this.V2 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerControlView_show_previous_button, this.V2);
                this.f6069p3 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerControlView_show_next_button, this.f6069p3);
                this.f6079v3 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerControlView_show_shuffle_button, this.f6079v3);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(t.PlayerControlView_time_bar_min_update_interval, this.f6068p2));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f6049b = new CopyOnWriteArrayList<>();
        this.f6081x = new u1.b();
        this.f6084y = new u1.c();
        StringBuilder sb2 = new StringBuilder();
        this.f6076v = sb2;
        this.f6080w = new Formatter(sb2, Locale.getDefault());
        this.f6062n4 = new long[0];
        this.f6064o4 = new boolean[0];
        this.f6070p4 = new long[0];
        this.f6072q4 = new boolean[0];
        b bVar = new b();
        this.f6048a = bVar;
        this.f6082x1 = new com.google.android.exoplayer2.k();
        this.f6087z = new Runnable() { // from class: com.google.android.exoplayer2.ui.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f6265a.U();
            }
        };
        this.A = new Runnable() { // from class: com.google.android.exoplayer2.ui.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f6267a.G();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        int i11 = n.exo_progress;
        x0 x0Var = (x0) findViewById(i11);
        View viewFindViewById = findViewById(n.exo_progress_placeholder);
        if (x0Var != null) {
            this.f6075s = x0Var;
        } else if (viewFindViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, playbackAttrs);
            defaultTimeBar.setId(i11);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.f6075s = defaultTimeBar;
        } else {
            this.f6075s = null;
        }
        this.f6071q = (TextView) findViewById(n.exo_duration);
        this.f6073r = (TextView) findViewById(n.exo_position);
        x0 x0Var2 = this.f6075s;
        if (x0Var2 != null) {
            x0Var2.a(bVar);
        }
        View viewFindViewById2 = findViewById(n.exo_play);
        this.f6054e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(bVar);
        }
        View viewFindViewById3 = findViewById(n.exo_pause);
        this.f6055f = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(bVar);
        }
        View viewFindViewById4 = findViewById(n.exo_prev);
        this.f6052c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(bVar);
        }
        View viewFindViewById5 = findViewById(n.exo_next);
        this.f6053d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(bVar);
        }
        View viewFindViewById6 = findViewById(n.exo_rew);
        this.f6057i = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(bVar);
        }
        View viewFindViewById7 = findViewById(n.exo_ffwd);
        this.f6056g = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(n.exo_repeat_toggle);
        this.f6060k = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(n.exo_shuffle);
        this.f6063o = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View viewFindViewById8 = findViewById(n.exo_vr);
        this.f6065p = viewFindViewById8;
        setShowVrButton(false);
        R(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.f6066p0 = resources.getInteger(o.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f6050b1 = resources.getInteger(o.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.B = resources.getDrawable(l.exo_controls_repeat_off);
        this.H = resources.getDrawable(l.exo_controls_repeat_one);
        this.I = resources.getDrawable(l.exo_controls_repeat_all);
        this.Q = resources.getDrawable(l.exo_controls_shuffle_on);
        this.W = resources.getDrawable(l.exo_controls_shuffle_off);
        this.L = resources.getString(r.exo_controls_repeat_off_description);
        this.M = resources.getString(r.exo_controls_repeat_one_description);
        this.P = resources.getString(r.exo_controls_repeat_all_description);
        this.f6058i1 = resources.getString(r.exo_controls_shuffle_on_description);
        this.f6067p1 = resources.getString(r.exo_controls_shuffle_off_description);
    }

    public void setProgressUpdateListener(@Nullable c listener) {
    }
}
