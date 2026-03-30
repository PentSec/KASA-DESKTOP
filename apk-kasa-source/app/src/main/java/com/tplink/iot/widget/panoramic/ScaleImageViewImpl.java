package com.tplink.iot.widget.panoramic;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class ScaleImageViewImpl extends SubsamplingScaleImageView implements GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    GestureDetector f63382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f63383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f63384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PointF f63385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f63386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f63387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    SubsamplingScaleImageView.OnStateChangedListener f63388g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    SubsamplingScaleImageView.OnImageEventListener f63389i;

    class a implements SubsamplingScaleImageView.OnStateChangedListener {
        a() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onCenterChanged(PointF pointF, int i11) {
            ScaleImageViewImpl scaleImageViewImpl = ScaleImageViewImpl.this;
            PointF pointF2 = scaleImageViewImpl.f63385d;
            if (pointF2 != null) {
                pointF2.x = pointF.x;
                pointF2.y = pointF.y;
            }
            SubsamplingScaleImageView.OnStateChangedListener onStateChangedListener = scaleImageViewImpl.f63388g;
            if (onStateChangedListener != null) {
                onStateChangedListener.onCenterChanged(pointF, i11);
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onScaleChanged(float f11, int i11) {
            ScaleImageViewImpl scaleImageViewImpl = ScaleImageViewImpl.this;
            scaleImageViewImpl.f63387f = f11;
            SubsamplingScaleImageView.OnStateChangedListener onStateChangedListener = scaleImageViewImpl.f63388g;
            if (onStateChangedListener != null) {
                onStateChangedListener.onScaleChanged(f11, i11);
            }
        }
    }

    class b implements SubsamplingScaleImageView.OnImageEventListener {
        b() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onImageLoadError(Exception exc) {
            SubsamplingScaleImageView.OnImageEventListener onImageEventListener = ScaleImageViewImpl.this.f63389i;
            if (onImageEventListener != null) {
                onImageEventListener.onImageLoadError(exc);
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onImageLoaded() {
            ScaleImageViewImpl scaleImageViewImpl = ScaleImageViewImpl.this;
            scaleImageViewImpl.f63383b = scaleImageViewImpl.getSWidth();
            ScaleImageViewImpl scaleImageViewImpl2 = ScaleImageViewImpl.this;
            scaleImageViewImpl2.f63384c = scaleImageViewImpl2.getSHeight();
            ScaleImageViewImpl scaleImageViewImpl3 = ScaleImageViewImpl.this;
            ScaleImageViewImpl scaleImageViewImpl4 = ScaleImageViewImpl.this;
            scaleImageViewImpl3.f63385d = new PointF(scaleImageViewImpl4.f63383b / 2.0f, scaleImageViewImpl4.f63384c / 2.0f);
            ScaleImageViewImpl scaleImageViewImpl5 = ScaleImageViewImpl.this;
            scaleImageViewImpl5.f63387f = scaleImageViewImpl5.getScale();
            ScaleImageViewImpl scaleImageViewImpl6 = ScaleImageViewImpl.this;
            scaleImageViewImpl6.f63386e = scaleImageViewImpl6.getScale();
            SubsamplingScaleImageView.OnImageEventListener onImageEventListener = ScaleImageViewImpl.this.f63389i;
            if (onImageEventListener != null) {
                onImageEventListener.onImageLoaded();
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onPreviewLoadError(Exception exc) {
            SubsamplingScaleImageView.OnImageEventListener onImageEventListener = ScaleImageViewImpl.this.f63389i;
            if (onImageEventListener != null) {
                onImageEventListener.onPreviewLoadError(exc);
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onPreviewReleased() {
            SubsamplingScaleImageView.OnImageEventListener onImageEventListener = ScaleImageViewImpl.this.f63389i;
            if (onImageEventListener != null) {
                onImageEventListener.onPreviewReleased();
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onReady() {
            SubsamplingScaleImageView.OnImageEventListener onImageEventListener = ScaleImageViewImpl.this.f63389i;
            if (onImageEventListener != null) {
                onImageEventListener.onReady();
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onTileLoadError(Exception exc) {
            SubsamplingScaleImageView.OnImageEventListener onImageEventListener = ScaleImageViewImpl.this.f63389i;
            if (onImageEventListener != null) {
                onImageEventListener.onTileLoadError(exc);
            }
        }
    }

    public interface c {
    }

    public ScaleImageViewImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener());
        this.f63382a = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
        super.setOnStateChangedListener(new a());
        super.setOnImageEventListener(new b());
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        motionEvent.getX();
        motionEvent.getY();
        getWidth();
        getHeight();
        PointF pointF = this.f63385d;
        float f11 = pointF.x;
        float f12 = pointF.y;
        return false;
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView, android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        this.f63382a.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView
    public void setOnImageEventListener(SubsamplingScaleImageView.OnImageEventListener onImageEventListener) {
        this.f63389i = onImageEventListener;
    }

    @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView
    public void setOnStateChangedListener(SubsamplingScaleImageView.OnStateChangedListener onStateChangedListener) {
        this.f63388g = onStateChangedListener;
    }

    public ScaleImageViewImpl(Context context) {
        super(context);
        a(context);
    }

    public void setOnPhotoTapListener(c cVar) {
    }
}
