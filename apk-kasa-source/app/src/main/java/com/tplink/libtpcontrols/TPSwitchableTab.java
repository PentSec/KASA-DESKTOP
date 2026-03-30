package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class TPSwitchableTab extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    View f68570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f68574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f68575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68576g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private t50.b f68577i;

    public TPSwitchableTab(@NonNull Context context) {
        super(context);
        this.f68570a = null;
        this.f68573d = 0;
        this.f68576g = false;
    }

    static /* synthetic */ t50.c i(TPSwitchableTab tPSwitchableTab) {
        tPSwitchableTab.getClass();
        return null;
    }

    private void j(MotionEvent motionEvent) {
        if (this.f68576g) {
            return;
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        if (l()) {
            if (this.f68573d == 0) {
                if (x11 < 0.0f || x11 > getWidth() - this.f68574e.getWidth() || y11 < 0.0f || y11 > getHeight()) {
                    return;
                }
                t();
                return;
            }
            if (x11 < this.f68574e.getWidth() || x11 > getWidth() || y11 < 0.0f || y11 > getHeight()) {
                return;
            }
            t();
            return;
        }
        if (this.f68573d == 0) {
            if (x11 < this.f68574e.getWidth() || x11 > getWidth() || y11 < 0.0f || y11 > getHeight()) {
                return;
            }
            t();
            return;
        }
        if (x11 < 0.0f || x11 > getWidth() - this.f68574e.getWidth() || y11 < 0.0f || y11 > getHeight()) {
            return;
        }
        t();
    }

    private void k() {
        float fAbs = Math.abs(this.f68570a.getTranslationX() / this.f68572c);
        int i11 = this.f68573d;
        if (i11 == 0) {
            if (fAbs > 0.35d) {
                t();
                return;
            } else {
                r();
                return;
            }
        }
        if (i11 == 1) {
            if (fAbs <= 0.65d) {
                t();
            } else {
                r();
            }
        }
    }

    private boolean l() {
        return getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.f68572c = getWidth() - this.f68570a.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        if (this.f68573d == 0) {
            this.f68570a.setTranslationX(0.0f);
            this.f68574e.setTextColor(Color.parseColor("#FFFFFF"));
            this.f68575f.setTextColor(Color.parseColor("#A7A9AC"));
        } else {
            this.f68570a.setTranslationX(l() ? -this.f68572c : this.f68572c);
            this.f68574e.setTextColor(Color.parseColor("#A7A9AC"));
            this.f68575f.setTextColor(Color.parseColor("#FFFFFF"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ boolean o(android.view.View r5, android.view.MotionEvent r6) {
        /*
            r4 = this;
            boolean r5 = r4.isEnabled()
            r0 = 0
            if (r5 != 0) goto L8
            return r0
        L8:
            int r5 = r6.getAction()
            r1 = 1
            if (r5 == 0) goto L81
            if (r5 == r1) goto L5c
            r2 = 2
            if (r5 == r2) goto L19
            r0 = 3
            if (r5 == r0) goto L5c
            goto L9c
        L19:
            float r5 = r6.getRawX()
            float r2 = r4.f68571b
            float r5 = r5 - r2
            android.view.View r2 = r4.f68570a
            float r2 = r2.getTranslationX()
            float r2 = r2 + r5
            boolean r5 = r4.l()
            r3 = 0
            if (r5 == 0) goto L3c
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 <= 0) goto L33
            goto L40
        L33:
            float r5 = r4.f68572c
            float r3 = -r5
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L49
            float r2 = -r5
            goto L49
        L3c:
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 >= 0) goto L42
        L40:
            r2 = r3
            goto L49
        L42:
            float r5 = r4.f68572c
            int r3 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r3 <= 0) goto L49
            r2 = r5
        L49:
            android.view.View r5 = r4.f68570a
            r5.setTranslationX(r2)
            float r5 = r6.getRawX()
            r4.f68571b = r5
            t50.b r5 = r4.f68577i
            if (r5 == 0) goto L9c
            r5.a(r0)
            goto L9c
        L5c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "aaaaaaa x = "
            r5.append(r0)
            float r6 = r6.getX()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "aaaaaaa"
            android.util.Log.e(r6, r5)
            r4.k()
            t50.b r5 = r4.f68577i
            if (r5 == 0) goto L9c
            r5.a(r1)
            goto L9c
        L81:
            float r5 = r6.getRawX()
            r4.f68571b = r5
            int r5 = r4.getWidth()
            android.view.View r6 = r4.f68570a
            int r6 = r6.getWidth()
            int r5 = r5 - r6
            float r5 = (float) r5
            r4.f68572c = r5
            t50.b r5 = r4.f68577i
            if (r5 == 0) goto L9c
            r5.a(r0)
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.TPSwitchableTab.o(android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ boolean p(android.view.View r2, android.view.MotionEvent r3) {
        /*
            r1 = this;
            int r2 = r3.getAction()
            r0 = 1
            if (r2 == 0) goto L18
            if (r2 == r0) goto Ld
            r3 = 2
            if (r2 == r3) goto L18
            goto L20
        Ld:
            r1.j(r3)
            t50.b r2 = r1.f68577i
            if (r2 == 0) goto L20
            r2.a(r0)
            goto L20
        L18:
            t50.b r2 = r1.f68577i
            if (r2 == 0) goto L20
            r3 = 0
            r2.a(r3)
        L20:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.TPSwitchableTab.p(android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(ValueAnimator valueAnimator) {
        float width = this.f68574e.getWidth() / 2.0f;
        float fAbs = l() ? Math.abs(this.f68570a.getTranslationX()) : this.f68570a.getTranslationX();
        if (this.f68573d == 0) {
            if (fAbs >= width) {
                this.f68574e.setTextColor(Color.parseColor("#A7A9AC"));
                this.f68575f.setTextColor(Color.parseColor("#FFFFFF"));
                return;
            }
            return;
        }
        if (fAbs <= width) {
            this.f68574e.setTextColor(Color.parseColor("#FFFFFF"));
            this.f68575f.setTextColor(Color.parseColor("#A7A9AC"));
        }
    }

    private void r() {
        ObjectAnimator objectAnimatorOfFloat;
        float translationX = this.f68570a.getTranslationX() / this.f68572c;
        if (this.f68573d == 0) {
            View view = this.f68570a;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), 0.0f);
            objectAnimatorOfFloat.setDuration(((long) translationX) * 300);
        } else {
            View view2 = this.f68570a;
            float[] fArr = new float[2];
            fArr[0] = view2.getTranslationX();
            fArr[1] = l() ? -this.f68572c : this.f68572c;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", fArr);
            objectAnimatorOfFloat.setDuration(((long) (1.0f - translationX)) * 300);
        }
        objectAnimatorOfFloat.start();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void s() {
        this.f68570a.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.libtpcontrols.u0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f69401a.o(view, motionEvent);
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.libtpcontrols.v0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f69403a.p(view, motionEvent);
            }
        });
    }

    private void t() {
        ObjectAnimator objectAnimatorOfFloat;
        this.f68576g = true;
        float fAbs = Math.abs(this.f68570a.getTranslationX() / this.f68572c);
        if (this.f68573d == 0) {
            View view = this.f68570a;
            float[] fArr = new float[2];
            fArr[0] = view.getTranslationX();
            fArr[1] = l() ? -this.f68572c : this.f68572c;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", fArr);
            objectAnimatorOfFloat.setDuration(((long) (1.0f - fAbs)) * 300);
        } else {
            View view2 = this.f68570a;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", view2.getTranslationX(), 0.0f);
            objectAnimatorOfFloat.setDuration(((long) fAbs) * 300);
        }
        objectAnimatorOfFloat.addListener(new a());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.r0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f69110a.q(valueAnimator);
            }
        });
        objectAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.tab_one_title && this.f68573d != 0) {
            t();
        }
        if (view.getId() != i.tab_two_title || this.f68573d == 1) {
            return;
        }
        t();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f68570a.setEnabled(z11);
    }

    public void setOnTouchCancelListener(t50.b bVar) {
        this.f68577i = bVar;
    }

    public void setTab(int i11) {
        if (this.f68573d == i11) {
            return;
        }
        this.f68573d = i11;
        this.f68570a.post(new Runnable() { // from class: com.tplink.libtpcontrols.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f69235a.n();
            }
        });
    }

    public TPSwitchableTab(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68570a = null;
        this.f68573d = 0;
        this.f68576g = false;
        LayoutInflater.from(context).inflate(j.switchable_tab_main, (ViewGroup) this, true);
        this.f68570a = findViewById(i.tab_slider);
        this.f68574e = (TextView) findViewById(i.tab_one_title);
        this.f68575f = (TextView) findViewById(i.tab_two_title);
        this.f68570a.post(new Runnable() { // from class: com.tplink.libtpcontrols.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f69135a.m();
            }
        });
        s();
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (TPSwitchableTab.this.f68573d == 0) {
                TPSwitchableTab.this.f68573d = 1;
            } else {
                TPSwitchableTab.this.f68573d = 0;
            }
            TPSwitchableTab.this.f68576g = false;
            TPSwitchableTab.i(TPSwitchableTab.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (TPSwitchableTab.this.f68573d == 0) {
                TPSwitchableTab.this.f68573d = 1;
            } else {
                TPSwitchableTab.this.f68573d = 0;
            }
            TPSwitchableTab.this.f68576g = false;
            TPSwitchableTab.i(TPSwitchableTab.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public TPSwitchableTab(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f68570a = null;
        this.f68573d = 0;
        this.f68576g = false;
    }

    public void setListener(t50.c cVar) {
    }
}
