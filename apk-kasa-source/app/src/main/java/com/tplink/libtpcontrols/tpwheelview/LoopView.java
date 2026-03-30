package com.tplink.libtpcontrols.tpwheelview;

import android.content.Context;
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
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class LoopView extends View {
    int A;
    int B;
    int H;
    float I;
    float L;
    int M;
    int M1;
    int P;
    int Q;
    int V1;
    int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69358b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    int f69359b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    int f69360b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f69362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f69363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f69364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f69365g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f69366i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    int f69367i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    Paint f69368i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<String> f69369k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f69370o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f69371p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f69372p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    int f69373p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    Paint f69374p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ScheduledExecutorService f69375q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ScheduledFuture<?> f69376r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Handler f69377s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private GestureDetector f69378v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    int f69379v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    Paint f69380v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GestureDetector.SimpleOnGestureListener f69381w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f69382x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    int f69383x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    int[] f69384x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f69385y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    int f69386y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f69387z;

    public LoopView(Context context) {
        super(context);
        this.f69357a = "LoopView";
        int i11 = (int) (getResources().getDisplayMetrics().density * 28.0f);
        this.f69358b = i11;
        this.f69361c = 3;
        this.f69362d = -5263441;
        this.f69363e = -13553359;
        this.f69364f = -3815995;
        this.f69365g = 2.0f;
        this.f69366i = -1;
        this.f69375q = Executors.newSingleThreadScheduledExecutor();
        this.f69382x = true;
        this.f69385y = -13553359;
        this.f69387z = -3815995;
        this.A = -5263441;
        this.B = 5;
        this.H = i11;
        this.I = 0.0f;
        this.L = 0.0f;
        this.f69384x2 = null;
        f(context);
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.WheelView);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == n.WheelView_isLoop) {
                this.f69382x = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == n.WheelView_itemCount) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId > 0) {
                    this.B = getResources().getInteger(resourceId);
                } else {
                    int integer = typedArrayObtainStyledAttributes.getInteger(index, 3);
                    this.B = integer;
                    if (integer <= 0) {
                        this.B = 3;
                    }
                }
            } else if (index == n.WheelView_android_textSize) {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId2 > 0) {
                    this.H = getResources().getDimensionPixelSize(resourceId2);
                } else {
                    this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f69358b);
                }
            } else if (index == n.WheelView_lineColor) {
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId3 > 0) {
                    this.A = getResources().getColor(resourceId3);
                } else {
                    this.A = typedArrayObtainStyledAttributes.getColor(index, -5263441);
                }
            } else if (index == n.WheelView_selectedTextColor) {
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId4 > 0) {
                    this.f69385y = getResources().getColor(resourceId4);
                } else {
                    this.f69385y = typedArrayObtainStyledAttributes.getColor(index, -13553359);
                }
            } else if (index == n.WheelView_unselectedTextColor) {
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId5 > 0) {
                    this.f69387z = getResources().getColor(resourceId5);
                } else {
                    this.f69387z = typedArrayObtainStyledAttributes.getColor(index, -3815995);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private int d(int i11, String str) {
        Rect rect = new Rect();
        Paint paint = new Paint();
        paint.setTypeface(Typeface.MONOSPACE);
        paint.setTextSize(i11);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    private void e() {
        ArrayList<String> arrayList = this.f69369k;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        this.f69368i2.setColor(this.f69387z);
        this.f69368i2.setAntiAlias(true);
        this.f69368i2.setTypeface(Typeface.MONOSPACE);
        this.f69368i2.setTextSize(this.H);
        this.f69374p2.setColor(this.f69385y);
        this.f69374p2.setAntiAlias(true);
        this.f69374p2.setTypeface(Typeface.MONOSPACE);
        this.f69374p2.setTextSize(this.H);
        this.f69380v2.setColor(this.A);
        this.f69380v2.setAntiAlias(true);
        h();
        if (this.B > this.f69369k.size()) {
            this.B = this.f69369k.size();
        }
        int i11 = this.B;
        if (i11 % 2 == 0) {
            this.B = i11 + 1;
        }
        int i12 = this.B + 2;
        this.B = i12;
        this.f69384x2 = new int[i12];
        int i13 = (int) (this.f69386y1 * 2.0f * (i12 - 1));
        this.M1 = i13;
        this.f69359b1 = (int) (((double) (i13 * 2)) / 3.141592653589793d);
        this.V1 = (int) (((double) i13) / 3.141592653589793d);
        int size = ((this.f69366i % this.f69369k.size()) + this.f69369k.size()) % this.f69369k.size();
        this.f69366i = size;
        this.f69372p0 = size;
    }

    private void f(Context context) {
        this.M = 0;
        this.f69381w = new b(this);
        this.f69377s = new d(this);
        this.f69371p = context;
        this.f69368i2 = new Paint();
        this.f69374p2 = new Paint();
        this.f69380v2 = new Paint();
        setLayerType(1, null);
        GestureDetector gestureDetector = new GestureDetector(context, this.f69381w);
        this.f69378v = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }

    private void h() {
        Rect rect = new Rect();
        Paint paint = new Paint();
        paint.setTextSize(this.H);
        paint.setTypeface(Typeface.MONOSPACE);
        for (int i11 = 0; i11 < this.f69369k.size(); i11++) {
            String str = this.f69369k.get(i11);
            paint.getTextBounds(str, 0, str.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.f69383x1) {
                this.f69383x1 = iWidth;
            }
            paint.getTextBounds("星期", 0, 2, rect);
            int iHeight = rect.height();
            if (iHeight > this.f69386y1) {
                this.f69386y1 = iHeight;
            }
        }
        this.f69367i1 = this.f69383x1;
    }

    private void j() {
        a();
        this.f69376r = this.f69375q.scheduleWithFixedDelay(new c(this, (int) (this.M % (this.f69386y1 * 2.0f))), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    static void l(LoopView loopView) {
        loopView.j();
    }

    public void a() {
        ScheduledFuture<?> scheduledFuture = this.f69376r;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f69376r.cancel(true);
        this.f69376r = null;
    }

    public final int getSelectedItem() {
        return this.f69370o;
    }

    protected final void k(float f11) {
        a();
        this.f69376r = this.f69375q.scheduleWithFixedDelay(new a(this, f11), 0L, 20, TimeUnit.MILLISECONDS);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        ArrayList<String> arrayList = this.f69369k;
        if (arrayList == null || arrayList.size() == 0) {
            super.onDraw(canvas);
            qb0.a.f("LoopView", "content is empty, you must set content by call function setArrayList before use this control");
            return;
        }
        String[] strArr = new String[this.B];
        float f11 = this.f69386y1 * 2.0f;
        int i11 = this.M;
        int i12 = (int) (i11 % f11);
        int i13 = (int) (i11 / f11);
        this.f69360b2 = i13;
        int size = this.f69366i + (i13 % this.f69369k.size());
        this.f69372p0 = size;
        if (this.f69382x) {
            if (size < 0) {
                this.f69372p0 = this.f69369k.size() + this.f69372p0;
            }
            if (this.f69372p0 > this.f69369k.size() - 1) {
                this.f69372p0 -= this.f69369k.size();
            }
        } else {
            if (size < 0) {
                this.f69372p0 = 0;
            }
            if (this.f69372p0 > this.f69369k.size() - 1) {
                this.f69372p0 = this.f69369k.size() - 1;
            }
        }
        int i14 = 0;
        while (true) {
            int i15 = this.B;
            if (i14 >= i15) {
                break;
            }
            int size2 = this.f69372p0 - ((i15 / 2) - i14);
            if (this.f69382x) {
                if (size2 < 0) {
                    size2 += this.f69369k.size();
                }
                if (size2 > this.f69369k.size() - 1) {
                    size2 -= this.f69369k.size();
                }
                strArr[i14] = this.f69369k.get(size2);
            } else if (size2 < 0) {
                strArr[i14] = "";
            } else if (size2 > this.f69369k.size() - 1) {
                strArr[i14] = "";
            } else {
                strArr[i14] = this.f69369k.get(size2);
            }
            this.f69384x2[i14] = d(this.H, strArr[i14]);
            i14++;
        }
        int i16 = this.P;
        canvas.drawLine(0.0f, i16, this.f69379v1, i16, this.f69380v2);
        int i17 = this.Q;
        canvas.drawLine(0.0f, i17, this.f69379v1, i17, this.f69380v2);
        for (int i18 = 0; i18 < this.B; i18++) {
            canvas.save();
            double d11 = (((double) ((i18 * f11) - i12)) * 3.141592653589793d) / ((double) this.M1);
            float f12 = (float) (90.0d - ((d11 / 3.141592653589793d) * 180.0d));
            if (f12 >= 90.0f || f12 <= -90.0f) {
                canvas.restore();
            } else {
                int iCos = ((int) ((((double) this.V1) - (Math.cos(d11) * ((double) this.V1))) - ((Math.sin(d11) * ((double) this.f69386y1)) / 2.0d))) + (this.W - this.V1);
                canvas.translate(this.f69379v1 / 2.0f, iCos);
                float fSin = (float) ((Math.sin(d11) * 0.6000000238418579d) + 0.4000000059604645d);
                canvas.scale(fSin, fSin);
                float f13 = (float) (((double) this.f69384x2[i18]) / (-2.0d));
                this.f69368i2.setAlpha((int) (Math.sin(d11) * 255.0d * 0.3d));
                int i19 = this.P;
                if (iCos > i19 || this.f69386y1 + iCos < i19) {
                    int i21 = this.Q;
                    if (iCos <= i21 && this.f69386y1 + iCos >= i21) {
                        canvas.save();
                        canvas.clipRect((-r1) / 2.0f, 0.0f, this.f69379v1 / 2.0f, this.Q - iCos);
                        canvas.drawText(strArr[i18], f13, this.f69386y1, this.f69374p2);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect((-r1) / 2.0f, this.Q - iCos, this.f69379v1 / 2.0f, (int) f11);
                        canvas.drawText(strArr[i18], f13, this.f69386y1, this.f69368i2);
                        canvas.restore();
                    } else if (iCos < i19 || this.f69386y1 + iCos > i21) {
                        canvas.clipRect((-r1) / 2.0f, 0.0f, this.f69379v1 / 2.0f, (int) f11);
                        canvas.drawText(strArr[i18], f13, this.f69386y1, this.f69368i2);
                    } else {
                        canvas.clipRect((-r1) / 2.0f, 0.0f, this.f69379v1 / 2.0f, (int) f11);
                        canvas.drawText(strArr[i18], f13, this.f69386y1, this.f69374p2);
                        this.f69370o = this.f69369k.indexOf(strArr[i18]);
                    }
                } else {
                    canvas.save();
                    canvas.clipRect((-r1) / 2.0f, 0.0f, this.f69379v1 / 2.0f, this.P - iCos);
                    canvas.drawText(strArr[i18], f13, this.f69386y1, this.f69368i2);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect((-r1) / 2.0f, this.P - iCos, this.f69379v1 / 2.0f, (int) f11);
                    canvas.drawText(strArr[i18], f13, this.f69386y1, this.f69374p2);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i12) == Integer.MIN_VALUE) {
            this.f69373p1 = this.f69359b1;
        } else {
            this.f69373p1 = Math.max(getMeasuredHeight(), this.f69359b1);
        }
        if (View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            this.f69379v1 = this.f69367i1;
        } else {
            this.f69379v1 = getMeasuredWidth();
        }
        int i13 = this.f69373p1;
        int i14 = this.f69386y1;
        int i15 = (int) ((i13 - (i14 * 2.0f)) / 2.0f);
        this.P = i15;
        int i16 = (int) ((i13 + (i14 * 2.0f)) / 2.0f);
        this.Q = i16;
        this.W = (i15 + i16) / 2;
        setMeasuredDimension(this.f69379v1, i13);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int size;
        int i11;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.I = motionEvent.getRawY();
        } else {
            if (action != 2) {
                if (!this.f69378v.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
                    j();
                }
                return true;
            }
            float rawY = motionEvent.getRawY();
            this.L = rawY;
            float f11 = this.I - rawY;
            this.I = rawY;
            int i12 = (int) (f11 + this.M);
            this.M = i12;
            if (!this.f69382x && i12 < (i11 = ((int) (this.f69366i * this.f69386y1 * 2.0f)) * (-1))) {
                this.M = i11;
            }
        }
        if (!this.f69382x && this.M >= (size = (int) (((this.f69369k.size() - 1) - this.f69366i) * this.f69386y1 * 2.0f))) {
            this.M = size;
        }
        invalidate();
        if (!this.f69378v.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            j();
        }
        return true;
    }

    public final void setContentList(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            qb0.a.f("LoopView", "list can not be null or empty");
            return;
        }
        this.f69369k = arrayList;
        e();
        invalidate();
    }

    public final void setInitPosition(int i11) {
        ArrayList<String> arrayList = this.f69369k;
        if (arrayList == null || arrayList.size() == 0) {
            this.f69366i = i11;
        } else {
            this.f69366i = ((i11 % this.f69369k.size()) + this.f69369k.size()) % this.f69369k.size();
        }
    }

    protected final void b(MotionEvent motionEvent) {
    }

    protected final void i(MotionEvent motionEvent) {
    }

    public final void setListener(j60.a aVar) {
    }

    public void setOnTabListener(j60.b bVar) {
    }

    protected final void g() {
    }

    public LoopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69357a = "LoopView";
        int i11 = (int) (getResources().getDisplayMetrics().density * 28.0f);
        this.f69358b = i11;
        this.f69361c = 3;
        this.f69362d = -5263441;
        this.f69363e = -13553359;
        this.f69364f = -3815995;
        this.f69365g = 2.0f;
        this.f69366i = -1;
        this.f69375q = Executors.newSingleThreadScheduledExecutor();
        this.f69382x = true;
        this.f69385y = -13553359;
        this.f69387z = -3815995;
        this.A = -5263441;
        this.B = 5;
        this.H = i11;
        this.I = 0.0f;
        this.L = 0.0f;
        this.f69384x2 = null;
        c(context, attributeSet);
        f(context);
    }

    public LoopView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69357a = "LoopView";
        int i12 = (int) (getResources().getDisplayMetrics().density * 28.0f);
        this.f69358b = i12;
        this.f69361c = 3;
        this.f69362d = -5263441;
        this.f69363e = -13553359;
        this.f69364f = -3815995;
        this.f69365g = 2.0f;
        this.f69366i = -1;
        this.f69375q = Executors.newSingleThreadScheduledExecutor();
        this.f69382x = true;
        this.f69385y = -13553359;
        this.f69387z = -3815995;
        this.A = -5263441;
        this.B = 5;
        this.H = i12;
        this.I = 0.0f;
        this.L = 0.0f;
        this.f69384x2 = null;
        c(context, attributeSet);
        f(context);
    }
}
