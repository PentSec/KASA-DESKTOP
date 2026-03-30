package com.tplink.hellotp.features.rules.builder.schedulepickers.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.tplink.hellotp.talkback.CustomViewTouchHelper;
import com.tplink.hellotp.ui.o;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import u7.h;
import u7.r;
import wd0.d;

/* JADX INFO: loaded from: classes3.dex */
public class ScheduleWheelView extends View {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final String f20418p2 = "com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView";
    private GradientDrawable A;
    private boolean B;
    private boolean H;
    private int I;
    private boolean L;
    private GestureDetector M;
    private GestureDetector.SimpleOnGestureListener M1;
    private Scroller P;
    private int Q;
    private final int V1;
    boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f20419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f20420b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private List<am.b> f20421b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final int f20422b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20427g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextPaint f20428i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Typeface f20429i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private Handler f20430i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextPaint f20431k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f20432o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f20433p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private List<am.a> f20434p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Typeface f20435p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private StaticLayout f20436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private StaticLayout f20437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private StaticLayout f20438s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f20439v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private Layout.Alignment f20440v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f20441w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f20442x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private Layout.Alignment f20443x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f20444y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected CustomViewTouchHelper f20445y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private GradientDrawable f20446z;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!ScheduleWheelView.this.H) {
                return false;
            }
            ScheduleWheelView.this.P.forceFinished(true);
            ScheduleWheelView.this.s();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ScheduleWheelView scheduleWheelView = ScheduleWheelView.this;
            scheduleWheelView.Q = (scheduleWheelView.f20423c * ScheduleWheelView.this.getItemHeight()) + ScheduleWheelView.this.I;
            ScheduleWheelView scheduleWheelView2 = ScheduleWheelView.this;
            int iA = scheduleWheelView2.W ? Integer.MAX_VALUE : scheduleWheelView2.f20420b.a() * ScheduleWheelView.this.getItemHeight();
            ScheduleWheelView scheduleWheelView3 = ScheduleWheelView.this;
            scheduleWheelView3.P.fling(0, ScheduleWheelView.this.Q, 0, ((int) (-f12)) / 2, 0, 0, scheduleWheelView3.W ? -iA : 0, iA);
            ScheduleWheelView.this.setNextMessage(0);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ScheduleWheelView.this.M();
            ScheduleWheelView.this.v((int) (-f12));
            return true;
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ScheduleWheelView.this.P.computeScrollOffset();
            int currY = ScheduleWheelView.this.P.getCurrY();
            int i11 = ScheduleWheelView.this.Q - currY;
            ScheduleWheelView.this.Q = currY;
            if (i11 != 0) {
                ScheduleWheelView.this.v(i11);
            }
            if (Math.abs(currY - ScheduleWheelView.this.P.getFinalY()) < 1) {
                ScheduleWheelView.this.P.getFinalY();
                ScheduleWheelView.this.P.forceFinished(true);
            }
            if (!ScheduleWheelView.this.P.isFinished()) {
                ScheduleWheelView.this.f20430i2.sendEmptyMessage(message.what);
            } else if (message.what == 0) {
                ScheduleWheelView.this.G();
            } else {
                ScheduleWheelView.this.A();
            }
        }
    }

    public ScheduleWheelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f20419a = new int[]{16448250, 16448250, 16448250};
        this.f20420b = null;
        this.f20423c = 0;
        this.f20424d = 0;
        this.f20425e = 0;
        this.f20426f = 5;
        this.f20427g = 0;
        this.f20432o = 40;
        this.f20433p = 32;
        this.f20444y = false;
        this.B = true;
        this.L = false;
        this.W = false;
        this.f20434p0 = new LinkedList();
        this.f20421b1 = new LinkedList();
        this.f20445y1 = null;
        this.M1 = new a();
        this.V1 = 0;
        this.f20422b2 = 1;
        this.f20430i2 = new b();
        D(context, attributeSet, i11);
    }

    private int B(Layout layout) {
        if (layout == null) {
            return 0;
        }
        return Math.max(((getItemHeight() * this.f20426f) - 12) - 15, getSuggestedMinimumHeight());
    }

    private String C(int i11) {
        d dVar = this.f20420b;
        if (dVar == null || dVar.a() == 0) {
            return null;
        }
        int iA = this.f20420b.a();
        if ((i11 < 0 || i11 >= iA) && !this.W) {
            return null;
        }
        while (i11 < 0) {
            i11 += iA;
        }
        return this.f20420b.getItem(i11 % iA);
    }

    private void D(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.ScheduleWheelView, i11, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(r.ScheduleWheelView_swv_value_txt_alignment);
            this.f20440v1 = !TextUtils.isEmpty(string) ? Layout.Alignment.valueOf(string) : Layout.Alignment.ALIGN_CENTER;
            this.f20443x1 = !TextUtils.isEmpty(string) ? Layout.Alignment.valueOf(typedArrayObtainStyledAttributes.getString(r.ScheduleWheelView_swv_items_txt_alignment)) : Layout.Alignment.ALIGN_CENTER;
            GestureDetector gestureDetector = new GestureDetector(context, this.M1);
            this.M = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
            this.P = new Scroller(context);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void E() {
        if (this.f20428i == null) {
            TextPaint textPaint = new TextPaint(1);
            this.f20428i = textPaint;
            textPaint.setTextSize(this.f20433p);
        }
        if (this.f20431k == null) {
            TextPaint textPaint2 = new TextPaint(5);
            this.f20431k = textPaint2;
            textPaint2.setTextSize(this.f20432o);
            Typeface typeface = this.f20429i1;
            if (typeface != null) {
                this.f20431k.setTypeface(typeface);
            }
            this.f20431k.setShadowLayer(0.1f, 0.0f, 0.1f, -4144960);
        }
        if (this.f20441w == null) {
            this.f20441w = getContext().getResources().getDrawable(h.wheel_value);
        }
        if (this.f20442x == null) {
            this.f20442x = getContext().getResources().getDrawable(h.wheel_left_tag);
        }
        if (this.f20446z == null) {
            this.f20446z = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f20419a);
        }
        if (this.A == null) {
            this.A = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.f20419a);
        }
        setBackgroundColor(Color.parseColor("#FFFFFF"));
        this.f20429i1 = o.a(getContext(), "Roboto/Roboto-Regular.ttf");
        this.f20435p1 = o.a(getContext(), "Roboto/Roboto-Light.ttf");
    }

    private void F() {
        this.f20436q = null;
        this.f20438s = null;
        this.I = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (this.f20420b == null) {
            return;
        }
        boolean z11 = false;
        this.Q = 0;
        int i11 = this.I;
        int itemHeight = getItemHeight();
        int i12 = this.f20423c;
        if (i11 <= 0 ? i12 > 0 : i12 < this.f20420b.a()) {
            z11 = true;
        }
        if ((this.W || z11) && Math.abs(i11) > itemHeight / 2.0f) {
            i11 = i11 < 0 ? i11 + itemHeight + 1 : i11 - (itemHeight + 1);
        }
        int i13 = i11;
        if (Math.abs(i13) <= 1) {
            A();
        } else {
            this.P.startScroll(0, 0, 0, i13, 400);
            setNextMessage(1);
        }
    }

    private void K(int i11, String str) {
        String str2 = i11 == Integer.MIN_VALUE ? "AT_MOST" : i11 == 1073741824 ? "EXACTLY" : i11 == 0 ? "UNSPECIFIED" : "";
        Log.i(f20418p2, "printMode: " + str + SSLClient.WHITE_SPACE + str2);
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
        int i11 = this.f20427g;
        if (i11 != 0) {
            return i11;
        }
        StaticLayout staticLayout = this.f20436q;
        if (staticLayout == null || staticLayout.getLineCount() <= 2) {
            return getHeight() / this.f20426f;
        }
        int lineTop = this.f20436q.getLineTop(2) - this.f20436q.getLineTop(1);
        this.f20427g = lineTop;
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
        for (int iMax = Math.max(this.f20423c - (this.f20426f / 2), 0); iMax < Math.min(this.f20423c + this.f20426f, adapter.a()); iMax++) {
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
        int i11 = (this.f20426f / 2) + 1;
        int i12 = this.f20423c - i11;
        while (true) {
            int i13 = this.f20423c;
            if (i12 > i13 + i11) {
                return sb2.toString();
            }
            if ((z11 || i12 != i13) && (strC = C(i12)) != null) {
                sb2.append(strC);
            }
            if (i12 < this.f20423c + i11) {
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
            this.f20424d = (int) (maxTextLength * ((float) Math.ceil(Layout.getDesiredWidth("0", this.f20428i))));
        } else {
            this.f20424d = 0;
        }
        this.f20424d += 10;
        this.f20425e = 0;
        String str = this.f20439v;
        if (str != null && str.length() > 0) {
            this.f20425e = (int) Math.ceil(Layout.getDesiredWidth(this.f20439v, this.f20431k));
        }
        boolean z11 = true;
        if (i12 == 1073741824) {
            Log.i(f20418p2, "calculateLayoutWidth exactly width: " + i11);
        } else {
            int i13 = this.f20424d;
            int i14 = this.f20425e;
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
                this.f20425e = 0;
                this.f20424d = 0;
            }
            int i17 = this.f20425e;
            if (i17 > 0) {
                int i18 = this.f20424d;
                int i19 = (int) ((((double) i18) * ((double) i16)) / ((double) (i18 + i17)));
                this.f20424d = i19;
                this.f20425e = i16 - i19;
            } else {
                this.f20424d = i16 + 8;
            }
        }
        int i21 = this.f20424d;
        if (i21 > 0) {
            t(i21, this.f20425e);
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f20430i2.removeMessages(0);
        this.f20430i2.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextMessage(int i11) {
        s();
        this.f20430i2.sendEmptyMessage(i11);
    }

    private int u(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(int i11) {
        if (this.L) {
            if (getCurrentItem() == 0 && i11 > 0) {
                return;
            }
            if (getCurrentItem() == this.f20420b.a() - 1 && i11 < 0) {
                return;
            }
        }
        int i12 = this.I + i11;
        this.I = i12;
        int itemHeight = i12 / getItemHeight();
        int iMin = this.f20423c - itemHeight;
        if (this.W && this.f20420b.a() > 0) {
            while (iMin < 0) {
                iMin += this.f20420b.a();
            }
            iMin %= this.f20420b.a();
        } else if (!this.H) {
            iMin = Math.min(Math.max(iMin, 0), this.f20420b.a() - 1);
        } else if (iMin < 0) {
            itemHeight = this.f20423c;
            iMin = 0;
        } else if (iMin >= this.f20420b.a()) {
            itemHeight = (this.f20423c - this.f20420b.a()) + 1;
            iMin = this.f20420b.a() - 1;
        }
        int i13 = this.I;
        if (iMin != this.f20423c) {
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
        this.f20441w.setBounds(0, i11, getWidth(), i12);
        this.f20441w.draw(canvas);
        if (this.f20444y) {
            this.f20442x.setBounds(0, i11, 10, i12);
            this.f20442x.draw(canvas);
        }
    }

    private void x(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, (-this.f20436q.getLineTop(1)) + this.I);
        this.f20428i.setColor(-6842473);
        this.f20428i.drawableState = getDrawableState();
        Typeface typeface = this.f20435p1;
        if (typeface != null) {
            this.f20428i.setTypeface(typeface);
        }
        this.f20436q.draw(canvas);
        canvas.restore();
    }

    private void y(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = getItemHeight() / 2;
        this.f20446z.setBounds(0, 0, getWidth(), height - itemHeight);
        this.f20446z.draw(canvas);
        this.A.setBounds(0, height + itemHeight, getWidth(), getHeight());
        this.A.draw(canvas);
    }

    private void z(Canvas canvas) {
        this.f20431k.setColor(-10461088);
        this.f20431k.drawableState = getDrawableState();
        this.f20436q.getLineBounds(this.f20426f / 2, new Rect());
        if (this.f20437r != null) {
            canvas.save();
            canvas.translate(this.f20436q.getWidth() + 8, r0.top);
            this.f20437r.draw(canvas);
            canvas.restore();
        }
        if (this.f20438s != null) {
            canvas.save();
            canvas.translate(0.0f, r0.top + this.I);
            this.f20438s.draw(canvas);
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
        Iterator<am.a> it = this.f20434p0.iterator();
        while (it.hasNext()) {
            it.next().a6(this, i11, i12);
        }
    }

    protected void I() {
        Iterator<am.b> it = this.f20421b1.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    protected void J() {
        Iterator<am.b> it = this.f20421b1.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    public void L(int i11, int i12) {
        this.P.forceFinished(true);
        this.Q = this.I;
        int itemHeight = i11 * getItemHeight();
        Scroller scroller = this.P;
        int i13 = this.Q;
        scroller.startScroll(0, i13, 0, itemHeight - i13, i12);
        setNextMessage(0);
        M();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        CustomViewTouchHelper customViewTouchHelper;
        if (dn.a.a(getContext()) && (customViewTouchHelper = this.f20445y1) != null && customViewTouchHelper.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public d getAdapter() {
        return this.f20420b;
    }

    public int getCurrentItem() {
        return this.f20423c;
    }

    public String getCurrentValue() {
        return getAdapter().getItem(this.f20423c) == null ? "" : getAdapter().getItem(this.f20423c);
    }

    public String getLabel() {
        return this.f20439v;
    }

    public int getVisibleItems() {
        return this.f20426f;
    }

    public void o(am.a aVar) {
        this.f20434p0.add(aVar);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20436q == null) {
            int i11 = this.f20424d;
            if (i11 == 0) {
                r(getWidth(), 1073741824);
            } else {
                t(i11, this.f20425e);
            }
        }
        w(canvas);
        if (this.f20424d > 0) {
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
        if (this.f20445y1 == null) {
            CustomViewTouchHelper customViewTouchHelper = new CustomViewTouchHelper(this);
            this.f20445y1 = customViewTouchHelper;
            ViewCompat.setAccessibilityDelegate(this, customViewTouchHelper);
            ViewCompat.setImportantForAccessibility(this, getImportantForAccessibility());
        }
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int iR = r(size, mode);
        if (mode2 != 1073741824) {
            int iB = B(this.f20436q);
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(iB, size2);
                Log.i(f20418p2, "onMeasure heightMode: MeasureSpec.AT_MOST");
            } else {
                Log.i(f20418p2, "onMeasure heightMode: MeasureSpec.UNSPECIFIED");
                size2 = iB;
            }
        }
        setMeasuredDimension(iR, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (motionEvent.getAction() == 0 && parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        if (getAdapter() != null && !this.M.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            G();
        }
        return true;
    }

    public void p(am.b bVar) {
        this.f20421b1.add(bVar);
    }

    public void setAdapter(d dVar) {
        this.f20420b = dVar;
        F();
        invalidate();
    }

    public void setCenterDrawable(Drawable drawable) {
        this.f20441w = drawable;
        invalidate();
    }

    public void setCurrentItem(int i11, boolean z11) {
        d dVar = this.f20420b;
        if (dVar == null || dVar.a() == 0) {
            return;
        }
        if (i11 < 0 || i11 >= this.f20420b.a()) {
            if (!this.W) {
                return;
            }
            while (i11 < 0) {
                i11 += this.f20420b.a();
            }
            i11 %= this.f20420b.a();
        }
        int i12 = this.f20423c;
        if (i11 == i12) {
            H(i12, i12);
            return;
        }
        if (z11) {
            L(i11 - i12, 400);
            return;
        }
        F();
        int i13 = this.f20423c;
        this.f20423c = i11;
        H(i13, i11);
        invalidate();
    }

    public void setCyclic(boolean z11) {
        this.W = z11;
        invalidate();
        F();
    }

    public void setDrawLeftTag(boolean z11) {
        this.f20444y = z11;
        invalidate();
    }

    public void setDrawShadow(boolean z11) {
        this.B = z11;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.P.forceFinished(true);
        this.P = new Scroller(getContext(), interpolator);
    }

    public void setItemTextSize(float f11) {
        int iU = u(f11);
        this.f20433p = iU;
        TextPaint textPaint = this.f20428i;
        if (textPaint != null) {
            textPaint.setTextSize(iU);
        }
    }

    public void setLabel(String str) {
        String str2 = this.f20439v;
        if (str2 == null || !str2.equals(str)) {
            this.f20439v = str;
            this.f20437r = null;
            invalidate();
        }
    }

    public void setScrollingRestrictedByBounds(boolean z11) {
        this.L = z11;
    }

    public void setShadowColor(int i11, int i12, int i13) {
        this.f20419a = new int[]{i11, i12, i13};
    }

    public void setValueTextSize(float f11) {
        int iU = u(f11);
        this.f20432o = iU;
        TextPaint textPaint = this.f20431k;
        if (textPaint != null) {
            textPaint.setTextSize(iU);
        }
    }

    public void setVisibleItems(int i11) {
        this.f20426f = i11;
        invalidate();
    }

    protected void t(int i11, int i12) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2 = this.f20436q;
        if (staticLayout2 == null || staticLayout2.getWidth() > i11) {
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            String strQ = q(this.H);
            TextPaint textPaint = this.f20428i;
            if (i12 <= 0) {
                alignment = this.f20443x1;
            }
            this.f20436q = new StaticLayout(strQ, textPaint, i11, alignment, 1.0f, 15.0f, false);
        } else {
            this.f20436q.increaseWidthTo(i11);
        }
        if (!this.H && ((staticLayout = this.f20438s) == null || staticLayout.getWidth() > i11)) {
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
            String item = getAdapter() != null ? getAdapter().getItem(this.f20423c) : null;
            if (item == null) {
                item = "";
            }
            String str = item;
            TextPaint textPaint2 = this.f20431k;
            if (i12 <= 0) {
                alignment2 = this.f20440v1;
            }
            this.f20438s = new StaticLayout(str, textPaint2, i11, alignment2, 1.0f, 15.0f, false);
        } else if (this.H) {
            this.f20438s = null;
        } else {
            this.f20438s.increaseWidthTo(i11);
        }
        if (i12 > 0) {
            StaticLayout staticLayout3 = this.f20437r;
            if (staticLayout3 == null || staticLayout3.getWidth() > i12) {
                this.f20437r = new StaticLayout(this.f20439v, this.f20431k, i12, Layout.Alignment.ALIGN_NORMAL, 1.0f, 15.0f, false);
            } else {
                this.f20437r.increaseWidthTo(i12);
            }
        }
    }

    public void setCurrentItem(int i11) {
        setCurrentItem(i11, false);
    }

    public ScheduleWheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20419a = new int[]{16448250, 16448250, 16448250};
        this.f20420b = null;
        this.f20423c = 0;
        this.f20424d = 0;
        this.f20425e = 0;
        this.f20426f = 5;
        this.f20427g = 0;
        this.f20432o = 40;
        this.f20433p = 32;
        this.f20444y = false;
        this.B = true;
        this.L = false;
        this.W = false;
        this.f20434p0 = new LinkedList();
        this.f20421b1 = new LinkedList();
        this.f20445y1 = null;
        this.M1 = new a();
        this.V1 = 0;
        this.f20422b2 = 1;
        this.f20430i2 = new b();
        D(context, attributeSet, 0);
    }

    public ScheduleWheelView(Context context) {
        super(context);
        this.f20419a = new int[]{16448250, 16448250, 16448250};
        this.f20420b = null;
        this.f20423c = 0;
        this.f20424d = 0;
        this.f20425e = 0;
        this.f20426f = 5;
        this.f20427g = 0;
        this.f20432o = 40;
        this.f20433p = 32;
        this.f20444y = false;
        this.B = true;
        this.L = false;
        this.W = false;
        this.f20434p0 = new LinkedList();
        this.f20421b1 = new LinkedList();
        this.f20445y1 = null;
        this.M1 = new a();
        this.V1 = 0;
        this.f20422b2 = 1;
        this.f20430i2 = new b();
        D(context, null, 0);
    }
}
