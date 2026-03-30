package com.tplink.libtpcontrols;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes6.dex */
public class TPHookView extends View {
    private static final int A = Color.rgb(255, 255, 255);
    private static final int B = Color.rgb(74, BR.tabIndex, BR.untrustDeviceClickListener);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f68387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f68388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f68390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68393g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68394i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68395k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68396o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f68397p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f68398q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f68399r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f68400s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f68401v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f68402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f68403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ValueAnimator f68404y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f68405z;

    static class HookSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<HookSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f68406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f68407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f68408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f68409d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f68410e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f68411f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f68412g;

        static class a implements Parcelable.Creator<HookSavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HookSavedState createFromParcel(Parcel parcel) {
                return new HookSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public HookSavedState[] newArray(int i11) {
                return new HookSavedState[i11];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeFloat(this.f68406a);
            parcel.writeFloat(this.f68407b);
            parcel.writeFloat(this.f68408c);
            parcel.writeByte(this.f68409d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f68410e ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f68411f);
            parcel.writeInt(this.f68412g);
        }

        HookSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private HookSavedState(Parcel parcel) {
            super(parcel);
            this.f68406a = parcel.readFloat();
            this.f68407b = parcel.readFloat();
            this.f68408c = parcel.readFloat();
            this.f68409d = parcel.readByte() != 0;
            this.f68410e = parcel.readByte() != 0;
            this.f68411f = parcel.readInt();
            this.f68412g = parcel.readInt();
        }
    }

    public interface b {
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f68413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f68414b;

        public c(float f11, float f12) {
            this.f68413a = f11;
            this.f68414b = f12;
        }
    }

    public TPHookView(Context context) {
        this(context, null);
    }

    private void b(Canvas canvas) {
        canvas.drawCircle(this.f68387a, this.f68388b, this.f68393g, this.f68397p);
    }

