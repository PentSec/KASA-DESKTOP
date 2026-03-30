package com.tplink.libtpcontrols.wheelpickerview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tplink.libtpcontrols.n;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class LoopView extends View {
    private static final int V1 = (int) (Resources.getSystem().getDisplayMetrics().density * 15.0f);
    int A;
    int B;
    private int H;
    int I;
    int L;
    int M;
    private int M1;
    String[] P;
    int Q;
    int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f69520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f69521b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    int f69522b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Handler f69523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private GestureDetector f69524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ScheduledExecutorService f69525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScheduledFuture<?> f69526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f69527g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f69528i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f69529i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f69530k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    List<String> f69531o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f69532p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f69533p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f69534p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f69535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f69536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f69537s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f69538v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    long f69539v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f69540w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f69541x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Rect f69542x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f69543y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f69544y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f69545z;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public LoopView(Context context) {
        super(context);
        this.f69520a = 1.05f;
        this.f69525e = Executors.newSingleThreadScheduledExecutor();
        this.f69529i1 = 0;
        this.f69539v1 = 0L;
        this.f69542x1 = new Rect();
        c(context, null);
    }

    private int b(String str, Paint paint, Rect rect) {
        paint.getTextBounds(str, 0, str.length(), rect);
        int iWidth = (int) (rect.width() * this.f69520a);
        int i11 = this.W;
        int i12 = this.f69544y1;
        return (((i11 - i12) - iWidth) / 2) + i12;
    }

    private void c(Context context, AttributeSet attributeSet) {
        this.f69521b = context;
        this.f69523c = new c(this);
        GestureDetector gestureDetector = new GestureDetector(context, new b(this));
        this.f69524d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.androidWheelView);
        this.f69532p = typedArrayObtainStyledAttributes.getInteger(n.androidWheelView_awv_textsize, V1);
        this.f69532p = (int) (Resources.getSystem().getDisplayMetrics().density * this.f69532p);
        this.f69540w = typedArrayObtainStyledAttributes.getFloat(n.androidWheelView_awv_lineSpace, 2.0f);
        this.f69537s = typedArrayObtainStyledAttributes.getInteger(n.androidWheelView_awv_centerTextColor, -13553359);
        this.f69536r = typedArrayObtainStyledAttributes.getInteger(n.androidWheelView_awv_outerTextColor, -5263441);
        this.f69538v = typedArrayObtainStyledAttributes.getInteger(n.androidWheelView_awv_dividerTextColor, -3815995);
        int integer = typedArrayObtainStyledAttributes.getInteger(n.androidWheelView_awv_itemsVisibleCount, 9);
        this.M = integer;
        if (integer % 2 == 0) {
            this.M = 9;
        }
        this.f69541x = typedArrayObtainStyledAttributes.getBoolean(n.androidWheelView_awv_isLoop, true);
        typedArrayObtainStyledAttributes.recycle();
        this.P = new String[this.M];
        this.A = 0;
        this.B = -1;
        d();
    }

    private void d() {
        Paint paint = new Paint();
        this.f69527g = paint;
        paint.setColor(this.f69536r);
        this.f69527g.setAntiAlias(true);
        this.f69527g.setTypeface(Typeface.MONOSPACE);
        this.f69527g.setTextSize(this.f69532p);
        Paint paint2 = new Paint();
        this.f69528i = paint2;
        paint2.setColor(this.f69537s);
        this.f69528i.setAntiAlias(true);
        this.f69528i.setTextScaleX(this.f69520a);
        this.f69528i.setTypeface(Typeface.MONOSPACE);
        this.f69528i.setTextSize(this.f69532p);
        Paint paint3 = new Paint();
        this.f69530k = paint3;
        paint3.setColor(this.f69538v);
        this.f69530k.setAntiAlias(true);
    }

    private void f() {
        if (this.f69531o == null) {
            return;
        }
        this.W = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.Q = measuredHeight;
        if (this.W == 0 || measuredHeight == 0) {
            return;
        }
        this.f69544y1 = getPaddingLeft();
        int paddingRight = getPaddingRight();
        this.M1 = paddingRight;
        this.W -= paddingRight;
        this.f69528i.getTextBounds("星期", 0, 2, this.f69542x1);
        this.f69542x1.height();
        int i11 = this.Q;
        int i12 = (int) ((((double) i11) * 3.141592653589793d) / 2.0d);
        this.f69533p0 = i12;
        float f11 = this.f69540w;
        int i13 = (int) (i12 / ((this.M - 1) * f11));
        this.f69535q = i13;
        this.f69522b1 = i11 / 2;
        this.f69543y = (int) ((i11 - (i13 * f11)) / 2.0f);
        this.f69545z = (int) ((i11 + (f11 * i13)) / 2.0f);
        if (this.B == -1) {
            if (this.f69541x) {
                this.B = (this.f69531o.size() + 1) / 2;
            } else {
                this.B = 0;
            }
        }
        this.I = this.B;
    }

    public void a() {
        ScheduledFuture<?> scheduledFuture = this.f69526f;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f69526f.cancel(true);
        this.f69526f = null;
    }

    protected final void g(float f11) {
        a();
        this.f69526f = this.f69525e.scheduleWithFixedDelay(new a(this, f11), 0L, 10, TimeUnit.MILLISECONDS);
    }

    public final int getSelectedItem() {
        return this.H;
    }

    void h(ACTION action) {
        a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f11 = this.f69540w * this.f69535q;
            int i11 = (int) (((this.A % f11) + f11) % f11);
            this.f69529i1 = i11;
            if (i11 > f11 / 2.0f) {
                this.f69529i1 = (int) (f11 - i11);
            } else {
                this.f69529i1 = -i11;
            }
        }
        this.f69526f = this.f69525e.scheduleWithFixedDelay(new d(this, this.f69529i1), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        List<String> list = this.f69531o;
        if (list == null) {
            return;
        }
        int i11 = (int) (this.A / (this.f69540w * this.f69535q));
        this.L = i11;
        int size = this.B + (i11 % list.size());
        this.I = size;
        if (this.f69541x) {
            if (size < 0) {
                this.I = this.f69531o.size() + this.I;
            }
            if (this.I > this.f69531o.size() - 1) {
                this.I -= this.f69531o.size();
            }
        } else {
            if (size < 0) {
                this.I = 0;
            }
            if (this.I > this.f69531o.size() - 1) {
                this.I = this.f69531o.size() - 1;
            }
        }
        int i12 = (int) (this.A % (this.f69540w * this.f69535q));
        int i13 = 0;
        while (true) {
            int i14 = this.M;
            if (i13 >= i14) {
                break;
            }
            int size2 = this.I - ((i14 / 2) - i13);
            if (this.f69541x) {
                while (size2 < 0) {
                    size2 += this.f69531o.size();
                }
                while (size2 > this.f69531o.size() - 1) {
                    size2 -= this.f69531o.size();
                }
                this.P[i13] = this.f69531o.get(size2);
            } else if (size2 < 0) {
                this.P[i13] = "";
            } else if (size2 > this.f69531o.size() - 1) {
                this.P[i13] = "";
            } else {
                this.P[i13] = this.f69531o.get(size2);
            }
            i13++;
        }
        float f11 = this.f69544y1;
        int i15 = this.f69543y;
        canvas.drawLine(f11, i15, this.W, i15, this.f69530k);
        float f12 = this.f69544y1;
        int i16 = this.f69545z;
        canvas.drawLine(f12, i16, this.W, i16, this.f69530k);
        for (int i17 = 0; i17 < this.M; i17++) {
            canvas.save();
            float f13 = this.f69535q * this.f69540w;
            double d11 = (((double) ((i17 * f13) - i12)) * 3.141592653589793d) / ((double) this.f69533p0);
            if (d11 >= 3.141592653589793d || d11 <= 0.0d) {
                canvas.restore();
            } else {
                int iCos = (int) ((((double) this.f69522b1) - (Math.cos(d11) * ((double) this.f69522b1))) - ((Math.sin(d11) * ((double) this.f69535q)) / 2.0d));
                canvas.translate(0.0f, iCos);
                canvas.scale(1.0f, (float) Math.sin(d11));
                int i18 = this.f69543y;
                if (iCos > i18 || this.f69535q + iCos < i18) {
                    int i19 = this.f69545z;
                    if (iCos <= i19 && this.f69535q + iCos >= i19) {
                        canvas.save();
                        canvas.clipRect(0, 0, this.W, this.f69545z - iCos);
                        canvas.drawText(this.P[i17], b(r4, this.f69528i, this.f69542x1), this.f69535q, this.f69528i);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect(0, this.f69545z - iCos, this.W, (int) f13);
                        canvas.drawText(this.P[i17], b(r3, this.f69527g, this.f69542x1), this.f69535q, this.f69527g);
                        canvas.restore();
                    } else if (iCos < i18 || this.f69535q + iCos > i19) {
                        canvas.clipRect(0, 0, this.W, (int) f13);
                        canvas.drawText(this.P[i17], b(r3, this.f69527g, this.f69542x1), this.f69535q, this.f69527g);
                    } else {
                        canvas.clipRect(0, 0, this.W, (int) f13);
                        canvas.drawText(this.P[i17], b(r3, this.f69528i, this.f69542x1), this.f69535q, this.f69528i);
                        this.H = this.f69531o.indexOf(this.P[i17]);
                    }
                } else {
                    canvas.save();
                    canvas.clipRect(0, 0, this.W, this.f69543y - iCos);
                    canvas.drawText(this.P[i17], b(r4, this.f69527g, this.f69542x1), this.f69535q, this.f69527g);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0, this.f69543y - iCos, this.W, (int) f13);
                    canvas.drawText(this.P[i17], b(r3, this.f69528i, this.f69542x1), this.f69535q, this.f69528i);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.f69524d.onTouchEvent(motionEvent);
        float f11 = this.f69540w * this.f69535q;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f69539v1 = System.currentTimeMillis();
            a();
            this.f69534p1 = motionEvent.getRawY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action != 2) {
            if (!zOnTouchEvent) {
                float y11 = motionEvent.getY();
                int i11 = this.f69522b1;
                int iAcos = (int) (((Math.acos((i11 - y11) / i11) * ((double) this.f69522b1)) + ((double) (f11 / 2.0f))) / ((double) f11));
                this.f69529i1 = (int) (((iAcos - (this.M / 2)) * f11) - (((this.A % f11) + f11) % f11));
                if (System.currentTimeMillis() - this.f69539v1 > 120) {
                    h(ACTION.DAGGLE);
                } else {
                    h(ACTION.CLICK);
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            float rawY = this.f69534p1 - motionEvent.getRawY();
            this.f69534p1 = motionEvent.getRawY();
            this.A = (int) (this.A + rawY);
            if (!this.f69541x) {
                float f12 = (-this.B) * f11;
                float size = ((this.f69531o.size() - 1) - this.B) * f11;
                int i12 = this.A;
                if (i12 < f12) {
                    this.A = (int) f12;
                } else if (i12 > size) {
                    this.A = (int) size;
                }
            }
        }
        invalidate();
        return true;
    }

    public void setCenterTextColor(int i11) {
        this.f69537s = i11;
        this.f69528i.setColor(i11);
    }

    public void setCurrentPosition(int i11) {
        if (i11 < 0 || i11 >= this.f69531o.size() || i11 == this.H) {
            return;
        }
        this.B = i11;
        this.A = 0;
        this.f69529i1 = 0;
        invalidate();
    }

    public void setDividerColor(int i11) {
        this.f69538v = i11;
        this.f69530k.setColor(i11);
    }

    public final void setInitPosition(int i11) {
        if (i11 < 0) {
            this.B = 0;
            return;
        }
        List<String> list = this.f69531o;
        if (list == null || list.size() <= i11) {
            return;
        }
        this.B = i11;
    }

    public final void setItems(List<String> list) {
        this.f69531o = list;
        f();
        invalidate();
    }

    public void setItemsVisibleCount(int i11) {
        if (i11 % 2 == 0 || i11 == this.M) {
            return;
        }
        this.M = i11;
        this.P = new String[i11];
    }

    public void setLineSpacingMultiplier(float f11) {
        if (f11 > 1.0f) {
            this.f69540w = f11;
        }
    }

    public void setNotLoop() {
        this.f69541x = false;
    }

    public void setOuterTextColor(int i11) {
        this.f69536r = i11;
        this.f69527g.setColor(i11);
    }

    @Override // android.view.View
    public void setScaleX(float f11) {
        this.f69520a = f11;
    }

    public final void setTextSize(float f11) {
        if (f11 > 0.0f) {
            int i11 = (int) (this.f69521b.getResources().getDisplayMetrics().density * f11);
            this.f69532p = i11;
            this.f69527g.setTextSize(i11);
            this.f69528i.setTextSize(this.f69532p);
        }
    }

    public LoopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69520a = 1.05f;
        this.f69525e = Executors.newSingleThreadScheduledExecutor();
        this.f69529i1 = 0;
        this.f69539v1 = 0L;
        this.f69542x1 = new Rect();
        c(context, attributeSet);
    }

    public LoopView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69520a = 1.05f;
        this.f69525e = Executors.newSingleThreadScheduledExecutor();
        this.f69529i1 = 0;
        this.f69539v1 = 0L;
        this.f69542x1 = new Rect();
        c(context, attributeSet);
    }

    public final void setListener(n60.a aVar) {
    }

    protected final void e() {
    }
}
