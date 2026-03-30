package com.tplink.hellotp.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import androidx.work.WorkRequest;
import com.tplink.hellotp.util.r;

/* JADX INFO: loaded from: classes3.dex */
public class TimeDonutProgress extends AppDonutProgress {

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final String f22194y2 = "TimeDonutProgress";

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private ValueAnimator f22195i2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private Animator.AnimatorListener f22196p2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private long f22197v2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private float f22198x2;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TimeDonutProgress.this.f22198x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (TimeDonutProgress.this.f22198x2 < TimeDonutProgress.this.getMax()) {
                TimeDonutProgress timeDonutProgress = TimeDonutProgress.this;
                timeDonutProgress.setProgress(timeDonutProgress.f22198x2);
            } else {
                if (TimeDonutProgress.this.f22196p2 != null) {
                    TimeDonutProgress.this.f22196p2.onAnimationCancel(valueAnimator);
                }
                TimeDonutProgress.this.f22195i2.cancel();
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f22200a;

        b(long j11) {
            this.f22200a = j11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TimeDonutProgress.this.f22198x2 = (((Float) valueAnimator.getAnimatedValue()).floatValue() + TimeDonutProgress.this.f22197v2) - this.f22200a;
            float f11 = (TimeDonutProgress.this.f22198x2 / TimeDonutProgress.this.f22197v2) * 100.0f;
            if (f11 < TimeDonutProgress.this.getMax()) {
                TimeDonutProgress.this.setProgress(f11);
                return;
            }
            if (TimeDonutProgress.this.f22196p2 != null) {
                TimeDonutProgress.this.f22196p2.onAnimationEnd(valueAnimator);
            }
            TimeDonutProgress.this.f22195i2.cancel();
        }
    }

    public TimeDonutProgress(Context context) {
        super(context);
        this.f22197v2 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }

    private void d(long j11) {
        ValueAnimator valueAnimator = this.f22195i2;
        if (valueAnimator != null && valueAnimator.isRunning() && j11 > this.f22195i2.getCurrentPlayTime() && this.f22195i2.getCurrentPlayTime() > 0) {
            r.f(f22194y2, "timeLeft:" + j11 + " exceeds currentPlayTime: " + this.f22195i2.getCurrentPlayTime());
            return;
        }
        long j12 = this.f22197v2;
        float fJ = j(j11);
        r.f(f22194y2, "currentProgress: " + fJ + " actualDuration: " + j12);
        ValueAnimator valueAnimator2 = this.f22195i2;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            j11 = j12;
        } else {
            this.f22195i2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fJ, getMax());
        this.f22195i2 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j11);
        this.f22195i2.setInterpolator(new LinearInterpolator());
        this.f22195i2.removeAllUpdateListeners();
        this.f22195i2.addUpdateListener(new a());
        this.f22195i2.start();
    }

    private float j(long j11) {
        return getMax() - ((j11 * ((long) getMax())) / this.f22197v2);
    }

    public long getMaxDuration() {
        return this.f22197v2;
    }

    public long getTimeProgress() {
        float f11 = this.f22198x2;
        long j11 = (long) f11;
        long j12 = this.f22197v2;
        return j11 >= j12 ? j12 : (long) f11;
    }

    public void k() {
        ValueAnimator valueAnimator = this.f22195i2;
        if (valueAnimator == null) {
            return;
        }
        valueAnimator.cancel();
        setProgress(0.0f);
    }

    public void l(long j11) {
        ValueAnimator valueAnimator = this.f22195i2;
        if (valueAnimator != null && valueAnimator.isRunning() && j11 > this.f22195i2.getCurrentPlayTime() && this.f22195i2.getCurrentPlayTime() > 0) {
            r.f(f22194y2, "timeLeft:" + j11 + " exceeds currentPlayTime: " + this.f22195i2.getCurrentPlayTime());
            return;
        }
        ValueAnimator valueAnimator2 = this.f22195i2;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f22195i2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, j11);
        this.f22195i2 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j11);
        this.f22195i2.setInterpolator(new LinearInterpolator());
        this.f22195i2.removeAllUpdateListeners();
        this.f22195i2.addUpdateListener(new b(j11));
        this.f22195i2.start();
    }

    public void setMaxDuration(long j11) {
        this.f22197v2 = j11;
    }

    public void setTimeProgress(long j11) {
        d(j11);
    }

    public void setTimeProgressListener(Animator.AnimatorListener animatorListener) {
        this.f22196p2 = animatorListener;
    }

    public TimeDonutProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22197v2 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }

    public TimeDonutProgress(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22197v2 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }
}