    private void c() {
        this.f68387a = getPaddingLeft() + (getWidth() / 2.0f);
        this.f68388b = getPaddingTop() + (getHeight() / 2.0f);
        this.f68393g = Math.min(getWidth() / 2, getHeight() / 2);
        ValueAnimator duration = ValueAnimator.ofInt(0, 20).setDuration(400L);
        this.f68404y = duration;
        duration.setInterpolator(new LinearInterpolator());
        this.f68404y.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libtpcontrols.o0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f69104a.f(valueAnimator);
            }
        });
        d();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ValueAnimator valueAnimator) {
        this.f68391e = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        invalidate();
    }

    private int g(int i11, boolean z11) {
        int paddingTop;
        int paddingBottom;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (z11) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i12 = paddingTop + paddingBottom;
        if (mode == 1073741824) {
            return size;
        }
        int suggestedMinimumWidth = (z11 ? getSuggestedMinimumWidth() : getSuggestedMinimumHeight()) + i12;
        return mode == Integer.MIN_VALUE ? z11 ? Math.max(suggestedMinimumWidth, size) : Math.min(suggestedMinimumWidth, size) : suggestedMinimumWidth;
    }

    private void i(Canvas canvas) {
        int i11 = this.f68391e;
        int i12 = this.f68395k;
        if (i11 <= i12) {
            c cVar = this.f68402w;
            c cVar2 = this.f68399r;
            float f11 = cVar2.f68413a;
            c cVar3 = this.f68400s;
            float f12 = cVar3.f68413a;
            int i13 = this.f68394i;
            float f13 = f11 + ((((f12 + (i13 / 3.0f)) - f11) * i11) / i12);
            cVar.f68413a = f13;
            float f14 = cVar2.f68414b;
            float f15 = f14 + ((((cVar3.f68414b + (i13 / 3.0f)) - f14) * i11) / i12);
            cVar.f68414b = f15;
            canvas.drawLine(cVar2.f68413a, cVar2.f68414b, f13, f15, this.f68398q);
            return;
        }
        c cVar4 = this.f68403x;
        c cVar5 = this.f68400s;
        float f16 = cVar5.f68413a;
        c cVar6 = this.f68401v;
        float f17 = (cVar6.f68413a - f16) * (i11 - i12);
        int i14 = this.f68396o;
        cVar4.f68413a = f16 + (f17 / i14);
        float f18 = cVar5.f68414b;
        cVar4.f68414b = f18 + (((cVar6.f68414b - f18) * (i11 - i12)) / i14);
        c cVar7 = this.f68399r;
        float f19 = cVar7.f68413a;
        float f21 = cVar7.f68414b;
        float f22 = cVar5.f68413a;
        int i15 = this.f68394i;
        canvas.drawLine(f19, f21, f22 + (i15 / 3.0f), cVar5.f68414b + (i15 / 3.0f), this.f68398q);
        c cVar8 = this.f68400s;
        float f23 = cVar8.f68413a;
        float f24 = cVar8.f68414b;
        c cVar9 = this.f68403x;
        canvas.drawLine(f23, f24, cVar9.f68413a, cVar9.f68414b, this.f68398q);
    }

    protected void d() {
        Paint paint = new Paint();
        this.f68397p = paint;
        paint.setAntiAlias(true);
        this.f68397p.setStyle(Paint.Style.FILL);
        this.f68397p.setColor(A);
        Paint paint2 = new Paint();
        this.f68398q = paint2;
        paint2.setAntiAlias(true);
        this.f68398q.setStyle(Paint.Style.FILL);
        this.f68398q.setColor(this.f68405z);
        this.f68398q.setStrokeWidth(this.f68394i);
    }

    protected void e() {
        float fCos = (float) (((double) this.f68393g) * 0.5d * Math.cos(Math.toRadians(10.0d)));
        float fSin = (float) (((double) this.f68393g) * 0.5d * Math.sin(Math.toRadians(10.0d)));
        float fSin2 = (float) (((double) this.f68393g) * 0.45d * Math.sin(Math.toRadians(16.0d)));
        float fCos2 = (float) (((double) this.f68393g) * 0.45d * Math.cos(Math.toRadians(16.0d)));
        float fCos3 = (float) (((double) this.f68393g) * 0.7d * Math.cos(Math.toRadians(24.0d)));
        float fSin3 = (float) (((double) this.f68393g) * 0.7d * Math.sin(Math.toRadians(24.0d)));
        this.f68399r = new c(this.f68387a - fCos, this.f68388b - fSin);
        this.f68400s = new c(this.f68387a - fSin2, this.f68388b + fCos2);
        this.f68401v = new c(this.f68387a + fCos3, this.f68388b - fSin3);
        this.f68402w = new c(this.f68387a - fCos, this.f68388b - fSin);
        this.f68403x = new c(this.f68387a - fSin2, this.f68388b + fCos2);
    }

    public void h() {
        if (this.f68390d) {
            return;
        }
        this.f68390d = true;
        if (this.f68404y.isRunning()) {
            return;
        }
        this.f68404y.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68389c) {
            c();
            this.f68389c = false;
        }
        b(canvas);
        if (this.f68390d) {
            i(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(g(i11, true), g(i12, false));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof HookSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        HookSavedState hookSavedState = (HookSavedState) parcelable;
        super.onRestoreInstanceState(hookSavedState.getSuperState());
        this.f68387a = hookSavedState.f68406a;
        this.f68388b = hookSavedState.f68407b;
        this.f68393g = hookSavedState.f68408c;
        this.f68389c = hookSavedState.f68409d;
        this.f68390d = hookSavedState.f68410e;
        this.f68391e = hookSavedState.f68411f;
        this.f68392f = hookSavedState.f68412g;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        HookSavedState hookSavedState = new HookSavedState(super.onSaveInstanceState());
        hookSavedState.f68406a = this.f68387a;
        hookSavedState.f68407b = this.f68388b;
        hookSavedState.f68408c = this.f68393g;
        hookSavedState.f68409d = this.f68389c;
        hookSavedState.f68410e = this.f68390d;
        hookSavedState.f68411f = this.f68391e;
        hookSavedState.f68412g = this.f68392f;
        return hookSavedState;
    }

    public void setHookLineColor(@ColorInt int i11) {
        this.f68405z = i11;
    }

    public TPHookView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPHookView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68387a = 550.0f;
        this.f68388b = 550.0f;
        this.f68389c = true;
        this.f68390d = false;
        this.f68391e = 0;
        this.f68392f = 0;
        this.f68394i = 8;
        this.f68395k = 8;
        this.f68396o = 12;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPHookView);
        this.f68405z = typedArrayObtainStyledAttributes.getColor(n.TPHookView_hook_line_color, B);
        typedArrayObtainStyledAttributes.recycle();
        c();
    }

    public void setOnCompletedListener(b bVar) {
    }
}
