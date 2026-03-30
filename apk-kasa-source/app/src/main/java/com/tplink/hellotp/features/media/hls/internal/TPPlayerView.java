package com.tplink.hellotp.features.media.hls.internal;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.ui.l;
import com.google.android.exoplayer2.ui.n;
import com.google.android.exoplayer2.ui.p;
import com.google.android.exoplayer2.ui.t;
import com.google.android.exoplayer2.util.i;
import com.google.android.exoplayer2.util.s0;
import com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView;
import com.tplink.hellotp.ui.ZoomableTextureView;
import h3.j;
import java.util.List;
import r3.f;
import r3.g;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class TPPlayerView extends FrameLayout {
    private boolean A;
    private boolean B;
    private int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AspectRatioFrameLayout f18526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f18527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f18528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ImageView f18529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SubtitleView f18530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View f18531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final TextView f18532g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TPPlayerControlView f18533i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b f18534k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final FrameLayout f18535o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i1 f18536p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18537q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f18539s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f18540v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f18541w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private CharSequence f18542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f18543y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18544z;

    private final class b implements j, View.OnLayoutChangeListener, i1.e {
        private b() {
        }

        @Override // u3.m
        public void M(int i11, int i12, int i13, float f11) {
            if (TPPlayerView.this.f18526a == null) {
                return;
            }
            float f12 = (i12 == 0 || i11 == 0) ? 1.0f : (i11 * f11) / i12;
            if (TPPlayerView.this.f18528c instanceof TextureView) {
                if (i13 == 90 || i13 == 270) {
                    f12 = 1.0f / f12;
                }
                if (TPPlayerView.this.H != 0) {
                    TPPlayerView.this.f18528c.removeOnLayoutChangeListener(this);
                }
                TPPlayerView.this.H = i13;
                if (TPPlayerView.this.H != 0) {
                    TPPlayerView.this.f18528c.addOnLayoutChangeListener(this);
                }
                TPPlayerView.n((TextureView) TPPlayerView.this.f18528c, TPPlayerView.this.H);
            }
            TPPlayerView.this.f18526a.setAspectRatio(f12);
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void c0(int i11) {
            if (TPPlayerView.this.v() && TPPlayerView.this.A) {
                TPPlayerView.this.t();
            }
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void g0(boolean z11, int i11) {
            TPPlayerView.this.E();
            TPPlayerView.this.F();
            if (TPPlayerView.this.v() && TPPlayerView.this.A) {
                TPPlayerView.this.t();
            } else {
                TPPlayerView.this.w(false);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            TPPlayerView.n((TextureView) view, TPPlayerView.this.H);
        }

        @Override // com.google.android.exoplayer2.i1.e, u3.m
        public void s() {
            if (TPPlayerView.this.f18527b != null) {
                TPPlayerView.this.f18527b.setVisibility(4);
            }
        }

        @Override // h3.j
        public void t(List<h3.a> list) {
            if (TPPlayerView.this.f18530e != null) {
                TPPlayerView.this.f18530e.t(list);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void z(TrackGroupArray trackGroupArray, g gVar) {
            TPPlayerView.this.G(false);
        }
    }

    public TPPlayerView(Context context) {
        this(context, null);
    }

    private boolean A() {
        i1 i1Var = this.f18536p;
        if (i1Var == null) {
            return true;
        }
        int playbackState = i1Var.getPlaybackState();
        return this.f18544z && (playbackState == 1 || playbackState == 4 || !this.f18536p.v());
    }

    private void C(boolean z11) {
        if (this.f18537q) {
            this.f18533i.setShowTimeoutMs(z11 ? 0 : this.f18543y);
            this.f18533i.I();
        }
    }

    public static void D(@NonNull i1 i1Var, @Nullable TPPlayerView tPPlayerView, @Nullable TPPlayerView tPPlayerView2) {
        if (tPPlayerView == tPPlayerView2) {
            return;
        }
        if (tPPlayerView2 != null) {
            tPPlayerView2.setPlayer(i1Var);
        }
        if (tPPlayerView != null) {
            tPPlayerView.setPlayer(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        i1 i1Var;
        if (this.f18531f != null) {
            this.f18531f.setVisibility(this.f18540v && (i1Var = this.f18536p) != null && i1Var.getPlaybackState() == 2 && this.f18536p.v() ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        TextView textView = this.f18532g;
        if (textView != null) {
            CharSequence charSequence = this.f18542x;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f18532g.setVisibility(0);
            } else {
                i1 i1Var = this.f18536p;
                if (i1Var != null) {
                    i1Var.getPlaybackState();
                }
                this.f18532g.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(boolean z11) {
        i1 i1Var = this.f18536p;
        if (i1Var == null || i1Var.r().c()) {
            if (this.f18541w) {
                return;
            }
            s();
            o();
            return;
        }
        if (z11 && !this.f18541w) {
            o();
        }
        g gVarO = this.f18536p.O();
        for (int i11 = 0; i11 < gVarO.f87621a; i11++) {
            if (((q) this.f18536p).P(i11) == 2 && gVarO.a(i11) != null) {
                s();
                return;
            }
        }
        o();
        if (this.f18538r) {
            for (int i12 = 0; i12 < gVarO.f87621a; i12++) {
                f fVarA = gVarO.a(i12);
                if (fVarA != null) {
                    for (int i13 = 0; i13 < fVarA.length(); i13++) {
                        Metadata metadata = fVarA.o(i13).f4035o;
                        if (metadata != null && y(metadata)) {
                            return;
                        }
                    }
                }
            }
            if (x(this.f18539s)) {
                return;
            }
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(TextureView textureView, int i11) {
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width == 0.0f || height == 0.0f || i11 == 0) {
            textureView.setTransform(null);
            return;
        }
        Matrix matrix = new Matrix();
        float f11 = width / 2.0f;
        float f12 = height / 2.0f;
        matrix.postRotate(i11, f11, f12);
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        RectF rectF2 = new RectF();
        matrix.mapRect(rectF2, rectF);
        matrix.postScale(width / rectF2.width(), height / rectF2.height(), f11, f12);
        textureView.setTransform(matrix);
    }

    private void o() {
        View view = this.f18527b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void p(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(l.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(com.google.android.exoplayer2.ui.j.exo_edit_mode_background_color));
    }

    @TargetApi(23)
    private static void q(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(l.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(com.google.android.exoplayer2.ui.j.exo_edit_mode_background_color, null));
    }

    private void s() {
        ImageView imageView = this.f18529d;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f18529d.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean u(int i11) {
        return i11 == 19 || i11 == 270 || i11 == 22 || i11 == 271 || i11 == 20 || i11 == 269 || i11 == 21 || i11 == 268 || i11 == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v() {
        i1 i1Var = this.f18536p;
        return i1Var != null && i1Var.h() && this.f18536p.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z11) {
        if (!(v() && this.A) && this.f18537q) {
            boolean z12 = this.f18533i.z() && this.f18533i.getShowTimeoutMs() <= 0;
            boolean zA = A();
            if (z11 || z12 || zA) {
                C(zA);
            }
        }
    }

    private boolean x(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f18526a;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width / height);
                }
                this.f18529d.setImageBitmap(bitmap);
                this.f18529d.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private boolean y(Metadata metadata) {
        for (int i11 = 0; i11 < metadata.d(); i11++) {
            Metadata.Entry entryC = metadata.c(i11);
            if (entryC instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) entryC).f4923e;
                return x(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
        return false;
    }

    private static void z(AspectRatioFrameLayout aspectRatioFrameLayout, int i11) {
        aspectRatioFrameLayout.setResizeMode(i11);
    }

    public void B() {
        C(A());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        i1 i1Var = this.f18536p;
        if (i1Var != null && i1Var.h()) {
            this.f18535o.requestFocus();
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean z11 = u(keyEvent.getKeyCode()) && this.f18537q && !this.f18533i.z();
        w(true);
        return z11 || r(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean getControllerAutoShow() {
        return this.f18544z;
    }

    public boolean getControllerHideOnTouch() {
        return this.B;
    }

    public int getControllerShowTimeoutMs() {
        return this.f18543y;
    }

    public Bitmap getDefaultArtwork() {
        return this.f18539s;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f18535o;
    }

    public i1 getPlayer() {
        return this.f18536p;
    }

    public int getResizeMode() {
        com.google.android.exoplayer2.util.a.g(this.f18526a != null);
        return this.f18526a.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f18530e;
    }

    public boolean getUseArtwork() {
        return this.f18538r;
    }

    public boolean getUseController() {
        return this.f18537q;
    }

    public View getVideoSurfaceView() {
        return this.f18528c;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f18537q || this.f18536p == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!this.f18533i.z()) {
            w(true);
        } else if (this.B) {
            this.f18533i.v();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.f18537q || this.f18536p == null) {
            return false;
        }
        w(true);
        return true;
    }

    public boolean r(KeyEvent keyEvent) {
        return this.f18537q && this.f18533i.s(keyEvent);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        com.google.android.exoplayer2.util.a.g(this.f18526a != null);
        this.f18526a.setAspectRatioListener(bVar);
    }

    public void setControlDispatcher(@Nullable com.google.android.exoplayer2.j jVar) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setControlDispatcher(jVar);
    }

    public void setControllerAutoShow(boolean z11) {
        this.f18544z = z11;
    }

    public void setControllerHideDuringAds(boolean z11) {
        this.A = z11;
    }

    public void setControllerHideOnTouch(boolean z11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.B = z11;
    }

    public void setControllerShowTimeoutMs(int i11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18543y = i11;
        if (this.f18533i.z()) {
            B();
        }
    }

    public void setControllerVisibilityListener(TPPlayerControlView.d dVar) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setVisibilityListener(dVar);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        com.google.android.exoplayer2.util.a.g(this.f18532g != null);
        this.f18542x = charSequence;
        F();
    }

    public void setDefaultArtwork(Bitmap bitmap) {
        if (this.f18539s != bitmap) {
            this.f18539s = bitmap;
            G(false);
        }
    }

    public void setErrorMessageProvider(@Nullable i<? super PlaybackException> iVar) {
        if (iVar != null) {
            F();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setFastForwardIncrementMs(int i11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setFastForwardIncrementMs(i11);
    }

    public void setKeepContentOnPlayerReset(boolean z11) {
        if (this.f18541w != z11) {
            this.f18541w = z11;
            G(false);
        }
    }

    public void setPlayer(i1 i1Var) {
        i1 i1Var2 = this.f18536p;
        if (i1Var2 == i1Var) {
            return;
        }
        if (i1Var2 != null) {
            i1Var2.l(this.f18534k);
            if (i1Var instanceof q) {
                q.c cVarO = ((q) this.f18536p).o();
                if (cVarO != null) {
                    cVarO.s(this.f18534k);
                    View view = this.f18528c;
                    if (view instanceof TextureView) {
                        cVarO.c((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        cVarO.g((SurfaceView) view);
                    }
                }
                q.b bVarU = ((q) this.f18536p).u();
                if (bVarU != null) {
                    bVarU.B(this.f18534k);
                }
            }
        }
        this.f18536p = i1Var;
        if (this.f18537q) {
            this.f18533i.setPlayer(i1Var);
        }
        SubtitleView subtitleView = this.f18530e;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        E();
        F();
        G(true);
        if (i1Var == null) {
            t();
            return;
        }
        if (i1Var instanceof q) {
            q.c cVarO2 = ((q) this.f18536p).o();
            if (cVarO2 != null) {
                View view2 = this.f18528c;
                if (view2 instanceof TextureView) {
                    cVarO2.f((TextureView) view2);
                } else if (view2 instanceof SurfaceView) {
                    cVarO2.b((SurfaceView) view2);
                }
                cVarO2.x(this.f18534k);
            }
            q.b bVarU2 = ((q) this.f18536p).u();
            if (bVarU2 != null) {
                bVarU2.t(this.f18534k);
            }
        }
        i1Var.V(this.f18534k);
        w(false);
    }

    public void setRepeatToggleModes(int i11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setRepeatToggleModes(i11);
    }

    public void setResizeMode(int i11) {
        com.google.android.exoplayer2.util.a.g(this.f18526a != null);
        this.f18526a.setResizeMode(i11);
    }

    public void setRewindIncrementMs(int i11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setRewindIncrementMs(i11);
    }

    public void setShowBuffering(boolean z11) {
        if (this.f18540v != z11) {
            this.f18540v = z11;
            E();
        }
    }

    public void setShowMultiWindowTimeBar(boolean z11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setShowMultiWindowTimeBar(z11);
    }

    public void setShowShuffleButton(boolean z11) {
        com.google.android.exoplayer2.util.a.g(this.f18533i != null);
        this.f18533i.setShowShuffleButton(z11);
    }

    public void setShutterBackgroundColor(int i11) {
        View view = this.f18527b;
        if (view != null) {
            view.setBackgroundColor(i11);
        }
    }

    public void setUseArtwork(boolean z11) {
        com.google.android.exoplayer2.util.a.g((z11 && this.f18529d == null) ? false : true);
        if (this.f18538r != z11) {
            this.f18538r = z11;
            G(false);
        }
    }

    public void setUseController(boolean z11) {
        com.google.android.exoplayer2.util.a.g((z11 && this.f18533i == null) ? false : true);
        if (this.f18537q == z11) {
            return;
        }
        this.f18537q = z11;
        if (z11) {
            this.f18533i.setPlayer(this.f18536p);
            return;
        }
        TPPlayerControlView tPPlayerControlView = this.f18533i;
        if (tPPlayerControlView != null) {
            tPPlayerControlView.v();
            this.f18533i.setPlayer(null);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        View view = this.f18528c;
        if (view instanceof SurfaceView) {
            view.setVisibility(i11);
        }
    }

    public void t() {
        TPPlayerControlView tPPlayerControlView = this.f18533i;
        if (tPPlayerControlView != null) {
            tPPlayerControlView.v();
        }
    }

    public TPPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TPPlayerView(Context context, AttributeSet attributeSet, int i11) {
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i13;
        boolean z15;
        int i14;
        int i15;
        boolean z16;
        boolean z17;
        int i16;
        boolean z18;
        int i17;
        View surfaceView;
        super(context, attributeSet, i11);
        if (isInEditMode()) {
            this.f18526a = null;
            this.f18527b = null;
            this.f18528c = null;
            this.f18529d = null;
            this.f18530e = null;
            this.f18531f = null;
            this.f18532g = null;
            this.f18533i = null;
            this.f18534k = null;
            this.f18535o = null;
            ImageView imageView = new ImageView(context);
            if (s0.f6669a >= 23) {
                q(getResources(), imageView);
            } else {
                p(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i18 = p.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, t.PlayerView, 0, 0);
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, r.TPPlayerView, i11, 0);
            try {
                int i19 = t.PlayerView_shutter_background_color;
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i19);
                int color = typedArrayObtainStyledAttributes.getColor(i19, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(t.PlayerView_player_layout_id, i18);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(t.PlayerView_default_artwork, 0);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_use_controller, true);
                int i21 = typedArrayObtainStyledAttributes.getInt(t.PlayerView_surface_type, 1);
                int i22 = typedArrayObtainStyledAttributes.getInt(t.PlayerView_resize_mode, 0);
                int i23 = typedArrayObtainStyledAttributes.getInt(t.PlayerView_show_timeout, 3000);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_hide_on_touch, true);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_auto_show, true);
                z12 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_show_buffering, false);
                this.f18541w = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_keep_content_on_player_reset, this.f18541w);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(t.PlayerView_hide_during_ads, true);
                z11 = typedArrayObtainStyledAttributes2.getBoolean(r.TPPlayerView_use_video_summary_player_control, false);
                typedArrayObtainStyledAttributes.recycle();
                i18 = resourceId;
                z15 = z22;
                i12 = i23;
                z13 = z23;
                i13 = i22;
                z14 = z24;
                z18 = z21;
                i16 = resourceId2;
                z17 = z19;
                z16 = zHasValue;
                i15 = color;
                i14 = i21;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            i12 = 3000;
            z11 = false;
            z12 = false;
            z13 = true;
            z14 = true;
            i13 = 0;
            z15 = true;
            i14 = 1;
            i15 = 0;
            z16 = false;
            z17 = true;
            i16 = 0;
            z18 = true;
        }
        LayoutInflater.from(context).inflate(i18, this);
        this.f18534k = new b();
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(n.exo_content_frame);
        this.f18526a = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            z(aspectRatioFrameLayout, i13);
        }
        View viewFindViewById = findViewById(n.exo_shutter);
        this.f18527b = viewFindViewById;
        if (viewFindViewById != null && z16) {
            viewFindViewById.setBackgroundColor(i15);
        }
        if (aspectRatioFrameLayout != null && i14 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i14 == 2) {
                surfaceView = new ZoomableTextureView(context);
            } else {
                surfaceView = new SurfaceView(context);
            }
            this.f18528c = surfaceView;
            surfaceView.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(surfaceView, 0);
        } else {
            this.f18528c = null;
        }
        this.f18535o = (FrameLayout) findViewById(n.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(n.exo_artwork);
        this.f18529d = imageView2;
        this.f18538r = z17 && imageView2 != null;
        if (i16 != 0) {
            this.f18539s = BitmapFactory.decodeResource(context.getResources(), i16);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(n.exo_subtitles);
        this.f18530e = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(n.exo_buffering);
        this.f18531f = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f18540v = z12;
        TextView textView = (TextView) findViewById(n.exo_error_message);
        this.f18532g = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TPPlayerControlView tPPlayerControlView = (TPPlayerControlView) findViewById(n.exo_controller);
        View viewFindViewById3 = findViewById(n.exo_controller_placeholder);
        if (tPPlayerControlView != null) {
            this.f18533i = tPPlayerControlView;
            i17 = 0;
        } else if (viewFindViewById3 != null) {
            if (z11) {
                i17 = 0;
                this.f18533i = new TPVideoSummaryControlView(context, null, 0, attributeSet);
            } else {
                i17 = 0;
                this.f18533i = new TPPlayerControlView(context, null, 0, attributeSet);
            }
            this.f18533i.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(this.f18533i, iIndexOfChild);
        } else {
            i17 = 0;
            this.f18533i = null;
        }
        TPPlayerControlView tPPlayerControlView2 = this.f18533i;
        this.f18543y = tPPlayerControlView2 != null ? i12 : i17;
        this.B = z15;
        this.f18544z = z13;
        this.A = z14;
        this.f18537q = (!z18 || tPPlayerControlView2 == null) ? i17 : 1;
        t();
    }
}
