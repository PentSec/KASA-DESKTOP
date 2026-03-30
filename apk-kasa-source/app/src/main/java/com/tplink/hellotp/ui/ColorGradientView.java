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
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import u7.p;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class ColorGradientView extends View {
    private static final int[] B = {-447231, -91648, -328960, -3278327, -10553087, -16712780, -16714241, -16538113, -16501761, -8440065, -3523845, -183903, -447231};
    private static final int[] H = {-637534209, 16777215};
    private static final int[] I = {p.bulb_color_red, p.bulb_color_orange, p.bulb_color_yellow, p.bulb_color_yellow_green, p.bulb_color_green, p.bulb_color_aqua, p.bulb_color_sky_blue, p.bulb_color_blue, p.bulb_color_deep_blue, p.bulb_color_blue_violet, p.bulb_color_purple, p.bulb_color_pink};
    private static final int[] L = {0, 30, 60, 90, 120, BR.onBoardingViewModel, 180, BR.turnOnMFAClickListener, 240, SubsamplingScaleImageView.ORIENTATION_270, 300, 330};
    private static final int[] M = {100, 80, 65, 50, 35, 15};
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Shader f22037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f22038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f22039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f22040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f22041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f22042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f22043g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f22044i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22045k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22050s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22051v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22052w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f22053x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22054y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22055z;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22056a;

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
            parcel.writeInt(this.f22056a);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f22056a = parcel.readInt();
        }
    }

    public interface b {
        void oa(ColorGradientView colorGradientView, int i11, int i12, int i13, boolean z11);
    }

    public ColorGradientView(Context context) {
        super(context);
        this.f22043g = new RectF();
        this.f22044i = new float[]{1.0f, 1.0f, 1.0f};
        this.f22045k = 0.0f;
        this.f22046o = 0;
        this.f22048q = Integer.MIN_VALUE;
        this.f22052w = false;
        this.f22054y = true;
        this.f22055z = true;
        this.A = true;
        g(null);
    }

    public static int a(int i11, int i12, int i13) {
        return com.tplink.hellotp.util.h.a(i11, i12, 100);
    }

    private void b() {
        RectF rectF = this.f22043g;
        float f11 = rectF.left;
        float f12 = rectF.top;
        LinearGradient linearGradient = new LinearGradient(f11, f12, rectF.right, f12, B, (float[]) null, Shader.TileMode.CLAMP);
        RectF rectF2 = this.f22043g;
        ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, rectF2.top + (rectF2.height() / 3.0f), 0.0f, this.f22043g.bottom, H, (float[]) null, Shader.TileMode.CLAMP), linearGradient, PorterDuff.Mode.MULTIPLY);
        this.f22037a = composeShader;
        this.f22039c.setShader(composeShader);
    }

    public static String c(Context context, int i11, int i12) {
        int i13;
        if (i11 >= 300 && i11 < 330) {
            i13 = 10;
        } else if (i11 < 330 || i11 > 360) {
            int i14 = 0;
            int i15 = 360;
            int i16 = -1;
            while (true) {
                int[] iArr = L;
                if (i14 >= iArr.length) {
                    break;
                }
                int iAbs = Math.abs(iArr[i14] - i11);
                if (iAbs < i15) {
                    i16 = i14;
                    i15 = iAbs;
                }
                i14++;
            }
            i13 = i16;
        } else {
            i13 = 11;
        }
        return i13 == -1 ? context.getString(p.bulb_color_unknown) : context.getString(I[i13]);
    }

    private int f(float f11) {
        RectF rectF = this.f22043g;
        return (int) (rectF.left + ((f11 * rectF.width()) / 360.0f));
    }

    private void g(AttributeSet attributeSet) {
        setClickable(true);
        this.f22039c = new Paint(1);
        Paint paint = new Paint(1);
        this.f22041e = paint;
        paint.setColor(-1);
        setLayerType(1, isInEditMode() ? null : this.f22039c);
        this.f22045k = TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        Paint paint2 = new Paint(1);
        this.f22040d = paint2;
        paint2.setColor(this.f22046o);
        Paint paint3 = new Paint(1);
        this.f22042f = paint3;
        paint3.setColor(1300267136);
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
        if (this.f22037a != null) {
            RectF rectF = this.f22043g;
            float f11 = this.f22045k;
            canvas.drawRoundRect(rectF, f11, f11, this.f22041e);
            RectF rectF2 = this.f22043g;
            float f12 = this.f22045k;
            canvas.drawRoundRect(rectF2, f12, f12, this.f22039c);
            if (this.f22055z) {
                return;
            }
            canvas.drawRect(this.f22043g, this.f22042f);
        }
    }

    private void j(Canvas canvas) {
        float fWidth;
        int i11;
        float fMax;
        float fMax2;
        if (this.f22038b != null) {
            getHeight();
            int i12 = this.f22051v >> 1;
            int i13 = this.f22050s >> 1;
            if (this.A) {
                fWidth = this.f22043g.width() - this.f22051v;
                i11 = this.f22049r;
            } else {
                fWidth = this.f22048q - i12;
                i11 = this.f22049r - i13;
            }
            float f11 = i11;
            if (this.f22052w) {
                RectF rectF = this.f22043g;
                fMax2 = Math.max(rectF.left, Math.min(fWidth, rectF.right - this.f22051v));
                RectF rectF2 = this.f22043g;
                fMax = Math.max(rectF2.top, Math.min(f11, rectF2.bottom - this.f22050s));
            } else {
                RectF rectF3 = this.f22043g;
                float f12 = i12;
                float fMax3 = Math.max(rectF3.left - f12, Math.min(fWidth, rectF3.right - f12));
                RectF rectF4 = this.f22043g;
                fMax = Math.max(rectF4.top - f12, Math.min(f11, rectF4.bottom - i13));
                fMax2 = fMax3;
            }
            canvas.translate(fMax2, fMax);
            this.f22038b.draw(canvas);
            canvas.translate(-fMax2, -fMax);
        }
    }

    private void k(Canvas canvas) {
        Path pathO = o(canvas);
        this.f22040d.setShadowLayer(4.0f, 0.0f, 1.0f, 1291845632);
        this.f22040d.setStyle(Paint.Style.FILL);
        if (this.f22055z) {
            int i11 = this.f22047p;
            if (i11 == 0 || this.f22054y) {
                this.f22040d.setColor(this.f22046o);
            } else {
                this.f22040d.setColor(i11);
            }
        } else {
            this.f22040d.setColor(-2697514);
        }
        canvas.drawPath(pathO, this.f22040d);
    }

    private float m(float f11) {
        RectF rectF = this.f22043g;
        return ((f11 - rectF.left) * 360.0f) / rectF.width();
    }

    private float n(float f11) {
        RectF rectF = this.f22043g;
        return 1.0f - ((1.0f / rectF.height()) * (f11 - rectF.top));
    }

    private Path o(Canvas canvas) {
        Path path = new Path();
        path.moveTo(0.0f, TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        path.quadTo(0.0f, TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()), 0.0f, TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        path.quadTo(getWidth() / 2, TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()), getWidth(), TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        path.quadTo(getWidth(), TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()), getWidth(), TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        path.quadTo(getWidth() / 2, TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics()), TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()), TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        path.close();
        return path;
    }

    private int p(float f11) {
        float f12 = 1.0f - f11;
        RectF rectF = this.f22043g;
        return (int) (rectF.top + (rectF.height() * f12));
    }

    private void r() {
        if (this.f22043g.width() == 0.0f || this.f22043g.height() == 0.0f) {
            return;
        }
        this.f22048q = f(this.f22044i[0]);
        this.f22049r = p(this.f22044i[1]);
    }

    protected void d(int i11) {
        e(i11, false);
    }

    protected void e(int i11, boolean z11) {
        if (this.f22053x != null) {
            this.f22053x.oa(this, getCurrentHue(), getCurrentSaturation(), i11, z11);
        }
    }

    public int getCurrentHue() {
        return Math.round(this.f22044i[0]);
    }

    public int getCurrentSaturation() {
        return Math.round(this.f22044i[1] * 100.0f);
    }

    public float getRadius() {
        return this.f22045k;
    }

    public int getSelectedColor() {
        return this.f22046o;
    }

    public boolean h() {
        return this.f22054y;
    }

    protected boolean l(int i11, int i12) {
        RectF rectF = this.f22043g;
        int iMax = (int) Math.max(rectF.left, Math.min(i11, rectF.right));
        RectF rectF2 = this.f22043g;
        int iMax2 = (int) Math.max(rectF2.top, Math.min(i12, rectF2.bottom));
        float fM = m(iMax);
        float fN = n(iMax2);
        int iRound = Math.round(fM);
        Math.round(100.0f * fN);
        int currentHue = getCurrentHue();
        int currentSaturation = getCurrentSaturation();
        if (currentHue == iRound && currentSaturation == iRound) {
            return false;
        }
        float[] fArr = this.f22044i;
        fArr[0] = fM;
        fArr[1] = fN;
        fArr[2] = 1.0f;
        this.f22046o = Color.HSVToColor(fArr);
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        i(canvas);
        k(canvas);
        if (this.f22054y) {
            j(canvas);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f22043g.set(0.0f, TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics()), i13 - i11, i14 - i12);
        if (z11) {
            b();
        }
        if (this.f22038b != null) {
            int iHeight = (int) this.f22043g.height();
            int intrinsicHeight = this.f22038b.getIntrinsicHeight();
            int intrinsicWidth = this.f22038b.getIntrinsicWidth();
            this.f22050s = intrinsicHeight;
            this.f22051v = intrinsicWidth;
            if (iHeight < intrinsicHeight) {
                this.f22050s = iHeight;
                this.f22051v = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            this.f22038b.setBounds(0, 0, this.f22051v, this.f22050s);
            r();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iMin;
        int iMin2;
        Drawable drawable = this.f22038b;
        if (drawable != null) {
            iMin = drawable.getIntrinsicHeight();
            iMin2 = this.f22038b.getIntrinsicWidth();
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
        q(savedState.f22056a, true);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22056a = this.f22046o;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            this.f22048q = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            this.f22049r = y11;
            this.A = false;
            boolean zL = l(this.f22048q, y11);
            if (zL) {
                invalidate();
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                if (zL) {
                    e(this.f22046o, true);
                }
            } else if (action != 2) {
                if (action == 3) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else if (zL) {
                d(this.f22046o);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    protected void q(int i11, boolean z11) {
        Color.colorToHSV(i11, this.f22044i);
        if (z11) {
            r();
        }
        this.f22046o = i11;
        invalidate();
        d(this.f22046o);
    }

    public void setColor(int i11) {
        q(i11, true);
    }

    public void setColorPanelOn(boolean z11) {
        if (this.f22055z != z11) {
            this.f22055z = z11;
            invalidate();
        }
    }

    public void setCurrentHueSaturation(int i11, int i12) {
        if (i11 == getCurrentHue() && i12 == getCurrentSaturation()) {
            return;
        }
        this.A = false;
        float[] fArr = this.f22044i;
        fArr[0] = i11;
        fArr[1] = i12 / 100.0f;
        fArr[2] = 1.0f;
        this.f22046o = Color.HSVToColor(fArr);
        r();
        invalidate();
    }

    public void setDrawColorPicker(boolean z11) {
        if (this.f22054y != z11) {
            this.f22054y = z11;
            invalidate();
        }
    }

    public void setLockPointerInBounds(boolean z11) {
        if (z11 != this.f22052w) {
            this.f22052w = z11;
            invalidate();
        }
    }

    public void setOnColorChangedListener(b bVar) {
        this.f22053x = bVar;
    }

    public void setPointerDrawable(Drawable drawable) {
        if (this.f22038b != drawable) {
            this.f22038b = drawable;
            requestLayout();
        }
    }

    public void setRadius(float f11) {
        if (f11 != this.f22045k) {
            this.f22045k = f11;
            invalidate();
        }
    }

    public void setSelectedColorWhenNotInRGBMode(int i11) {
        this.f22047p = i11;
    }

    public ColorGradientView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22043g = new RectF();
        this.f22044i = new float[]{1.0f, 1.0f, 1.0f};
        this.f22045k = 0.0f;
        this.f22046o = 0;
        this.f22048q = Integer.MIN_VALUE;
        this.f22052w = false;
        this.f22054y = true;
        this.f22055z = true;
        this.A = true;
        g(attributeSet);
    }

    public ColorGradientView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22043g = new RectF();
        this.f22044i = new float[]{1.0f, 1.0f, 1.0f};
        this.f22045k = 0.0f;
        this.f22046o = 0;
        this.f22048q = Integer.MIN_VALUE;
        this.f22052w = false;
        this.f22054y = true;
        this.f22055z = true;
        this.A = true;
        g(attributeSet);
    }
}
