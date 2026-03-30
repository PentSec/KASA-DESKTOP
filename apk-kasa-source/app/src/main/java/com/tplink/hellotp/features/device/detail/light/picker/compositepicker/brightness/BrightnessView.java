package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tplink.hellotp.util.a0;
import u7.f;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f14120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f14121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f14122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f14123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f14124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RectF f14125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f14126g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RectF f14127i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f14128k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f14129o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f14130p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f14131q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f14132r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14133s;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14134a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f14134a);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f14134a = parcel.readInt();
        }
    }

    interface b {
        void a(int i11);
    }

    public BrightnessView(Context context) {
        super(context);
        this.f14120a = Color.parseColor("#fefaf4");
        this.f14121b = Color.parseColor("#fed095");
        this.f14125f = new RectF();
        this.f14126g = new RectF();
        this.f14127i = new RectF();
        this.f14128k = 0.0f;
        this.f14133s = 1;
        a();
    }

    private void a() {
        this.f14122c = new Paint(1);
        this.f14123d = new Paint(1);
        this.f14124e = new Paint(1);
        this.f14122c.setColor(this.f14121b);
        this.f14123d.setColor(this.f14120a);
        this.f14124e.setColor(-1);
        setLayerType(1, isInEditMode() ? null : this.f14122c);
        if (isInEditMode()) {
            return;
        }
        this.f14120a = getResources().getColor(f.brightness_color_background);
        this.f14121b = getResources().getColor(f.brightness_color_progress);
        this.f14128k = a0.a(10.0f, getContext());
        this.f14130p = a0.a(6.0f, getContext());
        this.f14131q = a0.a(5.0f, getContext());
        this.f14132r = a0.a(6.0f, getContext());
    }

    private float getBrightnessStartHeight() {
        if (this.f14133s > 100) {
            this.f14133s = 100;
        }
        if (this.f14133s <= 0) {
            this.f14133s = 1;
        }
        RectF rectF = this.f14125f;
        return (((((rectF.bottom - rectF.top) - this.f14130p) - (this.f14132r * 2.0f)) * (100 - this.f14133s)) / 100.0f) + getPaddingTop();
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f14125f;
        float f11 = this.f14128k;
        canvas.drawRoundRect(rectF, f11, f11, this.f14123d);
        this.f14126g.top = getBrightnessStartHeight();
        this.f14122c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        canvas.drawRect(this.f14126g, this.f14122c);
        RectF rectF2 = this.f14126g;
        float f12 = rectF2.top;
        float f13 = this.f14132r;
        float f14 = this.f14130p;
        if (f12 + f13 + f14 <= rectF2.bottom) {
            RectF rectF3 = this.f14127i;
            rectF3.top = f12 + f13;
            rectF3.bottom = rectF2.top + f13 + f14;
            float f15 = this.f14131q;
            canvas.drawRoundRect(rectF3, f15, f15, this.f14124e);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f14125f.set(getPaddingLeft(), getPaddingTop(), ((i13 - i11) - getPaddingRight()) - getPaddingRight(), ((i14 - i12) - getPaddingBottom()) - getPaddingTop());
        RectF rectF = this.f14126g;
        RectF rectF2 = this.f14125f;
        rectF.set(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
        float fA = a0.a(47.0f, getContext());
        RectF rectF3 = this.f14127i;
        RectF rectF4 = this.f14125f;
        float f11 = rectF4.right;
        float f12 = rectF4.left;
        float f13 = (((f11 - f12) - fA) / 2.0f) + f12;
        rectF3.left = f13;
        rectF3.right = f13 + fA;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f14133s = savedState.f14134a;
        invalidate();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f14134a = this.f14133s;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            return dn.a.a(getContext()) || motionEvent.getY() > getBrightnessStartHeight();
        }
        if (action == 1) {
            sendAccessibilityEvent(32768);
        } else if (action == 2) {
            float y11 = motionEvent.getY();
            RectF rectF = this.f14125f;
            float f11 = rectF.bottom;
            int iRound = Math.round(((f11 - y11) / (f11 - rectF.top)) * 100.0f);
            if (iRound < 1) {
                this.f14133s = 1;
            } else {
                this.f14133s = Math.min(iRound, 100);
            }
            b bVar = this.f14129o;
            if (bVar != null) {
                bVar.a(this.f14133s);
            }
            invalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBrightness(int i11) {
        this.f14133s = i11;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        setClickable(z11);
        if (z11) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.5f);
        }
        invalidate();
    }

    public void setOnBrightnessChanged(b bVar) {
        this.f14129o = bVar;
    }

    public BrightnessView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14120a = Color.parseColor("#fefaf4");
        this.f14121b = Color.parseColor("#fed095");
        this.f14125f = new RectF();
        this.f14126g = new RectF();
        this.f14127i = new RectF();
        this.f14128k = 0.0f;
        this.f14133s = 1;
        a();
    }

    public BrightnessView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14120a = Color.parseColor("#fefaf4");
        this.f14121b = Color.parseColor("#fed095");
        this.f14125f = new RectF();
        this.f14126g = new RectF();
        this.f14127i = new RectF();
        this.f14128k = 0.0f;
        this.f14133s = 1;
        a();
    }
}
