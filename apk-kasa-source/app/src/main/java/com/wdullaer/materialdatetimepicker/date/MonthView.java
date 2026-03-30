package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.wdullaer.materialdatetimepicker.date.MonthAdapter;
import java.security.InvalidParameterException;
import java.util.Calendar;
import java.util.List;
import te0.b;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MonthView extends View {
    protected static int Q = 32;
    protected static int W = 1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected static int f73855b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected static int f73856i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected static int f73857p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    protected static int f73858p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected static int f73859v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    protected static int f73860x1;
    protected int A;
    protected final Calendar B;
    private final MonthViewTouchHelper H;
    protected int I;
    protected a L;
    private boolean M;
    private int P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f73861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Paint f73862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f73863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f73864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f73865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f73866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f73867g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f73868i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f73869k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f73870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f73871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f73872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f73873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f73874s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f73875v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f73876w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f73877x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f73878y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f73879z;

    protected class MonthViewTouchHelper extends ExploreByTouchHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f73880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f73881b;

        MonthViewTouchHelper(View view) {
            super(view);
            this.f73880a = new Rect();
            MonthView.this.getClass();
            throw null;
        }

        void a(int i11, Rect rect) {
            MonthView monthView = MonthView.this;
            int i12 = monthView.f73861a;
            int monthHeaderSize = monthView.getMonthHeaderSize();
            MonthView monthView2 = MonthView.this;
            int i13 = monthView2.f73872q;
            int i14 = (monthView2.f73871p - (monthView2.f73861a * 2)) / monthView2.f73877x;
            int iF = (i11 - 1) + monthView2.f();
            int i15 = MonthView.this.f73877x;
            int i16 = i12 + ((iF % i15) * i14);
            int i17 = monthHeaderSize + ((iF / i15) * i13);
            rect.set(i16, i17, i14 + i16, i13 + i17);
        }

        CharSequence b(int i11) {
            Calendar calendar = this.f73881b;
            MonthView monthView = MonthView.this;
            calendar.set(monthView.f73870o, monthView.f73869k, i11);
            CharSequence charSequence = DateFormat.format("dd MMMM yyyy", this.f73881b.getTimeInMillis());
            MonthView monthView2 = MonthView.this;
            return i11 == monthView2.f73874s ? monthView2.getContext().getString(b.mdtp_item_is_selected, charSequence) : charSequence;
        }

        void c(int i11) {
            getAccessibilityNodeProvider(MonthView.this).performAction(i11, 64, null);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected int getVirtualViewAt(float f11, float f12) {
            int iG = MonthView.this.g(f11, f12);
            if (iG >= 0) {
                return iG;
            }
            return Integer.MIN_VALUE;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void getVisibleVirtualViews(List<Integer> list) {
            for (int i11 = 1; i11 <= MonthView.this.f73878y; i11++) {
                list.add(Integer.valueOf(i11));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected boolean onPerformActionForVirtualView(int i11, int i12, Bundle bundle) {
            if (i12 != 16) {
                return false;
            }
            MonthView.this.k(i11);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void onPopulateEventForVirtualView(int i11, @NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(b(i11));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void onPopulateNodeForVirtualView(int i11, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            a(i11, this.f73880a);
            accessibilityNodeInfoCompat.setContentDescription(b(i11));
            accessibilityNodeInfoCompat.setBoundsInParent(this.f73880a);
            accessibilityNodeInfoCompat.addAction(16);
            if (i11 == MonthView.this.f73874s) {
                accessibilityNodeInfoCompat.setSelected(true);
            }
        }
    }

    public interface a {
    }

    public MonthView(Context context) {
        this(context, null, null);
    }

    @NonNull
    private String getMonthAndYearString() {
        throw null;
    }

    private String i(Calendar calendar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i11) {
        throw null;
    }

    public abstract void b(Canvas canvas, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    protected void c(Canvas canvas) {
        int monthHeaderSize = getMonthHeaderSize() - (f73855b1 / 2);
        int i11 = (this.f73871p - (this.f73861a * 2)) / (this.f73877x * 2);
        int i12 = 0;
        while (true) {
            int i13 = this.f73877x;
            if (i12 >= i13) {
                return;
            }
            int i14 = (((i12 * 2) + 1) * i11) + this.f73861a;
            this.B.set(7, (this.f73876w + i12) % i13);
            canvas.drawText(i(this.B), i14, monthHeaderSize, this.f73865e);
            i12++;
        }
    }

    protected void d(Canvas canvas) {
        float f11 = (this.f73871p - (this.f73861a * 2)) / (this.f73877x * 2.0f);
        int monthHeaderSize = (((this.f73872q + f73857p0) / 2) - W) + getMonthHeaderSize();
        int iF = f();
        int i11 = 1;
        while (i11 <= this.f73878y) {
            int i12 = (int) ((((iF * 2) + 1) * f11) + this.f73861a);
            int i13 = this.f73872q;
            float f12 = i12;
            int i14 = monthHeaderSize - (((f73857p0 + i13) / 2) - W);
            int i15 = i11;
            b(canvas, this.f73870o, this.f73869k, i11, i12, monthHeaderSize, (int) (f12 - f11), (int) (f12 + f11), i14, i14 + i13);
            iF++;
            if (iF == this.f73877x) {
                monthHeaderSize += this.f73872q;
                iF = 0;
            }
            i11 = i15 + 1;
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return this.H.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    protected void e(Canvas canvas) {
        canvas.drawText(getMonthAndYearString(), (this.f73871p + (this.f73861a * 2)) / 2, (getMonthHeaderSize() - f73855b1) / 2, this.f73863c);
    }

    protected int f() {
        int i11 = this.P;
        int i12 = this.f73876w;
        if (i11 < i12) {
            i11 += this.f73877x;
        }
        return i11 - i12;
    }

    public int g(float f11, float f12) {
        int iH = h(f11, f12);
        if (iH < 1 || iH > this.f73878y) {
            return -1;
        }
        return iH;
    }

    public MonthAdapter.a getAccessibilityFocus() {
        if (this.H.getAccessibilityFocusedVirtualViewId() < 0) {
            return null;
        }
        throw null;
    }

    public int getMonth() {
        return this.f73869k;
    }

    protected int getMonthHeaderSize() {
        return f73856i1;
    }

    protected MonthViewTouchHelper getMonthViewTouchHelper() {
        return new MonthViewTouchHelper(this);
    }

    public int getYear() {
        return this.f73870o;
    }

    protected int h(float f11, float f12) {
        float f13 = this.f73861a;
        if (f11 < f13 || f11 > this.f73871p - r0) {
            return -1;
        }
        return (((int) (((f11 - f13) * this.f73877x) / ((this.f73871p - r0) - this.f73861a))) - f()) + 1 + ((((int) (f12 - getMonthHeaderSize())) / this.f73872q) * this.f73877x);
    }

    protected boolean j(int i11, int i12, int i13) {
        throw null;
    }

    public boolean l(MonthAdapter.a aVar) {
        int i11;
        if (aVar.f73852a != this.f73870o || aVar.f73853b != this.f73869k || (i11 = aVar.f73854c) > this.f73878y) {
            return false;
        }
        this.H.c(i11);
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        e(canvas);
        c(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(View.MeasureSpec.getSize(i11), (this.f73872q * this.I) + getMonthHeaderSize() + 5);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f73871p = i11;
        this.H.invalidateRoot();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        int iG;
        if (motionEvent.getAction() == 1 && (iG = g(motionEvent.getX(), motionEvent.getY())) >= 0) {
            k(iG);
        }
        return true;
    }

    @Override // android.view.View
    public void setAccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
        if (this.M) {
            return;
        }
        super.setAccessibilityDelegate(accessibilityDelegate);
    }

    public void setMonthParams(int i11, int i12, int i13, int i14) {
        if (i13 == -1 && i12 == -1) {
            throw new InvalidParameterException("You must specify month and year for this view");
        }
        this.f73874s = i11;
        this.f73869k = i13;
        this.f73870o = i12;
        throw null;
    }

    public void setOnDayClickListener(a aVar) {
        this.L = aVar;
    }

    public void setSelectedDay(int i11) {
        this.f73874s = i11;
    }

    public MonthView(Context context, AttributeSet attributeSet, com.wdullaer.materialdatetimepicker.date.a aVar) {
        super(context, attributeSet);
        this.f73861a = 0;
        this.f73866f = -1;
        this.f73867g = -1;
        this.f73868i = -1;
        this.f73872q = Q;
        this.f73873r = false;
        this.f73874s = -1;
        this.f73875v = -1;
        this.f73876w = 1;
        this.f73877x = 7;
        this.f73878y = 7;
        this.f73879z = -1;
        this.A = -1;
        this.I = 6;
        this.P = 0;
        context.getResources();
        throw null;
    }
}
