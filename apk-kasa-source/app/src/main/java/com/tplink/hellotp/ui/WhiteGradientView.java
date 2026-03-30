package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.d;
import u7.p;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteGradientView extends View {
    private int A;
    private int B;
    private boolean H;
    private int I;
    private int L;
    private boolean M;
    private boolean P;
    private boolean Q;
    private b W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[][] f22223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[][][] f22224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Shader f22225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f22226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f22227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f22228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f22229g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f22230i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RectF f22231k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22232o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f22233p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f22234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22236s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22237v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22238w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f22239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22240y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22241z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int[] f22222p0 = {-141713, -139116, -69687, -460563, -2033411, -3082755};

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final int[] f22221b1 = {-637534209, 16777215};

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22242a;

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
            parcel.writeInt(this.f22242a);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f22242a = parcel.readInt();
        }
    }

    public interface b {
        void Xb(WhiteGradientView whiteGradientView, int i11, boolean z11);
    }

    public WhiteGradientView(Context context) {
        super(context);
        this.f22223a = d.b.f22416a;
        this.f22224b = d.b.f22418c;
        this.f22231k = new RectF();
        this.f22233p = new float[]{1.0f, 1.0f, 1.0f};
        this.f22234q = 0.0f;
        this.f22235r = Integer.MIN_VALUE;
        this.H = false;
        this.M = true;
        this.P = true;
        this.Q = true;
        f(null);
    }

    private void a() {
        RectF rectF = this.f22231k;
        float f11 = rectF.left;
        float f12 = rectF.top;
        LinearGradient linearGradient = new LinearGradient(f11, f12, rectF.right, f12, f22222p0, (float[]) null, Shader.TileMode.CLAMP);
        RectF rectF2 = this.f22231k;
        ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, rectF2.top + (rectF2.height() / 3.0f), 0.0f, this.f22231k.bottom, f22221b1, (float[]) null, Shader.TileMode.CLAMP), linearGradient, PorterDuff.Mode.MULTIPLY);
        this.f22225c = composeShader;
        this.f22227e.setShader(composeShader);
    }

    @Deprecated
    public static String b(Context context, d dVar, int i11) {
        int[][] iArr = dVar.f22410a;
        int[][] iArr2 = dVar.f22411b;
        int i12 = iArr[0][r2.length - 1];
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            for (int i16 = 0; i16 < iArr[0].length; i16++) {
                int iAbs = Math.abs(iArr[i15][i16] - i11);
                if (iAbs < i12) {
                    i13 = i15;
                    i14 = i16;
                    i12 = iAbs;
                }
            }
        }
        return (i13 == -1 || i14 == -1) ? context.getString(p.bulb_color_unknown) : context.getString(iArr2[i13][i14]);
    }

    @Deprecated
    public static int c(d dVar, int i11) {
        int[][] iArr = dVar.f22410a;
        int[][][] iArr2 = dVar.f22412c;
        int[] iArr3 = iArr[0];
        int i12 = iArr3[iArr3.length - 1];
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            for (int i16 = 0; i16 < iArr[0].length; i16++) {
                int iAbs = Math.abs(iArr[i15][i16] - i11);
                if (iAbs < i12) {
                    i13 = i15;
                    i14 = i16;
                    i12 = iAbs;
                }
            }
        }
        int[] iArr4 = iArr2[i13][i14];
        return Color.rgb(iArr4[0], iArr4[1], iArr4[2]);
    }

    private void f(AttributeSet attributeSet) {
        setClickable(true);
        this.f22227e = new Paint(1);
        this.f22229g = new Paint(1);
        this.f22228f = new Paint(1);
        this.f22230i = new Paint(1);
        this.f22229g.setColor(-1);
        setLayerType(1, isInEditMode() ? null : this.f22227e);
        this.f22234q = TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.GradientView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == r.GradientView_gv_radius) {
                    setRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == r.GradientView_gv_pointerDrawable) {
                    setPointerDrawable(typedArrayObtainStyledAttributes.getDrawable(index));
                } else if (index == r.GradientView_gv_lockPointerInBounds) {
                    setLockPointerInBounds(typedArrayObtainStyledAttributes.getBoolean(index, false));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void i(Canvas canvas) {
        if (this.f22225c != null) {
            RectF rectF = this.f22231k;
            float f11 = this.f22234q;
            canvas.drawRoundRect(rectF, f11, f11, this.f22229g);
            RectF rectF2 = this.f22231k;
            float f12 = this.f22234q;
            canvas.drawRoundRect(rectF2, f12, f12, this.f22227e);
            if (this.P) {
                return;
            }
            this.f22230i.setColor(Color.argb(30, 128, 128, 128));
            canvas.drawRect(this.f22231k, this.f22230i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j(android.graphics.Canvas r7) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.WhiteGradientView.j(android.graphics.Canvas):void");
    }

    private void k(Canvas canvas) {
        Path path = new Path();
        path.moveTo(0.0f, TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        path.quadTo(0.0f, TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()), 0.0f, TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        path.quadTo(getWidth() / 2, TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()), getWidth(), TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        path.quadTo(getWidth(), TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()), getWidth(), TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        path.quadTo(getWidth() / 2, TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics()), TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()), TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        if (this.P) {
            int i11 = this.L;
            if (i11 == 0 || this.M) {
                this.f22228f.setColor(this.I);
            } else {
                this.f22228f.setColor(i11);
            }
        } else {
            this.f22228f.setColor(Color.rgb(BR.untrustDeviceClickListener, BR.untrustDeviceClickListener, BR.untrustDeviceClickListener));
        }
        this.f22228f.setShadowLayer(4.0f, 0.0f, 1.0f, Color.parseColor("#4D000000"));
        this.f22228f.setStyle(Paint.Style.FILL);
        canvas.drawPath(path, this.f22228f);
    }

    protected void d(int i11) {
        e(i11, false);
    }

    protected void e(int i11, boolean z11) {
        b bVar = this.W;
        if (bVar != null) {
            bVar.Xb(this, i11, z11);
        }
    }

    public void g(d dVar) {
        this.f22223a = dVar.f22410a;
        this.f22224b = dVar.f22412c;
    }

    public int getCurrentColorTemp() {
        return this.f22232o;
    }

    public float getRadius() {
        return this.f22234q;
    }

    public int getSelectedColor() {
        return this.I;
    }

    public boolean h() {
        return this.M;
    }

    protected void l(int i11, int i12) {
        RectF rectF = this.f22231k;
        int iMax = (int) Math.max(rectF.left, Math.min(i11, rectF.right));
        RectF rectF2 = this.f22231k;
        float fMax = (int) Math.max(rectF2.top, Math.min(i12, rectF2.bottom));
        RectF rectF3 = this.f22231k;
        float f11 = fMax / (rectF3.bottom - rectF3.top);
        int[][] iArr = this.f22223a;
        int length = (int) (f11 * iArr.length);
        float f12 = iMax / (rectF3.right - rectF3.left);
        int[] iArr2 = iArr[0];
        int length2 = (int) (f12 * iArr2.length);
        if (length == iArr.length) {
            length = iArr.length - 1;
        }
        if (length2 == iArr2.length) {
            length2 = iArr2.length - 1;
        }
        this.f22232o = iArr[length][length2];
        int[] iArr3 = this.f22224b[length][length2];
        this.I = Color.rgb(iArr3[0], iArr3[1], iArr3[2]);
    }

    protected void m(int i11, boolean z11) {
        Color.colorToHSV(i11, this.f22233p);
        this.f22232o = i11;
        invalidate();
        d(this.f22232o);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        i(canvas);
        k(canvas);
        if (this.M) {
            j(canvas);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f22231k.set(0.0f, TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()), i13 - i11, i14 - i12);
        if (z11) {
            a();
        }
        if (this.f22226d != null) {
            int iHeight = (int) this.f22231k.height();
            int intrinsicHeight = this.f22226d.getIntrinsicHeight();
            int intrinsicWidth = this.f22226d.getIntrinsicWidth();
            this.f22241z = intrinsicHeight;
            this.A = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f22241z = iHeight;
                this.A = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f22226d.setBounds(0, 0, this.A, this.f22241z);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin;
        int iMin2;
        Drawable drawable = this.f22226d;
        if (drawable != null) {
            iMin = drawable.getIntrinsicHeight();
            iMin2 = this.f22226d.getIntrinsicWidth();
        } else {
            iMin = 0;
            iMin2 = 0;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode == 1073741824) {
            iMin2 = size;
        } else if (mode == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, size);
        }
        if (mode2 == 1073741824) {
            iMin = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, size2);
        }
        setMeasuredDimension(iMin2, iMin);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m(savedState.f22242a, true);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22242a = this.f22232o;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getX() <= this.f22231k.right && motionEvent.getX() >= this.f22231k.left && motionEvent.getY() <= this.f22231k.bottom && motionEvent.getY() >= this.f22231k.top) {
            this.f22235r = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.f22236s = y11;
            this.Q = false;
            l(this.f22235r, y11);
            invalidate();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.B = this.f22232o;
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1) {
                e(this.f22232o, true);
            } else if (action == 2) {
                int i11 = this.B;
                int i12 = this.f22232o;
                if (i11 != i12) {
                    this.B = i12;
                    d(i12);
                }
            } else if (action == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setColor(int i11) {
        m(i11, true);
    }

    public void setColorPanelOn(boolean z11) {
        if (this.P != z11) {
            this.P = z11;
            invalidate();
        }
    }

    public void setCurrentColorTemp(int i11, boolean z11) {
        this.f22232o = i11;
        int[] iArr = this.f22223a[0];
        int i12 = iArr[iArr.length - 1];
        for (int i13 = 0; i13 < this.f22223a.length; i13++) {
            int i14 = 0;
            while (true) {
                int[][] iArr2 = this.f22223a;
                if (i14 < iArr2[0].length) {
                    int iAbs = Math.abs(iArr2[i13][i14] - i11);
                    if (iAbs < i12) {
                        this.f22237v = i14;
                        this.f22238w = i13;
                        i12 = iAbs;
                    }
                    i14++;
                }
            }
        }
        int[] iArr3 = this.f22224b[this.f22238w][this.f22237v];
        this.I = Color.rgb(iArr3[0], iArr3[1], iArr3[2]);
        this.Q = z11;
        int i15 = this.f22237v;
        if (i15 == this.f22239x && this.f22238w == this.f22240y) {
            return;
        }
        this.f22239x = i15;
        this.f22240y = this.f22238w;
        invalidate();
    }

    public void setDrawColorPicker(boolean z11) {
        if (this.M != z11) {
            this.M = z11;
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
    }

    public void setLockPointerInBounds(boolean z11) {
        if (z11 != this.H) {
            this.H = z11;
            invalidate();
        }
    }

    public void setOnColorChangedListener(b bVar) {
        this.W = bVar;
    }

    public void setPointerDrawable(Drawable drawable) {
        if (this.f22226d != drawable) {
            this.f22226d = drawable;
            requestLayout();
        }
    }

    public void setRadius(float f11) {
        if (f11 != this.f22234q) {
            this.f22234q = f11;
            invalidate();
        }
    }

    public void setSelectedColorWhenNotInTempMode(int i11) {
        this.L = i11;
    }

    public WhiteGradientView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22223a = d.b.f22416a;
        this.f22224b = d.b.f22418c;
        this.f22231k = new RectF();
        this.f22233p = new float[]{1.0f, 1.0f, 1.0f};
        this.f22234q = 0.0f;
        this.f22235r = Integer.MIN_VALUE;
        this.H = false;
        this.M = true;
        this.P = true;
        this.Q = true;
        f(attributeSet);
    }

    public void setCurrentColorTemp(int i11) {
        if (i11 == this.f22232o) {
            return;
        }
        this.f22232o = i11;
        int[] iArr = this.f22223a[0];
        int i12 = iArr[iArr.length - 1];
        for (int i13 = 0; i13 < this.f22223a.length; i13++) {
            int i14 = 0;
            while (true) {
                int[][] iArr2 = this.f22223a;
                if (i14 < iArr2[0].length) {
                    int iAbs = Math.abs(iArr2[i13][i14] - i11);
                    if (iAbs < i12) {
                        this.f22237v = i14;
                        this.f22238w = i13;
                        i12 = iAbs;
                    }
                    i14++;
                }
            }
        }
        int[] iArr3 = this.f22224b[this.f22238w][this.f22237v];
        this.I = Color.rgb(iArr3[0], iArr3[1], iArr3[2]);
        this.Q = true;
        invalidate();
    }

    public WhiteGradientView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22223a = d.b.f22416a;
        this.f22224b = d.b.f22418c;
        this.f22231k = new RectF();
        this.f22233p = new float[]{1.0f, 1.0f, 1.0f};
        this.f22234q = 0.0f;
        this.f22235r = Integer.MIN_VALUE;
        this.H = false;
        this.M = true;
        this.P = true;
        this.Q = true;
        f(attributeSet);
    }
}
