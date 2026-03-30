package com.wdullaer.materialdatetimepicker.time;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.wdullaer.materialdatetimepicker.time.Timepoint;
import java.util.Calendar;

/* JADX INFO: loaded from: classes7.dex */
public class RadialPickerLayout extends FrameLayout implements View.OnTouchListener {
    private boolean A;
    private boolean B;
    private int H;
    private float I;
    private float L;
    private AccessibilityManager M;
    private AnimatorSet P;
    private Handler Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f73922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timepoint f73924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Timepoint f73926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f73927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f73928g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CircleView f73929i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AmPmCirclesView f73930k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RadialTextsView f73931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RadialTextsView f73932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RadialTextsView f73933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RadialSelectorView f73934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RadialSelectorView f73935s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RadialSelectorView f73936v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f73937w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f73938x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f73939y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f73940z;

    public interface a {
    }

    public RadialPickerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73940z = -1;
        this.Q = new Handler();
        setOnTouchListener(this);
        this.f73922a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f73923b = ViewConfiguration.getTapTimeout();
        this.A = false;
        CircleView circleView = new CircleView(context);
        this.f73929i = circleView;
        addView(circleView);
        AmPmCirclesView amPmCirclesView = new AmPmCirclesView(context);
        this.f73930k = amPmCirclesView;
        addView(amPmCirclesView);
        RadialSelectorView radialSelectorView = new RadialSelectorView(context);
        this.f73934r = radialSelectorView;
        addView(radialSelectorView);
        RadialSelectorView radialSelectorView2 = new RadialSelectorView(context);
        this.f73935s = radialSelectorView2;
        addView(radialSelectorView2);
        RadialSelectorView radialSelectorView3 = new RadialSelectorView(context);
        this.f73936v = radialSelectorView3;
        addView(radialSelectorView3);
        RadialTextsView radialTextsView = new RadialTextsView(context);
        this.f73931o = radialTextsView;
        addView(radialTextsView);
        RadialTextsView radialTextsView2 = new RadialTextsView(context);
        this.f73932p = radialTextsView2;
        addView(radialTextsView2);
        RadialTextsView radialTextsView3 = new RadialTextsView(context);
        this.f73933q = radialTextsView3;
        addView(radialTextsView3);
        d();
        this.f73924c = null;
        this.f73939y = true;
        View view = new View(context);
        this.f73937w = view;
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f73937w.setBackgroundColor(ContextCompat.getColor(context, te0.a.mdtp_transparent_black));
        this.f73937w.setVisibility(4);
        addView(this.f73937w);
        this.M = (AccessibilityManager) context.getSystemService("accessibility");
        this.f73925d = false;
    }

    private int a(float f11, float f12, boolean z11, Boolean[] boolArr) {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.f73934r.a(f11, f12, z11, boolArr);
        }
        if (currentItemShowing == 1) {
            return this.f73935s.a(f11, f12, z11, boolArr);
        }
        if (currentItemShowing != 2) {
            return -1;
        }
        return this.f73936v.a(f11, f12, z11, boolArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.wdullaer.materialdatetimepicker.time.Timepoint b(int r8, boolean r9, boolean r10) {
        /*
            r7 = this;
            r0 = -1
            r1 = 0
            if (r8 != r0) goto L5
            return r1
        L5:
            int r0 = r7.getCurrentItemShowing()
            r2 = 2
            r3 = 0
            r4 = 1
            if (r10 != 0) goto L14
            if (r0 == r4) goto L12
            if (r0 != r2) goto L14
        L12:
            r10 = r4
            goto L15
        L14:
            r10 = r3
        L15:
            if (r10 == 0) goto L1c
            int r8 = r7.i(r8)
            goto L20
        L1c:
            int r8 = h(r8, r3)
        L20:
            if (r0 == 0) goto L24
            r10 = 6
            goto L26
        L24:
            r10 = 30
        L26:
            r5 = 360(0x168, float:5.04E-43)
            if (r0 != 0) goto L3c
            boolean r6 = r7.f73927f
            if (r6 == 0) goto L38
            if (r8 != 0) goto L33
            if (r9 == 0) goto L33
            goto L3a
        L33:
            if (r8 != r5) goto L43
            if (r9 != 0) goto L43
            goto L42
        L38:
            if (r8 != 0) goto L43
        L3a:
            r8 = r5
            goto L43
        L3c:
            if (r8 != r5) goto L43
            if (r0 == r4) goto L42
            if (r0 != r2) goto L43
        L42:
            r8 = r3
        L43:
            int r10 = r8 / r10
            if (r0 != 0) goto L51
            boolean r6 = r7.f73927f
            if (r6 == 0) goto L51
            if (r9 != 0) goto L51
            if (r8 == 0) goto L51
            int r10 = r10 + 12
        L51:
            if (r0 == 0) goto Lae
            if (r0 == 0) goto L80
            if (r0 == r4) goto L6e
            if (r0 == r2) goto L5c
            com.wdullaer.materialdatetimepicker.time.Timepoint r8 = r7.f73926e
            goto Lad
        L5c:
            com.wdullaer.materialdatetimepicker.time.Timepoint r8 = new com.wdullaer.materialdatetimepicker.time.Timepoint
            com.wdullaer.materialdatetimepicker.time.Timepoint r9 = r7.f73926e
            int r9 = r9.b()
            com.wdullaer.materialdatetimepicker.time.Timepoint r0 = r7.f73926e
            int r0 = r0.c()
            r8.<init>(r9, r0, r10)
            goto Lad
        L6e:
            com.wdullaer.materialdatetimepicker.time.Timepoint r8 = new com.wdullaer.materialdatetimepicker.time.Timepoint
            com.wdullaer.materialdatetimepicker.time.Timepoint r9 = r7.f73926e
            int r9 = r9.b()
            com.wdullaer.materialdatetimepicker.time.Timepoint r0 = r7.f73926e
            int r0 = r0.d()
            r8.<init>(r9, r10, r0)
            goto Lad
        L80:
            boolean r9 = r7.f73927f
            if (r9 != 0) goto L8e
            int r9 = r7.getIsCurrentlyAmOrPm()
            if (r9 != r4) goto L8e
            if (r8 == r5) goto L8e
            int r10 = r10 + 12
        L8e:
            boolean r9 = r7.f73927f
            if (r9 != 0) goto L9b
            int r9 = r7.getIsCurrentlyAmOrPm()
            if (r9 != 0) goto L9b
            if (r8 != r5) goto L9b
            goto L9c
        L9b:
            r3 = r10
        L9c:
            com.wdullaer.materialdatetimepicker.time.Timepoint r8 = new com.wdullaer.materialdatetimepicker.time.Timepoint
            com.wdullaer.materialdatetimepicker.time.Timepoint r9 = r7.f73926e
            int r9 = r9.c()
            com.wdullaer.materialdatetimepicker.time.Timepoint r10 = r7.f73926e
            int r10 = r10.d()
            r8.<init>(r3, r9, r10)
        Lad:
            return r8
        Lae:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout.b(int, boolean, boolean):com.wdullaer.materialdatetimepicker.time.Timepoint");
    }

    private boolean c(int i11) {
        throw null;
    }

    private void d() {
        this.f73938x = new int[361];
        int i11 = 1;
        int i12 = 8;
        int i13 = 0;
        for (int i14 = 0; i14 < 361; i14++) {
            this.f73938x[i14] = i13;
            if (i11 == i12) {
                i13 += 6;
                i12 = i13 == 360 ? 7 : i13 % 30 == 0 ? 14 : 4;
                i11 = 1;
            } else {
                i11++;
            }
        }
    }

    private void e(Timepoint timepoint, boolean z11, int i11) {
        if (i11 == 0) {
            int iB = timepoint.b();
            boolean zC = c(iB);
            int i12 = iB % 12;
            int i13 = (i12 * 360) / 12;
            boolean z12 = this.f73927f;
            if (!z12) {
                iB = i12;
            }
            if (!z12 && iB == 0) {
                iB += 12;
            }
            this.f73934r.setSelection(i13, zC, z11);
            this.f73931o.setSelection(iB);
            if (timepoint.c() != this.f73926e.c()) {
                this.f73935s.setSelection(timepoint.c() * 6, zC, z11);
                this.f73932p.setSelection(timepoint.c());
            }
            if (timepoint.d() != this.f73926e.d()) {
                this.f73936v.setSelection(timepoint.d() * 6, zC, z11);
                this.f73933q.setSelection(timepoint.d());
            }
        } else if (i11 == 1) {
            this.f73935s.setSelection(timepoint.c() * 6, false, z11);
            this.f73932p.setSelection(timepoint.c());
            if (timepoint.d() != this.f73926e.d()) {
                this.f73936v.setSelection(timepoint.d() * 6, false, z11);
                this.f73933q.setSelection(timepoint.d());
            }
        } else if (i11 == 2) {
            this.f73936v.setSelection(timepoint.d() * 6, false, z11);
            this.f73933q.setSelection(timepoint.d());
        }
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            this.f73934r.invalidate();
            this.f73931o.invalidate();
        } else if (currentItemShowing == 1) {
            this.f73935s.invalidate();
            this.f73932p.invalidate();
        } else {
            if (currentItemShowing != 2) {
                return;
            }
            this.f73936v.invalidate();
            this.f73933q.invalidate();
        }
    }

    private Timepoint f(Timepoint timepoint, int i11) {
        if (i11 == 0) {
            throw null;
        }
        if (i11 != 1) {
            Timepoint.TYPE type = Timepoint.TYPE.HOUR;
            throw null;
        }
        Timepoint.TYPE type2 = Timepoint.TYPE.HOUR;
        throw null;
    }

    private void g(int i11, Timepoint timepoint) {
        Timepoint timepointF = f(timepoint, i11);
        this.f73926e = timepointF;
        e(timepointF, false, i11);
    }

    private int getCurrentlyShowingValue() {
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            return this.f73926e.b();
        }
        if (currentItemShowing == 1) {
            return this.f73926e.c();
        }
        if (currentItemShowing != 2) {
            return -1;
        }
        return this.f73926e.d();
    }

    private static int h(int i11, int i12) {
        int i13 = (i11 / 30) * 30;
        int i14 = i13 + 30;
        if (i12 != 1) {
            if (i12 == -1) {
                return i11 == i13 ? i13 - 30 : i13;
            }
            if (i11 - i13 < i14 - i11) {
                return i13;
            }
        }
        return i14;
    }

    private int i(int i11) {
        int[] iArr = this.f73938x;
        if (iArr == null) {
            return -1;
        }
        return iArr[i11];
    }

    private void j(int i11) {
        int i12 = i11 == 0 ? 1 : 0;
        int i13 = i11 == 1 ? 1 : 0;
        int i14 = i11 == 2 ? 1 : 0;
        float f11 = i12;
        this.f73931o.setAlpha(f11);
        this.f73934r.setAlpha(f11);
        float f12 = i13;
        this.f73932p.setAlpha(f12);
        this.f73935s.setAlpha(f12);
        float f13 = i14;
        this.f73933q.setAlpha(f13);
        this.f73936v.setAlpha(f13);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        accessibilityEvent.getText().clear();
        Calendar calendar = Calendar.getInstance();
        calendar.set(10, getHours());
        calendar.set(12, getMinutes());
        calendar.set(13, getSeconds());
        accessibilityEvent.getText().add(DateUtils.formatDateTime(getContext(), calendar.getTimeInMillis(), this.f73927f ? BR.location : 1));
        return true;
    }

    public int getCurrentItemShowing() {
        int i11 = this.f73928g;
        if (i11 == 0 || i11 == 1 || i11 == 2) {
            return i11;
        }
        Log.e("RadialPickerLayout", "Current item showing was unfortunately set to " + this.f73928g);
        return -1;
    }

    public int getHours() {
        return this.f73926e.b();
    }

    public int getIsCurrentlyAmOrPm() {
        if (this.f73926e.f()) {
            return 0;
        }
        return this.f73926e.h() ? 1 : -1;
    }

    public int getMinutes() {
        return this.f73926e.c();
    }

    public int getSeconds() {
        return this.f73926e.d();
    }

    public Timepoint getTime() {
        return this.f73926e;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wdullaer.materialdatetimepicker.time.RadialPickerLayout.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i11, Bundle bundle) {
        int i12;
        int i13;
        Timepoint timepoint;
        Timepoint timepoint2;
        if (super.performAccessibilityAction(i11, bundle)) {
            return true;
        }
        int i14 = 0;
        int i15 = i11 == 4096 ? 1 : i11 == 8192 ? -1 : 0;
        if (i15 == 0) {
            return false;
        }
        int currentlyShowingValue = getCurrentlyShowingValue();
        int currentItemShowing = getCurrentItemShowing();
        if (currentItemShowing == 0) {
            currentlyShowingValue %= 12;
            i12 = 30;
        } else {
            i12 = 6;
            if (currentItemShowing != 1 && currentItemShowing != 2) {
                i12 = 0;
            }
        }
        int iH = h(currentlyShowingValue * i12, i15) / i12;
        if (currentItemShowing != 0) {
            i13 = 55;
        } else if (this.f73927f) {
            i13 = 23;
        } else {
            i13 = 12;
            i14 = 1;
        }
        if (iH > i13) {
            iH = i14;
        } else if (iH < i14) {
            iH = i13;
        }
        if (currentItemShowing == 0) {
            timepoint = new Timepoint(iH, this.f73926e.c(), this.f73926e.d());
        } else if (currentItemShowing == 1) {
            timepoint = new Timepoint(this.f73926e.b(), iH, this.f73926e.d());
        } else {
            if (currentItemShowing != 2) {
                timepoint2 = this.f73926e;
                g(currentItemShowing, timepoint2);
                throw null;
            }
            timepoint = new Timepoint(this.f73926e.b(), this.f73926e.c(), iH);
        }
        timepoint2 = timepoint;
        g(currentItemShowing, timepoint2);
        throw null;
    }

    public void setAmOrPm(int i11) {
        this.f73930k.setAmOrPm(i11);
        this.f73930k.invalidate();
        Timepoint timepoint = new Timepoint(this.f73926e);
        if (i11 == 0) {
            timepoint.i();
        } else if (i11 == 1) {
            timepoint.l();
        }
        Timepoint timepointF = f(timepoint, 0);
        e(timepointF, false, 0);
        this.f73926e = timepointF;
        throw null;
    }

    public void setCurrentItemShowing(int i11, boolean z11) {
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            Log.e("RadialPickerLayout", "TimePicker does not support view at index " + i11);
            return;
        }
        int currentItemShowing = getCurrentItemShowing();
        this.f73928g = i11;
        e(getTime(), true, i11);
        if (!z11 || i11 == currentItemShowing) {
            j(i11);
            return;
        }
        ObjectAnimator[] objectAnimatorArr = new ObjectAnimator[4];
        if (i11 == 1 && currentItemShowing == 0) {
            objectAnimatorArr[0] = this.f73931o.getDisappearAnimator();
            objectAnimatorArr[1] = this.f73934r.getDisappearAnimator();
            objectAnimatorArr[2] = this.f73932p.getReappearAnimator();
            objectAnimatorArr[3] = this.f73935s.getReappearAnimator();
        } else if (i11 == 0 && currentItemShowing == 1) {
            objectAnimatorArr[0] = this.f73931o.getReappearAnimator();
            objectAnimatorArr[1] = this.f73934r.getReappearAnimator();
            objectAnimatorArr[2] = this.f73932p.getDisappearAnimator();
            objectAnimatorArr[3] = this.f73935s.getDisappearAnimator();
        } else if (i11 == 1 && currentItemShowing == 2) {
            objectAnimatorArr[0] = this.f73933q.getDisappearAnimator();
            objectAnimatorArr[1] = this.f73936v.getDisappearAnimator();
            objectAnimatorArr[2] = this.f73932p.getReappearAnimator();
            objectAnimatorArr[3] = this.f73935s.getReappearAnimator();
        } else if (i11 == 0 && currentItemShowing == 2) {
            objectAnimatorArr[0] = this.f73933q.getDisappearAnimator();
            objectAnimatorArr[1] = this.f73936v.getDisappearAnimator();
            objectAnimatorArr[2] = this.f73931o.getReappearAnimator();
            objectAnimatorArr[3] = this.f73934r.getReappearAnimator();
        } else if (i11 == 2 && currentItemShowing == 1) {
            objectAnimatorArr[0] = this.f73933q.getReappearAnimator();
            objectAnimatorArr[1] = this.f73936v.getReappearAnimator();
            objectAnimatorArr[2] = this.f73932p.getDisappearAnimator();
            objectAnimatorArr[3] = this.f73935s.getDisappearAnimator();
        } else if (i11 == 2 && currentItemShowing == 0) {
            objectAnimatorArr[0] = this.f73933q.getReappearAnimator();
            objectAnimatorArr[1] = this.f73936v.getReappearAnimator();
            objectAnimatorArr[2] = this.f73931o.getDisappearAnimator();
            objectAnimatorArr[3] = this.f73934r.getDisappearAnimator();
        }
        if (objectAnimatorArr[0] == null || objectAnimatorArr[1] == null || objectAnimatorArr[2] == null || objectAnimatorArr[3] == null) {
            j(i11);
            return;
        }
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.P.end();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.P = animatorSet2;
        animatorSet2.playTogether(objectAnimatorArr);
        this.P.start();
    }

    public void setTime(Timepoint timepoint) {
        g(0, timepoint);
    }

    public void setOnValueSelectedListener(a aVar) {
    }
}
