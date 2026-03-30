package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.timedatepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.PlaybackException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class LoopView extends View {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f11754y1 = "LoopView";
    private boolean A;
    private int B;
    private int H;
    private int I;
    private int L;
    private int M;
    private int P;
    private float Q;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f11755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduledFuture<?> f11756b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f11757b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v9.b f11759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GestureDetector f11760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GestureDetector.SimpleOnGestureListener f11762g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f11763i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f11764i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f11765k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f11766o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f11767p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f11768p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f11769p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f11770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11772s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11773v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Typeface f11774v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11775w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f11776x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public Handler f11777x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11778y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f11779z;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1000) {
                LoopView.this.invalidate();
            }
            int i11 = message.what;
            if (i11 == 2000) {
                LoopView.this.u();
                return false;
            }
            if (i11 != 3000) {
                return false;
            }
            LoopView.this.r();
            return false;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f11781a = 2.1474836E9f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f11782b;

        b(float f11) {
            this.f11782b = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11781a == 2.1474836E9f) {
                if (Math.abs(this.f11782b) <= 2000.0f) {
                    this.f11781a = this.f11782b;
                } else if (this.f11782b > 0.0f) {
                    this.f11781a = 2000.0f;
                } else {
                    this.f11781a = -2000.0f;
                }
            }
            Log.i(LoopView.f11754y1, "velocity->" + this.f11781a);
            if (Math.abs(this.f11781a) >= 0.0f && Math.abs(this.f11781a) <= 20.0f) {
                LoopView.this.o();
                LoopView.this.f11777x1.sendEmptyMessage(PlaybackException.ERROR_CODE_IO_UNSPECIFIED);
                return;
            }
            LoopView.this.f11758c -= (int) ((this.f11781a * 10.0f) / 1000.0f);
            if (!LoopView.this.A) {
                float f11 = LoopView.this.f11779z * LoopView.this.f11773v;
                if (LoopView.this.f11758c <= ((int) ((-LoopView.this.L) * f11))) {
                    this.f11781a = 40.0f;
                    LoopView.this.f11758c = (int) ((-r3.L) * f11);
                } else if (LoopView.this.f11758c >= ((int) (((LoopView.this.f11770q.size() - 1) - LoopView.this.L) * f11))) {
                    LoopView.this.f11758c = (int) (((r3.f11770q.size() - 1) - LoopView.this.L) * f11);
                    this.f11781a = -40.0f;
                }
            }
            float f12 = this.f11781a;
            if (f12 < 0.0f) {
                this.f11781a = f12 + 20.0f;
            } else {
                this.f11781a = f12 - 20.0f;
            }
            LoopView.this.f11777x1.sendEmptyMessage(1000);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11784a = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11785b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11786c;

        public c(int i11) {
            this.f11786c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11784a == Integer.MAX_VALUE) {
                if (this.f11786c > LoopView.this.Q / 2.0f) {
                    this.f11784a = (int) (LoopView.this.Q - this.f11786c);
                } else {
                    this.f11784a = -this.f11786c;
                }
            }
            int i11 = this.f11784a;
            int i12 = (int) (i11 * 0.1f);
            this.f11785b = i12;
            if (i12 == 0) {
                if (i11 < 0) {
                    this.f11785b = -1;
                } else {
                    this.f11785b = 1;
                }
            }
            if (Math.abs(i11) <= 0) {
                LoopView.this.o();
                LoopView.this.f11777x1.sendEmptyMessage(3000);
            } else {
                LoopView.this.f11758c += this.f11785b;
                LoopView.this.f11777x1.sendEmptyMessage(1000);
                this.f11784a -= this.f11785b;
            }
        }
    }

    class d extends GestureDetector.SimpleOnGestureListener {
        d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            LoopView.this.o();
            Log.i(LoopView.f11754y1, "LoopViewGestureListener->onDown");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            LoopView.this.v(f12);
            Log.i(LoopView.f11754y1, "LoopViewGestureListener->onFling");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Log.i(LoopView.f11754y1, "LoopViewGestureListener->onScroll");
            LoopView.this.f11758c = (int) (r1.f11758c + f12);
            if (!LoopView.this.A) {
                int i11 = ((int) (LoopView.this.L * LoopView.this.Q)) * (-1);
                if (LoopView.this.f11758c < i11) {
                    LoopView.this.f11758c = i11;
                }
                int size = (int) (((LoopView.this.f11770q.size() - 1) - LoopView.this.L) * LoopView.this.Q);
                if (LoopView.this.f11758c >= size) {
                    LoopView.this.f11758c = size;
                }
            }
            LoopView.this.invalidate();
            return true;
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            v9.b bVar = LoopView.this.f11759d;
            int selectedItem = LoopView.this.getSelectedItem();
            LoopView.this.f11770q.get(selectedItem);
            bVar.M(selectedItem);
        }
    }

    public LoopView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        ScheduledFuture<?> scheduledFuture = this.f11756b;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f11756b.cancel(true);
        this.f11756b = null;
    }

    private void p() {
        if (this.f11770q == null) {
            throw new IllegalArgumentException("data list must not be null!");
        }
        this.f11765k.setColor(this.f11775w);
        this.f11765k.setAntiAlias(true);
        this.f11765k.setTypeface(this.f11774v1);
        this.f11765k.setTextSize(this.f11771r);
        this.f11766o.setColor(this.f11776x);
        this.f11766o.setAntiAlias(true);
        this.f11766o.setTextScaleX(1.05f);
        this.f11766o.setTypeface(this.f11774v1);
        this.f11766o.setTextSize(this.f11771r);
        this.f11767p.setColor(this.f11778y);
        this.f11767p.setAntiAlias(true);
        this.f11767p.setTypeface(this.f11774v1);
        this.f11767p.setTextSize(this.f11771r);
        s();
        int i11 = (int) (this.f11773v * this.f11779z * (this.W - 1));
        this.f11768p0 = (int) (((double) (i11 * 2)) / 3.141592653589793d);
        this.f11764i1 = (int) (((double) i11) / 3.141592653589793d);
        if (this.L == -1) {
            if (this.A) {
                this.L = (this.f11770q.size() + 1) / 2;
            } else {
                this.L = 0;
            }
        }
        this.I = this.L;
        invalidate();
    }

    private void q(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.LoopView);
        if (typedArrayObtainStyledAttributes != null) {
            this.f11775w = typedArrayObtainStyledAttributes.getColor(r.LoopView_topBottomTextColor, -5263441);
            this.f11776x = typedArrayObtainStyledAttributes.getColor(r.LoopView_centerTextColor, -13553359);
            this.f11778y = typedArrayObtainStyledAttributes.getColor(r.LoopView_lineColor, -3815995);
            this.A = typedArrayObtainStyledAttributes.getBoolean(r.LoopView_canLoop, true);
            this.L = typedArrayObtainStyledAttributes.getInt(r.LoopView_initPosition, -1);
            this.f11771r = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.LoopView_textSize, t(context, 16.0f));
            this.W = typedArrayObtainStyledAttributes.getInt(r.LoopView_drawItemCount, 7);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f11779z = 2.0f;
        this.f11763i = context;
        this.f11762g = new d();
        this.f11765k = new Paint();
        this.f11766o = new Paint();
        this.f11767p = new Paint();
        setLayerType(1, null);
        GestureDetector gestureDetector = new GestureDetector(context, this.f11762g);
        this.f11760e = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f11774v1 = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Regular.ttf");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.f11759d != null) {
            postDelayed(new e(), 200L);
        }
    }

    private void s() {
        Rect rect = new Rect();
        for (int i11 = 0; i11 < this.f11770q.size(); i11++) {
            String str = (String) this.f11770q.get(i11);
            this.f11766o.getTextBounds(str, 0, str.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.f11772s) {
                this.f11772s = iWidth;
            }
            int iHeight = rect.height();
            if (iHeight > this.f11773v) {
                this.f11773v = iHeight;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        int i11 = (int) (this.f11758c % this.Q);
        o();
        this.f11756b = this.f11755a.scheduleWithFixedDelay(new c(i11), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(float f11) {
        o();
        this.f11756b = this.f11755a.scheduleWithFixedDelay(new b(f11), 0L, 20, TimeUnit.MILLISECONDS);
    }

    public int getSelectedItem() {
        return this.f11761f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f11770q == null) {
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
        int size = this.L + (((int) (this.f11758c / this.Q)) % this.f11770q.size());
        this.I = size;
        if (this.A) {
            if (size < 0) {
                this.I = this.f11770q.size() + this.I;
            }
            if (this.I > this.f11770q.size() - 1) {
                this.I -= this.f11770q.size();
            }
        } else {
            if (size < 0) {
                this.I = 0;
            }
            if (this.I > this.f11770q.size() - 1) {
                this.I = this.f11770q.size() - 1;
            }
        }
        String[] strArr = new String[this.W];
        int i11 = 0;
        while (true) {
            int i12 = this.W;
            if (i11 >= i12) {
                break;
            }
            int size2 = this.I - ((i12 / 2) - i11);
            if (this.A) {
                if (size2 < 0) {
                    size2 += this.f11770q.size();
                }
                if (size2 > this.f11770q.size() - 1) {
                    size2 -= this.f11770q.size();
                }
                strArr[i11] = (String) this.f11770q.get(size2);
            } else if (size2 < 0) {
                strArr[i11] = "";
            } else if (size2 > this.f11770q.size() - 1) {
                strArr[i11] = "";
            } else {
                strArr[i11] = (String) this.f11770q.get(size2);
            }
            i11++;
        }
        int i13 = (int) (this.f11758c % this.Q);
        for (int i14 = 0; i14 < this.W; i14++) {
            canvas.save();
            float f11 = this.f11773v * this.f11779z;
            int i15 = this.f11764i1;
            double d11 = ((i14 * f11) - i13) / i15;
            float f12 = (float) ((180.0d * d11) / 3.141592653589793d);
            if (f12 >= 180.0f || f12 <= 0.0f) {
                canvas.restore();
            } else {
                int iCos = ((int) ((((double) i15) - (Math.cos(d11) * ((double) this.f11764i1))) - ((Math.sin(d11) * ((double) this.f11773v)) / 2.0d))) + this.P;
                canvas.translate(0.0f, iCos);
                canvas.scale(1.0f, (float) Math.sin(d11));
                int i16 = this.B;
                if (iCos <= i16) {
                    canvas.save();
                    canvas.clipRect(0, 0, this.f11769p1, this.B - iCos);
                    canvas.drawText(strArr[i14], this.M, this.f11773v, this.f11765k);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0, this.B - iCos, this.f11769p1, (int) f11);
                    canvas.drawText(strArr[i14], this.M, this.f11773v, this.f11766o);
                    canvas.restore();
                } else {
                    int i17 = this.f11773v;
                    int i18 = i17 + iCos;
                    int i19 = this.H;
                    if (i18 >= i19) {
                        canvas.save();
                        canvas.clipRect(0, 0, this.f11769p1, this.H - iCos);
                        canvas.drawText(strArr[i14], this.M, this.f11773v, this.f11766o);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect(0, this.H - iCos, this.f11769p1, (int) f11);
                        canvas.drawText(strArr[i14], this.M, this.f11773v, this.f11765k);
                        canvas.restore();
                    } else if (iCos >= i16 && i17 + iCos <= i19) {
                        canvas.clipRect(0, 0, this.f11769p1, (int) f11);
                        canvas.drawText(strArr[i14], this.M, this.f11773v, this.f11766o);
                        this.f11761f = this.f11770q.indexOf(strArr[i14]);
                    }
                }
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f11769p1 = getMeasuredWidth();
        this.f11757b1 = View.MeasureSpec.getSize(i12);
        int mode = View.MeasureSpec.getMode(i12);
        Log.i(f11754y1, "onMeasure -> heightMode:" + mode);
        float f11 = this.f11779z * ((float) this.f11773v);
        this.Q = f11;
        this.M = (this.f11769p1 - this.f11772s) / 2;
        int i13 = this.f11757b1;
        int i14 = this.f11768p0;
        int i15 = (i13 - i14) / 2;
        this.P = i15;
        this.B = ((int) ((i14 - f11) / 2.0f)) + i15;
        this.H = ((int) ((i14 + f11) / 2.0f)) + i15;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        if (this.f11760e.onTouchEvent(motionEvent)) {
            return true;
        }
        u();
        return true;
    }

    public final void setCanLoop(boolean z11) {
        this.A = z11;
        invalidate();
    }

    public final void setDataList(List<String> list) {
        this.f11770q = (ArrayList) list;
        p();
    }

    public void setInitPosition(int i11) {
        this.L = i11;
        invalidate();
    }

    public void setLoopListener(v9.b bVar) {
        this.f11759d = bVar;
    }

    public final void setTextSize(float f11) {
        if (f11 > 0.0f) {
            this.f11771r = t(this.f11763i, f11);
        }
    }

    public int t(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public LoopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoopView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f11755a = Executors.newSingleThreadScheduledExecutor();
        this.f11777x1 = new Handler(new a());
        q(context, attributeSet);
    }
}
