package com.tplink.iot.view.ipcamera.setting;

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
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.tplink.kasa_android.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class WheelPicker extends View implements Runnable {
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
    private final Handler f53720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f53721b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f53722b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private int f53723b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Scroller f53724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f53725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f53726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f53727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f53728g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f53729i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f53730i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f53731i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f53732k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f53733m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f53734n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Camera f53735o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f53736o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Matrix f53737p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f53738p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f53739p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f53740p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private int f53741p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f53742p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Matrix f53743q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f53744q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f53745r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f53746r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f53747s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean f53748s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private boolean f53749t4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f53750v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f53751v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f53752v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f53753v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f53754w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f53755x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f53756x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f53757x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f53758y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f53759y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f53760y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f53761z;

    public interface a {
        void a(WheelPicker wheelPicker, Object obj, int i11);
    }

    public interface b {
    }

    public WheelPicker(Context context) {
        this(context, null);
    }

    private void a() {
        if (this.f53734n4 || this.B != -1) {
            Rect rect = this.f53732k;
            Rect rect2 = this.f53727f;
            int i11 = rect2.left;
            int i12 = this.f53723b2;
            int i13 = this.f53738p0;
            rect.set(i11, i12 - i13, rect2.right, i12 + i13);
        }
    }

    private int b(int i11) {
        return (int) (((double) this.f53722b1) - (Math.cos(Math.toRadians(i11)) * ((double) this.f53722b1)));
    }

    private int c(int i11) {
        if (Math.abs(i11) > this.f53738p0) {
            return (this.f53752v2 < 0 ? -this.W : this.W) - i11;
        }
        return -i11;
    }

    private void d() {
        int i11 = this.Q;
        if (i11 == 1) {
            this.f53731i2 = this.f53727f.left;
        } else if (i11 != 2) {
            this.f53731i2 = this.V1;
        } else {
            this.f53731i2 = this.f53727f.right;
        }
        this.f53740p2 = (int) (this.f53723b2 - ((this.f53721b.ascent() + this.f53721b.descent()) / 2.0f));
    }

    private void e() {
        int i11 = this.f53730i1;
        int i12 = this.W;
        int i13 = i11 * i12;
        this.f53751v1 = this.f53742p4 ? Integer.MIN_VALUE : ((-i12) * (this.f53745r.size() - 1)) + i13;
        if (this.f53742p4) {
            i13 = Integer.MAX_VALUE;
        }
        this.f53756x1 = i13;
    }

    private void f() {
        if (this.f53733m4) {
            int i11 = this.I / 2;
            int i12 = this.f53723b2;
            int i13 = this.f53738p0;
            int i14 = i12 + i13;
            int i15 = i12 - i13;
            Rect rect = this.f53728g;
            Rect rect2 = this.f53727f;
            rect.set(rect2.left, i14 - i11, rect2.right, i14 + i11);
            Rect rect3 = this.f53729i;
            Rect rect4 = this.f53727f;
            rect3.set(rect4.left, i15 - i11, rect4.right, i15 + i11);
        }
    }

    private int g(int i11) {
        return (int) (Math.sin(Math.toRadians(i11)) * ((double) this.f53722b1));
    }

    private void h() {
        this.f53761z = 0;
        this.f53758y = 0;
        if (this.f53753v3) {
            this.f53758y = (int) this.f53721b.measureText(String.valueOf(this.f53745r.get(0)));
        } else if (i(this.f53757x2)) {
            this.f53758y = (int) this.f53721b.measureText(String.valueOf(this.f53745r.get(this.f53757x2)));
        } else if (TextUtils.isEmpty(this.f53747s)) {
            Iterator it = this.f53745r.iterator();
            while (it.hasNext()) {
                this.f53758y = Math.max(this.f53758y, (int) this.f53721b.measureText(String.valueOf(it.next())));
            }
        } else {
            this.f53758y = (int) this.f53721b.measureText(this.f53747s);
        }
        Paint.FontMetrics fontMetrics = this.f53721b.getFontMetrics();
        this.f53761z = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    private boolean i(int i11) {
        return i11 >= 0 && i11 < this.f53745r.size();
    }

    private int j(int i11, int i12, int i13) {
        return i11 == 1073741824 ? i12 : i11 == Integer.MIN_VALUE ? Math.min(i13, i12) : i13;
    }

    private void k() {
        int i11 = this.Q;
        if (i11 == 1) {
            this.f53721b.setTextAlign(Paint.Align.LEFT);
        } else if (i11 != 2) {
            this.f53721b.setTextAlign(Paint.Align.CENTER);
        } else {
            this.f53721b.setTextAlign(Paint.Align.RIGHT);
        }
    }

    private void l() {
        int i11 = this.f53750v;
        if (i11 < 2) {
            throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
        }
        if (i11 % 2 == 0) {
            this.f53750v = i11 + 1;
        }
        int i12 = this.f53750v + 2;
        this.f53754w = i12;
        this.f53755x = i12 / 2;
    }

    public int getCurrentItemPosition() {
        return this.f53739p1;
    }

    public int getCurtainColor() {
        return this.M;
    }

    public List getData() {
        return this.f53745r;
    }

    public int getIndicatorColor() {
        return this.L;
    }

    public int getIndicatorSize() {
        return this.I;
    }

    public int getItemAlign() {
        return this.Q;
    }

    public int getItemSpace() {
        return this.P;
    }

    public int getItemTextColor() {
        return this.A;
    }

    public int getItemTextSize() {
        return this.H;
    }

    public String getMaximumWidthText() {
        return this.f53747s;
    }

    public int getMaximumWidthTextPosition() {
        return this.f53757x2;
    }

    public int getSelectedItemPosition() {
        return this.f53730i1;
    }

    public int getSelectedItemTextColor() {
        return this.B;
    }

    public Typeface getTypeface() {
        Paint paint = this.f53721b;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public int getVisibleItemCount() {
        return this.f53750v;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String strValueOf;
        int iG;
        int i11 = (-this.f53752v2) / this.W;
        int i12 = this.f53755x;
        int i13 = i11 - i12;
        int i14 = this.f53730i1 + i13;
        int i15 = -i12;
        while (i14 < this.f53730i1 + i13 + this.f53754w) {
            if (this.f53742p4) {
                int size = i14 % this.f53745r.size();
                if (size < 0) {
                    size += this.f53745r.size();
                }
                strValueOf = String.valueOf(this.f53745r.get(size));
            } else {
                strValueOf = i(i14) ? String.valueOf(this.f53745r.get(i14)) : "";
            }
            this.f53721b.setColor(this.A);
            this.f53721b.setStyle(Paint.Style.FILL);
            int i16 = this.f53740p2;
            int i17 = this.W;
            int i18 = (i15 * i17) + i16 + (this.f53752v2 % i17);
            if (this.f53744q4) {
                int iAbs = i16 - Math.abs(i16 - i18);
                int i19 = this.f53727f.top;
                int i21 = this.f53740p2;
                float f11 = (-(1.0f - (((iAbs - i19) * 1.0f) / (i21 - i19)))) * 90.0f * (i18 > i21 ? 1 : i18 < i21 ? -1 : 0);
                if (f11 < -90.0f) {
                    f11 = -90.0f;
                }
                float f12 = f11 <= 90.0f ? f11 : 90.0f;
                iG = g((int) f12);
                int i22 = this.V1;
                int i23 = this.Q;
                if (i23 == 1) {
                    i22 = this.f53727f.left;
                } else if (i23 == 2) {
                    i22 = this.f53727f.right;
                }
                int i24 = this.f53723b2 - iG;
                this.f53735o.save();
                this.f53735o.rotateX(f12);
                this.f53735o.getMatrix(this.f53737p);
                this.f53735o.restore();
                float f13 = -i22;
                float f14 = -i24;
                this.f53737p.preTranslate(f13, f14);
                float f15 = i22;
                float f16 = i24;
                this.f53737p.postTranslate(f15, f16);
                this.f53735o.save();
                this.f53735o.translate(0.0f, 0.0f, b(r2));
                this.f53735o.getMatrix(this.f53743q);
                this.f53735o.restore();
                this.f53743q.preTranslate(f13, f14);
                this.f53743q.postTranslate(f15, f16);
            } else {
                iG = 0;
            }
            if (this.f53736o4) {
                int i25 = this.f53740p2;
                int iAbs2 = (int) ((((i25 - Math.abs(i25 - i18)) * 1.0f) / this.f53740p2) * 255.0f);
                this.f53721b.setAlpha(iAbs2 < 0 ? 0 : iAbs2);
            }
            if (this.f53744q4) {
                i18 = this.f53740p2 - iG;
            }
            if (this.B != -1) {
                canvas.save();
                if (this.f53744q4) {
                    canvas.concat(this.f53743q);
                }
                canvas.clipRect(this.f53732k, Region.Op.DIFFERENCE);
                float f17 = i18;
                canvas.drawText(strValueOf, this.f53731i2, f17, this.f53721b);
                canvas.restore();
                this.f53721b.setColor(this.B);
                canvas.save();
                if (this.f53744q4) {
                    canvas.concat(this.f53743q);
                }
                canvas.clipRect(this.f53732k);
                canvas.drawText(strValueOf, this.f53731i2, f17, this.f53721b);
                canvas.restore();
            } else {
                canvas.save();
                canvas.clipRect(this.f53727f);
                if (this.f53744q4) {
                    canvas.concat(this.f53743q);
                }
                canvas.drawText(strValueOf, this.f53731i2, i18, this.f53721b);
                canvas.restore();
            }
            if (this.f53749t4) {
                canvas.save();
                canvas.clipRect(this.f53727f);
                this.f53721b.setColor(-1166541);
                int i26 = this.f53723b2 + (this.W * i15);
                Rect rect = this.f53727f;
                float f18 = i26;
                canvas.drawLine(rect.left, f18, rect.right, f18, this.f53721b);
                this.f53721b.setColor(-13421586);
                this.f53721b.setStyle(Paint.Style.STROKE);
                int i27 = i26 - this.f53738p0;
                Rect rect2 = this.f53727f;
                canvas.drawRect(rect2.left, i27, rect2.right, i27 + this.W, this.f53721b);
                canvas.restore();
            }
            i14++;
            i15++;
        }
        if (this.f53734n4) {
            this.f53721b.setColor(this.M);
            this.f53721b.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.f53732k, this.f53721b);
        }
        if (this.f53733m4) {
            this.f53721b.setColor(this.L);
            this.f53721b.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.f53728g, this.f53721b);
            canvas.drawRect(this.f53729i, this.f53721b);
        }
        if (this.f53749t4) {
            this.f53721b.setColor(1144254003);
            this.f53721b.setStyle(Paint.Style.FILL);
            canvas.drawRect(0.0f, 0.0f, getPaddingLeft(), getHeight(), this.f53721b);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.f53721b);
            canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, getWidth(), getHeight(), this.f53721b);
            canvas.drawRect(0.0f, getHeight() - getPaddingBottom(), getWidth(), getHeight(), this.f53721b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int iJ = this.f53758y;
        int i13 = this.f53761z;
        int i14 = this.f53750v;
        int i15 = (i13 * i14) + (this.P * (i14 - 1));
        if (this.f53744q4) {
            i15 = (int) (((double) (i15 * 2)) / 3.141592653589793d);
        }
        if (this.f53749t4) {
            iJ += getPaddingLeft() + getPaddingRight();
        }
        int paddingTop = i15 + getPaddingTop() + getPaddingBottom();
        if (this.f53749t4) {
            iJ = j(mode, size, iJ);
        }
        setMeasuredDimension(iJ, j(mode2, size2, paddingTop));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f53727f.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.f53749t4) {
            this.V1 = this.f53727f.centerX();
        }
        this.f53723b2 = this.f53727f.centerY();
        d();
        this.f53722b1 = this.f53727f.height() / 2;
        int iHeight = this.f53727f.height() / this.f53750v;
        this.W = iHeight;
        this.f53738p0 = iHeight / 2;
        e();
        f();
        a();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker = this.f53725d;
            if (velocityTracker == null) {
                this.f53725d = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.f53725d.addMovement(motionEvent);
            if (!this.f53724c.isFinished()) {
                this.f53724c.abortAnimation();
                Scroller scroller = this.f53724c;
                scroller.setFinalY(scroller.getFinalY() + c(this.f53724c.getFinalY() % this.W));
            }
            int y11 = (int) motionEvent.getY();
            this.f53760y2 = y11;
            this.V2 = y11;
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (!this.f53746r4) {
                this.f53725d.addMovement(motionEvent);
                this.f53725d.computeCurrentVelocity(1000, this.M1);
                this.f53748s4 = false;
                int yVelocity = (int) this.f53725d.getYVelocity();
                if (Math.abs(yVelocity) > this.f53759y1) {
                    this.f53724c.fling(0, this.f53752v2, 0, yVelocity, 0, 0, this.f53751v1, this.f53756x1);
                    Scroller scroller2 = this.f53724c;
                    scroller2.setFinalY(scroller2.getFinalY() + c(this.f53724c.getFinalY() % this.W));
                } else {
                    Scroller scroller3 = this.f53724c;
                    int i11 = this.f53752v2;
                    scroller3.startScroll(0, i11, 0, c(i11 % this.W));
                    Scroller scroller4 = this.f53724c;
                    scroller4.setFinalY(scroller4.getFinalY() + c(this.f53724c.getFinalY() % this.W));
                }
                if (!this.f53742p4) {
                    int finalY = this.f53724c.getFinalY();
                    int i12 = this.f53756x1;
                    if (finalY > i12) {
                        this.f53724c.setFinalY(i12);
                    } else {
                        int finalY2 = this.f53724c.getFinalY();
                        int i13 = this.f53751v1;
                        if (finalY2 < i13) {
                            this.f53724c.setFinalY(i13);
                        }
                    }
                }
                this.f53720a.post(this);
                VelocityTracker velocityTracker2 = this.f53725d;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f53725d = null;
                }
            }
        } else if (action != 2) {
            if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker3 = this.f53725d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f53725d = null;
                }
            }
        } else if (Math.abs(this.V2 - motionEvent.getY()) < this.f53741p3) {
            this.f53746r4 = true;
        } else {
            this.f53746r4 = false;
            this.f53725d.addMovement(motionEvent);
            float y12 = motionEvent.getY() - this.f53760y2;
            if (Math.abs(y12) >= 1.0f) {
                this.f53752v2 = (int) (this.f53752v2 + y12);
                this.f53760y2 = (int) motionEvent.getY();
                invalidate();
            }
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f53745r;
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f53724c.isFinished() && !this.f53748s4) {
            int i11 = this.W;
            if (i11 == 0) {
                return;
            }
            int size = (((-this.f53752v2) / i11) + this.f53730i1) % this.f53745r.size();
            if (size < 0) {
                size += this.f53745r.size();
            }
            if (this.f53749t4) {
                this.f53739p1 = size;
            }
            a aVar = this.f53726e;
            if (aVar != null) {
                aVar.a(this, this.f53745r.get(size), size);
            }
        }
        if (this.f53724c.computeScrollOffset()) {
            this.f53752v2 = this.f53724c.getCurrY();
            postInvalidate();
            this.f53720a.postDelayed(this, 16L);
        }
    }

    public void setAtmospheric(boolean z11) {
        this.f53736o4 = z11;
        invalidate();
    }

    public void setCurtain(boolean z11) {
        this.f53734n4 = z11;
        a();
        invalidate();
    }

    public void setCurtainColor(int i11) {
        this.M = i11;
        invalidate();
    }

    public void setCurved(boolean z11) {
        this.f53744q4 = z11;
        requestLayout();
        invalidate();
    }

    public void setCyclic(boolean z11) {
        this.f53742p4 = z11;
        e();
        invalidate();
    }

    public void setData(List list) {
        if (list == null) {
            throw new NullPointerException("WheelPicker's data can not be null!");
        }
        this.f53745r = list;
        if (this.f53730i1 > list.size() - 1 || this.f53739p1 > list.size() - 1) {
            int size = list.size() - 1;
            this.f53739p1 = size;
            this.f53730i1 = size;
        } else {
            this.f53730i1 = this.f53739p1;
        }
        this.f53752v2 = 0;
        h();
        e();
        requestLayout();
        invalidate();
    }

    public void setDebug(boolean z11) {
        this.f53749t4 = z11;
    }

    public void setIndicator(boolean z11) {
        this.f53733m4 = z11;
        f();
        invalidate();
    }

    public void setIndicatorColor(int i11) {
        this.L = i11;
        invalidate();
    }

    public void setIndicatorSize(int i11) {
        this.I = i11;
        f();
        invalidate();
    }

    public void setItemAlign(int i11) {
        this.Q = i11;
        k();
        d();
        invalidate();
    }

    public void setItemSpace(int i11) {
        this.P = i11;
        requestLayout();
        invalidate();
    }

    public void setItemTextColor(int i11) {
        this.A = i11;
        invalidate();
    }

    public void setItemTextSize(int i11) {
        this.H = i11;
        this.f53721b.setTextSize(i11);
        h();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthText(String str) {
        if (str == null) {
            throw new NullPointerException("Maximum width text can not be null!");
        }
        this.f53747s = str;
        h();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthTextPosition(int i11) {
        if (i(i11)) {
            this.f53757x2 = i11;
            h();
            requestLayout();
            invalidate();
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Maximum width text Position must in [0, " + this.f53745r.size() + "), but current is " + i11);
    }

    public void setOnItemSelectedListener(a aVar) {
        this.f53726e = aVar;
    }

    public void setSameWidth(boolean z11) {
        this.f53753v3 = z11;
        h();
        requestLayout();
        invalidate();
    }

    public void setSelectedItemPosition(int i11) {
        int iMax = Math.max(Math.min(i11, this.f53745r.size() - 1), 0);
        this.f53730i1 = iMax;
        this.f53739p1 = iMax;
        this.f53752v2 = 0;
        e();
        requestLayout();
        invalidate();
    }

    public void setSelectedItemTextColor(int i11) {
        this.B = i11;
        a();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.f53721b;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        h();
        requestLayout();
        invalidate();
    }

    public void setVisibleItemCount(int i11) {
        this.f53750v = i11;
        l();
        requestLayout();
    }

    public WheelPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f53720a = new Handler();
        this.f53759y1 = 50;
        this.M1 = 8000;
        this.f53741p3 = 8;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.WheelPicker);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f53745r = Arrays.asList(getResources().getStringArray(resourceId == 0 ? R.array.time_axis_hour_text : resourceId));
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, getResources().getDimensionPixelSize(R.dimen.text_size_16));
        this.f53750v = typedArrayObtainStyledAttributes.getInt(19, 7);
        this.f53730i1 = typedArrayObtainStyledAttributes.getInt(17, 0);
        this.f53753v3 = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.f53757x2 = typedArrayObtainStyledAttributes.getInt(15, -1);
        this.f53747s = typedArrayObtainStyledAttributes.getString(14);
        this.B = typedArrayObtainStyledAttributes.getColor(18, -16742145);
        this.A = typedArrayObtainStyledAttributes.getColor(12, -1979711488);
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, getResources().getDimensionPixelSize(R.dimen.text_size_12));
        this.f53742p4 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f53733m4 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.L = typedArrayObtainStyledAttributes.getColor(8, -16742145);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, getResources().getDimensionPixelSize(R.dimen.common_divide_line_height));
        this.f53734n4 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.M = typedArrayObtainStyledAttributes.getColor(2, -1996488705);
        this.f53736o4 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f53744q4 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.Q = typedArrayObtainStyledAttributes.getInt(10, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(69);
        this.f53721b = paint;
        paint.setTextSize(this.H);
        this.f53724c = new Scroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f53759y1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.M1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f53741p3 = viewConfiguration.getScaledTouchSlop();
        this.f53727f = new Rect();
        this.f53728g = new Rect();
        this.f53729i = new Rect();
        this.f53732k = new Rect();
        this.f53735o = new Camera();
        this.f53737p = new Matrix();
        this.f53743q = new Matrix();
    }

    public void setOnWheelChangeListener(b bVar) {
    }
}
