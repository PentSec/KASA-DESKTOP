package com.tplink.iot.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class FlexibleLine extends View {
    private int A;
    private int B;
    private double H;
    private int I;
    private Bitmap L;
    private Bitmap M;
    private Bitmap P;
    private Paint Q;
    private Paint W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f62527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62528b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f62529b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f62534g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62535i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Point f62536k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Point f62537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f62538p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Paint f62539p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f62540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f62542s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f62543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f62544w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f62545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f62546y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f62547z;

    public interface a {
        void Ob(FlexibleLine flexibleLine);

        void j6(boolean z11);
    }

    public FlexibleLine(Context context) {
        super(context);
        this.f62538p = context;
        j();
    }

    private void a(View view, MotionEvent motionEvent) {
        int rawX = ((int) motionEvent.getRawX()) - this.f62527a;
        int rawY = ((int) motionEvent.getRawY()) - this.f62528b;
        int i11 = this.f62541r;
        if (i11 == 1) {
            f(rawX, rawY);
            l(this.f62537o, motionEvent);
        } else if (i11 == 2) {
            h(this, rawX, rawY);
        } else if (i11 == 3) {
            g(rawX, rawY);
            l(this.f62536k, motionEvent);
        }
        this.f62527a = (int) motionEvent.getRawX();
        this.f62528b = (int) motionEvent.getRawY();
        invalidate();
    }

    private double b(Point point, Point point2) {
        return Math.sqrt(Math.pow(point.x - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
    }

    private double d(Point point, Point point2) {
        return (Math.atan2(point2.y - point.y, point2.x - point.x) * 180.0d) / 3.141592653589793d;
    }

    private void f(int i11, int i12) {
        Point point = this.f62536k;
        if (b(new Point(point.x + i11, point.y), this.f62537o) >= this.f62543v) {
            int i13 = this.f62530c + this.f62536k.x + i11;
            int width = ((ViewGroup) getParent()).getWidth();
            int i14 = this.I;
            if (i13 > width - i14) {
                this.f62536k.x = ((((ViewGroup) getParent()).getWidth() - this.I) - i11) - this.f62530c;
            } else {
                int i15 = this.f62530c;
                Point point2 = this.f62536k;
                int i16 = point2.x;
                if (i15 + i16 + i11 < i14) {
                    point2.x = (i14 - i11) - i15;
                } else {
                    point2.x = i16 + i11;
                }
            }
        }
        Point point3 = this.f62536k;
        if (b(new Point(point3.x, point3.y + i12), this.f62537o) >= this.f62543v) {
            int i17 = this.f62532e + this.f62536k.y + i12;
            int height = ((ViewGroup) getParent()).getHeight();
            int i18 = this.I;
            if (i17 > height - i18) {
                this.f62536k.y = ((((ViewGroup) getParent()).getHeight() - this.I) - i12) - this.f62532e;
            } else {
                int i19 = this.f62532e;
                Point point4 = this.f62536k;
                int i21 = point4.y;
                if (i19 + i21 + i12 < i18) {
                    point4.y = (i18 - i12) - i19;
                } else {
                    point4.y = i21 + i12;
                }
            }
        }
        int i22 = this.f62530c;
        Point point5 = this.f62536k;
        int i23 = point5.x + i22;
        int i24 = this.f62532e;
        int i25 = point5.y + i24;
        Point point6 = this.f62537o;
        setLinePosition(i23, i25, i22 + point6.x, i24 + point6.y);
    }

    private void g(int i11, int i12) {
        Point point = this.f62536k;
        Point point2 = this.f62537o;
        if (b(point, new Point(point2.x + i11, point2.y)) >= this.f62543v) {
            int i13 = this.f62530c + this.f62537o.x + i11;
            int width = ((ViewGroup) getParent()).getWidth();
            int i14 = this.I;
            if (i13 > width - i14) {
                this.f62537o.x = ((((ViewGroup) getParent()).getWidth() - this.I) - i11) - this.f62530c;
            } else {
                int i15 = this.f62530c;
                Point point3 = this.f62537o;
                int i16 = point3.x;
                if (i15 + i16 + i11 < i14) {
                    point3.x = (i14 - i11) - i15;
                } else {
                    point3.x = i16 + i11;
                }
            }
        }
        Point point4 = this.f62536k;
        Point point5 = this.f62537o;
        if (b(point4, new Point(point5.x, point5.y + i12)) >= this.f62543v) {
            int i17 = this.f62532e + this.f62537o.y + i12;
            int height = ((ViewGroup) getParent()).getHeight();
            int i18 = this.I;
            if (i17 > height - i18) {
                this.f62537o.y = ((((ViewGroup) getParent()).getHeight() - this.I) - i12) - this.f62532e;
            } else {
                int i19 = this.f62532e;
                Point point6 = this.f62537o;
                int i21 = point6.y;
                if (i19 + i21 + i12 < i18) {
                    point6.y = (i18 - i12) - i19;
                } else {
                    point6.y = i21 + i12;
                }
            }
        }
        int i22 = this.f62530c;
        Point point7 = this.f62536k;
        int i23 = point7.x + i22;
        int i24 = this.f62532e;
        int i25 = point7.y + i24;
        Point point8 = this.f62537o;
        setLinePosition(i23, i25, i22 + point8.x, i24 + point8.y);
    }

    private void h(View view, int i11, int i12) {
        this.f62530c = view.getLeft() + i11;
        this.f62532e = view.getTop() + i12;
        this.f62531d = view.getRight() + i11;
        this.f62533f = view.getBottom() + i12;
        if (this.f62530c < 0) {
            this.f62530c = 0;
            this.f62531d = view.getWidth() + 0;
        }
        if (this.f62531d > ((ViewGroup) getParent()).getWidth()) {
            int width = ((ViewGroup) getParent()).getWidth();
            this.f62531d = width;
            this.f62530c = width - view.getWidth();
        }
        if (this.f62532e < 0) {
            this.f62532e = 0;
            this.f62533f = 0 + view.getHeight();
        }
        if (this.f62533f > ((ViewGroup) getParent()).getHeight()) {
            int height = ((ViewGroup) getParent()).getHeight();
            this.f62533f = height;
            this.f62532e = height - view.getHeight();
        }
        view.layout(this.f62530c, this.f62532e, this.f62531d, this.f62533f);
        invalidate();
    }

    private int i(View view, int i11, int i12) {
        if (Math.abs(i11 - this.f62536k.x) <= this.I && Math.abs(i12 - this.f62536k.y) <= this.I) {
            return 1;
        }
        if (Math.abs(i11 - this.f62537o.x) > this.I || Math.abs(i12 - this.f62537o.y) > this.I) {
            return c(this.f62536k, this.f62537o, i11, i12) <= ((double) (this.P.getHeight() / 2)) ? 2 : 0;
        }
        return 3;
    }

    private void j() {
        setWillNotDraw(false);
        setClickable(true);
        setBackgroundColor(getResources().getColor(R.color.transparent));
        int iA = a30.d.a(2, getContext());
        setLayerType(1, null);
        this.L = BitmapFactory.decodeResource(getResources(), R.mipmap.passenger_flow_belt_editable_anchor_icon);
        this.M = BitmapFactory.decodeResource(getResources(), R.mipmap.passenger_flow_belt_uneditable_anchor_icon);
        this.I = this.L.getWidth() / 2;
        this.f62542s = 2;
        this.f62541r = 0;
        setArrowBitmap(2);
        Paint paint = new Paint(4);
        this.Q = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(4);
        this.W = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(4);
        this.f62539p0 = paint3;
        paint3.setShadowLayer(iA, 0.0f, 0.0f, getResources().getColor(R.color.black));
        this.f62539p0.setColor(getResources().getColor(R.color.white));
        this.f62539p0.setStrokeWidth(a30.d.a(2, this.f62538p));
        this.f62539p0.setAntiAlias(true);
        int width = this.L.getWidth() + this.P.getWidth();
        this.f62543v = width;
        this.f62544w = width + (this.I * 2);
        setWidth(a30.d.a(97, this.f62538p));
        this.f62547z = Math.max(this.P.getHeight(), this.L.getHeight());
        this.A = a30.d.a(4, getContext());
        this.B = a30.d.a(8, getContext());
        this.f62536k = new Point();
        this.f62537o = new Point();
        this.f62536k.set(this.I, this.f62547z / 2);
        this.f62537o.set(this.f62546y - this.I, this.f62547z / 2);
        int i11 = a30.d.d(getContext())[0];
        int i12 = a30.d.d(getContext())[1];
        setLinePosition(i11 / 4, i12 / 3, (i11 * 3) / 4, (i12 * 2) / 3);
        this.f62534g = false;
        this.f62535i = false;
    }

    private void l(Point point, MotionEvent motionEvent) {
        if (b(point, new Point((int) motionEvent.getX(), (int) motionEvent.getY())) > this.f62543v) {
            k(false);
        } else {
            k(true);
        }
    }

    protected double c(Point point, Point point2, int i11, int i12) {
        int i13 = point2.x;
        int i14 = point.x;
        if (i13 == i14) {
            return Math.abs(i11 - i14);
        }
        int i15 = point2.y;
        int i16 = point.y;
        double d11 = ((double) (i15 - i16)) / ((double) (i13 - i14));
        return Math.abs(((((double) i11) * d11) + (((double) i16) - (((double) i14) * d11))) - ((double) i12)) / Math.sqrt(Math.pow(d11, 2.0d) + 1.0d);
    }

    protected int e(float f11, int i11) {
        int i12 = this.I;
        return Math.min(i11 - i12, Math.max(i12, (int) f11));
    }

    public int getAnchorRadius() {
        return this.I;
    }

    public int getArrowDirection() {
        return this.f62542s;
    }

    public int getLastBottom() {
        return this.f62533f;
    }

    public int getLastLeft() {
        return this.f62530c;
    }

    public int getLastRight() {
        return this.f62531d;
    }

    public int getLastTop() {
        return this.f62532e;
    }

    public int getOriginalY1() {
        return this.f62529b1;
    }

    public int getX1ForDevice() {
        return (int) (((this.f62530c + this.f62536k.x) * 10000.0f) / ((ViewGroup) getParent()).getWidth());
    }

    public int getX2ForDevice() {
        return (int) (((this.f62530c + this.f62537o.x) * 10000.0f) / ((ViewGroup) getParent()).getWidth());
    }

    public int getY1ForDevice() {
        return (int) (((this.f62532e + this.f62536k.y) * 10000.0f) / ((ViewGroup) getParent()).getHeight());
    }

    public int getY2ForDevice() {
        return (int) (((this.f62532e + this.f62537o.y) * 10000.0f) / ((ViewGroup) getParent()).getHeight());
    }

    public void k(boolean z11) {
        a aVar = this.f62540q;
        if (aVar != null) {
            aVar.j6(z11);
        }
    }

    public void m() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i11 = this.f62530c;
        layoutParams.leftMargin = i11;
        int i12 = this.f62532e;
        layoutParams.topMargin = i12;
        layoutParams.width = this.f62531d - i11;
        layoutParams.height = this.f62533f - i12;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i11;
        int width;
        int i12;
        int width2;
        int i13;
        int width3;
        int i14;
        int width4;
        super.onDraw(canvas);
        this.f62545x = (int) b(this.f62536k, this.f62537o);
        double d11 = (float) d(this.f62536k, this.f62537o);
        this.H = d11;
        Point point = this.f62536k;
        canvas.rotate((float) d11, point.x, point.y);
        if (this.f62535i) {
            int i15 = this.f62536k.x;
            float f11 = this.I + i15;
            float width5 = ((i15 + (this.f62545x / 2)) - (this.P.getWidth() / 2)) - this.A;
            while (true) {
                if (f11 > width5) {
                    break;
                }
                int i16 = this.A;
                if (i16 + f11 <= width5 && this.B + f11 + i16 >= width5) {
                    float f12 = f11 + i16;
                    int i17 = this.f62536k.y;
                    canvas.drawLine(f12, i17, width5, i17, this.f62539p0);
                    break;
                } else {
                    int i18 = this.B;
                    if (i18 + f11 + i16 >= width5) {
                        break;
                    }
                    int i19 = this.f62536k.y;
                    canvas.drawLine(f11 + i16, i19, i18 + f11 + i16, i19, this.f62539p0);
                    f11 = f11 + this.B + this.A;
                }
            }
            int i21 = this.f62536k.x;
            int i22 = this.f62545x;
            float f13 = (i21 + i22) - this.I;
            float width6 = i21 + (i22 / 2) + (this.P.getWidth() / 2) + this.A;
            while (true) {
                if (f13 < width6) {
                    break;
                }
                int i23 = this.A;
                if (f13 - i23 >= width6 && f13 - (this.B + i23) <= width6) {
                    int i24 = this.f62536k.y;
                    canvas.drawLine(width6, i24, f13 - i23, i24, this.f62539p0);
                    break;
                }
                int i25 = this.B;
                if (f13 - (i25 + i23) <= width6) {
                    break;
                }
                float f14 = f13 - (i25 + i23);
                int i26 = this.f62536k.y;
                canvas.drawLine(f14, i26, f13 - i23, i26, this.f62539p0);
                f13 -= this.B + this.A;
            }
        } else {
            canvas.drawLine(this.f62536k.x, r0.y, ((r1 + (this.f62545x / 2)) - (this.P.getWidth() / 2)) - this.A, this.f62536k.y, this.f62539p0);
            float width7 = this.f62536k.x + (this.f62545x / 2) + (this.P.getWidth() / 2) + this.A;
            int i27 = this.f62536k.y;
            canvas.drawLine(width7, i27, r0.x + this.f62545x, i27, this.f62539p0);
        }
        canvas.drawBitmap(this.P, this.f62536k.x + ((this.f62545x - r0.getWidth()) / 2), this.f62536k.y - (this.P.getHeight() / 2), this.W);
        boolean z11 = this.f62535i;
        Bitmap bitmap = z11 ? this.L : this.M;
        if (z11) {
            i11 = this.f62536k.x;
            width = this.I;
        } else {
            i11 = this.f62536k.x;
            width = this.M.getWidth() / 2;
        }
        float f15 = i11 - width;
        if (this.f62535i) {
            i12 = this.f62536k.y;
            width2 = this.I;
        } else {
            i12 = this.f62536k.y;
            width2 = this.M.getWidth() / 2;
        }
        canvas.drawBitmap(bitmap, f15, i12 - width2, this.Q);
        boolean z12 = this.f62535i;
        Bitmap bitmap2 = z12 ? this.L : this.M;
        if (z12) {
            i13 = this.f62536k.x + this.f62545x;
            width3 = this.I;
        } else {
            i13 = this.f62536k.x + this.f62545x;
            width3 = this.M.getWidth() / 2;
        }
        float f16 = i13 - width3;
        if (this.f62535i) {
            i14 = this.f62536k.y;
            width4 = this.I;
        } else {
            i14 = this.f62536k.y;
            width4 = this.M.getWidth() / 2;
        }
        canvas.drawBitmap(bitmap2, f16, i14 - width4, this.Q);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(this.f62546y, this.f62547z);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f62534g) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f62535i = true;
            a aVar = this.f62540q;
            if (aVar != null) {
                aVar.Ob(this);
            }
            this.f62527a = (int) motionEvent.getRawX();
            this.f62528b = (int) motionEvent.getRawY();
            this.f62541r = i(this, (int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (action == 1) {
            this.f62541r = 0;
        } else if (action == 2) {
            a(this, motionEvent);
        }
        this.H = d(this.f62536k, this.f62537o);
        if (this.f62541r == 0) {
            return false;
        }
        invalidate();
        m();
        return true;
    }

    public void setActive(boolean z11) {
        this.f62535i = z11;
        invalidate();
    }

    protected void setArrowBitmap(int i11) {
        if (i11 == 0) {
            this.P = BitmapFactory.decodeResource(getResources(), R.mipmap.line_crossing_up);
        } else if (i11 == 1) {
            this.P = BitmapFactory.decodeResource(getResources(), R.mipmap.line_crossing_down);
        } else {
            if (i11 != 2) {
                return;
            }
            this.P = BitmapFactory.decodeResource(getResources(), R.mipmap.line_crossing_up_and_down);
        }
    }

    public void setArrowDirection(int i11) {
        if (i11 != this.f62542s) {
            this.f62542s = i11;
            setArrowBitmap(i11);
            invalidate();
        }
    }

    public void setEditable(boolean z11) {
        this.f62534g = z11;
        invalidate();
    }

    public void setHeight(int i11) {
        this.f62547z = i11;
    }

    public void setLinePosition(int i11, int i12, int i13, int i14) {
        int i15 = this.I;
        this.f62530c = Math.min(i11 - i15, i13 - i15);
        int i16 = this.I;
        this.f62532e = Math.min(i12 - i16, i14 - i16);
        int i17 = this.I;
        this.f62531d = Math.max(i11 + i17, i17 + i13);
        int i18 = this.I;
        this.f62533f = Math.max(i12 + i18, i18 + i14);
        this.f62536k.set(i11 - this.f62530c, i12 - this.f62532e);
        this.f62537o.set(i13 - this.f62530c, i14 - this.f62532e);
        setWidth(this.f62531d - this.f62530c);
        setHeight(this.f62533f - this.f62532e);
        layout(this.f62530c, this.f62532e, this.f62531d, this.f62533f);
        m();
    }

    public void setOnLineSelectListener(a aVar) {
        a aVar2 = this.f62540q;
        if (aVar2 == null || aVar2 != aVar) {
            this.f62540q = aVar;
        }
    }

    public void setPositionFromDevice(int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17 = i16 / 3;
        this.f62543v = i17;
        this.f62544w = i17 + (this.I * 2);
        this.f62529b1 = i12;
        float f11 = i15;
        float f12 = i16;
        setLinePosition(e((i11 / 10000.0f) * f11, i15), e((i12 / 10000.0f) * f12, i16), e((i13 / 10000.0f) * f11, i15), e((i14 / 10000.0f) * f12, i16));
    }

    public void setWidth(int i11) {
        this.f62546y = i11;
    }
}
