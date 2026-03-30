package com.tplink.shaneui.wheelview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.tplink.hellotp.talkback.CustomViewTouchHelper;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import u7.h;
import wd0.c;
import wd0.d;

/* JADX INFO: loaded from: classes6.dex */
public class WheelView extends View {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f71622y1 = "com.tplink.shaneui.wheelview.WheelView";
    private GradientDrawable A;
    private boolean B;
    private boolean H;
    private int I;
    private GestureDetector L;
    private Scroller M;
    private int P;
    boolean Q;
    private List<wd0.b> W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f71623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f71624b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected CustomViewTouchHelper f71625b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f71629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f71630g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextPaint f71631i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private GestureDetector.SimpleOnGestureListener f71632i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextPaint f71633k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f71634o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f71635p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private List<c> f71636p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final int f71637p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private StaticLayout f71638q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private StaticLayout f71639r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private StaticLayout f71640s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f71641v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final int f71642v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f71643w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f71644x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Handler f71645x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f71646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private GradientDrawable f71647z;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!WheelView.this.H) {
                return false;
            }
            WheelView.this.M.forceFinished(true);
            WheelView.this.s();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            WheelView wheelView = WheelView.this;
            wheelView.P = (wheelView.f71626c * WheelView.this.getItemHeight()) + WheelView.this.I;
            WheelView wheelView2 = WheelView.this;
            int iA = wheelView2.Q ? Integer.MAX_VALUE : wheelView2.f71624b.a() * WheelView.this.getItemHeight();
            WheelView wheelView3 = WheelView.this;
            wheelView3.M.fling(0, WheelView.this.P, 0, ((int) (-f12)) / 2, 0, 0, wheelView3.Q ? -iA : 0, iA);
            WheelView.this.setNextMessage(0);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            WheelView.this.M();
            WheelView.this.v((int) (-f12));
            return true;
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WheelView.this.M.computeScrollOffset();
            int currY = WheelView.this.M.getCurrY();
            int i11 = WheelView.this.P - currY;
            WheelView.this.P = currY;
            if (i11 != 0) {
                WheelView.this.v(i11);
            }
            if (Math.abs(currY - WheelView.this.M.getFinalY()) < 1) {
                WheelView.this.M.getFinalY();
                WheelView.this.M.forceFinished(true);
            }
            if (!WheelView.this.M.isFinished()) {
                WheelView.this.f71645x1.sendEmptyMessage(message.what);
            } else if (message.what == 0) {
                WheelView.this.G();
            } else {
                WheelView.this.A();
            }
        }
    }

    public WheelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f71623a = new int[]{-15658735, 11184810, 11184810};
        this.f71624b = null;
        this.f71626c = 0;
        this.f71627d = 0;
        this.f71628e = 0;
        this.f71629f = 5;
        this.f71630g = 0;
        this.f71634o = 40;
        this.f71635p = 32;
        this.f71646y = false;
        this.B = true;
        this.Q = false;
        this.W = new LinkedList();
        this.f71636p0 = new LinkedList();
        this.f71625b1 = null;
        this.f71632i1 = new a();
        this.f71637p1 = 0;
        this.f71642v1 = 1;
        this.f71645x1 = new b();
        D(context);
    }

    private int B(Layout layout) {
        if (layout == null) {
            return 0;
        }
        return Math.max(((getItemHeight() * this.f71629f) - 12) - 15, getSuggestedMinimumHeight());
    }

    private String C(int i11) {
        d dVar = this.f71624b;
        if (dVar == null || dVar.a() == 0) {
            return null;
        }
        int iA = this.f71624b.a();
        if ((i11 < 0 || i11 >= iA) && !this.Q) {
            return null;
        }
        while (i11 < 0) {
            i11 += iA;
        }
        return this.f71624b.getItem(i11 % iA);
    }

    private void D(Context context) {
        GestureDetector gestureDetector = new GestureDetector(context, this.f71632i1);
        this.L = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.M = new Scroller(context);
    }

    private void E() {
        if (this.f71631i == null) {
            TextPaint textPaint = new TextPaint(1);
            this.f71631i = textPaint;
            textPaint.setTextSize(this.f71635p);
        }
        if (this.f71633k == null) {
            TextPaint textPaint2 = new TextPaint(5);
            this.f71633k = textPaint2;
            textPaint2.setTextSize(this.f71634o);
            this.f71633k.setShadowLayer(0.1f, 0.0f, 0.1f, -4144960);
        }
        if (this.f71643w == null) {
            this.f71643w = getContext().getResources().getDrawable(h.wheel_value);
        }
        if (this.f71644x == null) {
            this.f71644x = getContext().getResources().getDrawable(h.wheel_left_tag);
        }
        if (this.f71647z == null) {
            this.f71647z = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f71623a);
        }
        if (this.A == null) {
            this.A = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.f71623a);
        }
        setBackgroundColor(Color.parseColor("#F5F5F5"));
    }

    private void F() {
        this.f71638q = null;
        this.f71640s = null;
        this.I = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (this.f71624b == null) {
            return;
        }
        boolean z11 = false;
        this.P = 0;
        int i11 = this.I;
        int itemHeight = getItemHeight();
        int i12 = this.f71626c;
        if (i11 <= 0 ? i12 > 0 : i12 < this.f71624b.a()) {
            z11 = true;
        }
        if ((this.Q || z11) && Math.abs(i11) > itemHeight / 2.0f) {
            i11 = i11 < 0 ? i11 + itemHeight + 1 : i11 - (itemHeight + 1);
        }
        int i13 = i11;
        if (Math.abs(i13) <= 1) {
            A();
        } else {
            this.M.startScroll(0, 0, 0, i13, 400);
            setNextMessage(1);
        }
    }

    private void K(int i11, String str) {
        String str2 = i11 == Integer.MIN_VALUE ? "AT_MOST" : i11 == 1073741824 ? "EXACTLY" : i11 == 0 ? "UNSPECIFIED" : "";
        Log.i(f71622y1, "printMode: " + str + SSLClient.WHITE_SPACE + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        if (this.H) {
            return;
        }
        this.H = true;
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getItemHeight() {
        int i11 = this.f71630g;
        if (i11 != 0) {
            return i11;
        }
        StaticLayout staticLayout = this.f71638q;
        if (staticLayout == null || staticLayout.getLineCount() <= 2) {
            return getHeight() / this.f71629f;
        }
        int lineTop = this.f71638q.getLineTop(2) - this.f71638q.getLineTop(1);
        this.f71630g = lineTop;
        return lineTop;
    }

    private int getMaxTextLength() {
        d adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        int iB = adapter.b();
        if (iB > 0) {
            return iB;
        }
        String str = null;
        for (int iMax = Math.max(this.f71626c - (this.f71629f / 2), 0); iMax < Math.min(this.f71626c + this.f71629f, adapter.a()); iMax++) {
            String item = adapter.getItem(iMax);
            if (item != null && (str == null || str.length() < item.length())) {
                str = item;
            }
        }
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    private String q(boolean z11) {
        String strC;
        StringBuilder sb2 = new StringBuilder();
        int i11 = (this.f71629f / 2) + 1;
        int i12 = this.f71626c - i11;
        while (true) {
            int i13 = this.f71626c;
            if (i12 > i13 + i11) {
                return sb2.toString();
            }
            if ((z11 || i12 != i13) && (strC = C(i12)) != null) {
                sb2.append(strC);
            }
            if (i12 < this.f71626c + i11) {
                sb2.append("\n");
            }
            i12++;
        }
    }

    private int r(int i11, int i12) {
        K(i12, "calculateLayoutWidth");
        E();
        int maxTextLength = getMaxTextLength();
        if (maxTextLength > 0) {
            this.f71627d = (int) (maxTextLength * ((float) Math.ceil(Layout.getDesiredWidth("0", this.f71631i))));
        } else {
            this.f71627d = 0;
        }
        this.f71627d += 10;
        this.f71628e = 0;
        String str = this.f71641v;
        if (str != null && str.length() > 0) {
            this.f71628e = (int) Math.ceil(Layout.getDesiredWidth(this.f71641v, this.f71633k));
        }
        boolean z11 = true;
        if (i12 == 1073741824) {
            Log.i(f71622y1, "calculateLayoutWidth exactly width: " + i11);
        } else {
            int i13 = this.f71627d;
            int i14 = this.f71628e;
            int i15 = i13 + i14 + 20;
            if (i14 > 0) {
                i15 += 8;
            }
            int iMax = Math.max(i15, getSuggestedMinimumWidth());
            if (i12 != Integer.MIN_VALUE || i11 >= iMax) {
                i11 = iMax;
                z11 = false;
            }
        }
        if (z11) {
            int i16 = (i11 - 8) - 20;
            if (i16 <= 0) {
                this.f71628e = 0;
                this.f71627d = 0;
            }
            int i17 = this.f71628e;
            if (i17 > 0) {
                int i18 = this.f71627d;
                int i19 = (int) ((((double) i18) * ((double) i16)) / ((double) (i18 + i17)));
                this.f71627d = i19;
                this.f71628e = i16 - i19;
            } else {
                this.f71627d = i16 + 8;
            }
        }
        int i21 = this.f71627d;
        if (i21 > 0) {
            t(i21, this.f71628e);
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f71645x1.removeMessages(0);
        this.f71645x1.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextMessage(int i11) {
        s();
        this.f71645x1.sendEmptyMessage(i11);
    }

    private void t(int i11, int i12) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2 = this.f71638q;
        if (staticLayout2 == null || staticLayout2.getWidth() > i11) {
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            String strQ = q(this.H);
            TextPaint textPaint = this.f71631i;
            if (i12 <= 0) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            this.f71638q = new StaticLayout(strQ, textPaint, i11, alignment, 1.0f, 15.0f, false);
        } else {
            this.f71638q.increaseWidthTo(i11);
        }
        if (!this.H && ((staticLayout = this.f71640s) == null || staticLayout.getWidth() > i11)) {
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
            String item = getAdapter() != null ? getAdapter().getItem(this.f71626c) : null;
            if (item == null) {
                item = "";
            }
            String str = item;
            TextPaint textPaint2 = this.f71633k;
            if (i12 <= 0) {
                alignment2 = Layout.Alignment.ALIGN_CENTER;
            }
            this.f71640s = new StaticLayout(str, textPaint2, i11, alignment2, 1.0f, 15.0f, false);
        } else if (this.H) {
            this.f71640s = null;
        } else {
            this.f71640s.increaseWidthTo(i11);
        }
        if (i12 > 0) {
            StaticLayout staticLayout3 = this.f71639r;
            if (staticLayout3 == null || staticLayout3.getWidth() > i12) {
                this.f71639r = new StaticLayout(this.f71641v, this.f71633k, i12, Layout.Alignment.ALIGN_NORMAL, 1.0f, 15.0f, false);
            } else {
                this.f71639r.increaseWidthTo(i12);
            }
        }
    }

    private int u(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(int i11) {
        int i12 = this.I + i11;
        this.I = i12;
        int itemHeight = i12 / getItemHeight();
        int iMin = this.f71626c - itemHeight;
        if (this.Q && this.f71624b.a() > 0) {
            while (iMin < 0) {
                iMin += this.f71624b.a();
            }
            iMin %= this.f71624b.a();
        } else if (!this.H) {
            iMin = Math.min(Math.max(iMin, 0), this.f71624b.a() - 1);
        } else if (iMin < 0) {
            itemHeight = this.f71626c;
            iMin = 0;
        } else if (iMin >= this.f71624b.a()) {
            itemHeight = (this.f71626c - this.f71624b.a()) + 1;
            iMin = this.f71624b.a() - 1;
        }
        int i13 = this.I;
        if (iMin != this.f71626c) {
            setCurrentItem(iMin, false);
        } else {
            invalidate();
        }
        int itemHeight2 = i13 - (itemHeight * getItemHeight());
        this.I = itemHeight2;
        if (itemHeight2 > getHeight()) {
            this.I = (this.I % getHeight()) + getHeight();
        }
    }

    private void w(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = getItemHeight() / 2;
        int i11 = height - itemHeight;
        int i12 = height + itemHeight;
        this.f71643w.setBounds(0, i11, getWidth(), i12);
        this.f71643w.draw(canvas);
        if (this.f71646y) {
            this.f71644x.setBounds(0, i11, 10, i12);
            this.f71644x.draw(canvas);
        }
    }

    private void x(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, (-this.f71638q.getLineTop(1)) + this.I);
        this.f71631i.setColor(-6842473);
        this.f71631i.drawableState = getDrawableState();
        this.f71638q.draw(canvas);
        canvas.restore();
    }

    private void y(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = getItemHeight() / 2;
        this.f71647z.setBounds(0, 0, getWidth(), height - itemHeight);
        this.f71647z.draw(canvas);
        this.A.setBounds(0, height + itemHeight, getWidth(), getHeight());
        this.A.draw(canvas);
    }

    private void z(Canvas canvas) {
        this.f71633k.setColor(-16498343);
        this.f71633k.drawableState = getDrawableState();
        this.f71638q.getLineBounds(this.f71629f / 2, new Rect());
        if (this.f71639r != null) {
            canvas.save();
            canvas.translate(this.f71638q.getWidth() + 8, r0.top);
            this.f71639r.draw(canvas);
            canvas.restore();
        }
        if (this.f71640s != null) {
            canvas.save();
            canvas.translate(0.0f, r0.top + this.I);
            this.f71640s.draw(canvas);
            canvas.restore();
        }
    }

    void A() {
        if (this.H) {
            I();
            this.H = false;
        }
        F();
        invalidate();
    }

    protected void H(int i11, int i12) {
        Iterator<wd0.b> it = this.W.iterator();
        while (it.hasNext()) {
            it.next().a(this, i11, i12);
        }
    }

    protected void I() {
        Iterator<c> it = this.f71636p0.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    protected void J() {
        Iterator<c> it = this.f71636p0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    public void L(int i11, int i12) {
        this.M.forceFinished(true);
        this.P = this.I;
        int itemHeight = i11 * getItemHeight();
        Scroller scroller = this.M;
        int i13 = this.P;
        scroller.startScroll(0, i13, 0, itemHeight - i13, i12);
        setNextMessage(0);
        M();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        CustomViewTouchHelper customViewTouchHelper;
        if (dn.a.a(getContext()) && (customViewTouchHelper = this.f71625b1) != null && customViewTouchHelper.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public d getAdapter() {
        return this.f71624b;
    }

    public int getCurrentItem() {
        return this.f71626c;
    }

    public String getCurrentValue() {
        return getAdapter().getItem(this.f71626c) == null ? "" : getAdapter().getItem(this.f71626c);
    }

    public String getLabel() {
        return this.f71641v;
    }

    public int getVisibleItems() {
        return this.f71629f;
    }

    public void o(wd0.b bVar) {
        this.W.add(bVar);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f71638q == null) {
            int i11 = this.f71627d;
            if (i11 == 0) {
                r(getWidth(), 1073741824);
            } else {
                t(i11, this.f71628e);
            }
        }
        w(canvas);
        if (this.f71627d > 0) {
            canvas.save();
            canvas.translate(10.0f, -6.0f);
            x(canvas);
            z(canvas);
            canvas.restore();
        }
        if (this.B) {
            y(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        if (this.f71625b1 == null) {
            CustomViewTouchHelper customViewTouchHelper = new CustomViewTouchHelper(this);
            this.f71625b1 = customViewTouchHelper;
            ViewCompat.setAccessibilityDelegate(this, customViewTouchHelper);
            ViewCompat.setImportantForAccessibility(this, getImportantForAccessibility());
        }
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int iR = r(size, mode);
        if (mode2 != 1073741824) {
            int iB = B(this.f71638q);
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(iB, size2);
                Log.i(f71622y1, "onMeasure heightMode: MeasureSpec.AT_MOST");
            } else {
                Log.i(f71622y1, "onMeasure heightMode: MeasureSpec.UNSPECIFIED");
                size2 = iB;
            }
        }
        setMeasuredDimension(iR, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAdapter() == null) {
            return true;
        }
        if (!this.L.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            G();
        }
        if (motionEvent.getAction() == 2 && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    public void p(c cVar) {
        this.f71636p0.add(cVar);
    }

    public void setAdapter(d dVar) {
        this.f71624b = dVar;
        F();
        invalidate();
    }

    public void setCenterDrawable(Drawable drawable) {
        this.f71643w = drawable;
        invalidate();
    }

    public void setCurrentItem(int i11, boolean z11) {
        d dVar = this.f71624b;
        if (dVar == null || dVar.a() == 0) {
            return;
        }
        if (i11 < 0 || i11 >= this.f71624b.a()) {
            if (!this.Q) {
                return;
            }
            while (i11 < 0) {
                i11 += this.f71624b.a();
            }
            i11 %= this.f71624b.a();
        }
        int i12 = this.f71626c;
        if (i11 == i12) {
            H(i12, i12);
            return;
        }
        if (z11) {
            L(i11 - i12, 400);
            return;
        }
        F();
        int i13 = this.f71626c;
        this.f71626c = i11;
        H(i13, i11);
        invalidate();
    }

    public void setCyclic(boolean z11) {
        this.Q = z11;
        invalidate();
        F();
    }

    public void setDrawLeftTag(boolean z11) {
        this.f71646y = z11;
        invalidate();
    }

    public void setDrawShadow(boolean z11) {
        this.B = z11;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.M.forceFinished(true);
        this.M = new Scroller(getContext(), interpolator);
    }

    public void setItemTextSize(float f11) {
        int iU = u(f11);
        this.f71635p = iU;
        TextPaint textPaint = this.f71631i;
        if (textPaint != null) {
            textPaint.setTextSize(iU);
        }
    }

    public void setLabel(String str) {
        String str2 = this.f71641v;
        if (str2 == null || !str2.equals(str)) {
            this.f71641v = str;
            this.f71639r = null;
            invalidate();
        }
    }

    public void setShadowColor(int i11, int i12, int i13) {
        this.f71623a = new int[]{i11, i12, i13};
    }

    public void setValueTextSize(float f11) {
        int iU = u(f11);
        this.f71634o = iU;
        TextPaint textPaint = this.f71633k;
        if (textPaint != null) {
            textPaint.setTextSize(iU);
        }
    }

    public void setVisibleItems(int i11) {
        this.f71629f = i11;
        invalidate();
    }

    public void setCurrentItem(int i11) {
        setCurrentItem(i11, false);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f71623a = new int[]{-15658735, 11184810, 11184810};
        this.f71624b = null;
        this.f71626c = 0;
        this.f71627d = 0;
        this.f71628e = 0;
        this.f71629f = 5;
        this.f71630g = 0;
        this.f71634o = 40;
        this.f71635p = 32;
        this.f71646y = false;
        this.B = true;
        this.Q = false;
        this.W = new LinkedList();
        this.f71636p0 = new LinkedList();
        this.f71625b1 = null;
        this.f71632i1 = new a();
        this.f71637p1 = 0;
        this.f71642v1 = 1;
        this.f71645x1 = new b();
        D(context);
    }

    public WheelView(Context context) {
        super(context);
        this.f71623a = new int[]{-15658735, 11184810, 11184810};
        this.f71624b = null;
        this.f71626c = 0;
        this.f71627d = 0;
        this.f71628e = 0;
        this.f71629f = 5;
        this.f71630g = 0;
        this.f71634o = 40;
        this.f71635p = 32;
        this.f71646y = false;
        this.B = true;
        this.Q = false;
        this.W = new LinkedList();
        this.f71636p0 = new LinkedList();
        this.f71625b1 = null;
        this.f71632i1 = new a();
        this.f71637p1 = 0;
        this.f71642v1 = 1;
        this.f71645x1 = new b();
        D(context);
    }
}
