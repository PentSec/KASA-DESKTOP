package kz;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.core.app.NotificationCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: OnPressScaleChangeTouchListener.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000  2\u00020\u0001:\u0001\u000fB'\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eB\u0013\b\u0016\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001fJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0017J\u0010\u0010\u000e\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002R\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lkz/b;", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "", "fromScale", "toScale", "Lpf0/j;", "c", "view", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "b", "a", "F", "minScale", "", "J", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Landroid/view/View;", "targetView", "d", "currentScale", "", "e", "I", DefaultStatesBean.KEY_STATE, "<init>", "(FJLandroid/view/View;)V", "(Landroid/view/View;)V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float minScale;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long duration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View targetView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float currentScale;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int state;

    public b(@FloatRange(from = 0.0d, to = 1.0d) float f11, long j11, View view) {
        this.minScale = f11;
        this.duration = j11;
        this.targetView = view;
        this.currentScale = 1.0f;
        boolean z11 = false;
        if (0.0f <= f11 && f11 <= 1.0f) {
            z11 = true;
        }
        if (!z11) {
            this.minScale = 0.8f;
        }
        this.state = 1;
    }

    private final void c(final View view, float f11, float f12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        valueAnimatorOfFloat.setDuration(this.duration);
        valueAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kz.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b.d(this.f81647a, view, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b this$0, View v11, ValueAnimator it) {
        j.h(this$0, "this$0");
        j.h(v11, "$v");
        j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.currentScale = fFloatValue;
        v11.setScaleX(fFloatValue);
        v11.setScaleY(this$0.currentScale);
    }

    public final void b(View view) {
        if (view != null) {
            view.setOnTouchListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    @Override // android.view.View.OnTouchListener
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.j.h(r9, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.j.h(r10, r0)
            android.view.View r0 = r8.targetView
            if (r0 != 0) goto Lf
            r0 = r9
        Lf:
            int r1 = r10.getAction()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L67
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r1 == r3) goto L5b
            r5 = 2
            if (r1 == r5) goto L22
            r9 = 3
            if (r1 == r9) goto L5b
            goto L74
        L22:
            int r1 = r9.getWidth()
            float r1 = (float) r1
            float r5 = r10.getX()
            r6 = 0
            int r7 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r7 > 0) goto L36
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 > 0) goto L36
            r1 = r3
            goto L37
        L36:
            r1 = r2
        L37:
            if (r1 == 0) goto L4f
            int r9 = r9.getHeight()
            float r9 = (float) r9
            float r10 = r10.getY()
            int r1 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r1 > 0) goto L4c
            int r9 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r9 > 0) goto L4c
            r9 = r3
            goto L4d
        L4c:
            r9 = r2
        L4d:
            if (r9 != 0) goto L74
        L4f:
            int r9 = r8.state
            if (r9 != 0) goto L74
            float r9 = r8.currentScale
            r8.c(r0, r9, r4)
            r8.state = r3
            goto L74
        L5b:
            int r9 = r8.state
            if (r9 != 0) goto L74
            float r9 = r8.currentScale
            r8.c(r0, r9, r4)
            r8.state = r3
            goto L74
        L67:
            int r9 = r8.state
            if (r9 != r3) goto L74
            float r9 = r8.currentScale
            float r10 = r8.minScale
            r8.c(r0, r9, r10)
            r8.state = r2
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kz.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public /* synthetic */ b(float f11, long j11, View view, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0.88f : f11, (i11 & 2) != 0 ? 240L : j11, (i11 & 4) != 0 ? null : view);
    }

    public b(View view) {
        this(0.88f, 240L, view);
    }
}
