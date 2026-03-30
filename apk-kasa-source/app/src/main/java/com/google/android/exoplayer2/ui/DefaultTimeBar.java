package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.ui.x0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class DefaultTimeBar extends View implements x0 {
    private final int A;
    private final StringBuilder B;
    private final Formatter H;
    private final Runnable I;
    private final CopyOnWriteArraySet<x0.a> L;
    private final Point M;
    private long M1;
    private final float P;
    private int Q;
    private long V1;
    private long W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f6018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f6019b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private Rect f6020b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private long f6021b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f6022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f6023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f6024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f6025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f6026g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f6027i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private ValueAnimator f6028i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f6029i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f6030k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f6031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final Drawable f6032p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f6033p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f6034p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @Nullable
    private long[] f6035p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f6036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f6037r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f6038s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f6039v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f6040v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    private boolean[] f6041v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f6042w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f6043x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f6044x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f6045y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private long f6046y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f6047z;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    private static int d(float density, int dps) {
        return (int) ((dps * density) + 0.5f);
    }

    private void e(Canvas canvas) {
        if (this.M1 <= 0) {
            return;
        }
        Rect rect = this.f6023d;
        int iQ = com.google.android.exoplayer2.util.s0.q(rect.right, rect.left, this.f6019b.right);
        int iCenterY = this.f6023d.centerY();
        if (this.f6032p == null) {
            canvas.drawCircle(iQ, iCenterY, (int) ((((this.f6044x1 || isFocused()) ? this.f6045y : isEnabled() ? this.f6042w : this.f6043x) * this.f6034p1) / 2.0f), this.f6031o);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.f6034p1)) / 2;
        int intrinsicHeight = ((int) (this.f6032p.getIntrinsicHeight() * this.f6034p1)) / 2;
        this.f6032p.setBounds(iQ - intrinsicWidth, iCenterY - intrinsicHeight, iQ + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f6032p.draw(canvas);
    }

    private void f(Canvas canvas) {
        int iHeight = this.f6019b.height();
        int iCenterY = this.f6019b.centerY() - (iHeight / 2);
        int i11 = iHeight + iCenterY;
        if (this.M1 <= 0) {
            Rect rect = this.f6019b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i11, this.f6026g);
            return;
        }
        Rect rect2 = this.f6022c;
        int i12 = rect2.left;
        int i13 = rect2.right;
        int iMax = Math.max(Math.max(this.f6019b.left, i13), this.f6023d.right);
        int i14 = this.f6019b.right;
        if (iMax < i14) {
            canvas.drawRect(iMax, iCenterY, i14, i11, this.f6026g);
        }
        int iMax2 = Math.max(i12, this.f6023d.right);
        if (i13 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i13, i11, this.f6025f);
        }
        if (this.f6023d.width() > 0) {
            Rect rect3 = this.f6023d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i11, this.f6024e);
        }
        if (this.f6029i2 == 0) {
            return;
        }
        long[] jArr = (long[]) com.google.android.exoplayer2.util.a.e(this.f6035p2);
        boolean[] zArr = (boolean[]) com.google.android.exoplayer2.util.a.e(this.f6041v2);
        int i15 = this.f6039v / 2;
        for (int i16 = 0; i16 < this.f6029i2; i16++) {
            int iWidth = ((int) ((((long) this.f6019b.width()) * com.google.android.exoplayer2.util.s0.r(jArr[i16], 0L, this.M1)) / this.M1)) - i15;
            Rect rect4 = this.f6019b;
            canvas.drawRect(rect4.left + Math.min(rect4.width() - this.f6039v, Math.max(0, iWidth)), iCenterY, r10 + this.f6039v, i11, zArr[i16] ? this.f6030k : this.f6027i);
        }
    }

    private long getPositionIncrement() {
        long j11 = this.W;
        if (j11 != -9223372036854775807L) {
            return j11;
        }
        long j12 = this.M1;
        if (j12 == -9223372036854775807L) {
            return 0L;
        }
        return j12 / ((long) this.Q);
    }

    private String getProgressText() {
        return com.google.android.exoplayer2.util.s0.a0(this.B, this.H, this.V1);
    }

    private long getScrubberPosition() {
        if (this.f6019b.width() <= 0 || this.M1 == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f6023d.width()) * this.M1) / ((long) this.f6019b.width());
    }

    private boolean i(float x11, float y11) {
        return this.f6018a.contains((int) x11, (int) y11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        v(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(ValueAnimator valueAnimator) {
        this.f6034p1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f6018a);
    }

    private void l(float xPosition) {
        Rect rect = this.f6023d;
        Rect rect2 = this.f6019b;
        rect.right = com.google.android.exoplayer2.util.s0.q((int) xPosition, rect2.left, rect2.right);
    }

    private static int m(float density, int px2) {
        return (int) (px2 / density);
    }

    private Point n(MotionEvent motionEvent) {
        this.M.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.M;
    }

    private boolean o(long positionChange) {
        long j11 = this.M1;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.f6044x1 ? this.f6046y1 : this.V1;
        long jR = com.google.android.exoplayer2.util.s0.r(j12 + positionChange, 0L, j11);
        if (jR == j12) {
            return false;
        }
        if (this.f6044x1) {
            y(jR);
        } else {
            u(jR);
        }
        w();
        return true;
    }

    private boolean p(Drawable drawable) {
        return com.google.android.exoplayer2.util.s0.f6669a >= 23 && q(drawable, getLayoutDirection());
    }

    private static boolean q(Drawable drawable, int layoutDirection) {
        return com.google.android.exoplayer2.util.s0.f6669a >= 23 && drawable.setLayoutDirection(layoutDirection);
    }

    @RequiresApi(29)
    private void r(int width, int height) {
        Rect rect = this.f6020b1;
        if (rect != null && rect.width() == width && this.f6020b1.height() == height) {
            return;
        }
        Rect rect2 = new Rect(0, 0, width, height);
        this.f6020b1 = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void u(long scrubPosition) {
        this.f6046y1 = scrubPosition;
        this.f6044x1 = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<x0.a> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().C(this, scrubPosition);
        }
    }

    private void v(boolean canceled) {
        removeCallbacks(this.I);
        this.f6044x1 = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<x0.a> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().d(this, this.f6046y1, canceled);
        }
    }

    private void w() {
        this.f6022c.set(this.f6019b);
        this.f6023d.set(this.f6019b);
        long j11 = this.f6044x1 ? this.f6046y1 : this.V1;
        if (this.M1 > 0) {
            int iWidth = (int) ((((long) this.f6019b.width()) * this.f6021b2) / this.M1);
            Rect rect = this.f6022c;
            Rect rect2 = this.f6019b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f6019b.width()) * j11) / this.M1);
            Rect rect3 = this.f6023d;
            Rect rect4 = this.f6019b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f6022c;
            int i11 = this.f6019b.left;
            rect5.right = i11;
            this.f6023d.right = i11;
        }
        invalidate(this.f6018a);
    }

    private void x() {
        Drawable drawable = this.f6032p;
        if (drawable != null && drawable.isStateful() && this.f6032p.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void y(long scrubPosition) {
        if (this.f6046y1 == scrubPosition) {
            return;
        }
        this.f6046y1 = scrubPosition;
        Iterator<x0.a> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().B(this, scrubPosition);
        }
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public void a(x0.a listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.L.add(listener);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        x();
    }

    public void g(long hideAnimationDurationMs) {
        if (this.f6028i1.isStarted()) {
            this.f6028i1.cancel();
        }
        this.f6028i1.setFloatValues(this.f6034p1, 0.0f);
        this.f6028i1.setDuration(hideAnimationDurationMs);
        this.f6028i1.start();
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public long getPreferredUpdateDelay() {
        int iM = m(this.P, this.f6019b.width());
        if (iM != 0) {
            long j11 = this.M1;
            if (j11 != 0 && j11 != -9223372036854775807L) {
                return j11 / ((long) iM);
            }
        }
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    public void h(boolean disableScrubberPadding) {
        if (this.f6028i1.isStarted()) {
            this.f6028i1.cancel();
        }
        this.f6040v1 = disableScrubberPadding;
        this.f6034p1 = 0.0f;
        invalidate(this.f6018a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f6032p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        f(canvas);
        e(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, @Nullable Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (!this.f6044x1 || gainFocus) {
            return;
        }
        v(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(event);
        if (event.getEventType() == 4) {
            event.getText().add(getProgressText());
        }
        event.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName("android.widget.SeekBar");
        info.setContentDescription(getProgressText());
        if (this.M1 <= 0) {
            return;
        }
        if (com.google.android.exoplayer2.util.s0.f6669a >= 21) {
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            info.addAction(4096);
            info.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.o(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.I
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.I
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.f6044x1
            if (r0 == 0) goto L30
            r5 = 0
            r4.v(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int paddingBottom;
        int iMax;
        int i11 = right - left;
        int i12 = bottom - top;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i11 - getPaddingRight();
        int i13 = this.f6040v1 ? 0 : this.f6047z;
        if (this.f6038s == 1) {
            paddingBottom = (i12 - getPaddingBottom()) - this.f6037r;
            int paddingBottom2 = i12 - getPaddingBottom();
            int i14 = this.f6036q;
            iMax = (paddingBottom2 - i14) - Math.max(i13 - (i14 / 2), 0);
        } else {
            paddingBottom = (i12 - this.f6037r) / 2;
            iMax = (i12 - this.f6036q) / 2;
        }
        this.f6018a.set(paddingLeft, paddingBottom, paddingRight, this.f6037r + paddingBottom);
        Rect rect = this.f6019b;
        Rect rect2 = this.f6018a;
        rect.set(rect2.left + i13, iMax, rect2.right - i13, this.f6036q + iMax);
        if (com.google.android.exoplayer2.util.s0.f6669a >= 29) {
            r(i11, i12);
        }
        w();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == 0) {
            size = this.f6037r;
        } else if (mode != 1073741824) {
            size = Math.min(this.f6037r, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), size);
        x();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        Drawable drawable = this.f6032p;
        if (drawable == null || !q(drawable, layoutDirection)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L76
            long r2 = r7.M1
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.n(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.f6044x1
            if (r8 == 0) goto L76
            int r8 = r7.A
            if (r0 >= r8) goto L3a
            int r8 = r7.f6033p0
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.l(r8)
            goto L40
        L3a:
            r7.f6033p0 = r2
            float r8 = (float) r2
            r7.l(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.y(r0)
            r7.w()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.f6044x1
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = r4
        L59:
            r7.v(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.i(r8, r0)
            if (r0 == 0) goto L76
            r7.l(r8)
            long r0 = r7.getScrubberPosition()
            r7.u(r0)
            r7.w()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int action, @Nullable Bundle args) {
        if (super.performAccessibilityAction(action, args)) {
            return true;
        }
        if (this.M1 <= 0) {
            return false;
        }
        if (action == 8192) {
            if (o(-getPositionIncrement())) {
                v(false);
            }
        } else {
            if (action != 4096) {
                return false;
            }
            if (o(getPositionIncrement())) {
                v(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void s() {
        if (this.f6028i1.isStarted()) {
            this.f6028i1.cancel();
        }
        this.f6040v1 = false;
        this.f6034p1 = 1.0f;
        invalidate(this.f6018a);
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public void setAdGroupTimesMs(@Nullable long[] adGroupTimesMs, @Nullable boolean[] playedAdGroups, int adGroupCount) {
        com.google.android.exoplayer2.util.a.a(adGroupCount == 0 || !(adGroupTimesMs == null || playedAdGroups == null));
        this.f6029i2 = adGroupCount;
        this.f6035p2 = adGroupTimesMs;
        this.f6041v2 = playedAdGroups;
        w();
    }

    public void setAdMarkerColor(@ColorInt int adMarkerColor) {
        this.f6027i.setColor(adMarkerColor);
        invalidate(this.f6018a);
    }

    public void setBufferedColor(@ColorInt int bufferedColor) {
        this.f6025f.setColor(bufferedColor);
        invalidate(this.f6018a);
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public void setBufferedPosition(long bufferedPosition) {
        this.f6021b2 = bufferedPosition;
        w();
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public void setDuration(long duration) {
        this.M1 = duration;
        if (this.f6044x1 && duration == -9223372036854775807L) {
            v(true);
        }
        w();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.x0
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (!this.f6044x1 || enabled) {
            return;
        }
        v(true);
    }

    public void setKeyCountIncrement(int count) {
        com.google.android.exoplayer2.util.a.a(count > 0);
        this.Q = count;
        this.W = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long time) {
        com.google.android.exoplayer2.util.a.a(time > 0);
        this.Q = -1;
        this.W = time;
    }

    public void setPlayedAdMarkerColor(@ColorInt int playedAdMarkerColor) {
        this.f6030k.setColor(playedAdMarkerColor);
        invalidate(this.f6018a);
    }

    public void setPlayedColor(@ColorInt int playedColor) {
        this.f6024e.setColor(playedColor);
        invalidate(this.f6018a);
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public void setPosition(long position) {
        this.V1 = position;
        setContentDescription(getProgressText());
        w();
    }

    public void setScrubberColor(@ColorInt int scrubberColor) {
        this.f6031o.setColor(scrubberColor);
        invalidate(this.f6018a);
    }

    public void setUnplayedColor(@ColorInt int unplayedColor) {
        this.f6026g.setColor(unplayedColor);
        invalidate(this.f6018a);
    }

    public void t(long showAnimationDurationMs) {
        if (this.f6028i1.isStarted()) {
            this.f6028i1.cancel();
        }
        this.f6040v1 = false;
        this.f6028i1.setFloatValues(this.f6034p1, 1.0f);
        this.f6028i1.setDuration(showAnimationDurationMs);
        this.f6028i1.start();
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, attrs);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr, @Nullable AttributeSet timebarAttrs) {
        this(context, attrs, defStyleAttr, timebarAttrs, 0);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr, @Nullable AttributeSet timebarAttrs, int defStyleRes) {
        super(context, attrs, defStyleAttr);
        this.f6018a = new Rect();
        this.f6019b = new Rect();
        this.f6022c = new Rect();
        this.f6023d = new Rect();
        Paint paint = new Paint();
        this.f6024e = paint;
        Paint paint2 = new Paint();
        this.f6025f = paint2;
        Paint paint3 = new Paint();
        this.f6026g = paint3;
        Paint paint4 = new Paint();
        this.f6027i = paint4;
        Paint paint5 = new Paint();
        this.f6030k = paint5;
        Paint paint6 = new Paint();
        this.f6031o = paint6;
        paint6.setAntiAlias(true);
        this.L = new CopyOnWriteArraySet<>();
        this.M = new Point();
        float f11 = context.getResources().getDisplayMetrics().density;
        this.P = f11;
        this.A = d(f11, -50);
        int iD = d(f11, 4);
        int iD2 = d(f11, 26);
        int iD3 = d(f11, 4);
        int iD4 = d(f11, 12);
        int iD5 = d(f11, 0);
        int iD6 = d(f11, 16);
        if (timebarAttrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(timebarAttrs, t.DefaultTimeBar, defStyleAttr, defStyleRes);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(t.DefaultTimeBar_scrubber_drawable);
                this.f6032p = drawable;
                if (drawable != null) {
                    p(drawable);
                    iD2 = Math.max(drawable.getMinimumHeight(), iD2);
                }
                this.f6036q = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.DefaultTimeBar_bar_height, iD);
                this.f6037r = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.DefaultTimeBar_touch_target_height, iD2);
                this.f6038s = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_bar_gravity, 0);
                this.f6039v = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.DefaultTimeBar_ad_marker_width, iD3);
                this.f6042w = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.DefaultTimeBar_scrubber_enabled_size, iD4);
                this.f6043x = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.DefaultTimeBar_scrubber_disabled_size, iD5);
                this.f6045y = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.DefaultTimeBar_scrubber_dragged_size, iD6);
                int i11 = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_played_color, -1);
                int i12 = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_scrubber_color, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_buffered_color, -855638017);
                int i14 = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_unplayed_color, 872415231);
                int i15 = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_ad_marker_color, -1291845888);
                int i16 = typedArrayObtainStyledAttributes.getInt(t.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i11);
                paint6.setColor(i12);
                paint2.setColor(i13);
                paint3.setColor(i14);
                paint4.setColor(i15);
                paint5.setColor(i16);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } else {
            this.f6036q = iD;
            this.f6037r = iD2;
            this.f6038s = 0;
            this.f6039v = iD3;
            this.f6042w = iD4;
            this.f6043x = iD5;
            this.f6045y = iD6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f6032p = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.B = sb2;
        this.H = new Formatter(sb2, Locale.getDefault());
        this.I = new Runnable() { // from class: com.google.android.exoplayer2.ui.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f6257a.j();
            }
        };
        Drawable drawable2 = this.f6032p;
        if (drawable2 != null) {
            this.f6047z = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f6047z = (Math.max(this.f6043x, Math.max(this.f6042w, this.f6045y)) + 1) / 2;
        }
        this.f6034p1 = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f6028i1 = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f6259a.k(valueAnimator2);
            }
        });
        this.M1 = -9223372036854775807L;
        this.W = -9223372036854775807L;
        this.Q = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
