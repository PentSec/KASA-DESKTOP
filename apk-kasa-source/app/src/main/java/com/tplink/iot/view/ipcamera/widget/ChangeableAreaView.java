package com.tplink.iot.view.ipcamera.widget;

import a30.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ChangeableAreaView extends View {
    private int A;
    private int B;
    private Bitmap H;
    private a I;
    private Paint L;
    private Paint M;
    private Paint P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f54891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54897g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f54898i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54899k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f54901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @ColorInt
    private int f54902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f54903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f54904s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f54905v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f54906w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f54907x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @ColorInt
    private int f54908y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f54909z;

    public interface a {
        void H4(ChangeableAreaView changeableAreaView);

        void Zc(ChangeableAreaView changeableAreaView);

        void ce(ChangeableAreaView changeableAreaView);
    }

    public ChangeableAreaView(Context context) {
        super(context);
        this.L = new Paint();
        this.M = new Paint();
        this.P = new Paint();
        this.f54891a = context;
        e();
    }

    private void b(int i11) {
        int i12 = this.f54897g + i11;
        this.f54897g = i12;
        if (i12 > ((ViewGroup) getParent()).getHeight()) {
            this.f54897g = ((ViewGroup) getParent()).getHeight();
        }
        int i13 = this.f54897g;
        int i14 = this.f54896f;
        int i15 = i13 - i14;
        int i16 = this.f54904s;
        if (i15 < i16) {
            this.f54897g = i16 + i14;
        }
    }

    private void c(View view, int i11, int i12) {
        this.f54894d = view.getLeft() + i11;
        this.f54896f = view.getTop() + i12;
        this.f54895e = view.getRight() + i11;
        this.f54897g = view.getBottom() + i12;
        if (this.f54894d < 0) {
            this.f54894d = 0;
            this.f54895e = view.getWidth() + 0;
        }
        if (this.f54895e > ((ViewGroup) getParent()).getWidth()) {
            int width = ((ViewGroup) getParent()).getWidth();
            this.f54895e = width;
            this.f54894d = width - view.getWidth();
        }
        if (this.f54896f < 0) {
            this.f54896f = 0;
            this.f54897g = 0 + view.getHeight();
        }
        if (this.f54897g > ((ViewGroup) getParent()).getHeight()) {
            int height = ((ViewGroup) getParent()).getHeight();
            this.f54897g = height;
            this.f54896f = height - view.getHeight();
        }
        view.layout(this.f54894d, this.f54896f, this.f54895e, this.f54897g);
        invalidate();
    }

    private void e() {
        setWillNotDraw(false);
        setClickable(true);
        setBackgroundColor(getResources().getColor(R.color.transparent));
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.mipmap.red_cross);
        this.H = bitmapDecodeResource;
        this.B = bitmapDecodeResource.getWidth() / 2;
        Paint paint = new Paint(4);
        this.L = paint;
        paint.setAntiAlias(true);
        this.P.setAntiAlias(true);
        this.P.setDither(true);
        this.M.setAntiAlias(true);
        this.M.setDither(true);
        this.f54904s = d.a(80, this.f54891a);
        int iA = d.a(32, this.f54891a);
        this.f54909z = iA;
        this.A = Math.max(iA / 2, this.B);
        this.f54900o = true;
        this.f54908y = getResources().getColor(R.color.tomato);
        this.f54902q = getResources().getColor(R.color.red_12);
        i(false);
    }

    private void f(int i11) {
        int i12 = this.f54894d + i11;
        this.f54894d = i12;
        if (i12 < 0) {
            this.f54894d = 0;
        }
        int i13 = this.f54895e;
        int i14 = i13 - this.f54894d;
        int i15 = this.f54904s;
        if (i14 < i15) {
            this.f54894d = i13 - i15;
        }
    }

    private void g(int i11) {
        int i12 = this.f54895e + i11;
        this.f54895e = i12;
        if (i12 > ((ViewGroup) getParent()).getWidth()) {
            this.f54895e = ((ViewGroup) getParent()).getWidth();
        }
        int i13 = this.f54895e;
        int i14 = this.f54894d;
        int i15 = i13 - i14;
        int i16 = this.f54904s;
        if (i15 < i16) {
            this.f54895e = i14 + i16;
        }
    }

    private void h(int i11) {
        int i12 = this.f54896f + i11;
        this.f54896f = i12;
        if (i12 < 0) {
            this.f54896f = 0;
        }
        int i13 = this.f54897g;
        int i14 = i13 - this.f54896f;
        int i15 = this.f54904s;
        if (i14 < i15) {
            this.f54896f = i13 - i15;
        }
    }

    protected void a(View view, MotionEvent motionEvent) {
        int rawX = ((int) motionEvent.getRawX()) - this.f54892b;
        int rawY = ((int) motionEvent.getRawY()) - this.f54893c;
        switch (this.f54903r) {
            case 1:
                h(rawY);
                break;
            case 2:
                f(rawX);
                break;
            case 3:
                b(rawY);
                break;
            case 4:
                g(rawX);
                break;
            case 5:
                f(rawX);
                h(rawY);
                break;
            case 6:
                g(rawX);
                h(rawY);
                break;
            case 7:
                f(rawX);
                b(rawY);
                break;
            case 8:
                g(rawX);
                b(rawY);
                break;
            case 9:
                c(view, rawX, rawY);
                break;
        }
        if (this.f54903r != 9) {
            view.layout(this.f54894d, this.f54896f, this.f54895e, this.f54897g);
        }
        this.f54892b = (int) motionEvent.getRawX();
        this.f54893c = (int) motionEvent.getRawY();
    }

    protected int d(View view, int i11, int i12) {
        int left = view.getLeft();
        int right = view.getRight();
        int bottom = view.getBottom();
        int top = view.getTop();
        int i13 = this.f54909z;
        if (i11 < i13 && i12 < i13) {
            return 5;
        }
        if (i12 < i13 && (right - left) - i11 < i13) {
            return 6;
        }
        if (i11 < i13 && (bottom - top) - i12 < i13) {
            return 7;
        }
        int i14 = (right - left) - i11;
        if (i14 < i13 && (bottom - top) - i12 < i13) {
            return 8;
        }
        if (i11 < i13) {
            return 2;
        }
        if (i12 < i13) {
            return 1;
        }
        if (i14 < i13) {
            return 4;
        }
        return (bottom - top) - i12 < i13 ? 3 : 9;
    }

    public void i(boolean z11) {
        if (z11) {
            this.f54899k = true;
            this.f54907x = d.a(2, this.f54891a);
            this.f54905v = d.a(2, this.f54891a);
            this.f54906w = d.a(10, this.f54891a);
        } else {
            this.f54899k = false;
            this.f54901p = false;
            this.f54907x = d.a(1, this.f54891a);
            this.f54905v = d.a(0, this.f54891a);
            this.f54906w = d.a(0, this.f54891a);
        }
        invalidate();
    }

    public void j() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i11 = this.f54894d;
        layoutParams.leftMargin = i11;
        int i12 = this.f54896f;
        layoutParams.topMargin = i12;
        layoutParams.width = this.f54895e - i11;
        layoutParams.height = this.f54897g - i12;
        setLayoutParams(layoutParams);
    }

    public void k() {
        this.f54894d = getLeft();
        this.f54895e = getRight();
        this.f54896f = getTop();
        this.f54897g = getBottom();
        int width = ((ViewGroup) getParent()).getWidth();
        int height = ((ViewGroup) getParent()).getHeight();
        int iA = d.a(80, getContext());
        if (getWidth() < iA) {
            int i11 = this.f54894d + iA;
            this.f54895e = i11;
            if (i11 > width) {
                this.f54895e = width;
                this.f54894d = width - iA;
            }
        }
        if (getHeight() < iA) {
            int i12 = this.f54896f + iA;
            this.f54897g = i12;
            if (i12 > height) {
                this.f54897g = height;
                this.f54896f = height - iA;
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.L.setColor(this.f54908y);
        int i11 = this.A;
        float f11 = i11;
        float f12 = i11;
        int width = getWidth();
        int i12 = this.A;
        canvas.drawRect(f11, f12, width - i12, i12 + this.f54907x, this.L);
        canvas.drawRect(this.A, (getHeight() - this.A) - this.f54907x, getWidth() - this.A, getHeight() - this.A, this.L);
        int i13 = this.A;
        int i14 = this.f54907x;
        canvas.drawRect(i13, i13 + i14, i13 + i14, (getHeight() - this.A) - this.f54907x, this.L);
        int width2 = getWidth();
        int i15 = this.A;
        int i16 = this.f54907x;
        canvas.drawRect((width2 - i15) - i16, i15 + i16, getWidth() - this.A, (getHeight() - this.f54907x) - this.A, this.L);
        this.P.setColor(this.f54902q);
        int i17 = this.A;
        int i18 = this.f54907x;
        canvas.drawRect(i17 + i18, i17 + i18, (getWidth() - this.A) - this.f54907x, (getHeight() - this.A) - this.f54907x, this.P);
        if (this.f54899k && this.f54900o) {
            Bitmap bitmap = this.H;
            int width3 = getWidth();
            int i19 = this.A;
            int i21 = this.B;
            canvas.drawBitmap(bitmap, (width3 - i19) - i21, i19 - i21, this.M);
        }
        int i22 = this.A;
        int i23 = this.f54905v;
        canvas.drawRect(i22 - i23, i22 - i23, (i22 - i23) + this.f54906w, i22, this.L);
        int i24 = this.A;
        int i25 = this.f54905v;
        canvas.drawRect(i24 - i25, i24, i24, (i24 + this.f54906w) - i25, this.L);
        float f13 = this.A - this.f54905v;
        int height = getHeight();
        int i26 = this.A;
        canvas.drawRect(f13, height - i26, (i26 - this.f54905v) + this.f54906w, (getHeight() - this.A) + this.f54905v, this.L);
        float f14 = this.A - this.f54905v;
        int height2 = getHeight();
        canvas.drawRect(f14, ((height2 - r1) + this.f54905v) - this.f54906w, this.A, getHeight() - this.A, this.L);
        canvas.drawRect(((getWidth() - this.A) + this.f54905v) - this.f54906w, getHeight() - this.A, (getWidth() + this.f54905v) - this.A, (getHeight() - this.A) + this.f54905v, this.L);
        canvas.drawRect(getWidth() - this.A, ((getHeight() - this.A) + this.f54905v) - this.f54906w, (getWidth() + this.f54905v) - this.A, getHeight() - this.A, this.L);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        a aVar2;
        if (!this.f54900o) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.f54901p && (aVar = this.I) != null) {
                aVar.H4(this);
            }
            k();
            this.f54893c = (int) motionEvent.getRawY();
            this.f54892b = (int) motionEvent.getRawX();
            this.f54903r = d(this, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f54898i = System.currentTimeMillis();
        } else if (action == 1) {
            this.I.ce(this);
            if (this.f54901p && this.f54903r == 6 && System.currentTimeMillis() - this.f54898i <= 300 && (aVar2 = this.I) != null) {
                aVar2.Zc(this);
            }
            this.f54903r = 0;
            if (!this.f54901p) {
                this.f54901p = true;
            }
        } else if (action == 2) {
            a(this, motionEvent);
        }
        j();
        invalidate();
        return true;
    }

    public void setAreaInnerColor(@ColorInt int i11) {
        this.f54902q = i11;
    }

    public void setAreaViewListener(a aVar) {
        if (this.I == null) {
            this.I = aVar;
        }
    }

    public void setBorderColor(@ColorInt int i11) {
        this.f54908y = i11;
    }

    public void setCanBeEdit(boolean z11) {
        this.f54900o = z11;
        if (z11) {
            this.A = Math.max(this.f54909z / 2, this.B);
            this.f54904s = d.a(80, this.f54891a);
        } else {
            this.A = 0;
            this.f54904s = d.a(48, this.f54891a);
        }
        invalidate();
    }
}
