package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ScrollerCompat;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes6.dex */
public class NumberPickerView extends View {
    private int A;
    private c A4;
    private int B;
    private e B4;
    private int C4;
    private int D4;
    private int E4;
    private int F4;
    private int G4;
    private int H;
    private float H4;
    private int I;
    private float I4;
    private float J4;
    private boolean K4;
    private int L;
    private int L4;
    private int M;
    private float M1;
    private int M4;
    private int N4;
    private float O4;
    private int P;
    private float P4;
    private int Q;
    private float Q4;
    private int R4;
    private int S4;
    private int T4;
    private int U4;
    private float V1;
    private boolean V2;
    private int V4;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f64661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f64662b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f64663b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private float f64664b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f64666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64669g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64670i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f64671i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private float f64672i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64673k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f64674m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private ScrollerCompat f64675n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64676o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private VelocityTracker f64677o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f64678p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f64679p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private String f64680p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f64681p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f64682p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private Paint f64683p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64684q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private Paint f64685q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f64686r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private TextPaint f64687r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f64688s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private Paint f64689s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private String[] f64690t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private CharSequence[] f64691u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f64692v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private String f64693v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f64694v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f64695v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private CharSequence[] f64696v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f64697w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private HandlerThread f64698w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f64699x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private String f64700x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f64701x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private Handler f64702x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f64703y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private String f64704y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f64705y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private Handler f64706y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f64707z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private d f64708z4;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iG;
            int i11;
            int i12 = message.what;
            if (i12 != 1) {
                if (i12 != 2) {
                    return;
                }
                NumberPickerView.this.U(message.arg1, message.arg2, message.obj);
                return;
            }
            int i13 = 0;
            if (!NumberPickerView.this.f64675n4.isFinished()) {
                if (NumberPickerView.this.C4 == 0) {
                    NumberPickerView.this.Q(1);
                }
                NumberPickerView.this.f64702x4.sendMessageDelayed(NumberPickerView.this.D(1, 0, 0, message.obj), 32L);
                return;
            }
            if (NumberPickerView.this.S4 != 0) {
                if (NumberPickerView.this.C4 == 0) {
                    NumberPickerView.this.Q(1);
                }
                if (NumberPickerView.this.S4 < (-NumberPickerView.this.N4) / 2) {
                    i11 = (int) (((NumberPickerView.this.N4 + NumberPickerView.this.S4) * 300.0f) / NumberPickerView.this.N4);
                    NumberPickerView.this.f64675n4.startScroll(0, NumberPickerView.this.T4, 0, NumberPickerView.this.S4 + NumberPickerView.this.N4, i11 * 3);
                    NumberPickerView numberPickerView = NumberPickerView.this;
                    iG = numberPickerView.G(numberPickerView.T4 + NumberPickerView.this.N4 + NumberPickerView.this.S4);
                } else {
                    i11 = (int) (((-NumberPickerView.this.S4) * 300.0f) / NumberPickerView.this.N4);
                    NumberPickerView.this.f64675n4.startScroll(0, NumberPickerView.this.T4, 0, NumberPickerView.this.S4, i11 * 3);
                    NumberPickerView numberPickerView2 = NumberPickerView.this;
                    iG = numberPickerView2.G(numberPickerView2.T4 + NumberPickerView.this.S4);
                }
                i13 = i11;
                NumberPickerView.this.postInvalidate();
            } else {
                NumberPickerView.this.Q(0);
                NumberPickerView numberPickerView3 = NumberPickerView.this;
                iG = numberPickerView3.G(numberPickerView3.T4);
            }
            NumberPickerView numberPickerView4 = NumberPickerView.this;
            Message messageD = numberPickerView4.D(2, numberPickerView4.f64679p0, iG, message.obj);
            if (NumberPickerView.this.f64674m4) {
                NumberPickerView.this.f64706y4.sendMessageDelayed(messageD, i13 * 2);
            } else {
                NumberPickerView.this.f64702x4.sendMessageDelayed(messageD, i13 * 2);
            }
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 == 2) {
                NumberPickerView.this.U(message.arg1, message.arg2, message.obj);
            } else {
                if (i11 != 3) {
                    return;
                }
                NumberPickerView.this.requestLayout();
            }
        }
    }

    public interface c {
        void a(NumberPickerView numberPickerView, int i11);
    }

    public interface d {
        void j7(NumberPickerView numberPickerView, int i11, int i12);
    }

    public interface e {
        void ag(NumberPickerView numberPickerView, int i11, int i12);
    }

    public interface f {
    }

    public NumberPickerView(Context context) {
        super(context);
        this.f64661a = -1717986919;
        this.f64662b = -14891265;
        this.f64665c = -14891265;
        this.f64666d = 0;
        this.f64667e = 0;
        this.f64668f = 0;
        this.f64669g = 0;
        this.f64670i = 0;
        this.f64673k = 0;
        this.f64676o = 0;
        this.f64678p = 0;
        this.f64684q = 0;
        this.f64686r = 16777215;
        this.f64688s = 2;
        this.f64692v = "line";
        this.f64697w = 0;
        this.f64699x = 0;
        this.f64703y = 3;
        this.f64707z = 0;
        this.A = 0;
        this.B = -1;
        this.H = -1;
        this.I = 0;
        this.L = 0;
        this.M = 0;
        this.P = 0;
        this.Q = 0;
        this.W = 0;
        this.f64679p0 = 0;
        this.f64663b1 = BR.onBoardingViewModel;
        this.f64671i1 = 8;
        this.M1 = 1.0f;
        this.V1 = 0.0f;
        this.f64664b2 = 0.0f;
        this.f64672i2 = 0.0f;
        this.f64681p2 = true;
        this.f64694v2 = true;
        this.f64701x2 = false;
        this.f64705y2 = false;
        this.V2 = true;
        this.f64682p3 = false;
        this.f64695v3 = false;
        this.f64674m4 = true;
        this.f64683p4 = new Paint();
        this.f64685q4 = new Paint();
        this.f64687r4 = new TextPaint();
        this.f64689s4 = new Paint();
        this.C4 = 0;
        this.H4 = 0.0f;
        this.I4 = 0.0f;
        this.J4 = 0.0f;
        this.K4 = false;
        this.R4 = 0;
        this.S4 = 0;
        this.T4 = 0;
        this.U4 = 0;
        this.V4 = 0;
        I(context);
    }

    private int A(int i11, int i12, boolean z11) {
        if (i12 <= 0) {
            return 0;
        }
        if (!z11) {
            return i11;
        }
        int i13 = i11 % i12;
        return i13 < 0 ? i13 + i12 : i13;
    }

    private int B(CharSequence[] charSequenceArr, Paint paint) {
        if (charSequenceArr == null) {
            return 0;
        }
        int iMax = 0;
        for (CharSequence charSequence : charSequenceArr) {
            if (charSequence != null) {
                iMax = Math.max(F(charSequence, paint), iMax);
            }
        }
        return iMax;
    }

    private Message C(int i11) {
        return D(i11, 0, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message D(int i11, int i12, int i13, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.arg1 = i12;
        messageObtain.arg2 = i13;
        messageObtain.obj = obj;
        return messageObtain;
    }

    private float E(Paint.FontMetrics fontMetrics) {
        if (fontMetrics == null) {
            return 0.0f;
        }
        return Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f;
    }

    private int F(CharSequence charSequence, Paint paint) {
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        return (int) (paint.measureText(charSequence.toString()) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G(int i11) {
        int i12 = this.N4;
        if (i12 == 0) {
            return 0;
        }
        int iA = A((i11 / i12) + (this.f64703y / 2), getOneRecycleSize(), this.f64694v2 && this.V2);
        if (iA < 0 || iA >= getOneRecycleSize()) {
            return 0;
        }
        return iA + this.B;
    }

    private void H() {
        if (this.f64690t4 == null) {
            this.f64690t4 = new String[]{"0"};
        }
    }

    private void I(Context context) {
        this.f64675n4 = ScrollerCompat.create(context);
        this.f64663b1 = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.f64671i1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (this.f64666d == 0) {
            this.f64666d = b0(context, 20.0f);
        }
        if (this.f64667e == 0) {
            this.f64667e = b0(context, 22.0f);
        }
        if (this.f64668f == 0) {
            this.f64668f = b0(context, 14.0f);
        }
        if (this.f64673k == 0) {
            this.f64673k = s(context, 8.0f);
        }
        if (this.f64676o == 0) {
            this.f64676o = s(context, 8.0f);
        }
        this.f64683p4.setColor(this.f64686r);
        this.f64683p4.setAntiAlias(true);
        this.f64683p4.setStyle(Paint.Style.STROKE);
        this.f64683p4.setStrokeWidth(this.f64688s);
        this.f64685q4.setColor(this.f64686r);
        this.f64685q4.setAntiAlias(true);
        this.f64685q4.setStyle(Paint.Style.FILL);
        this.f64685q4.setStrokeWidth(this.f64688s);
        this.f64687r4.setColor(this.f64661a);
        this.f64687r4.setAntiAlias(true);
        this.f64687r4.setTextAlign(Paint.Align.CENTER);
        this.f64689s4.setColor(this.f64665c);
        this.f64689s4.setAntiAlias(true);
        this.f64689s4.setTextAlign(Paint.Align.CENTER);
        this.f64689s4.setTextSize(this.f64668f);
        int i11 = this.f64703y;
        if (i11 % 2 == 0) {
            this.f64703y = i11 + 1;
        }
        if (this.B == -1 || this.H == -1) {
            m0();
        }
        K();
    }

    private void J(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.NumberPickerView);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == rz.k.NumberPickerView_npv_ShowCount) {
                this.f64703y = typedArrayObtainStyledAttributes.getInt(index, 3);
            } else if (index == rz.k.NumberPickerView_npv_DividerColor) {
                this.f64686r = typedArrayObtainStyledAttributes.getColor(index, 16777215);
            } else if (index == rz.k.NumberPickerView_npv_DividerHeight) {
                this.f64688s = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 2);
            } else if (index == rz.k.NumberPickerView_npv_DividerStyle) {
                this.f64692v = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == rz.k.NumberPickerView_npv_DividerMarginLeft) {
                this.f64697w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == rz.k.NumberPickerView_npv_DividerMarginRight) {
                this.f64699x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == rz.k.NumberPickerView_npv_TextArray) {
                this.f64690t4 = q(typedArrayObtainStyledAttributes.getTextArray(index));
            } else if (index == rz.k.NumberPickerView_npv_TextColorNormal) {
                this.f64661a = typedArrayObtainStyledAttributes.getColor(index, -1717986919);
            } else if (index == rz.k.NumberPickerView_npv_TextColorSelected) {
                this.f64662b = typedArrayObtainStyledAttributes.getColor(index, -14891265);
            } else if (index == rz.k.NumberPickerView_npv_TextColorHint) {
                this.f64665c = typedArrayObtainStyledAttributes.getColor(index, -14891265);
            } else if (index == rz.k.NumberPickerView_npv_TextSizeNormal) {
                this.f64666d = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, b0(context, 20.0f));
            } else if (index == rz.k.NumberPickerView_npv_TextSizeSelected) {
                this.f64667e = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, b0(context, 22.0f));
            } else if (index == rz.k.NumberPickerView_npv_TextSizeHint) {
                this.f64668f = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, b0(context, 14.0f));
            } else if (index == rz.k.NumberPickerView_npv_MinValue) {
                this.B = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == rz.k.NumberPickerView_npv_MaxValue) {
                this.H = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == rz.k.NumberPickerView_npv_WrapSelectorWheel) {
                this.f64694v2 = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == rz.k.NumberPickerView_npv_ShowDivider) {
                this.f64681p2 = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == rz.k.NumberPickerView_npv_HintText) {
                this.f64680p1 = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == rz.k.NumberPickerView_npv_AlternativeHint) {
                this.f64704y1 = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == rz.k.NumberPickerView_npv_EmptyItemHint) {
                this.f64700x1 = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == rz.k.NumberPickerView_npv_MarginStartOfHint) {
                this.f64673k = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, s(context, 8.0f));
            } else if (index == rz.k.NumberPickerView_npv_MarginEndOfHint) {
                this.f64676o = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, s(context, 8.0f));
            } else if (index == rz.k.NumberPickerView_npv_ItemPaddingVertical) {
                this.f64678p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, s(context, 2.0f));
            } else if (index == rz.k.NumberPickerView_npv_ItemPaddingHorizontal) {
                this.f64684q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, s(context, 5.0f));
            } else if (index == rz.k.NumberPickerView_npv_AlternativeTextArrayWithMeasureHint) {
                this.f64691u4 = typedArrayObtainStyledAttributes.getTextArray(index);
            } else if (index == rz.k.NumberPickerView_npv_AlternativeTextArrayWithoutMeasureHint) {
                this.f64696v4 = typedArrayObtainStyledAttributes.getTextArray(index);
            } else if (index == rz.k.NumberPickerView_npv_RespondChangeOnDetached) {
                this.f64695v3 = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == rz.k.NumberPickerView_npv_RespondChangeInMainThread) {
                this.f64674m4 = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == rz.k.NumberPickerView_npv_TextEllipsize) {
                this.f64693v1 = typedArrayObtainStyledAttributes.getString(index);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void K() {
        HandlerThread handlerThread = new HandlerThread("HandlerThread-For-Refreshing");
        this.f64698w4 = handlerThread;
        handlerThread.start();
        this.f64702x4 = new a(this.f64698w4.getLooper());
        this.f64706y4 = new b();
    }

    private void L() {
        r(getPickedIndexRelativeToRaw() - this.B, false);
        this.f64694v2 = false;
        postInvalidate();
    }

    private boolean M(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    private int N(int i11) {
        if (this.f64694v2 && this.V2) {
            return i11;
        }
        int i12 = this.G4;
        return (i11 >= i12 && i11 <= (i12 = this.F4)) ? i11 : i12;
    }

    private int O(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        this.V4 = mode;
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = getPaddingTop() + getPaddingBottom() + (this.f64703y * (this.P + (this.f64678p * 2)));
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    private int P(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        this.U4 = mode;
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight() + Math.max(this.Q, Math.max(this.M, this.W) + (((Math.max(this.f64669g, this.f64670i) != 0 ? this.f64673k : 0) + Math.max(this.f64669g, this.f64670i) + (Math.max(this.f64669g, this.f64670i) == 0 ? 0 : this.f64676o) + (this.f64684q * 2)) * 2));
        return mode == Integer.MIN_VALUE ? Math.min(paddingLeft, size) : paddingLeft;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(int i11) {
        if (this.C4 == i11) {
            return;
        }
        this.C4 = i11;
        c cVar = this.A4;
        if (cVar != null) {
            cVar.a(this, i11);
        }
    }

    private int R(int i11, int i12, int i13, boolean z11) {
        return z11 ? i11 > i13 ? (((i11 - i13) % getOneRecycleSize()) + i12) - 1 : i11 < i12 ? ((i11 - i12) % getOneRecycleSize()) + i13 + 1 : i11 : i11 > i13 ? i13 : i11 < i12 ? i12 : i11;
    }

    private void T() {
        VelocityTracker velocityTracker = this.f64677o4;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f64677o4.recycle();
            this.f64677o4 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(int i11, int i12, Object obj) {
        d dVar;
        Q(0);
        if (i11 != i12 && ((obj == null || !(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) && (dVar = this.f64708z4) != null)) {
            int i13 = this.I;
            dVar.j7(this, i11 + i13, i13 + i12);
        }
        this.f64679p0 = i12;
        if (this.f64682p3) {
            this.f64682p3 = false;
            L();
        }
    }

    private void V(int i11, int i12) {
        this.B4.ag(this, i11, i12);
    }

    private void W(int i11) {
        X(i11, true);
    }

    private void X(int i11, boolean z11) {
        int pickedIndexRelativeToRaw;
        int pickedIndexRelativeToRaw2;
        int i12;
        int i13;
        if ((!this.f64694v2 || !this.V2) && ((pickedIndexRelativeToRaw2 = (pickedIndexRelativeToRaw = getPickedIndexRelativeToRaw()) + i11) > (i12 = this.H) || pickedIndexRelativeToRaw2 < (i12 = this.B))) {
            i11 = i12 - pickedIndexRelativeToRaw;
        }
        int i14 = this.S4;
        int i15 = this.N4;
        if (i14 < (-i15) / 2) {
            int i16 = i15 + i14;
            int i17 = (int) (((i14 + i15) * 300.0f) / i15);
            i13 = i11 < 0 ? (-i17) - (i11 * 300) : i17 + (i11 * 300);
            i14 = i16;
        } else {
            int i18 = (int) (((-i14) * 300.0f) / i15);
            i13 = i11 < 0 ? i18 - (i11 * 300) : i18 + (i11 * 300);
        }
        int i19 = i14 + (i11 * i15);
        if (i13 < 300) {
            i13 = 300;
        }
        if (i13 > 600) {
            i13 = 600;
        }
        this.f64675n4.startScroll(0, this.T4, 0, i19, i13);
        if (z11) {
            this.f64702x4.sendMessageDelayed(C(1), i13 / 4);
        } else {
            this.f64702x4.sendMessageDelayed(D(1, 0, 0, new Boolean(z11)), i13 / 4);
        }
        postInvalidate();
    }

    private int b0(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void c0() {
        Handler handler = this.f64702x4;
        if (handler != null) {
            handler.removeMessages(1);
        }
    }

    private void e0(String[] strArr) {
        this.f64690t4 = strArr;
        n0();
    }

    private void f0() {
        int i11 = this.f64703y / 2;
        this.f64707z = i11;
        this.A = i11 + 1;
        int i12 = this.M4;
        this.O4 = (i11 * i12) / r0;
        this.P4 = (r2 * i12) / r0;
        if (this.f64697w < 0) {
            this.f64697w = 0;
        }
        if (this.f64699x < 0) {
            this.f64699x = 0;
        }
        if (this.f64697w + this.f64699x != 0 && getPaddingLeft() + this.f64697w >= (this.L4 - getPaddingRight()) - this.f64699x) {
            int paddingLeft = getPaddingLeft() + this.f64697w + getPaddingRight();
            int i13 = this.f64699x;
            int i14 = (paddingLeft + i13) - this.L4;
            int i15 = this.f64697w;
            float f11 = i14;
            this.f64697w = (int) (i15 - ((i15 * f11) / (i15 + i13)));
            this.f64699x = (int) (i13 - ((f11 * i13) / (r2 + i13)));
        }
    }

    private void g0() {
        int i11 = this.f64666d;
        int i12 = this.N4;
        if (i11 > i12) {
            this.f64666d = i12;
        }
        if (this.f64667e > i12) {
            this.f64667e = i12;
        }
        Paint paint = this.f64689s4;
        if (paint == null) {
            throw new IllegalArgumentException("mPaintHint should not be null.");
        }
        paint.setTextSize(this.f64668f);
        this.f64672i2 = E(this.f64689s4.getFontMetrics());
        this.f64669g = F(this.f64680p1, this.f64689s4);
        TextPaint textPaint = this.f64687r4;
        if (textPaint == null) {
            throw new IllegalArgumentException("mPaintText should not be null.");
        }
        textPaint.setTextSize(this.f64667e);
        this.f64664b2 = E(this.f64687r4.getFontMetrics());
        this.f64687r4.setTextSize(this.f64666d);
        this.V1 = E(this.f64687r4.getFontMetrics());
    }

    private TextUtils.TruncateAt getEllipsizeType() {
        String str = this.f64693v1;
        str.hashCode();
        switch (str) {
            case "middle":
                return TextUtils.TruncateAt.MIDDLE;
            case "end":
                return TextUtils.TruncateAt.END;
            case "start":
                return TextUtils.TruncateAt.START;
            default:
                throw new IllegalArgumentException("Illegal text ellipsize type.");
        }
    }

    private void h0() {
        float textSize = this.f64687r4.getTextSize();
        this.f64687r4.setTextSize(this.f64667e);
        this.P = (int) (((double) (this.f64687r4.getFontMetrics().bottom - this.f64687r4.getFontMetrics().top)) + 0.5d);
        this.f64687r4.setTextSize(textSize);
    }

    private void i0(boolean z11) {
        j0();
        h0();
        if (z11) {
            if (this.U4 == Integer.MIN_VALUE || this.V4 == Integer.MIN_VALUE) {
                this.f64706y4.sendEmptyMessage(3);
            }
        }
    }

    private void j0() {
        float textSize = this.f64687r4.getTextSize();
        this.f64687r4.setTextSize(this.f64667e);
        this.M = B(this.f64690t4, this.f64687r4);
        this.Q = B(this.f64691u4, this.f64687r4);
        this.W = B(this.f64696v4, this.f64687r4);
        this.f64687r4.setTextSize(this.f64668f);
        this.f64670i = F(this.f64704y1, this.f64687r4);
        this.f64687r4.setTextSize(textSize);
    }

    private void k0() {
        this.F4 = 0;
        this.G4 = (-this.f64703y) * this.N4;
        if (this.f64690t4 != null) {
            int oneRecycleSize = getOneRecycleSize();
            int i11 = this.f64703y;
            int i12 = this.N4;
            this.F4 = ((oneRecycleSize - (i11 / 2)) - 1) * i12;
            this.G4 = (-(i11 / 2)) * i12;
        }
    }

    private void l0() {
        H();
        n0();
        this.B = 0;
        this.H = this.f64690t4.length - 1;
    }

    private void m0() {
        H();
        n0();
        if (this.B == -1) {
            this.B = 0;
        }
        if (this.H == -1) {
            this.H = this.f64690t4.length - 1;
        }
        setMinAndMaxShowIndex(this.B, this.H, false);
    }

    private void n() {
        int iFloor = (int) Math.floor(this.T4 / this.N4);
        this.R4 = iFloor;
        int i11 = this.T4;
        int i12 = this.N4;
        int i13 = -(i11 - (iFloor * i12));
        this.S4 = i13;
        if (this.B4 != null) {
            if ((-i13) > i12 / 2) {
                this.E4 = iFloor + 1 + (this.f64703y / 2);
            } else {
                this.E4 = iFloor + (this.f64703y / 2);
            }
            int oneRecycleSize = this.E4 % getOneRecycleSize();
            this.E4 = oneRecycleSize;
            if (oneRecycleSize < 0) {
                this.E4 = oneRecycleSize + getOneRecycleSize();
            }
            int i14 = this.D4;
            int i15 = this.E4;
            if (i14 != i15) {
                V(i14, i15);
            }
            this.D4 = this.E4;
        }
    }

    private void n0() {
        this.V2 = this.f64690t4.length > this.f64703y;
    }

    private void o(MotionEvent motionEvent) {
        float y11 = motionEvent.getY();
        for (int i11 = 0; i11 < this.f64703y; i11++) {
            int i12 = this.N4;
            if (i12 * i11 <= y11 && y11 < i12 * (i11 + 1)) {
                p(i11);
                return;
            }
        }
    }

    private void p(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f64703y)) {
            return;
        }
        W(i11 - (i12 / 2));
    }

    private String[] q(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            return null;
        }
        String[] strArr = new String[charSequenceArr.length];
        for (int i11 = 0; i11 < charSequenceArr.length; i11++) {
            strArr[i11] = charSequenceArr[i11].toString();
        }
        return strArr;
    }

    private void r(int i11, boolean z11) {
        int i12 = i11 - ((this.f64703y - 1) / 2);
        this.R4 = i12;
        int iA = A(i12, getOneRecycleSize(), z11);
        this.R4 = iA;
        int i13 = this.N4;
        if (i13 == 0) {
            this.f64701x2 = true;
            return;
        }
        this.T4 = i13 * iA;
        int i14 = iA + (this.f64703y / 2);
        this.D4 = i14;
        int oneRecycleSize = i14 % getOneRecycleSize();
        this.D4 = oneRecycleSize;
        if (oneRecycleSize < 0) {
            this.D4 = oneRecycleSize + getOneRecycleSize();
        }
        this.E4 = this.D4;
        n();
    }

    private int s(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void t(Canvas canvas) {
        float fZ;
        float f11;
        int iW;
        float fZ2;
        float f12 = 0.0f;
        int i11 = 0;
        while (i11 < this.f64703y + 1) {
            float f13 = this.S4 + (this.N4 * i11);
            int iA = A(this.R4 + i11, getOneRecycleSize(), this.f64694v2 && this.V2);
            int i12 = this.f64703y;
            if (i11 == i12 / 2) {
                f11 = (this.S4 + r0) / this.N4;
                iW = w(f11, this.f64661a, this.f64662b);
                fZ2 = z(f11, this.f64666d, this.f64667e);
                fZ = z(f11, this.V1, this.f64664b2);
            } else if (i11 == (i12 / 2) + 1) {
                float f14 = 1.0f - f12;
                int iW2 = w(f14, this.f64661a, this.f64662b);
                float fZ3 = z(f14, this.f64666d, this.f64667e);
                float fZ4 = z(f14, this.V1, this.f64664b2);
                f11 = f12;
                iW = iW2;
                fZ2 = fZ3;
                fZ = fZ4;
            } else {
                int iAbs = Math.abs(i11 - (i12 / 2));
                int iX = x(3.0f, iAbs, this.f64661a);
                float fY = y(0.08f, iAbs, this.f64666d);
                fZ = this.V1;
                f11 = f12;
                iW = iX;
                fZ2 = fY;
            }
            this.f64687r4.setColor(iW);
            this.f64687r4.setTextSize(fZ2);
            if (iA >= 0 && iA < getOneRecycleSize()) {
                CharSequence charSequenceEllipsize = this.f64690t4[iA + this.B];
                if (this.f64693v1 != null) {
                    charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f64687r4, getWidth() - (this.f64684q * 2), getEllipsizeType());
                }
                if (!TextUtils.isEmpty(charSequenceEllipsize)) {
                    canvas.drawText(charSequenceEllipsize.toString(), this.Q4, f13 + (this.N4 / 2) + fZ, this.f64687r4);
                }
            } else if (!TextUtils.isEmpty(this.f64700x1)) {
                canvas.drawText(this.f64700x1, this.Q4, f13 + (this.N4 / 2) + fZ, this.f64687r4);
            }
            i11++;
            f12 = f11;
        }
    }

    private void u(Canvas canvas) {
        if (TextUtils.isEmpty(this.f64680p1)) {
            return;
        }
        if (n00.a.d(getContext())) {
            canvas.drawText(this.f64680p1, (this.Q4 - ((this.M + this.f64669g) / 2)) - this.f64673k, ((this.O4 + this.P4) / 2.0f) + this.f64672i2, this.f64689s4);
        } else {
            canvas.drawText(this.f64680p1, this.Q4 + ((this.M + this.f64669g) / 2) + this.f64673k, ((this.O4 + this.P4) / 2.0f) + this.f64672i2, this.f64689s4);
        }
    }

    private void v(Canvas canvas) {
        if (this.f64681p2) {
            if ("rect".equals(this.f64692v)) {
                canvas.drawRect(getPaddingLeft() + this.f64697w, this.O4, (this.L4 - getPaddingRight()) - this.f64699x, this.P4, this.f64685q4);
            } else {
                canvas.drawLine(getPaddingLeft() + this.f64697w, this.O4, (this.L4 - getPaddingRight()) - this.f64699x, this.O4, this.f64683p4);
                canvas.drawLine(getPaddingLeft() + this.f64697w, this.P4, (this.L4 - getPaddingRight()) - this.f64699x, this.P4, this.f64683p4);
            }
        }
    }

    private int w(float f11, int i11, int i12) {
        int i13 = (i11 & ViewCompat.MEASURED_STATE_MASK) >>> 24;
        int i14 = (i11 & 16711680) >>> 16;
        int i15 = (i11 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        return ((int) (((i11 & 255) >>> 0) + ((((i12 & 255) >>> 0) - r9) * f11))) | (((int) (i13 + (((((-16777216) & i12) >>> 24) - i13) * f11))) << 24) | (((int) (i14 + ((((16711680 & i12) >>> 16) - i14) * f11))) << 16) | (((int) (i15 + ((((65280 & i12) >>> 8) - i15) * f11))) << 8);
    }

    private int x(float f11, int i11, int i12) {
        if (i11 == 1) {
            return i12;
        }
        int i13 = ((-16777216) & i12) >> 24;
        int i14 = (int) (((16711680 & i12) >> 16) * f11);
        int i15 = (int) (((65280 & i12) >> 8) * f11);
        int i16 = (int) ((i12 & 255) * f11);
        if (i14 >= 255) {
            i14 = 204;
        }
        if (i15 >= 255) {
            i15 = 204;
        }
        if (i16 >= 255) {
            i16 = 204;
        }
        return i16 | (i13 << 24) | (i14 << 16) | (i15 << 8);
    }

    private float y(float f11, int i11, int i12) {
        return i11 == 1 ? i12 : (1.0f - (f11 * i11)) * i12;
    }

    private float z(float f11, float f12, float f13) {
        return f12 + ((f13 - f12) * f11);
    }

    public void S(String[] strArr) {
        int minValue = getMinValue();
        int maxValue = (getMaxValue() - minValue) + 1;
        int length = strArr.length - 1;
        if ((length - minValue) + 1 > maxValue) {
            setDisplayedValues(strArr);
            setMaxValue(length);
        } else {
            setMaxValue(length);
            setDisplayedValues(strArr);
        }
    }

    public void Y(int i11) {
        Z(getValue(), i11, true);
    }

    public void Z(int i11, int i12, boolean z11) {
        int i13;
        int iR = R(i11, this.I, this.L, this.f64694v2 && this.V2);
        int iR2 = R(i12, this.I, this.L, this.f64694v2 && this.V2);
        if (this.f64694v2 && this.V2) {
            i13 = iR2 - iR;
            int oneRecycleSize = getOneRecycleSize() / 2;
            if (i13 < (-oneRecycleSize) || oneRecycleSize < i13) {
                int oneRecycleSize2 = getOneRecycleSize();
                i13 = i13 > 0 ? i13 - oneRecycleSize2 : i13 + oneRecycleSize2;
            }
        } else {
            i13 = iR2 - iR;
        }
        setValue(iR);
        if (iR == iR2) {
            return;
        }
        X(i13, z11);
    }

    public void a0(int i11, boolean z11) {
        Z(getValue(), i11, z11);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.N4 != 0 && this.f64675n4.computeScrollOffset()) {
            this.T4 = this.f64675n4.getCurrY();
            n();
            postInvalidate();
        }
    }

    public void d0() {
        ScrollerCompat scrollerCompat = this.f64675n4;
        if (scrollerCompat == null || scrollerCompat.isFinished()) {
            return;
        }
        ScrollerCompat scrollerCompat2 = this.f64675n4;
        scrollerCompat2.startScroll(0, scrollerCompat2.getCurrY(), 0, 0, 1);
        this.f64675n4.abortAnimation();
        postInvalidate();
    }

    public String getContentByCurrValue() {
        return this.f64690t4[getValue() - this.I];
    }

    public String[] getDisplayedValues() {
        return this.f64690t4;
    }

    public int getMaxValue() {
        return this.L;
    }

    public int getMinValue() {
        return this.I;
    }

    public int getOneRecycleSize() {
        return (this.H - this.B) + 1;
    }

    public int getPickedIndexRelativeToRaw() {
        int i11 = this.S4;
        if (i11 == 0) {
            return G(this.T4);
        }
        int i12 = this.N4;
        return i11 < (-i12) / 2 ? G(this.T4 + i12 + i11) : G(this.T4 + i11);
    }

    public int getPrevPickedIndex() {
        return this.f64679p0;
    }

    public int getRawContentSize() {
        String[] strArr = this.f64690t4;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public int getValue() {
        return getPickedIndexRelativeToRaw() + this.I;
    }

    public boolean getWrapSelectorWheel() {
        return this.f64694v2;
    }

    public boolean getWrapSelectorWheelAbsolutely() {
        return this.f64694v2 && this.V2;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        HandlerThread handlerThread = this.f64698w4;
        if (handlerThread == null || !handlerThread.isAlive()) {
            K();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f64698w4.quit();
        if (this.N4 == 0) {
            return;
        }
        if (!this.f64675n4.isFinished()) {
            this.f64675n4.abortAnimation();
            this.T4 = this.f64675n4.getCurrY();
            n();
            int i11 = this.S4;
            if (i11 != 0) {
                int i12 = this.N4;
                if (i11 < (-i12) / 2) {
                    this.T4 = this.T4 + i12 + i11;
                } else {
                    this.T4 += i11;
                }
                n();
            }
            Q(0);
        }
        int iG = G(this.T4);
        int i13 = this.f64679p0;
        if (iG != i13 && this.f64695v3) {
            try {
                d dVar = this.f64708z4;
                if (dVar != null) {
                    int i14 = this.I;
                    dVar.j7(this, i13 + i14, i14 + iG);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f64679p0 = iG;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if ("line".equals(this.f64692v)) {
            t(canvas);
            v(canvas);
        } else {
            v(canvas);
            t(canvas);
        }
        u(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        i0(false);
        setMeasuredDimension(P(i11), O(i12));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        /*
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            r0.L4 = r1
            r0.M4 = r2
            int r3 = r0.f64703y
            int r2 = r2 / r3
            r0.N4 = r2
            int r2 = r0.getPaddingLeft()
            int r1 = r1 + r2
            int r2 = r0.getPaddingRight()
            int r1 = r1 - r2
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.Q4 = r1
            int r1 = r0.getOneRecycleSize()
            r2 = 0
            r3 = 1
            if (r1 <= r3) goto L3d
            boolean r1 = r0.f64705y2
            if (r1 == 0) goto L30
            int r1 = r0.getValue()
            int r4 = r0.I
            int r1 = r1 - r4
            goto L3e
        L30:
            boolean r1 = r0.f64701x2
            if (r1 == 0) goto L3d
            int r1 = r0.R4
            int r4 = r0.f64703y
            int r4 = r4 - r3
            int r4 = r4 / 2
            int r1 = r1 + r4
            goto L3e
        L3d:
            r1 = r2
        L3e:
            boolean r4 = r0.f64694v2
            if (r4 == 0) goto L47
            boolean r4 = r0.V2
            if (r4 == 0) goto L47
            r2 = r3
        L47:
            r0.r(r1, r2)
            r0.g0()
            r0.k0()
            r0.f0()
            r0.f64705y2 = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.NumberPickerView.onSizeChanged(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.NumberPickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setContentTextTypeface(Typeface typeface) {
        this.f64687r4.setTypeface(typeface);
    }

    public void setDisplayedValues(String[] strArr, boolean z11) {
        setDisplayedValuesAndPickedIndex(strArr, 0, z11);
    }

    public void setDisplayedValuesAndPickedIndex(String[] strArr, int i11, boolean z11) {
        d0();
        if (strArr == null) {
            throw new IllegalArgumentException("newDisplayedValues should not be null.");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("pickedIndex should not be negative, now pickedIndex is " + i11);
        }
        e0(strArr);
        i0(true);
        k0();
        l0();
        this.f64679p0 = this.B + i11;
        r(i11, this.f64694v2 && this.V2);
        if (z11) {
            this.f64702x4.sendMessageDelayed(C(1), 0L);
            postInvalidate();
        }
    }

    public void setDividerColor(int i11) {
        if (this.f64686r == i11) {
            return;
        }
        this.f64686r = i11;
        this.f64683p4.setColor(i11);
        this.f64685q4.setColor(this.f64686r);
        postInvalidate();
    }

    public void setFriction(float f11) {
        if (f11 > 0.0f) {
            ViewConfiguration.get(getContext());
            this.M1 = ViewConfiguration.getScrollFriction() / f11;
        } else {
            throw new IllegalArgumentException("you should set a a positive float friction, now friction is " + f11);
        }
    }

    public void setHintText(String str) {
        if (M(this.f64680p1, str)) {
            return;
        }
        this.f64680p1 = str;
        this.f64672i2 = E(this.f64689s4.getFontMetrics());
        this.f64669g = F(this.f64680p1, this.f64689s4);
        this.f64706y4.sendEmptyMessage(3);
    }

    public void setHintTextColor(int i11) {
        if (this.f64665c == i11) {
            return;
        }
        this.f64665c = i11;
        this.f64689s4.setColor(i11);
        postInvalidate();
    }

    public void setHintTextTypeface(Typeface typeface) {
        this.f64689s4.setTypeface(typeface);
    }

    public void setMaxValue(int i11) {
        String[] strArr = this.f64690t4;
        if (strArr == null) {
            throw new NullPointerException("mDisplayedValues should not be null");
        }
        int i12 = this.I;
        if ((i11 - i12) + 1 > strArr.length) {
            throw new IllegalArgumentException("(maxValue - mMinValue + 1) should not be greater than mDisplayedValues.length now  (maxValue - mMinValue + 1) is " + ((i11 - this.I) + 1) + " and mDisplayedValues.length is " + this.f64690t4.length);
        }
        this.L = i11;
        int i13 = this.B;
        int i14 = (i11 - i12) + i13;
        this.H = i14;
        setMinAndMaxShowIndex(i13, i14);
        k0();
    }

    public void setMinAndMaxShowIndex(int i11, int i12) {
        setMinAndMaxShowIndex(i11, i12, true);
    }

    public void setMinValue(int i11) {
        this.I = i11;
        this.B = 0;
        k0();
    }

    public void setNormalTextColor(int i11) {
        if (this.f64661a == i11) {
            return;
        }
        this.f64661a = i11;
        postInvalidate();
    }

    public void setOnScrollListener(c cVar) {
        this.A4 = cVar;
    }

    public void setOnValueChangeListenerInScrolling(e eVar) {
        this.B4 = eVar;
    }

    public void setOnValueChangedListener(d dVar) {
        this.f64708z4 = dVar;
    }

    public void setPickedIndexRelativeToMin(int i11) {
        if (i11 < 0 || i11 >= getOneRecycleSize()) {
            return;
        }
        this.f64679p0 = this.B + i11;
        r(i11, this.f64694v2 && this.V2);
        postInvalidate();
    }

    public void setPickedIndexRelativeToRaw(int i11) {
        int i12 = this.B;
        if (i12 <= -1 || i12 > i11 || i11 > this.H) {
            return;
        }
        this.f64679p0 = i11;
        r(i11 - i12, this.f64694v2 && this.V2);
        postInvalidate();
    }

    public void setSelectedTextColor(int i11) {
        if (this.f64662b == i11) {
            return;
        }
        this.f64662b = i11;
        postInvalidate();
    }

    public void setValue(int i11) {
        int i12 = this.I;
        if (i11 < i12) {
            throw new IllegalArgumentException("should not set a value less than mMinValue, value is " + i11);
        }
        if (i11 <= this.L) {
            setPickedIndexRelativeToRaw(i11 - i12);
            return;
        }
        throw new IllegalArgumentException("should not set a value greater than mMaxValue, value is " + i11);
    }

    public void setWrapSelectorWheel(boolean z11) {
        if (this.f64694v2 != z11) {
            if (z11) {
                this.f64694v2 = z11;
                n0();
                postInvalidate();
            } else if (this.C4 == 0) {
                L();
            } else {
                this.f64682p3 = true;
            }
        }
    }

    public void setDisplayedValues(String[] strArr) {
        c0();
        d0();
        if (strArr == null) {
            throw new IllegalArgumentException("newDisplayedValues should not be null.");
        }
        if ((this.L - this.I) + 1 <= strArr.length) {
            e0(strArr);
            i0(true);
            this.f64679p0 = this.B + 0;
            r(0, this.f64694v2 && this.V2);
            postInvalidate();
            this.f64706y4.sendEmptyMessage(3);
            return;
        }
        throw new IllegalArgumentException("mMaxValue - mMinValue + 1 should not be greater than mDisplayedValues.length, now ((mMaxValue - mMinValue + 1) is " + ((this.L - this.I) + 1) + " newDisplayedValues.length is " + strArr.length + ", you need to set MaxValue and MinValue before setDisplayedValues(String[])");
    }

    public void setMinAndMaxShowIndex(int i11, int i12, boolean z11) {
        if (i11 > i12) {
            throw new IllegalArgumentException("minShowIndex should be less than maxShowIndex, minShowIndex is " + i11 + ", maxShowIndex is " + i12 + ".");
        }
        String[] strArr = this.f64690t4;
        if (strArr == null) {
            throw new IllegalArgumentException("mDisplayedValues should not be null, you need to set mDisplayedValues first.");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("minShowIndex should not be less than 0, now minShowIndex is " + i11);
        }
        if (i11 > strArr.length - 1) {
            throw new IllegalArgumentException("minShowIndex should not be greater than (mDisplayedValues.length - 1), now (mDisplayedValues.length - 1) is " + (this.f64690t4.length - 1) + " minShowIndex is " + i11);
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("maxShowIndex should not be less than 0, now maxShowIndex is " + i12);
        }
        if (i12 > strArr.length - 1) {
            throw new IllegalArgumentException("maxShowIndex should not be greater than (mDisplayedValues.length - 1), now (mDisplayedValues.length - 1) is " + (this.f64690t4.length - 1) + " maxShowIndex is " + i12);
        }
        this.B = i11;
        this.H = i12;
        if (z11) {
            this.f64679p0 = i11 + 0;
            r(0, this.f64694v2 && this.V2);
            postInvalidate();
        }
    }

    public void setOnValueChangedListenerRelativeToRaw(f fVar) {
    }

    public NumberPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64661a = -1717986919;
        this.f64662b = -14891265;
        this.f64665c = -14891265;
        this.f64666d = 0;
        this.f64667e = 0;
        this.f64668f = 0;
        this.f64669g = 0;
        this.f64670i = 0;
        this.f64673k = 0;
        this.f64676o = 0;
        this.f64678p = 0;
        this.f64684q = 0;
        this.f64686r = 16777215;
        this.f64688s = 2;
        this.f64692v = "line";
        this.f64697w = 0;
        this.f64699x = 0;
        this.f64703y = 3;
        this.f64707z = 0;
        this.A = 0;
        this.B = -1;
        this.H = -1;
        this.I = 0;
        this.L = 0;
        this.M = 0;
        this.P = 0;
        this.Q = 0;
        this.W = 0;
        this.f64679p0 = 0;
        this.f64663b1 = BR.onBoardingViewModel;
        this.f64671i1 = 8;
        this.M1 = 1.0f;
        this.V1 = 0.0f;
        this.f64664b2 = 0.0f;
        this.f64672i2 = 0.0f;
        this.f64681p2 = true;
        this.f64694v2 = true;
        this.f64701x2 = false;
        this.f64705y2 = false;
        this.V2 = true;
        this.f64682p3 = false;
        this.f64695v3 = false;
        this.f64674m4 = true;
        this.f64683p4 = new Paint();
        this.f64685q4 = new Paint();
        this.f64687r4 = new TextPaint();
        this.f64689s4 = new Paint();
        this.C4 = 0;
        this.H4 = 0.0f;
        this.I4 = 0.0f;
        this.J4 = 0.0f;
        this.K4 = false;
        this.R4 = 0;
        this.S4 = 0;
        this.T4 = 0;
        this.U4 = 0;
        this.V4 = 0;
        J(context, attributeSet);
        I(context);
    }

    public NumberPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64661a = -1717986919;
        this.f64662b = -14891265;
        this.f64665c = -14891265;
        this.f64666d = 0;
        this.f64667e = 0;
        this.f64668f = 0;
        this.f64669g = 0;
        this.f64670i = 0;
        this.f64673k = 0;
        this.f64676o = 0;
        this.f64678p = 0;
        this.f64684q = 0;
        this.f64686r = 16777215;
        this.f64688s = 2;
        this.f64692v = "line";
        this.f64697w = 0;
        this.f64699x = 0;
        this.f64703y = 3;
        this.f64707z = 0;
        this.A = 0;
        this.B = -1;
        this.H = -1;
        this.I = 0;
        this.L = 0;
        this.M = 0;
        this.P = 0;
        this.Q = 0;
        this.W = 0;
        this.f64679p0 = 0;
        this.f64663b1 = BR.onBoardingViewModel;
        this.f64671i1 = 8;
        this.M1 = 1.0f;
        this.V1 = 0.0f;
        this.f64664b2 = 0.0f;
        this.f64672i2 = 0.0f;
        this.f64681p2 = true;
        this.f64694v2 = true;
        this.f64701x2 = false;
        this.f64705y2 = false;
        this.V2 = true;
        this.f64682p3 = false;
        this.f64695v3 = false;
        this.f64674m4 = true;
        this.f64683p4 = new Paint();
        this.f64685q4 = new Paint();
        this.f64687r4 = new TextPaint();
        this.f64689s4 = new Paint();
        this.C4 = 0;
        this.H4 = 0.0f;
        this.I4 = 0.0f;
        this.J4 = 0.0f;
        this.K4 = false;
        this.R4 = 0;
        this.S4 = 0;
        this.T4 = 0;
        this.U4 = 0;
        this.V4 = 0;
        J(context, attributeSet);
        I(context);
    }
}
