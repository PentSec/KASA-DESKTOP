package com.google.android.exoplayer2.ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PlayerView extends FrameLayout {

    @Nullable
    private CharSequence A;
    private int B;
    private boolean H;
    private boolean I;
    private boolean L;
    private int M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f6089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final AspectRatioFrameLayout f6090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final View f6091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final View f6092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final ImageView f6094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final SubtitleView f6095g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View f6096i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final TextView f6097k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final PlayerControlView f6098o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final FrameLayout f6099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final FrameLayout f6100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private i1 f6101r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6102s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private PlayerControlView.d f6103v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6104w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private Drawable f6105x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6106y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6107z;

    private final class a implements i1.e, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u1.b f6108a = new u1.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Object f6109b;

        public a() {
        }

        @Override // com.google.android.exoplayer2.i1.e, u3.m
        public void b(u3.y videoSize) {
            PlayerView.this.l0();
        }

        @Override // com.google.android.exoplayer2.ui.PlayerControlView.d
        public void d(int visibility) {
            PlayerView.this.n0();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void e(i1.f oldPosition, i1.f newPosition, int reason) {
            if (PlayerView.this.Z() && PlayerView.this.I) {
                PlayerView.this.X();
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void m(boolean playWhenReady, int reason) {
            PlayerView.this.m0();
            PlayerView.this.o0();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.k0();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            PlayerView.Q((TextureView) view, PlayerView.this.M);
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void q(int playbackState) {
            PlayerView.this.m0();
            PlayerView.this.p0();
            PlayerView.this.o0();
        }

        @Override // com.google.android.exoplayer2.i1.e, u3.m
        public void s() {
            if (PlayerView.this.f6091c != null) {
                PlayerView.this.f6091c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, h3.j
        public void t(List<h3.a> cues) {
            if (PlayerView.this.f6095g != null) {
                PlayerView.this.f6095g.t(cues);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void z(TrackGroupArray trackGroups, r3.g selections) {
            i1 i1Var = (i1) com.google.android.exoplayer2.util.a.e(PlayerView.this.f6101r);
            u1 u1VarL = i1Var.L();
            if (u1VarL.q()) {
                this.f6109b = null;
            } else if (i1Var.r().c()) {
                Object obj = this.f6109b;
                if (obj != null) {
                    int iB = u1VarL.b(obj);
                    if (iB != -1) {
                        if (i1Var.G() == u1VarL.f(iB, this.f6108a).f5978c) {
                            return;
                        }
                    }
                    this.f6109b = null;
                }
            } else {
                this.f6109b = u1VarL.g(i1Var.z(), this.f6108a, true).f5977b;
            }
            PlayerView.this.q0(false);
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(TextureView textureView, int textureViewRotation) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && textureViewRotation != 0) {
            float f11 = width / 2.0f;
            float f12 = height / 2.0f;
            matrix.postRotate(textureViewRotation, f11, f12);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f11, f12);
        }
        textureView.setTransform(matrix);
    }

    private void R() {
        View view = this.f6091c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void S(Resources resources, ImageView logo) {
        logo.setImageDrawable(resources.getDrawable(l.exo_edit_mode_logo));
        logo.setBackgroundColor(resources.getColor(j.exo_edit_mode_background_color));
    }

    @RequiresApi(23)
    private static void U(Resources resources, ImageView logo) {
        logo.setImageDrawable(resources.getDrawable(l.exo_edit_mode_logo, null));
        logo.setBackgroundColor(resources.getColor(j.exo_edit_mode_background_color, null));
    }

    private void W() {
        ImageView imageView = this.f6094f;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f6094f.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean Y(int keyCode) {
        return keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Z() {
        i1 i1Var = this.f6101r;
        return i1Var != null && i1Var.h() && this.f6101r.v();
    }

    private void a0(boolean isForced) {
        if (!(Z() && this.I) && s0()) {
            boolean z11 = this.f6098o.J() && this.f6098o.getShowTimeoutMs() <= 0;
            boolean zH0 = h0();
            if (isForced || z11 || zH0) {
                j0(zH0);
            }
        }
    }

    private boolean d0(com.google.android.exoplayer2.y0 mediaMetadata) {
        byte[] bArr = mediaMetadata.f6929i;
        if (bArr == null) {
            return false;
        }
        return e0(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean e0(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                b0(this.f6090b, intrinsicWidth / intrinsicHeight);
                this.f6094f.setImageDrawable(drawable);
                this.f6094f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void f0(AspectRatioFrameLayout aspectRatioFrame, int resizeMode) {
        aspectRatioFrame.setResizeMode(resizeMode);
    }

    private boolean h0() {
        i1 i1Var = this.f6101r;
        if (i1Var == null) {
            return true;
        }
        int playbackState = i1Var.getPlaybackState();
        return this.H && (playbackState == 1 || playbackState == 4 || !this.f6101r.v());
    }

    private void j0(boolean showIndefinitely) {
        if (s0()) {
            this.f6098o.setShowTimeoutMs(showIndefinitely ? 0 : this.B);
            this.f6098o.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k0() {
        if (!s0() || this.f6101r == null) {
            return false;
        }
        if (!this.f6098o.J()) {
            a0(true);
        } else if (this.L) {
            this.f6098o.G();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        i1 i1Var = this.f6101r;
        u3.y yVarT = i1Var != null ? i1Var.T() : u3.y.f90597e;
        int i11 = yVarT.f90599a;
        int i12 = yVarT.f90600b;
        int i13 = yVarT.f90601c;
        float f11 = (i12 == 0 || i11 == 0) ? 0.0f : (i11 * yVarT.f90602d) / i12;
        View view = this.f6092d;
        if (view instanceof TextureView) {
            if (f11 > 0.0f && (i13 == 90 || i13 == 270)) {
                f11 = 1.0f / f11;
            }
            if (this.M != 0) {
                view.removeOnLayoutChangeListener(this.f6089a);
            }
            this.M = i13;
            if (i13 != 0) {
                this.f6092d.addOnLayoutChangeListener(this.f6089a);
            }
            Q((TextureView) this.f6092d, this.M);
        }
        b0(this.f6090b, this.f6093e ? 0.0f : f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m0() {
        /*
            r4 = this;
            android.view.View r0 = r4.f6096i
            if (r0 == 0) goto L2b
            com.google.android.exoplayer2.i1 r0 = r4.f6101r
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.getPlaybackState()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f6106y
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.google.android.exoplayer2.i1 r0 = r4.f6101r
            boolean r0 = r0.v()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = r1
        L21:
            android.view.View r0 = r4.f6096i
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerView.m0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        PlayerControlView playerControlView = this.f6098o;
        if (playerControlView == null || !this.f6102s) {
            setContentDescription(null);
        } else if (playerControlView.getVisibility() == 0) {
            setContentDescription(this.L ? getResources().getString(r.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(r.exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        if (Z() && this.I) {
            X();
        } else {
            a0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0() {
        TextView textView = this.f6097k;
        if (textView != null) {
            CharSequence charSequence = this.A;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f6097k.setVisibility(0);
            } else {
                i1 i1Var = this.f6101r;
                if (i1Var != null) {
                    i1Var.a();
                }
                this.f6097k.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(boolean isNewPlayer) {
        i1 i1Var = this.f6101r;
        if (i1Var == null || i1Var.r().c()) {
            if (this.f6107z) {
                return;
            }
            W();
            R();
            return;
        }
        if (isNewPlayer && !this.f6107z) {
            R();
        }
        r3.g gVarO = i1Var.O();
        for (int i11 = 0; i11 < gVarO.f87621a; i11++) {
            r3.f fVarA = gVarO.a(i11);
            if (fVarA != null) {
                for (int i12 = 0; i12 < fVarA.length(); i12++) {
                    if (com.google.android.exoplayer2.util.w.k(fVarA.o(i12).f4038q) == 2) {
                        W();
                        return;
                    }
                }
            }
        }
        R();
        if (r0() && (d0(i1Var.b0()) || e0(this.f6105x))) {
            return;
        }
        W();
    }

    private boolean r0() {
        if (!this.f6104w) {
            return false;
        }
        com.google.android.exoplayer2.util.a.i(this.f6094f);
        return true;
    }

    private boolean s0() {
        if (!this.f6102s) {
            return false;
        }
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        return true;
    }

    public boolean V(KeyEvent event) {
        return s0() && this.f6098o.B(event);
    }

    public void X() {
        PlayerControlView playerControlView = this.f6098o;
        if (playerControlView != null) {
            playerControlView.G();
        }
    }

    protected void b0(@Nullable AspectRatioFrameLayout contentFrame, float aspectRatio) {
        if (contentFrame != null) {
            contentFrame.setAspectRatio(aspectRatio);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        i1 i1Var = this.f6101r;
        if (i1Var != null && i1Var.h()) {
            return super.dispatchKeyEvent(event);
        }
        boolean zY = Y(event.getKeyCode());
        if (zY && s0() && !this.f6098o.J()) {
            a0(true);
            return true;
        }
        if (V(event) || super.dispatchKeyEvent(event)) {
            a0(true);
            return true;
        }
        if (zY && s0()) {
            a0(true);
        }
        return false;
    }

    public List<com.google.android.exoplayer2.ui.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f6100q;
        if (frameLayout != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f6098o;
        if (playerControlView != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(playerControlView, 0));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) com.google.android.exoplayer2.util.a.j(this.f6099p, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.H;
    }

    public boolean getControllerHideOnTouch() {
        return this.L;
    }

    public int getControllerShowTimeoutMs() {
        return this.B;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f6105x;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f6100q;
    }

    @Nullable
    public i1 getPlayer() {
        return this.f6101r;
    }

    public int getResizeMode() {
        com.google.android.exoplayer2.util.a.i(this.f6090b);
        return this.f6090b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f6095g;
    }

    public boolean getUseArtwork() {
        return this.f6104w;
    }

    public boolean getUseController() {
        return this.f6102s;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f6092d;
    }

    public void i0() {
        j0(h0());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!s0() || this.f6101r == null) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            this.P = true;
            return true;
        }
        if (action != 1 || !this.P) {
            return false;
        }
        this.P = false;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent ev2) {
        if (!s0() || this.f6101r == null) {
            return false;
        }
        a0(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return k0();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b listener) {
        com.google.android.exoplayer2.util.a.i(this.f6090b);
        this.f6090b.setAspectRatioListener(listener);
    }

    @Deprecated
    public void setControlDispatcher(com.google.android.exoplayer2.j controlDispatcher) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setControlDispatcher(controlDispatcher);
    }

    public void setControllerAutoShow(boolean controllerAutoShow) {
        this.H = controllerAutoShow;
    }

    public void setControllerHideDuringAds(boolean controllerHideDuringAds) {
        this.I = controllerHideDuringAds;
    }

    public void setControllerHideOnTouch(boolean controllerHideOnTouch) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.L = controllerHideOnTouch;
        n0();
    }

    public void setControllerShowTimeoutMs(int controllerShowTimeoutMs) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.B = controllerShowTimeoutMs;
        if (this.f6098o.J()) {
            i0();
        }
    }

    public void setControllerVisibilityListener(@Nullable PlayerControlView.d listener) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        PlayerControlView.d dVar = this.f6103v;
        if (dVar == listener) {
            return;
        }
        if (dVar != null) {
            this.f6098o.K(dVar);
        }
        this.f6103v = listener;
        if (listener != null) {
            this.f6098o.z(listener);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence message) {
        com.google.android.exoplayer2.util.a.g(this.f6097k != null);
        this.A = message;
        p0();
    }

    public void setDefaultArtwork(@Nullable Drawable defaultArtwork) {
        if (this.f6105x != defaultArtwork) {
            this.f6105x = defaultArtwork;
            q0(false);
        }
    }

    public void setErrorMessageProvider(@Nullable com.google.android.exoplayer2.util.i<? super PlaybackException> errorMessageProvider) {
        if (errorMessageProvider != null) {
            p0();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] extraAdGroupTimesMs, @Nullable boolean[] extraPlayedAdGroups) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setExtraAdGroupMarkers(extraAdGroupTimesMs, extraPlayedAdGroups);
    }

    public void setKeepContentOnPlayerReset(boolean keepContentOnPlayerReset) {
        if (this.f6107z != keepContentOnPlayerReset) {
            this.f6107z = keepContentOnPlayerReset;
            q0(false);
        }
    }

    public void setPlayer(@Nullable i1 player) {
        com.google.android.exoplayer2.util.a.g(Looper.myLooper() == Looper.getMainLooper());
        com.google.android.exoplayer2.util.a.a(player == null || player.M() == Looper.getMainLooper());
        i1 i1Var = this.f6101r;
        if (i1Var == player) {
            return;
        }
        if (i1Var != null) {
            i1Var.l(this.f6089a);
            if (i1Var.q(26)) {
                View view = this.f6092d;
                if (view instanceof TextureView) {
                    i1Var.c((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    i1Var.g((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f6095g;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f6101r = player;
        if (s0()) {
            this.f6098o.setPlayer(player);
        }
        m0();
        p0();
        q0(true);
        if (player == null) {
            X();
            return;
        }
        if (player.q(26)) {
            View view2 = this.f6092d;
            if (view2 instanceof TextureView) {
                player.f((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                player.b((SurfaceView) view2);
            }
            l0();
        }
        if (this.f6095g != null && player.q(27)) {
            this.f6095g.setCues(player.J());
        }
        player.V(this.f6089a);
        a0(false);
    }

    public void setRepeatToggleModes(int repeatToggleModes) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setRepeatToggleModes(repeatToggleModes);
    }

    public void setResizeMode(int resizeMode) {
        com.google.android.exoplayer2.util.a.i(this.f6090b);
        this.f6090b.setResizeMode(resizeMode);
    }

    public void setShowBuffering(int showBuffering) {
        if (this.f6106y != showBuffering) {
            this.f6106y = showBuffering;
            m0();
        }
    }

    public void setShowFastForwardButton(boolean showFastForwardButton) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setShowFastForwardButton(showFastForwardButton);
    }

    public void setShowMultiWindowTimeBar(boolean showMultiWindowTimeBar) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setShowMultiWindowTimeBar(showMultiWindowTimeBar);
    }

    public void setShowNextButton(boolean showNextButton) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setShowNextButton(showNextButton);
    }

    public void setShowPreviousButton(boolean showPreviousButton) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setShowPreviousButton(showPreviousButton);
    }

    public void setShowRewindButton(boolean showRewindButton) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setShowRewindButton(showRewindButton);
    }

    public void setShowShuffleButton(boolean showShuffleButton) {
        com.google.android.exoplayer2.util.a.i(this.f6098o);
        this.f6098o.setShowShuffleButton(showShuffleButton);
    }

    public void setShutterBackgroundColor(int color) {
        View view = this.f6091c;
        if (view != null) {
            view.setBackgroundColor(color);
        }
    }

    public void setUseArtwork(boolean useArtwork) {
        com.google.android.exoplayer2.util.a.g((useArtwork && this.f6094f == null) ? false : true);
        if (this.f6104w != useArtwork) {
            this.f6104w = useArtwork;
            q0(false);
        }
    }

    public void setUseController(boolean useController) {
        com.google.android.exoplayer2.util.a.g((useController && this.f6098o == null) ? false : true);
        if (this.f6102s == useController) {
            return;
        }
        this.f6102s = useController;
        if (s0()) {
            this.f6098o.setPlayer(this.f6101r);
        } else {
            PlayerControlView playerControlView = this.f6098o;
            if (playerControlView != null) {
                playerControlView.G();
                this.f6098o.setPlayer(null);
            }
        }
        n0();
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        View view = this.f6092d;
        if (view instanceof SurfaceView) {
            view.setVisibility(visibility);
        }
    }

    public PlayerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        int i11;
        boolean z11;
        int i12;
        int integer;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        boolean z14;
        boolean z15;
        int i15;
        boolean z16;
        boolean z17;
        boolean z18;
        int i16;
        boolean z19;
        super(context, attrs, defStyleAttr);
        a aVar = new a();
        this.f6089a = aVar;
        if (isInEditMode()) {
            this.f6090b = null;
            this.f6091c = null;
            this.f6092d = null;
            this.f6093e = false;
            this.f6094f = null;
            this.f6095g = null;
            this.f6096i = null;
            this.f6097k = null;
            this.f6098o = null;
            this.f6099p = null;
            this.f6100q = null;
            ImageView imageView = new ImageView(context);
            if (com.google.android.exoplayer2.util.s0.f6669a >= 23) {
                U(getResources(), imageView);
            } else {
                S(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = p.exo_player_view;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, t.PlayerView, 0, 0);
            try {
                int i18 = t.PlayerView_shutter_background_color;
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i18);
                int color = typedArrayObtainStyledAttributes.getColor(i18, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(t.PlayerView_player_layout_id, i17);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(t.PlayerView_default_artwork, 0);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_use_controller, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(t.PlayerView_surface_type, 1);
                int i21 = typedArrayObtainStyledAttributes.getInt(t.PlayerView_resize_mode, 0);
                int i22 = typedArrayObtainStyledAttributes.getInt(t.PlayerView_show_timeout, 5000);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_hide_on_touch, true);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_auto_show, true);
                integer = typedArrayObtainStyledAttributes.getInteger(t.PlayerView_show_buffering, 0);
                this.f6107z = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_keep_content_on_player_reset, this.f6107z);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                z13 = z23;
                z11 = z24;
                i12 = i21;
                z16 = z22;
                i15 = resourceId2;
                z15 = z21;
                z14 = zHasValue;
                i14 = color;
                i13 = i19;
                z12 = z25;
                i17 = resourceId;
                i11 = i22;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            i11 = 5000;
            z11 = true;
            i12 = 0;
            integer = 0;
            z12 = true;
            z13 = true;
            i13 = 1;
            i14 = 0;
            z14 = false;
            z15 = true;
            i15 = 0;
            z16 = true;
        }
        LayoutInflater.from(context).inflate(i17, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(n.exo_content_frame);
        this.f6090b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            f0(aspectRatioFrameLayout, i12);
        }
        View viewFindViewById = findViewById(n.exo_shutter);
        this.f6091c = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i13 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i13 == 2) {
                z17 = true;
                this.f6092d = new TextureView(context);
            } else if (i13 != 3) {
                if (i13 != 4) {
                    this.f6092d = new SurfaceView(context);
                } else {
                    try {
                        int i23 = VideoDecoderGLSurfaceView.f6743b;
                        this.f6092d = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
                z17 = true;
            } else {
                try {
                    int i24 = SphericalGLSurfaceView.f6760r;
                    z17 = true;
                    this.f6092d = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    z19 = true;
                    this.f6092d.setLayoutParams(layoutParams);
                    this.f6092d.setOnClickListener(aVar);
                    this.f6092d.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f6092d, 0);
                    z18 = z19;
                } catch (Exception e12) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e12);
                }
            }
            z19 = false;
            this.f6092d.setLayoutParams(layoutParams);
            this.f6092d.setOnClickListener(aVar);
            this.f6092d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f6092d, 0);
            z18 = z19;
        } else {
            z17 = true;
            this.f6092d = null;
            z18 = false;
        }
        this.f6093e = z18;
        this.f6099p = (FrameLayout) findViewById(n.exo_ad_overlay);
        this.f6100q = (FrameLayout) findViewById(n.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(n.exo_artwork);
        this.f6094f = imageView2;
        this.f6104w = (!z15 || imageView2 == null) ? false : z17;
        if (i15 != 0) {
            this.f6105x = ContextCompat.getDrawable(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(n.exo_subtitles);
        this.f6095g = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(n.exo_buffering);
        this.f6096i = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f6106y = integer;
        TextView textView = (TextView) findViewById(n.exo_error_message);
        this.f6097k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i25 = n.exo_controller;
        PlayerControlView playerControlView = (PlayerControlView) findViewById(i25);
        View viewFindViewById3 = findViewById(n.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f6098o = playerControlView;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attrs);
            this.f6098o = playerControlView2;
            playerControlView2.setId(i25);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i16 = 0;
            this.f6098o = null;
        }
        PlayerControlView playerControlView3 = this.f6098o;
        this.B = playerControlView3 != null ? i11 : i16;
        this.L = z13;
        this.H = z11;
        this.I = z12;
        this.f6102s = (!z16 || playerControlView3 == null) ? i16 : z17;
        X();
        n0();
        PlayerControlView playerControlView4 = this.f6098o;
        if (playerControlView4 != null) {
            playerControlView4.z(aVar);
        }
    }
}
