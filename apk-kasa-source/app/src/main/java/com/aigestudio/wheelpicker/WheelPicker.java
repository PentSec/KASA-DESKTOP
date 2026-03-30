package com.aigestudio.wheelpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.tplink.libtpmediastatistics.SSLClient;
import d.e;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WheelPicker extends View implements Runnable {

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private static final String f2170w4 = "WheelPicker";
    private int A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int M1;
    private int P;
    private int Q;
    private int V1;
    private int V2;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f2171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f2172b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f2173b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private int f2174b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Scroller f2175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f2176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f2178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f2179g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f2180i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f2181i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f2182i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f2183k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f2184m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f2185n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Rect f2186o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f2187o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Camera f2188p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f2189p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f2190p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f2191p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private int f2192p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f2193p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Matrix f2194q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f2195q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Matrix f2196r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f2197r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f2198s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean f2199s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private boolean f2200t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private String f2201u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f2202v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f2203v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f2204v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private int f2205v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f2206v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f2208x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f2209x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f2210x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f2211y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f2212y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f2213y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f2214z;

    public interface a {
        void a(WheelPicker wheelPicker, Object obj, int i11);
    }

    public interface b {
    }

    public WheelPicker(Context context) {
        this(context, null);
    }

    private void a() {
        if (this.f2187o4 || this.H != -1) {
            Rect rect = this.f2186o;
            Rect rect2 = this.f2179g;
            int i11 = rect2.left;
            int i12 = this.f2182i2;
            int i13 = this.f2173b1;
            rect.set(i11, i12 - i13, rect2.right, i12 + i13);
        }
    }

    private int b(int i11) {
        return (int) (((double) this.f2181i1) - (Math.cos(Math.toRadians(i11)) * ((double) this.f2181i1)));
    }

    private int c(int i11) {
        if (Math.abs(i11) > this.f2173b1) {
            return (this.f2210x2 < 0 ? -this.f2189p0 : this.f2189p0) - i11;
        }
        return -i11;
    }

    private void d() {
        int i11 = this.W;
        if (i11 == 1) {
            this.f2191p2 = this.f2179g.left;
        } else if (i11 != 2) {
            this.f2191p2 = this.f2174b2;
        } else {
            this.f2191p2 = this.f2179g.right;
        }
        this.f2204v2 = (int) (this.f2182i2 - ((this.f2172b.ascent() + this.f2172b.descent()) / 2.0f));
    }

    private void e() {
        int i11 = this.f2190p1;
        int i12 = this.f2189p0;
        int i13 = i11 * i12;
        this.f2209x1 = this.f2195q4 ? Integer.MIN_VALUE : ((-i12) * (this.f2198s.size() - 1)) + i13;
        if (this.f2195q4) {
            i13 = Integer.MAX_VALUE;
        }
        this.f2212y1 = i13;
    }

    private void f() {
        if (this.f2185n4) {
            int i11 = this.L / 2;
            int i12 = this.f2182i2;
            int i13 = this.f2173b1;
            int i14 = i12 + i13;
            int i15 = i12 - i13;
            Rect rect = this.f2180i;
            Rect rect2 = this.f2179g;
            rect.set(rect2.left, i14 - i11, rect2.right, i14 + i11);
            Rect rect3 = this.f2183k;
            Rect rect4 = this.f2179g;
            rect3.set(rect4.left, i15 - i11, rect4.right, i15 + i11);
        }
    }

    private int g(int i11) {
        return (int) (Math.sin(Math.toRadians(i11)) * ((double) this.f2181i1));
    }

    private void h() {
        this.A = 0;
        this.f2214z = 0;
        if (this.f2184m4) {
            this.f2214z = (int) this.f2172b.measureText(String.valueOf(this.f2198s.get(0)));
        } else if (i(this.f2213y2)) {
            this.f2214z = (int) this.f2172b.measureText(String.valueOf(this.f2198s.get(this.f2213y2)));
        } else if (TextUtils.isEmpty(this.f2202v)) {
            Iterator it = this.f2198s.iterator();
            while (it.hasNext()) {
                this.f2214z = Math.max(this.f2214z, (int) this.f2172b.measureText(String.valueOf(it.next())));
            }
        } else {
            this.f2214z = (int) this.f2172b.measureText(this.f2202v);
        }
        Paint.FontMetrics fontMetrics = this.f2172b.getFontMetrics();
        this.A = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    private boolean i(int i11) {
        return i11 >= 0 && i11 < this.f2198s.size();
    }

    private int j(int i11, int i12, int i13) {
        return i11 == 1073741824 ? i12 : i11 == Integer.MIN_VALUE ? Math.min(i13, i12) : i13;
    }

    private void k() {
        int i11 = this.W;
        if (i11 == 1) {
            this.f2172b.setTextAlign(Paint.Align.LEFT);
        } else if (i11 != 2) {
            this.f2172b.setTextAlign(Paint.Align.CENTER);
        } else {
            this.f2172b.setTextAlign(Paint.Align.RIGHT);
        }
    }

    private void l() {
        int i11 = this.f2207w;
        if (i11 < 2) {
            throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
        }
        if (i11 % 2 == 0) {
            this.f2207w = i11 + 1;
        }
        int i12 = this.f2207w + 2;
        this.f2208x = i12;
        this.f2211y = i12 / 2;
    }

    public int getCurrentItemPosition() {
        return this.f2203v1;
    }

    public int getCurtainColor() {
        return this.P;
    }

    public List getData() {
        return this.f2198s;
    }

    public int getIndicatorColor() {
        return this.M;
    }

    public int getIndicatorSize() {
        return this.L;
    }

    public int getItemAlign() {
        return this.W;
    }

    public int getItemSpace() {
        return this.Q;
    }

    public int getItemTextColor() {
        return this.B;
    }

    public int getItemTextSize() {
        return this.I;
    }

    public String getMaximumWidthText() {
        return this.f2202v;
    }

    public int getMaximumWidthTextPosition() {
        return this.f2213y2;
    }

    public int getSelectedItemPosition() {
        return this.f2190p1;
    }

    public int getSelectedItemTextColor() {
        return this.H;
    }

    public Typeface getTypeface() {
        Paint paint = this.f2172b;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public int getVisibleItemCount() {
        return this.f2207w;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String strValueOf;
        int iG;
        if (this.f2198s.size() == 0) {
            return;
        }
        int i11 = (-this.f2210x2) / this.f2189p0;
        int i12 = this.f2211y;
        int i13 = i11 - i12;
        int i14 = this.f2190p1 + i13;
        int i15 = -i12;
        while (i14 < this.f2190p1 + i13 + this.f2208x) {
            if (this.f2195q4) {
                int size = i14 % this.f2198s.size();
                if (size < 0) {
                    size += this.f2198s.size();
                }
                strValueOf = String.valueOf(this.f2198s.get(size));
            } else {
                strValueOf = i(i14) ? String.valueOf(this.f2198s.get(i14)) : "";
            }
            this.f2172b.setColor(this.B);
            this.f2172b.setStyle(Paint.Style.FILL);
            int i16 = this.f2204v2;
            int i17 = this.f2189p0;
            int i18 = (i15 * i17) + i16 + (this.f2210x2 % i17);
            if (this.f2197r4) {
                int iAbs = i16 - Math.abs(i16 - i18);
                int i19 = this.f2179g.top;
                int i21 = this.f2204v2;
                float f11 = (-(1.0f - (((iAbs - i19) * 1.0f) / (i21 - i19)))) * 90.0f * (i18 > i21 ? 1 : i18 < i21 ? -1 : 0);
                if (f11 < -90.0f) {
                    f11 = -90.0f;
                }
                float f12 = f11 <= 90.0f ? f11 : 90.0f;
                iG = g((int) f12);
                int i22 = this.f2174b2;
                int i23 = this.W;
                if (i23 == 1) {
                    i22 = this.f2179g.left;
                } else if (i23 == 2) {
                    i22 = this.f2179g.right;
                }
                int i24 = this.f2182i2 - iG;
                this.f2188p.save();
                this.f2188p.rotateX(f12);
                this.f2188p.getMatrix(this.f2194q);
                this.f2188p.restore();
                float f13 = -i22;
                float f14 = -i24;
                this.f2194q.preTranslate(f13, f14);
                float f15 = i22;
                float f16 = i24;
                this.f2194q.postTranslate(f15, f16);
                this.f2188p.save();
                this.f2188p.translate(0.0f, 0.0f, b(r2));
                this.f2188p.getMatrix(this.f2196r);
                this.f2188p.restore();
                this.f2196r.preTranslate(f13, f14);
                this.f2196r.postTranslate(f15, f16);
                this.f2194q.postConcat(this.f2196r);
            } else {
                iG = 0;
            }
            if (this.f2193p4) {
                int i25 = this.f2204v2;
                int iAbs2 = (int) ((((i25 - Math.abs(i25 - i18)) * 1.0f) / this.f2204v2) * 255.0f);
                this.f2172b.setAlpha(iAbs2 < 0 ? 0 : iAbs2);
            }
            if (this.f2197r4) {
                i18 = this.f2204v2 - iG;
            }
            if (this.H != -1) {
                canvas.save();
                if (this.f2197r4) {
                    canvas.concat(this.f2194q);
                }
                canvas.clipRect(this.f2186o, Region.Op.DIFFERENCE);
                float f17 = i18;
                canvas.drawText(strValueOf, this.f2191p2, f17, this.f2172b);
                canvas.restore();
                this.f2172b.setColor(this.H);
                canvas.save();
                if (this.f2197r4) {
                    canvas.concat(this.f2194q);
                }
                canvas.clipRect(this.f2186o);
                canvas.drawText(strValueOf, this.f2191p2, f17, this.f2172b);
                canvas.restore();
            } else {
                canvas.save();
                canvas.clipRect(this.f2179g);
                if (this.f2197r4) {
                    canvas.concat(this.f2194q);
                }
                canvas.drawText(strValueOf, this.f2191p2, i18, this.f2172b);
                canvas.restore();
            }
            if (this.f2206v4) {
                canvas.save();
                canvas.clipRect(this.f2179g);
                this.f2172b.setColor(-1166541);
                int i26 = this.f2182i2 + (this.f2189p0 * i15);
                Rect rect = this.f2179g;
                float f18 = i26;
                canvas.drawLine(rect.left, f18, rect.right, f18, this.f2172b);
                this.f2172b.setColor(-13421586);
                this.f2172b.setStyle(Paint.Style.STROKE);
                int i27 = i26 - this.f2173b1;
                Rect rect2 = this.f2179g;
                canvas.drawRect(rect2.left, i27, rect2.right, i27 + this.f2189p0, this.f2172b);
                canvas.restore();
            }
            i14++;
            i15++;
        }
        if (this.f2187o4) {
            this.f2172b.setColor(this.P);
            this.f2172b.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.f2186o, this.f2172b);
        }
        if (this.f2185n4) {
            this.f2172b.setColor(this.M);
            this.f2172b.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.f2180i, this.f2172b);
            canvas.drawRect(this.f2183k, this.f2172b);
        }
        if (this.f2206v4) {
            this.f2172b.setColor(1144254003);
            this.f2172b.setStyle(Paint.Style.FILL);
            canvas.drawRect(0.0f, 0.0f, getPaddingLeft(), getHeight(), this.f2172b);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.f2172b);
            canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, getWidth(), getHeight(), this.f2172b);
            canvas.drawRect(0.0f, getHeight() - getPaddingBottom(), getWidth(), getHeight(), this.f2172b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int i13 = this.f2214z;
        int i14 = this.A;
        int i15 = this.f2207w;
        int i16 = (i14 * i15) + (this.Q * (i15 - 1));
        if (this.f2197r4) {
            i16 = (int) (((double) (i16 * 2)) / 3.141592653589793d);
        }
        if (this.f2206v4) {
            Log.i(f2170w4, "Wheel's content size is (" + i13 + SSLClient.COLON + i16 + ")");
        }
        int paddingLeft = i13 + getPaddingLeft() + getPaddingRight();
        int paddingTop = i16 + getPaddingTop() + getPaddingBottom();
        if (this.f2206v4) {
            Log.i(f2170w4, "Wheel's size is (" + paddingLeft + SSLClient.COLON + paddingTop + ")");
        }
        setMeasuredDimension(j(mode, size, paddingLeft), j(mode2, size2, paddingTop));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f2179g.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.f2206v4) {
            Log.i(f2170w4, "Wheel's drawn rect size is (" + this.f2179g.width() + SSLClient.COLON + this.f2179g.height() + ") and location is (" + this.f2179g.left + SSLClient.COLON + this.f2179g.top + ")");
        }
        this.f2174b2 = this.f2179g.centerX();
        this.f2182i2 = this.f2179g.centerY();
        d();
        this.f2181i1 = this.f2179g.height() / 2;
        int iHeight = this.f2179g.height() / this.f2207w;
        this.f2189p0 = iHeight;
        this.f2173b1 = iHeight / 2;
        e();
        f();
        a();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2177e = true;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker = this.f2176d;
            if (velocityTracker == null) {
                this.f2176d = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.f2176d.addMovement(motionEvent);
            if (!this.f2175c.isFinished()) {
                this.f2175c.abortAnimation();
                this.f2200t4 = true;
            }
            int y11 = (int) motionEvent.getY();
            this.V2 = y11;
            this.f2192p3 = y11;
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (!this.f2199s4 || this.f2200t4) {
                this.f2176d.addMovement(motionEvent);
                this.f2176d.computeCurrentVelocity(1000, this.V1);
                this.f2200t4 = false;
                int yVelocity = (int) this.f2176d.getYVelocity();
                if (Math.abs(yVelocity) > this.M1) {
                    this.f2175c.fling(0, this.f2210x2, 0, yVelocity, 0, 0, this.f2209x1, this.f2212y1);
                    Scroller scroller = this.f2175c;
                    scroller.setFinalY(scroller.getFinalY() + c(this.f2175c.getFinalY() % this.f2189p0));
                } else {
                    Scroller scroller2 = this.f2175c;
                    int i11 = this.f2210x2;
                    scroller2.startScroll(0, i11, 0, c(i11 % this.f2189p0));
                }
                if (!this.f2195q4) {
                    int finalY = this.f2175c.getFinalY();
                    int i12 = this.f2212y1;
                    if (finalY > i12) {
                        this.f2175c.setFinalY(i12);
                    } else {
                        int finalY2 = this.f2175c.getFinalY();
                        int i13 = this.f2209x1;
                        if (finalY2 < i13) {
                            this.f2175c.setFinalY(i13);
                        }
                    }
                }
                this.f2171a.post(this);
                VelocityTracker velocityTracker2 = this.f2176d;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f2176d = null;
                }
            }
        } else if (action != 2) {
            if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker3 = this.f2176d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f2176d = null;
                }
            }
        } else if (Math.abs(this.f2192p3 - motionEvent.getY()) < this.f2205v3) {
            this.f2199s4 = true;
        } else {
            this.f2199s4 = false;
            this.f2176d.addMovement(motionEvent);
            float y12 = motionEvent.getY() - this.V2;
            if (Math.abs(y12) >= 1.0f) {
                this.f2210x2 = (int) (this.f2210x2 + y12);
                this.V2 = (int) motionEvent.getY();
                invalidate();
            }
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f2198s;
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f2175c.isFinished() && !this.f2200t4) {
            int i11 = this.f2189p0;
            if (i11 == 0) {
                return;
            }
            int size = (((-this.f2210x2) / i11) + this.f2190p1) % this.f2198s.size();
            if (size < 0) {
                size += this.f2198s.size();
            }
            if (this.f2206v4) {
                Log.i(f2170w4, size + SSLClient.COLON + this.f2198s.get(size) + SSLClient.COLON + this.f2210x2);
            }
            this.f2203v1 = size;
            a aVar = this.f2178f;
            if (aVar != null && this.f2177e) {
                aVar.a(this, this.f2198s.get(size), size);
            }
        }
        if (this.f2175c.computeScrollOffset()) {
            this.f2210x2 = this.f2175c.getCurrY();
            postInvalidate();
            this.f2171a.postDelayed(this, 16L);
        }
    }

    public void setAtmospheric(boolean z11) {
        this.f2193p4 = z11;
        invalidate();
    }

    public void setCurtain(boolean z11) {
        this.f2187o4 = z11;
        a();
        invalidate();
    }

    public void setCurtainColor(int i11) {
        this.P = i11;
        invalidate();
    }

    public void setCurved(boolean z11) {
        this.f2197r4 = z11;
        requestLayout();
        invalidate();
    }

    public void setCyclic(boolean z11) {
        this.f2195q4 = z11;
        e();
        invalidate();
    }

    public void setData(List list) {
        if (list == null) {
            throw new NullPointerException("WheelPicker's data can not be null!");
        }
        this.f2198s = list;
        if (this.f2190p1 > list.size() - 1 || this.f2203v1 > list.size() - 1) {
            int size = list.size() - 1;
            this.f2203v1 = size;
            this.f2190p1 = size;
        } else {
            this.f2190p1 = this.f2203v1;
        }
        this.f2210x2 = 0;
        h();
        e();
        requestLayout();
        invalidate();
    }

    public void setDebug(boolean z11) {
        this.f2206v4 = z11;
    }

    public void setIndicator(boolean z11) {
        this.f2185n4 = z11;
        f();
        invalidate();
    }

    public void setIndicatorColor(int i11) {
        this.M = i11;
        invalidate();
    }

    public void setIndicatorSize(int i11) {
        this.L = i11;
        f();
        invalidate();
    }

    public void setItemAlign(int i11) {
        this.W = i11;
        k();
        d();
        invalidate();
    }

    public void setItemSpace(int i11) {
        this.Q = i11;
        requestLayout();
        invalidate();
    }

    public void setItemTextColor(int i11) {
        this.B = i11;
        invalidate();
    }

    public void setItemTextSize(int i11) {
        this.I = i11;
        this.f2172b.setTextSize(i11);
        h();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthText(String str) {
        if (str == null) {
            throw new NullPointerException("Maximum width text can not be null!");
        }
        this.f2202v = str;
        h();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthTextPosition(int i11) {
        if (i(i11)) {
            this.f2213y2 = i11;
            h();
            requestLayout();
            invalidate();
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Maximum width text Position must in [0, " + this.f2198s.size() + "), but current is " + i11);
    }

    public void setOnItemSelectedListener(a aVar) {
        this.f2178f = aVar;
    }

    public void setSameWidth(boolean z11) {
        this.f2184m4 = z11;
        h();
        requestLayout();
        invalidate();
    }

    public void setSelectedItemPosition(int i11) {
        setSelectedItemPosition(i11, true);
    }

    public void setSelectedItemTextColor(int i11) {
        this.H = i11;
        a();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.f2172b;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        h();
        requestLayout();
        invalidate();
    }

    public void setVisibleItemCount(int i11) {
        this.f2207w = i11;
        l();
        requestLayout();
    }

    public WheelPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2171a = new Handler();
        this.M1 = 50;
        this.V1 = 8000;
        this.f2205v3 = 8;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.WheelPicker);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(e.WheelPicker_wheel_data, 0);
        this.f2198s = Arrays.asList(getResources().getStringArray(resourceId == 0 ? d.a.WheelArrayDefault : resourceId));
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(e.WheelPicker_wheel_item_text_size, getResources().getDimensionPixelSize(d.b.WheelItemTextSize));
        this.f2207w = typedArrayObtainStyledAttributes.getInt(e.WheelPicker_wheel_visible_item_count, 7);
        this.f2190p1 = typedArrayObtainStyledAttributes.getInt(e.WheelPicker_wheel_selected_item_position, 0);
        this.f2184m4 = typedArrayObtainStyledAttributes.getBoolean(e.WheelPicker_wheel_same_width, false);
        this.f2213y2 = typedArrayObtainStyledAttributes.getInt(e.WheelPicker_wheel_maximum_width_text_position, -1);
        this.f2202v = typedArrayObtainStyledAttributes.getString(e.WheelPicker_wheel_maximum_width_text);
        this.H = typedArrayObtainStyledAttributes.getColor(e.WheelPicker_wheel_selected_item_text_color, -1);
        this.B = typedArrayObtainStyledAttributes.getColor(e.WheelPicker_wheel_item_text_color, -7829368);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(e.WheelPicker_wheel_item_space, getResources().getDimensionPixelSize(d.b.WheelItemSpace));
        this.f2195q4 = typedArrayObtainStyledAttributes.getBoolean(e.WheelPicker_wheel_cyclic, false);
        this.f2185n4 = typedArrayObtainStyledAttributes.getBoolean(e.WheelPicker_wheel_indicator, false);
        this.M = typedArrayObtainStyledAttributes.getColor(e.WheelPicker_wheel_indicator_color, -1166541);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(e.WheelPicker_wheel_indicator_size, getResources().getDimensionPixelSize(d.b.WheelIndicatorSize));
        this.f2187o4 = typedArrayObtainStyledAttributes.getBoolean(e.WheelPicker_wheel_curtain, false);
        this.P = typedArrayObtainStyledAttributes.getColor(e.WheelPicker_wheel_curtain_color, -1996488705);
        this.f2193p4 = typedArrayObtainStyledAttributes.getBoolean(e.WheelPicker_wheel_atmospheric, false);
        this.f2197r4 = typedArrayObtainStyledAttributes.getBoolean(e.WheelPicker_wheel_curved, false);
        this.W = typedArrayObtainStyledAttributes.getInt(e.WheelPicker_wheel_item_align, 0);
        this.f2201u4 = typedArrayObtainStyledAttributes.getString(e.WheelPicker_wheel_font_path);
        typedArrayObtainStyledAttributes.recycle();
        l();
        Paint paint = new Paint(69);
        this.f2172b = paint;
        paint.setTextSize(this.I);
        if (this.f2201u4 != null) {
            setTypeface(Typeface.createFromAsset(context.getAssets(), this.f2201u4));
        }
        k();
        h();
        this.f2175c = new Scroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.M1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.V1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2205v3 = viewConfiguration.getScaledTouchSlop();
        this.f2179g = new Rect();
        this.f2180i = new Rect();
        this.f2183k = new Rect();
        this.f2186o = new Rect();
        this.f2188p = new Camera();
        this.f2194q = new Matrix();
        this.f2196r = new Matrix();
    }

    public void setSelectedItemPosition(int i11, boolean z11) {
        this.f2177e = false;
        if (!z11 || !this.f2175c.isFinished()) {
            if (!this.f2175c.isFinished()) {
                this.f2175c.abortAnimation();
            }
            int iMax = Math.max(Math.min(i11, this.f2198s.size() - 1), 0);
            this.f2190p1 = iMax;
            this.f2203v1 = iMax;
            this.f2210x2 = 0;
            e();
            requestLayout();
            invalidate();
            return;
        }
        int size = getData().size();
        int i12 = i11 - this.f2203v1;
        if (i12 == 0) {
            return;
        }
        if (this.f2195q4 && Math.abs(i12) > size / 2) {
            if (i12 > 0) {
                size = -size;
            }
            i12 += size;
        }
        Scroller scroller = this.f2175c;
        scroller.startScroll(0, scroller.getCurrY(), 0, (-i12) * this.f2189p0);
        this.f2171a.post(this);
    }

    public void setOnWheelChangeListener(b bVar) {
    }
}
