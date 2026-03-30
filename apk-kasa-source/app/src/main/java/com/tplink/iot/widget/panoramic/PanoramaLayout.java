package com.tplink.iot.widget.panoramic;

import a30.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.c;
import com.bumptech.glide.request.g;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.widget.panoramic.RoundRectView;
import com.tplink.kasa_android.R;
import df0.l;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class PanoramaLayout extends RelativeLayout implements SubsamplingScaleImageView.OnImageEventListener, RoundRectView.a, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f63357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameLayout f63358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SubsamplingScaleImageView f63359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RoundRectView f63360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.b f63361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63363g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f63364i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f63365k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    GestureDetector f63366o;

    public interface a {
        void Bc(int i11, int i12);

        void onImageLoadError(Exception exc);
    }

    public interface b {
        void n4(int i11, int i12);
    }

    public PanoramaLayout(Context context) {
        this(context, null);
    }

    private void e() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.height = this.f63363g + d.a(32, this.f63357a);
        layoutParams.width = this.f63363g;
        this.f63360d.setLayoutParams(layoutParams);
        this.f63360d.setStatusInit(true);
        if (this.f63358b.getChildAt(1) != null) {
            this.f63358b.removeViewAt(1);
        }
        this.f63358b.addView(this.f63360d, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(MotionEvent motionEvent) {
        this.f63360d.d(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap g(int i11, int i12, String str) throws Exception {
        int i13 = this.f63362f;
        return c.u(this.f63357a).f().R0(str).d(g.w0(new g00.b(6)).f0(i13, (i11 * i13) / i12)).W0().get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Bitmap bitmap) throws Exception {
        this.f63363g = (this.f63359c.getWidth() * bitmap.getHeight()) / bitmap.getWidth();
        this.f63359c.setImage(ImageSource.bitmap(bitmap));
    }

    @Override // com.tplink.iot.widget.panoramic.RoundRectView.a
    public void a(int i11) {
        b bVar = this.f63364i;
        if (bVar != null) {
            bVar.n4(i11, this.f63362f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f63366o.onTouchEvent(motionEvent);
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(Exception exc) {
        a aVar = this.f63365k;
        if (aVar != null) {
            aVar.onImageLoadError(exc);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded() {
        e();
        if (this.f63365k != null) {
            this.f63365k.Bc(this.f63359c.getWidth(), this.f63363g + d.a(32, this.f63357a));
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(final MotionEvent motionEvent) {
        RoundRectView roundRectView = this.f63360d;
        if (roundRectView == null) {
            return true;
        }
        roundRectView.post(new Runnable() { // from class: lz.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f82155a.f(motionEvent);
            }
        });
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public void setImage(String str, final int i11, final int i12) {
        io.reactivex.disposables.b bVar = this.f63361e;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f63361e = q.h0(str).R0(jf0.a.c()).i0(new l() { // from class: lz.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f82157a.g(i12, i11, (String) obj);
            }
        }).o0(bf0.a.a()).M0(new df0.g() { // from class: lz.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f82160a.h((Bitmap) obj);
            }
        });
    }

    public void setOnImageEventListener(a aVar) {
        this.f63365k = aVar;
    }

    public void setOnRectFlingListener(b bVar) {
        this.f63364i = bVar;
    }

    public PanoramaLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PanoramaLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63357a = context;
        LayoutInflater.from(context).inflate(R.layout.view_item_panoramic_layout, (ViewGroup) this, true);
        this.f63358b = (FrameLayout) findViewById(R.id.snap_shot_container);
        SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) findViewById(R.id.snap_shot);
        this.f63359c = subsamplingScaleImageView;
        subsamplingScaleImageView.setOnImageEventListener(this);
        RoundRectView roundRectView = new RoundRectView(context);
        this.f63360d = roundRectView;
        roundRectView.setBorderColor(ContextCompat.getColor(context, R.color.white));
        this.f63360d.setOnMoveEventListener(this);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.f63362f = displayMetrics.widthPixels - d.a(32, context);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        this.f63366o = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(Exception exc) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(Exception exc) {
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewReleased() {
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
    public void onReady() {
    }
}
