package com.tplink.hellotp.features.media.hls;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import cn.n;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.ui.x0;
import com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView;
import com.tplink.hellotp.features.media.hls.internal.TPPlayerView;
import com.tplink.hellotp.ui.ZoomableTextureView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.a0;
import u7.p;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class HlsPlayerView extends ConstraintLayout {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final String f18458i1 = "HlsPlayerView";

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final String f18459p1 = HlsPlayerView.class.getSimpleName() + "_TAG_ERROR_DIALOG";
    private boolean A;
    private n B;
    private i H;
    private boolean I;
    private boolean L;
    private boolean M;
    private View.OnClickListener P;
    private View.OnClickListener Q;
    private i1.e W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f18460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f18461b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private x0.a f18462b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private hi.b f18463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPPlayerView f18464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f18465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f18466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f18467g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f18468i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f18469k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f18470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f18471p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TPPlayerControlView.d f18472p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f18473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private x0 f18474r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18475s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f18476v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f18477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f18479y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AlertStyleDialogFragment f18480z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f18482b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f18481a);
            parcel.writeInt(this.f18482b ? 1 : 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f18481a = parcel.readInt();
            this.f18482b = parcel.readInt() > 0;
        }
    }

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            HlsPlayerView.this.f18464d.getViewTreeObserver().removeOnPreDrawListener(this);
            View videoSurfaceView = HlsPlayerView.this.f18464d.getVideoSurfaceView();
            int height = videoSurfaceView != null ? videoSurfaceView.getHeight() : HlsPlayerView.this.getHeight();
            if (videoSurfaceView == null) {
                videoSurfaceView = HlsPlayerView.this;
            }
            int width = videoSurfaceView.getWidth();
            int i11 = (width * 9) / 16;
            int i12 = HlsPlayerView.this.getResources().getConfiguration().orientation;
            int height2 = HlsPlayerView.this.f18469k.getHeight() + HlsPlayerView.this.f18475s;
            if (i12 == 2) {
                height2 = 0;
            }
            int iMin = Math.min(i11, height) + height2;
            if (i12 == 1) {
                if (HlsPlayerView.this.f18477w == -1) {
                    HlsPlayerView.this.setPortraitContentHeight(iMin);
                } else {
                    iMin = HlsPlayerView.this.f18477w;
                }
            }
            ViewGroup.LayoutParams layoutParams = HlsPlayerView.this.f18464d.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = iMin;
            HlsPlayerView.this.f18464d.setLayoutParams(layoutParams);
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HlsPlayerView.this.p1(view.getContext());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (HlsPlayerView.this.getResources().getConfiguration().orientation == 2) {
                if (HlsPlayerView.this.getRequestedOrientation() != 1) {
                    HlsPlayerView.this.setOrientation(1);
                    HlsPlayerView.this.f18476v.setActivated(false);
                }
            } else if (HlsPlayerView.this.getRequestedOrientation() != 0) {
                HlsPlayerView.this.setOrientation(0);
                HlsPlayerView.this.f18476v.setActivated(true);
            }
            HlsPlayerView.this.f18478x = true;
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
            } catch (Settings.SettingNotFoundException e11) {
                Log.e(HlsPlayerView.f18458i1, e11.getMessage(), e11);
            }
            boolean z11 = Settings.System.getInt(HlsPlayerView.this.getContext().getContentResolver(), "accelerometer_rotation") == 1;
            if (z11) {
                HlsPlayerView.this.setOrientation(-1);
            }
            HlsPlayerView.this.f18478x = false;
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            HlsPlayerView.this.k2();
            HlsPlayerView hlsPlayerView = HlsPlayerView.this;
            hlsPlayerView.q1(hlsPlayerView.getContext());
        }
    }

    class g implements TPPlayerControlView.d {
        g() {
        }

        @Override // com.tplink.hellotp.features.media.hls.internal.TPPlayerControlView.d
        public void d(int i11) {
            Log.d(HlsPlayerView.f18458i1, "onVisibilityChange() visibility = " + i11);
            if (i11 == 0) {
                HlsPlayerView.this.Y1(true);
            } else {
                HlsPlayerView.this.Y1(false);
            }
            HlsPlayerView hlsPlayerView = HlsPlayerView.this;
            hlsPlayerView.a2((hlsPlayerView.f18463c.i() || HlsPlayerView.this.f18463c.h()) && HlsPlayerView.this.L1());
            HlsPlayerView hlsPlayerView2 = HlsPlayerView.this;
            hlsPlayerView2.h2(hlsPlayerView2.L1());
            HlsPlayerView hlsPlayerView3 = HlsPlayerView.this;
            hlsPlayerView3.g2(hlsPlayerView3.R1(i11));
            HlsPlayerView hlsPlayerView4 = HlsPlayerView.this;
            hlsPlayerView4.b2(hlsPlayerView4.P1(i11));
        }
    }

    class h implements x0.a {
        h() {
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void B(x0 x0Var, long j11) {
            Log.v(HlsPlayerView.f18458i1, "onScrubMove - position = " + j11);
            if (HlsPlayerView.this.H != null) {
                HlsPlayerView hlsPlayerView = HlsPlayerView.this;
                hlsPlayerView.removeCallbacks(hlsPlayerView.H);
                if (!HlsPlayerView.this.B.c()) {
                    HlsPlayerView.this.H.run();
                }
            }
            HlsPlayerView hlsPlayerView2 = HlsPlayerView.this;
            hlsPlayerView2.H = hlsPlayerView2.new i(j11);
            HlsPlayerView hlsPlayerView3 = HlsPlayerView.this;
            hlsPlayerView3.postDelayed(hlsPlayerView3.H, 100L);
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void C(x0 x0Var, long j11) {
            Log.v(HlsPlayerView.f18458i1, "onScrubStart - position = " + j11);
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void d(x0 x0Var, long j11, boolean z11) {
            Log.v(HlsPlayerView.f18458i1, "onScrubStop - position = " + j11);
        }
    }

    private class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f18491a;

        i(long j11) {
            this.f18491a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d(HlsPlayerView.f18458i1, "seekTo position = " + this.f18491a);
            HlsPlayerView.this.f18463c.n(this.f18491a);
            HlsPlayerView.this.f18463c.o(HlsPlayerView.this.f18463c.g());
        }
    }

    public HlsPlayerView(Context context) {
        super(context);
        this.f18477w = -1;
        this.f18478x = false;
        this.I = false;
        this.L = false;
        this.M = false;
        this.P = new b();
        this.Q = new c();
        this.W = new e();
        this.f18472p0 = new g();
        this.f18462b1 = new h();
        y1(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean C1(PlaybackException playbackException) {
        return !(playbackException == null && playbackException.getErrorCodeName() == null) && PlaybackException.getErrorCodeName(1002).equals(playbackException.getErrorCodeName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I1(PlaybackException playbackException) {
        Throwable cause = playbackException.getCause();
        if (cause == null) {
            return false;
        }
        return (cause instanceof MediaCodecRenderer.DecoderInitializationException) || cause.toString().contains("Decoder init failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L1() {
        return this.f18466f.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P1(int i11) {
        return !this.L && i11 == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R1(int i11) {
        return this.I || i11 == 0;
    }

    private void T1() {
        this.f18479y.postDelayed(new d(), 3000L);
    }

    private void W1() {
        this.f18476v.setActivated(getResources().getConfiguration().orientation == 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y1(boolean z11) {
        View view = this.f18466f;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z1(String str) {
        if (this.f18480z == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
            builderTc.setPositiveButton(p.button_ok_uppercase, new f());
            String string = getResources().getString(p.alert_something_wrong_error_title);
            if (TextUtils.isEmpty(str)) {
                str = getResources().getString(p.alert_something_wrong_error_message);
            }
            this.f18480z = AlertStyleDialogFragment.gd(string, str, builderTc);
        }
        if (this.f18480z.isVisible()) {
            return;
        }
        try {
            this.f18480z.sd((FragmentActivity) getContext(), f18459p1);
        } catch (ClassCastException e11) {
            Log.e(f18458i1, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a2(boolean z11) {
        View view = this.f18468i;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b2(boolean z11) {
        View view = this.f18470o;
        if (view == null || this.f18471p == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 4);
        this.f18471p.setVisibility(z11 ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c5(boolean z11) {
        View view = this.f18467g;
        if (view == null) {
            return;
        }
        if (z11) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g2(boolean z11) {
        Object obj = this.f18474r;
        if (obj != null && (obj instanceof View)) {
            ((View) obj).setVisibility(z11 ? 0 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRequestedOrientation() {
        Context context = getContext();
        try {
            if (context instanceof Activity) {
                return ((Activity) context).getRequestedOrientation();
            }
            if (!(context instanceof ContextWrapper)) {
                return -1;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return ((Activity) baseContext).getRequestedOrientation();
            }
            return -1;
        } catch (ClassCastException e11) {
            Log.e(f18458i1, Log.getStackTraceString(e11));
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h2(boolean z11) {
        if (this.f18473q == null) {
            return;
        }
        if (getResources().getConfiguration().orientation == 2) {
            this.f18473q.setVisibility(4);
        } else {
            this.f18473q.setVisibility(z11 ? 0 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p1(Context context) {
        try {
            if (context instanceof Activity) {
                ((Activity) context).onBackPressed();
            } else if (context instanceof ContextWrapper) {
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext instanceof Activity) {
                    ((Activity) baseContext).onBackPressed();
                }
            }
        } catch (ClassCastException e11) {
            Log.e(f18458i1, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(Context context) {
        try {
            ((Activity) context).finish();
        } catch (ClassCastException e11) {
            Log.e(f18458i1, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrientation(int i11) {
        Context context = getContext();
        try {
            if (context instanceof Activity) {
                ((Activity) context).setRequestedOrientation(i11);
            } else if (context instanceof ContextWrapper) {
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext instanceof Activity) {
                    ((Activity) baseContext).setRequestedOrientation(i11);
                }
            }
        } catch (ClassCastException e11) {
            Log.e(f18458i1, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPortraitContentHeight(int i11) {
        this.f18477w = i11;
    }

    private void w1(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.HlsPlayerView, i11, 0);
        try {
            try {
                this.f18475s = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.HlsPlayerView_hlsp_timebar_offset, a0.e(4));
                this.I = typedArrayObtainStyledAttributes.getBoolean(r.HlsPlayerView_hlsp_is_always_show_timebar, false);
                this.L = typedArrayObtainStyledAttributes.getBoolean(r.HlsPlayerView_hlsp_is_always_hide_pre_next, false);
                this.M = typedArrayObtainStyledAttributes.getBoolean(r.HlsPlayerView_hlsp_keep_only_one_media_src, false);
            } catch (Exception e11) {
                com.tplink.hellotp.util.r.b(f18458i1, com.tplink.hellotp.util.r.d(e11));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void y1(Context context, @Nullable AttributeSet attributeSet, int i11) {
        if (isInEditMode()) {
            return;
        }
        if (attributeSet != null) {
            w1(context, attributeSet, i11);
        }
        this.f18463c = hi.b.f();
        this.f18479y = new Handler();
        this.B = new n(1.0d, 500.0d);
    }

    public void S1() {
        this.f18463c.p(false);
        this.f18463c.o(false);
    }

    public void U1(Long l11) {
        this.f18463c.n(l11.longValue());
        this.f18463c.o(true);
    }

    public long getCurrentPositionOnTimeline() {
        return this.f18463c.e();
    }

    public void i2(String str) {
        j2(str, null);
    }

    public void j2(String str, Long l11) {
        this.f18460a = null;
        this.f18461b = l11;
        try {
            this.f18460a = Uri.parse(str);
        } catch (Exception e11) {
            Log.e(f18458i1, Log.getStackTraceString(e11));
        }
        if (this.f18460a == null) {
            Log.e(f18458i1, "Could not resolve mediaUri : " + str);
            return;
        }
        this.f18463c.l(getContext(), this.f18460a, this.f18464d, this.f18461b, this.f18479y, this.M);
        hi.b bVar = this.f18463c;
        bVar.o(bVar.k());
        this.f18463c.a(this.W);
        this.A = false;
        if (this.f18463c.i() || this.f18463c.j()) {
            c5(false);
        }
        if (this.f18463c.j()) {
            this.f18463c.d();
            this.f18463c.o(true);
            a2(true);
        }
    }

    public void k2() {
        hi.b bVar = this.f18463c;
        bVar.p(bVar.g());
        this.f18463c.m();
    }

    public void n1(x0.a aVar) {
        x0 x0Var = this.f18474r;
        if (x0Var != null) {
            x0Var.a(aVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        if (this.f18478x) {
            T1();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f18469k = findViewById(u7.i.progress_bar_container_view);
        TPPlayerView tPPlayerView = (TPPlayerView) findViewById(u7.i.player_view);
        this.f18464d = tPPlayerView;
        tPPlayerView.getViewTreeObserver().addOnPreDrawListener(new a());
        this.f18464d.setControllerVisibilityListener(this.f18472p0);
        this.f18464d.setKeepContentOnPlayerReset(true);
        this.f18464d.setControllerAutoShow(true);
        this.f18464d.requestFocus();
        View viewFindViewById = findViewById(com.google.android.exoplayer2.ui.n.exo_shutter);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
        this.f18466f = findViewById(u7.i.controls_root);
        this.f18467g = findViewById(u7.i.progress_indicator);
        this.f18468i = findViewById(u7.i.play_pause_container_view);
        this.f18470o = findViewById(u7.i.button_prev);
        this.f18471p = findViewById(u7.i.button_next);
        this.f18473q = (TextView) findViewById(u7.i.text_timestamp);
        View viewFindViewById2 = findViewById(u7.i.image_fullscreen_toggle);
        this.f18476v = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.Q);
        W1();
        ImageView imageView = (ImageView) findViewById(u7.i.close_button);
        this.f18465e = imageView;
        imageView.setOnClickListener(this.P);
        if (this.f18464d.getVideoSurfaceView() instanceof ZoomableTextureView) {
            ((ZoomableTextureView) this.f18464d.getVideoSurfaceView()).setChildTouchListener(this.f18464d);
        }
        x0 x0Var = (x0) findViewById(com.google.android.exoplayer2.ui.n.exo_progress);
        this.f18474r = x0Var;
        if (x0Var != null) {
            x0Var.a(this.f18462b1);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setPortraitContentHeight(savedState.f18481a);
        this.f18478x = savedState.f18482b;
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f18481a = this.f18477w;
        savedState.f18482b = this.f18478x;
        hi.b bVar = this.f18463c;
        bVar.p(bVar.g());
        return savedState;
    }

    public HlsPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18477w = -1;
        this.f18478x = false;
        this.I = false;
        this.L = false;
        this.M = false;
        this.P = new b();
        this.Q = new c();
        this.W = new e();
        this.f18472p0 = new g();
        this.f18462b1 = new h();
        y1(context, attributeSet, 0);
    }

    class e implements i1.e {
        e() {
        }

        private boolean d() {
            return HlsPlayerView.this.f18463c.j();
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void A(boolean z11) {
            Log.d(HlsPlayerView.f18458i1, "onLoadingChanged() isLoading = " + z11);
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void c0(int i11) {
            if (HlsPlayerView.this.A) {
                HlsPlayerView.this.f18463c.r();
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void f(u1 u1Var, int i11) {
            Log.d(HlsPlayerView.f18458i1, "onTimelineChanged()");
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void g0(boolean z11, int i11) {
            Log.d(HlsPlayerView.f18458i1, "onPlayerStateChanged() playWhenReady = " + z11 + " playbackState = " + i11);
            if (i11 == 3) {
                HlsPlayerView.this.c5(false);
                HlsPlayerView hlsPlayerView = HlsPlayerView.this;
                hlsPlayerView.a2(hlsPlayerView.L1());
            } else if (i11 == 2) {
                Log.d(HlsPlayerView.f18458i1, "BUFFERING");
                HlsPlayerView.this.c5(true);
                HlsPlayerView.this.a2(false);
            }
            if (z11 && i11 == 4 && d()) {
                HlsPlayerView.this.f18463c.p(false);
                HlsPlayerView.this.f18463c.o(false);
                HlsPlayerView.this.Y1(true);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void k(PlaybackException playbackException) {
            Log.e(HlsPlayerView.f18458i1, Log.getStackTraceString(playbackException));
            HlsPlayerView.this.A = true;
            HlsPlayerView.this.c5(false);
            if (HlsPlayerView.C1(playbackException)) {
                HlsPlayerView.this.f18463c.c();
                HlsPlayerView.this.f18463c.l(HlsPlayerView.this.getContext(), HlsPlayerView.this.f18460a, HlsPlayerView.this.f18464d, HlsPlayerView.this.f18461b, HlsPlayerView.this.f18479y, HlsPlayerView.this.M);
            } else {
                HlsPlayerView.this.f18463c.r();
                HlsPlayerView.this.Y1(true);
                HlsPlayerView.this.a2(true);
            }
            if (!HlsPlayerView.this.I1(playbackException)) {
                HlsPlayerView.this.Z1("");
            } else {
                HlsPlayerView hlsPlayerView = HlsPlayerView.this;
                hlsPlayerView.Z1(hlsPlayerView.getResources().getString(p.decoding_failed_message));
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void onRepeatModeChanged(int i11) {
            Log.d(HlsPlayerView.f18458i1, "onRepeatModeChanged() repeatMode = " + i11);
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void z(TrackGroupArray trackGroupArray, r3.g gVar) {
            Log.d(HlsPlayerView.f18458i1, "onTracksChanged()");
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void c(h1 h1Var) {
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void h(boolean z11) {
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void J() {
        }
    }

    public HlsPlayerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18477w = -1;
        this.f18478x = false;
        this.I = false;
        this.L = false;
        this.M = false;
        this.P = new b();
        this.Q = new c();
        this.W = new e();
        this.f18472p0 = new g();
        this.f18462b1 = new h();
        y1(context, attributeSet, i11);
    }
}
