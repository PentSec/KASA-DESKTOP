package com.tplink.iot.view.smart.actionsetup.conditionterminal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class ZoomOverlayView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f57316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f57317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f57318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f57319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f57320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f57321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f57322g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57323i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57324k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private cn.n f57325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f57326p;

    interface a {
        void a(float f11);

        void onStart();

        void onStop();
    }

    public ZoomOverlayView(Context context) {
        super(context);
        this.f57318c = 1.0f;
        this.f57324k = 10;
        this.f57325o = new cn.n(1.0d, 10);
    }

    private float a(MotionEvent motionEvent) {
        return (float) Math.toDegrees(Math.atan2(motionEvent.getY(0) - motionEvent.getY(1), motionEvent.getX(0) - motionEvent.getX(1)));
    }

    private float b(MotionEvent motionEvent) {
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) != 5) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.f57323i = 2;
        this.f57321f = b(motionEvent);
        a aVar = this.f57326p;
        if (aVar == null) {
            return true;
        }
        aVar.onStart();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            if (r0 == 0) goto L8c
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == r1) goto L7f
            r3 = 2
            if (r0 == r3) goto L28
            r1 = 5
            if (r0 == r1) goto L18
            r1 = 6
            if (r0 == r1) goto L7f
            goto L9a
        L18:
            r4.f57323i = r3
            float r0 = r4.b(r5)
            r4.f57321f = r0
            float r0 = r4.a(r5)
            r4.f57322g = r0
            goto L9a
        L28:
            int r0 = r4.f57323i
            if (r0 != r1) goto L5b
            float r0 = r4.f57316a
            float r1 = r5.getRawX()
            float r0 = r0 + r1
            float r1 = r4.f57319d
            float r0 = r0 - r1
            r4.f57316a = r0
            float r0 = r4.f57317b
            float r1 = r5.getRawY()
            float r0 = r0 + r1
            float r1 = r4.f57320e
            float r0 = r0 - r1
            r4.f57317b = r0
            float r0 = r4.f57316a
            r4.setTranslationX(r0)
            float r0 = r4.f57317b
            r4.setTranslationY(r0)
            float r0 = r5.getRawX()
            r4.f57319d = r0
            float r0 = r5.getRawY()
            r4.f57320e = r0
            goto L9a
        L5b:
            if (r0 != r3) goto L9a
            float r0 = r4.b(r5)
            float r1 = r4.f57321f
            float r1 = r0 / r1
            r4.f57318c = r1
            r4.f57321f = r0
            com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView$a r0 = r4.f57326p
            if (r0 == 0) goto L9a
            cn.n r0 = r4.f57325o
            boolean r0 = r0.c()
            if (r0 != 0) goto L9a
            com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView$a r0 = r4.f57326p
            float r1 = r4.f57318c
            r0.a(r1)
            r4.f57318c = r2
            goto L9a
        L7f:
            com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView$a r0 = r4.f57326p
            if (r0 == 0) goto L86
            r0.onStop()
        L86:
            r4.f57318c = r2
            r0 = 0
            r4.f57323i = r0
            goto L9a
        L8c:
            r4.f57323i = r1
            float r0 = r5.getRawX()
            r4.f57319d = r0
            float r0 = r5.getRawY()
            r4.f57320e = r0
        L9a:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.conditionterminal.ZoomOverlayView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setScaleListener(a aVar) {
        this.f57326p = aVar;
    }

    public ZoomOverlayView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57318c = 1.0f;
        this.f57324k = 10;
        this.f57325o = new cn.n(1.0d, 10);
    }

    public ZoomOverlayView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f57318c = 1.0f;
        this.f57324k = 10;
        this.f57325o = new cn.n(1.0d, 10);
    }
}
