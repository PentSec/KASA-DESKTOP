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
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StyledPlayerView extends FrameLayout {

    @Nullable
    private CharSequence A;
    private int B;
    private boolean H;
    private boolean I;
    private boolean L;
    private int M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f6185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final AspectRatioFrameLayout f6186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final View f6187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final View f6188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final ImageView f6190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final SubtitleView f6191g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View f6192i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final TextView f6193k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final StyledPlayerControlView f6194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final FrameLayout f6195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final FrameLayout f6196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private i1 f6197r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6198s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private StyledPlayerControlView.m f6199v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6200w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private Drawable f6201x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6202y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6203z;

    private final class a implements i1.e, View.OnLayoutChangeListener, View.OnClickListener, StyledPlayerControlView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u1.b f6204a = new u1.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Object f6205b;

        public a() {
        }

        @Override // com.google.android.exoplayer2.i1.e, u3.m
        public void b(u3.y videoSize) {
            StyledPlayerView.this.G();
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.m
        public void d(int visibility) {
            StyledPlayerView.this.I();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void e(i1.f oldPosition, i1.f newPosition, int reason) {
            if (StyledPlayerView.this.w() && StyledPlayerView.this.I) {
                StyledPlayerView.this.u();
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void m(boolean playWhenReady, int reason) {
            StyledPlayerView.this.H();
            StyledPlayerView.this.J();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerView.this.F();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            StyledPlayerView.o((TextureView) view, StyledPlayerView.this.M);
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void q(int playbackState) {
            StyledPlayerView.this.H();
            StyledPlayerView.this.K();
            StyledPlayerView.this.J();
        }

        @Override // com.google.android.exoplayer2.i1.e, u3.m
        public void s() {
            if (StyledPlayerView.this.f6187c != null) {
                StyledPlayerView.this.f6187c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, h3.j
        public void t(List<h3.a> cues) {
            if (StyledPlayerView.this.f6191g != null) {
                StyledPlayerView.this.f6191g.t(cues);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void z(TrackGroupArray trackGroups, r3.g selections) {
            i1 i1Var = (i1) com.google.android.exoplayer2.util.a.e(StyledPlayerView.this.f6197r);
            u1 u1VarL = i1Var.L();
            if (u1VarL.q()) {
                this.f6205b = null;
            } else if (i1Var.r().c()) {
                Object obj = this.f6205b;
                if (obj != null) {
                    int iB = u1VarL.b(obj);
                    if (iB != -1) {
                        if (i1Var.G() == u1VarL.f(iB, this.f6204a).f5978c) {
                            return;
                        }
                    }
                    this.f6205b = null;
                }
            } else {
                this.f6205b = u1VarL.g(i1Var.z(), this.f6204a, true).f5977b;
            }
            StyledPlayerView.this.L(false);
        }
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }

    private boolean A(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                y(this.f6186b, intrinsicWidth / intrinsicHeight);
                this.f6190f.setImageDrawable(drawable);
                this.f6190f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void B(AspectRatioFrameLayout aspectRatioFrame, int resizeMode) {
        aspectRatioFrame.setResizeMode(resizeMode);
    }

    private boolean C() {
        i1 i1Var = this.f6197r;
        if (i1Var == null) {
            return true;
        }
        int playbackState = i1Var.getPlaybackState();
        return this.H && !this.f6197r.L().q() && (playbackState == 1 || playbackState == 4 || !((i1) com.google.android.exoplayer2.util.a.e(this.f6197r)).v());
    }

    private void E(boolean showIndefinitely) {
        if (N()) {
            this.f6194o.setShowTimeoutMs(showIndefinitely ? 0 : this.B);
            this.f6194o.t0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F() {
        if (N() && this.f6197r != null) {
            if (!this.f6194o.h0()) {
                x(true);
                return true;
            }
            if (this.L) {
                this.f6194o.d0();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        i1 i1Var = this.f6197r;
        u3.y yVarT = i1Var != null ? i1Var.T() : u3.y.f90597e;
        int i11 = yVarT.f90599a;
        int i12 = yVarT.f90600b;
        int i13 = yVarT.f90601c;
        float f11 = (i12 == 0 || i11 == 0) ? 0.0f : (i11 * yVarT.f90602d) / i12;
        View view = this.f6188d;
        if (view instanceof TextureView) {
            if (f11 > 0.0f && (i13 == 90 || i13 == 270)) {
                f11 = 1.0f / f11;
            }
            if (this.M != 0) {
                view.removeOnLayoutChangeListener(this.f6185a);
            }
            this.M = i13;
            if (i13 != 0) {
                this.f6188d.addOnLayoutChangeListener(this.f6185a);
            }
            o((TextureView) this.f6188d, this.M);
        }
        y(this.f6186b, this.f6189e ? 0.0f : f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H() {
        /*
            r4 = this;
            android.view.View r0 = r4.f6192i
            if (r0 == 0) goto L2b
            com.google.android.exoplayer2.i1 r0 = r4.f6197r
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.getPlaybackState()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f6202y
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.google.android.exoplayer2.i1 r0 = r4.f6197r
            boolean r0 = r0.v()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = r1
        L21:
            android.view.View r0 = r4.f6192i
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.StyledPlayerView.H():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        StyledPlayerControlView styledPlayerControlView = this.f6194o;
        if (styledPlayerControlView == null || !this.f6198s) {
            setContentDescription(null);
        } else if (styledPlayerControlView.h0()) {
            setContentDescription(this.L ? getResources().getString(r.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(r.exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (w() && this.I) {
            u();
        } else {
            x(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        TextView textView = this.f6193k;
        if (textView != null) {
            CharSequence charSequence = this.A;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f6193k.setVisibility(0);
            } else {
                i1 i1Var = this.f6197r;
                if (i1Var != null) {
                    i1Var.a();
                }
                this.f6193k.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(boolean isNewPlayer) {
        i1 i1Var = this.f6197r;
        if (i1Var == null || i1Var.r().c()) {
            if (this.f6203z) {
                return;
            }
            t();
            p();
            return;
        }
        if (isNewPlayer && !this.f6203z) {
            p();
        }
        r3.g gVarO = i1Var.O();
        for (int i11 = 0; i11 < gVarO.f87621a; i11++) {
            r3.f fVarA = gVarO.a(i11);
            if (fVarA != null) {
                for (int i12 = 0; i12 < fVarA.length(); i12++) {
                    if (com.google.android.exoplayer2.util.w.k(fVarA.o(i12).f4038q) == 2) {
                        t();
                        return;
                    }
                }
            }
        }
        p();
        if (M() && (z(i1Var.b0()) || A(this.f6201x))) {
            return;
        }
        t();
    }

    private boolean M() {
        if (!this.f6200w) {
            return false;
        }
        com.google.android.exoplayer2.util.a.i(this.f6190f);
        return true;
    }

    private boolean N() {
        if (!this.f6198s) {
            return false;
        }
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(TextureView textureView, int textureViewRotation) {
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

    private void p() {
        View view = this.f6187c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void q(Resources resources, ImageView logo) {
        logo.setImageDrawable(resources.getDrawable(l.exo_edit_mode_logo));
        logo.setBackgroundColor(resources.getColor(j.exo_edit_mode_background_color));
    }

    @RequiresApi(23)
    private static void r(Resources resources, ImageView logo) {
        logo.setImageDrawable(resources.getDrawable(l.exo_edit_mode_logo, null));
        logo.setBackgroundColor(resources.getColor(j.exo_edit_mode_background_color, null));
    }

    private void t() {
        ImageView imageView = this.f6190f;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f6190f.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean v(int keyCode) {
        return keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w() {
        i1 i1Var = this.f6197r;
        return i1Var != null && i1Var.h() && this.f6197r.v();
    }

    private void x(boolean isForced) {
        if (!(w() && this.I) && N()) {
            boolean z11 = this.f6194o.h0() && this.f6194o.getShowTimeoutMs() <= 0;
            boolean zC = C();
            if (isForced || z11 || zC) {
                E(zC);
            }
        }
    }

    private boolean z(com.google.android.exoplayer2.y0 mediaMetadata) {
        byte[] bArr = mediaMetadata.f6929i;
        if (bArr == null) {
            return false;
        }
        return A(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    public void D() {
        E(C());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        i1 i1Var = this.f6197r;
        if (i1Var != null && i1Var.h()) {
            return super.dispatchKeyEvent(event);
        }
        boolean zV = v(event.getKeyCode());
        if (zV && N() && !this.f6194o.h0()) {
            x(true);
            return true;
        }
        if (s(event) || super.dispatchKeyEvent(event)) {
            x(true);
            return true;
        }
        if (zV && N()) {
            x(true);
        }
        return false;
    }

    public List<com.google.android.exoplayer2.ui.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f6196q;
        if (frameLayout != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f6194o;
        if (styledPlayerControlView != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(styledPlayerControlView, 0));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) com.google.android.exoplayer2.util.a.j(this.f6195p, "exo_ad_overlay must be present for ad playback");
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
        return this.f6201x;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f6196q;
    }

    @Nullable
    public i1 getPlayer() {
        return this.f6197r;
    }

    public int getResizeMode() {
        com.google.android.exoplayer2.util.a.i(this.f6186b);
        return this.f6186b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f6191g;
    }

    public boolean getUseArtwork() {
        return this.f6200w;
    }

    public boolean getUseController() {
        return this.f6198s;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f6188d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!N() || this.f6197r == null) {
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
        return performClick();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent ev2) {
        if (!N() || this.f6197r == null) {
            return false;
        }
        x(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return F();
    }

    public boolean s(KeyEvent event) {
        return N() && this.f6194o.W(event);
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b listener) {
        com.google.android.exoplayer2.util.a.i(this.f6186b);
        this.f6186b.setAspectRatioListener(listener);
    }

    @Deprecated
    public void setControlDispatcher(com.google.android.exoplayer2.j controlDispatcher) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setControlDispatcher(controlDispatcher);
    }

    public void setControllerAutoShow(boolean controllerAutoShow) {
        this.H = controllerAutoShow;
    }

    public void setControllerHideDuringAds(boolean controllerHideDuringAds) {
        this.I = controllerHideDuringAds;
    }

    public void setControllerHideOnTouch(boolean controllerHideOnTouch) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.L = controllerHideOnTouch;
        I();
    }

    public void setControllerOnFullScreenModeChangedListener(@Nullable StyledPlayerControlView.d listener) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setOnFullScreenModeChangedListener(listener);
    }

    public void setControllerShowTimeoutMs(int controllerShowTimeoutMs) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.B = controllerShowTimeoutMs;
        if (this.f6194o.h0()) {
            D();
        }
    }

    public void setControllerVisibilityListener(@Nullable StyledPlayerControlView.m listener) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        StyledPlayerControlView.m mVar = this.f6199v;
        if (mVar == listener) {
            return;
        }
        if (mVar != null) {
            this.f6194o.o0(mVar);
        }
        this.f6199v = listener;
        if (listener != null) {
            this.f6194o.U(listener);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence message) {
        com.google.android.exoplayer2.util.a.g(this.f6193k != null);
        this.A = message;
        K();
    }

    public void setDefaultArtwork(@Nullable Drawable defaultArtwork) {
        if (this.f6201x != defaultArtwork) {
            this.f6201x = defaultArtwork;
            L(false);
        }
    }

    public void setErrorMessageProvider(@Nullable com.google.android.exoplayer2.util.i<? super PlaybackException> errorMessageProvider) {
        if (errorMessageProvider != null) {
            K();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] extraAdGroupTimesMs, @Nullable boolean[] extraPlayedAdGroups) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setExtraAdGroupMarkers(extraAdGroupTimesMs, extraPlayedAdGroups);
    }

    public void setKeepContentOnPlayerReset(boolean keepContentOnPlayerReset) {
        if (this.f6203z != keepContentOnPlayerReset) {
            this.f6203z = keepContentOnPlayerReset;
            L(false);
        }
    }

    public void setPlayer(@Nullable i1 player) {
        com.google.android.exoplayer2.util.a.g(Looper.myLooper() == Looper.getMainLooper());
        com.google.android.exoplayer2.util.a.a(player == null || player.M() == Looper.getMainLooper());
        i1 i1Var = this.f6197r;
        if (i1Var == player) {
            return;
        }
        if (i1Var != null) {
            i1Var.l(this.f6185a);
            View view = this.f6188d;
            if (view instanceof TextureView) {
                i1Var.c((TextureView) view);
            } else if (view instanceof SurfaceView) {
                i1Var.g((SurfaceView) view);
            }
        }
        SubtitleView subtitleView = this.f6191g;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f6197r = player;
        if (N()) {
            this.f6194o.setPlayer(player);
        }
        H();
        K();
        L(true);
        if (player == null) {
            u();
            return;
        }
        if (player.q(26)) {
            View view2 = this.f6188d;
            if (view2 instanceof TextureView) {
                player.f((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                player.b((SurfaceView) view2);
            }
            G();
        }
        if (this.f6191g != null && player.q(27)) {
            this.f6191g.setCues(player.J());
        }
        player.V(this.f6185a);
        x(false);
    }

    public void setRepeatToggleModes(int repeatToggleModes) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setRepeatToggleModes(repeatToggleModes);
    }

    public void setResizeMode(int resizeMode) {
        com.google.android.exoplayer2.util.a.i(this.f6186b);
        this.f6186b.setResizeMode(resizeMode);
    }

    public void setShowBuffering(int showBuffering) {
        if (this.f6202y != showBuffering) {
            this.f6202y = showBuffering;
            H();
        }
    }

    public void setShowFastForwardButton(boolean showFastForwardButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowFastForwardButton(showFastForwardButton);
    }

    public void setShowMultiWindowTimeBar(boolean showMultiWindowTimeBar) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowMultiWindowTimeBar(showMultiWindowTimeBar);
    }

    public void setShowNextButton(boolean showNextButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowNextButton(showNextButton);
    }

    public void setShowPreviousButton(boolean showPreviousButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowPreviousButton(showPreviousButton);
    }

    public void setShowRewindButton(boolean showRewindButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowRewindButton(showRewindButton);
    }

    public void setShowShuffleButton(boolean showShuffleButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowShuffleButton(showShuffleButton);
    }

    public void setShowSubtitleButton(boolean showSubtitleButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowSubtitleButton(showSubtitleButton);
    }

    public void setShowVrButton(boolean showVrButton) {
        com.google.android.exoplayer2.util.a.i(this.f6194o);
        this.f6194o.setShowVrButton(showVrButton);
    }

    public void setShutterBackgroundColor(int color) {
        View view = this.f6187c;
        if (view != null) {
            view.setBackgroundColor(color);
        }
    }

    public void setUseArtwork(boolean useArtwork) {
        com.google.android.exoplayer2.util.a.g((useArtwork && this.f6190f == null) ? false : true);
        if (this.f6200w != useArtwork) {
            this.f6200w = useArtwork;
            L(false);
        }
    }

    public void setUseController(boolean useController) {
        com.google.android.exoplayer2.util.a.g((useController && this.f6194o == null) ? false : true);
        if (this.f6198s == useController) {
            return;
        }
        this.f6198s = useController;
        if (N()) {
            this.f6194o.setPlayer(this.f6197r);
        } else {
            StyledPlayerControlView styledPlayerControlView = this.f6194o;
            if (styledPlayerControlView != null) {
                styledPlayerControlView.d0();
                this.f6194o.setPlayer(null);
            }
        }
        I();
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        View view = this.f6188d;
        if (view instanceof SurfaceView) {
            view.setVisibility(visibility);
        }
    }

    public void u() {
        StyledPlayerControlView styledPlayerControlView = this.f6194o;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.d0();
        }
    }

    protected void y(@Nullable AspectRatioFrameLayout contentFrame, float aspectRatio) {
        if (contentFrame != null) {
            contentFrame.setAspectRatio(aspectRatio);
        }
    }

    public StyledPlayerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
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
        this.f6185a = aVar;
        if (isInEditMode()) {
            this.f6186b = null;
            this.f6187c = null;
            this.f6188d = null;
            this.f6189e = false;
            this.f6190f = null;
            this.f6191g = null;
            this.f6192i = null;
            this.f6193k = null;
            this.f6194o = null;
            this.f6195p = null;
            this.f6196q = null;
            ImageView imageView = new ImageView(context);
            if (com.google.android.exoplayer2.util.s0.f6669a >= 23) {
                r(getResources(), imageView);
            } else {
                q(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = p.exo_styled_player_view;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, t.StyledPlayerView, 0, 0);
            try {
                int i18 = t.StyledPlayerView_shutter_background_color;
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i18);
                int color = typedArrayObtainStyledAttributes.getColor(i18, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(t.StyledPlayerView_player_layout_id, i17);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(t.StyledPlayerView_default_artwork, 0);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerView_use_controller, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(t.StyledPlayerView_surface_type, 1);
                int i21 = typedArrayObtainStyledAttributes.getInt(t.StyledPlayerView_resize_mode, 0);
                int i22 = typedArrayObtainStyledAttributes.getInt(t.StyledPlayerView_show_timeout, 5000);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerView_hide_on_touch, true);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerView_auto_show, true);
                integer = typedArrayObtainStyledAttributes.getInteger(t.StyledPlayerView_show_buffering, 0);
                this.f6203z = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerView_keep_content_on_player_reset, this.f6203z);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(t.StyledPlayerView_hide_during_ads, true);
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
        this.f6186b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            B(aspectRatioFrameLayout, i12);
        }
        View viewFindViewById = findViewById(n.exo_shutter);
        this.f6187c = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i13 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i13 == 2) {
                z17 = true;
                this.f6188d = new TextureView(context);
            } else if (i13 != 3) {
                if (i13 != 4) {
                    this.f6188d = new SurfaceView(context);
                } else {
                    try {
                        int i23 = VideoDecoderGLSurfaceView.f6743b;
                        this.f6188d = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
                z17 = true;
            } else {
                try {
                    int i24 = SphericalGLSurfaceView.f6760r;
                    z17 = true;
                    this.f6188d = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    z19 = true;
                    this.f6188d.setLayoutParams(layoutParams);
                    this.f6188d.setOnClickListener(aVar);
                    this.f6188d.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f6188d, 0);
                    z18 = z19;
                } catch (Exception e12) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e12);
                }
            }
            z19 = false;
            this.f6188d.setLayoutParams(layoutParams);
            this.f6188d.setOnClickListener(aVar);
            this.f6188d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f6188d, 0);
            z18 = z19;
        } else {
            z17 = true;
            this.f6188d = null;
            z18 = false;
        }
        this.f6189e = z18;
        this.f6195p = (FrameLayout) findViewById(n.exo_ad_overlay);
        this.f6196q = (FrameLayout) findViewById(n.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(n.exo_artwork);
        this.f6190f = imageView2;
        this.f6200w = (!z15 || imageView2 == null) ? false : z17;
        if (i15 != 0) {
            this.f6201x = ContextCompat.getDrawable(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(n.exo_subtitles);
        this.f6191g = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(n.exo_buffering);
        this.f6192i = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f6202y = integer;
        TextView textView = (TextView) findViewById(n.exo_error_message);
        this.f6193k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i25 = n.exo_controller;
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(i25);
        View viewFindViewById3 = findViewById(n.exo_controller_placeholder);
        if (styledPlayerControlView != null) {
            this.f6194o = styledPlayerControlView;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attrs);
            this.f6194o = styledPlayerControlView2;
            styledPlayerControlView2.setId(i25);
            styledPlayerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(styledPlayerControlView2, iIndexOfChild);
        } else {
            i16 = 0;
            this.f6194o = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.f6194o;
        this.B = styledPlayerControlView3 != null ? i11 : i16;
        this.L = z13;
        this.H = z11;
        this.I = z12;
        this.f6198s = (!z16 || styledPlayerControlView3 == null) ? i16 : z17;
        if (styledPlayerControlView3 != null) {
            styledPlayerControlView3.e0();
            this.f6194o.U(aVar);
        }
        I();
    }
}
