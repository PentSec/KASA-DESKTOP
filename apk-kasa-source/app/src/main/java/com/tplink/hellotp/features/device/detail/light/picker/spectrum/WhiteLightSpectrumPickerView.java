package com.tplink.hellotp.features.device.detail.light.picker.spectrum;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.util.a0;
import java.util.LinkedHashMap;
import java.util.Map;
import u7.h;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightSpectrumPickerView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f14291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f14292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Shader f14293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f14295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f14296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f14297g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14298i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f14299k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f14300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f14302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f14303r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<Integer, Integer> f14304s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map<Integer, Integer> f14305v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f14306w;

    public interface a {
        void a(int i11, boolean z11);
    }

    public WhiteLightSpectrumPickerView(Context context) {
        super(context);
        this.f14292b = new Paint(3);
        this.f14294d = -1;
        this.f14295e = new RectF();
        this.f14296f = new Rect(0, 0, 0, 0);
        this.f14302q = new int[2];
        this.f14303r = new int[2];
        g(null);
    }

    private void a() {
        if (this.f14291a != null) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.f14295e.bottom, this.f14291a, (float[]) null, Shader.TileMode.MIRROR);
            this.f14293c = linearGradient;
            this.f14292b.setShader(linearGradient);
        }
    }

    private int b(Rect rect) {
        int iRound = Math.round(rect.exactCenterY());
        boolean z11 = iRound == this.f14302q[1];
        int iCenterY = rect.centerY();
        if (!z11) {
            iRound = iCenterY;
        }
        Map<Integer, Integer> map = this.f14305v;
        if (map == null) {
            return this.f14303r[0];
        }
        Integer num = map.get(Integer.valueOf(iRound));
        return num == null ? this.f14303r[0] : num.intValue();
    }

    private void c(Canvas canvas) {
        if (this.f14297g != null) {
            if (!i()) {
                int i11 = this.f14301p;
                int[] iArr = this.f14303r;
                if (i11 < iArr[0] || i11 > iArr[1]) {
                    int i12 = this.f14294d;
                    if (i12 < 0) {
                        return;
                    } else {
                        m(i12);
                    }
                } else {
                    setSelectedRect(i11);
                }
            }
            int iA = (int) a0.a(6.0f, getContext());
            Rect rect = this.f14296f;
            int i13 = rect.left;
            int i14 = rect.right;
            this.f14297g.setBounds(i13, rect.top - iA, i14, rect.bottom + iA);
            this.f14297g.draw(canvas);
        }
    }

    private void d(Canvas canvas) {
        if (this.f14293c != null) {
            canvas.drawRect(this.f14295e, this.f14292b);
        }
    }

    private Map<Integer, Integer> e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<Integer, Integer> map = this.f14304s;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<Integer, Integer> entry : this.f14304s.entrySet()) {
                linkedHashMap.put(Integer.valueOf(entry.getValue().intValue()), Integer.valueOf(entry.getKey().intValue()));
            }
            int[] iArr = this.f14302q;
            int i11 = iArr[0];
            int i12 = iArr[1];
            int[] iArr2 = this.f14303r;
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            linkedHashMap.put(Integer.valueOf(i11), Integer.valueOf(i13));
            linkedHashMap.put(Integer.valueOf(i12), Integer.valueOf(i14));
        }
        return linkedHashMap;
    }

    private Map<Integer, Integer> f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int[] iArr = this.f14303r;
        int i11 = iArr[1];
        if (i11 <= 0) {
            return linkedHashMap;
        }
        int i12 = iArr[0];
        for (int i13 = i12; i13 < i11; i13++) {
            linkedHashMap.put(Integer.valueOf(i13), Integer.valueOf(h(this.f14303r, this.f14302q, i13)));
        }
        int[] iArr2 = this.f14302q;
        int i14 = iArr2[0];
        int i15 = iArr2[1];
        linkedHashMap.put(Integer.valueOf(i12), Integer.valueOf(i14));
        linkedHashMap.put(Integer.valueOf(i11), Integer.valueOf(i15));
        return linkedHashMap;
    }

    private void g(AttributeSet attributeSet) {
        if (isInEditMode()) {
            return;
        }
        this.f14292b.setStyle(Paint.Style.FILL);
        setLayerType(1, isInEditMode() ? null : this.f14292b);
        Drawable drawable = ContextCompat.getDrawable(getContext(), h.pill_picker_cursor);
        this.f14297g = drawable;
        drawable.mutate();
    }

    private int h(int[] iArr, int[] iArr2, int i11) {
        int i12 = iArr[0];
        int i13 = iArr2[1];
        int i14 = iArr2[0];
        return Math.round((((i11 - i12) * (i13 - i14)) / (iArr[1] - i12)) + i14);
    }

    private boolean i() {
        Rect rect = this.f14296f;
        return (rect == null || rect.right == 0 || rect.bottom == 0) ? false : true;
    }

    private void j(Rect rect, boolean z11) {
        if (this.f14306w != null) {
            this.f14306w.a(b(rect), z11);
        }
    }

    private void k() {
        if (this.f14297g != null) {
            int iHeight = (int) this.f14295e.height();
            int intrinsicHeight = this.f14297g.getIntrinsicHeight();
            int intrinsicWidth = this.f14297g.getIntrinsicWidth();
            int i11 = this.f14300o;
            if (i11 != 0) {
                this.f14298i = iHeight / i11;
            } else {
                this.f14298i = intrinsicHeight;
            }
            if (iHeight < intrinsicHeight) {
                this.f14298i = iHeight;
                this.f14299k = (int) (intrinsicWidth * (iHeight / intrinsicHeight));
            }
            int iA = (int) a0.a(6.0f, getContext());
            RectF rectF = this.f14295e;
            this.f14297g.setBounds(((int) rectF.left) - iA, 0, ((int) rectF.right) + iA, this.f14298i);
        }
    }

    private void l(int i11, int i12, int i13, int i14) {
        this.f14296f.set(i11, i12, i13, i14);
    }

    private boolean m(int i11) {
        int i12 = this.f14298i;
        RectF rectF = this.f14295e;
        float fMax = Math.max(rectF.top, Math.min(i11 - (i12 >> 1), rectF.bottom - i12));
        int i13 = this.f14297g.getBounds().left;
        int i14 = this.f14297g.getBounds().right;
        int i15 = (int) fMax;
        int i16 = this.f14298i + i15;
        boolean z11 = i16 != this.f14296f.bottom;
        if (z11) {
            l(i13, i15, i14, i16);
        }
        return z11;
    }

    @NonNull
    public int getSelectedValue() {
        if (i()) {
            return b(this.f14296f);
        }
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f14295e.set(0.0f, 0.0f, i13 - i11, i14 - i12);
        k();
        int i15 = this.f14298i / 2;
        int[] iArr = this.f14302q;
        RectF rectF = this.f14295e;
        float f11 = i15;
        iArr[0] = (int) (rectF.top + f11);
        iArr[1] = (int) (rectF.bottom - f11);
        Map<Integer, Integer> map = this.f14304s;
        if (map == null || map.isEmpty()) {
            this.f14304s = f();
            this.f14305v = e();
        }
        if (z11) {
            a();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (motionEvent.getX() <= this.f14295e.right && motionEvent.getX() >= this.f14295e.left && motionEvent.getY() <= this.f14295e.bottom && motionEvent.getY() >= this.f14295e.top) {
                int y11 = (int) motionEvent.getY();
                this.f14294d = y11;
                boolean zM = m(y11);
                if (zM) {
                    invalidate();
                }
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (zM) {
                        j(this.f14296f, false);
                    }
                    return true;
                }
                if (action == 1) {
                    j(this.f14296f, true);
                    return true;
                }
                if (action == 2) {
                    if (zM) {
                        j(this.f14296f, false);
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                j(this.f14296f, true);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCursorHeightTimes(int i11) {
        this.f14300o = i11;
    }

    public void setGradientWhiteColors(int[] iArr) {
        this.f14291a = iArr;
    }

    public void setSelectedRect(int i11) {
        this.f14301p = i11;
        Map<Integer, Integer> map = this.f14304s;
        if (map != null) {
            Integer num = map.get(Integer.valueOf(i11));
            if (num == null) {
                m(this.f14302q[0]);
                return;
            }
            int i12 = this.f14297g.getBounds().left;
            int i13 = this.f14297g.getBounds().right;
            int i14 = this.f14298i >> 1;
            l(i12, num.intValue() - i14, i13, num.intValue() + i14);
        }
    }

    public void setSpectrumSelectionListener(a aVar) {
        this.f14306w = aVar;
    }

    public void setWhiteLightRange(int i11, int i12) {
        int[] iArr = this.f14303r;
        iArr[0] = i11;
        iArr[1] = i12;
    }

    public WhiteLightSpectrumPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14292b = new Paint(3);
        this.f14294d = -1;
        this.f14295e = new RectF();
        this.f14296f = new Rect(0, 0, 0, 0);
        this.f14302q = new int[2];
        this.f14303r = new int[2];
        g(attributeSet);
    }

    public WhiteLightSpectrumPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14292b = new Paint(3);
        this.f14294d = -1;
        this.f14295e = new RectF();
        this.f14296f = new Rect(0, 0, 0, 0);
        this.f14302q = new int[2];
        this.f14303r = new int[2];
        g(attributeSet);
    }
}
