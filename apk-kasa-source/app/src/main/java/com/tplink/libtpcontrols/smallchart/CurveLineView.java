package com.tplink.libtpcontrols.smallchart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tplink.libtpcontrols.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class CurveLineView extends View {
    private int A;
    private int B;
    private int H;
    private int I;
    private final int L;
    private final int M;
    private Boolean M1;
    private final int P;
    private final int Q;
    private int[] V1;
    private boolean V2;
    private final int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69165b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final int f69166b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final Point f69167b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<String> f69171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<ArrayList<Long>> f69172g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<ArrayList<String>> f69173i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final int f69174i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private Drawable f69175i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<Integer> f69176k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private float f69177m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private float f69178n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<Integer> f69179o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private float f69180o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList<ArrayList<b>> f69181p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final int f69182p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final int f69183p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f69184p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f69185p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f69186p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f69187q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private int f69188q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f69189r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private Runnable f69190r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f69191s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f69192v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private final int f69193v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f69194v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private float f69195v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f69196w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f69197x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final int f69198x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f69199x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f69200y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f69201y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f69202y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f69203z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = CurveLineView.this.f69181p.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                for (b bVar : (ArrayList) it.next()) {
                    bVar.d();
                    if (!bVar.a()) {
                        z11 = true;
                    }
                }
            }
            if (z11) {
                CurveLineView.this.postDelayed(this, 25L);
            }
            CurveLineView.this.invalidate();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f69206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f69207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f69208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f69209e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f69210f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f69211g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f69212h;

        b(int i11, float f11, int i12, float f12, long j11, int i13) {
            this.f69211g = wb0.a.a(CurveLineView.this.getContext(), 18.0f);
            this.f69205a = i11;
            this.f69206b = f11;
            this.f69210f = i13;
            b(i12, f12, j11, i13, null);
        }

        private float e(float f11, float f12, int i11) {
            if (f11 < f12) {
                f11 += i11;
            } else if (f11 > f12) {
                f11 -= i11;
            }
            return Math.abs(f12 - f11) < ((float) i11) ? f12 : f11;
        }

        boolean a() {
            return this.f69205a == this.f69208d && this.f69206b == this.f69209e;
        }

        b b(int i11, float f11, long j11, int i12, String str) {
            this.f69208d = i11;
            this.f69209e = f11;
            this.f69207c = j11;
            this.f69210f = i12;
            this.f69212h = str;
            return this;
        }

        Point c(Point point) {
            point.set(this.f69205a, (int) this.f69206b);
            return point;
        }

        void d() {
            this.f69205a = (int) e(this.f69205a, this.f69208d, this.f69211g);
            this.f69206b = e(this.f69206b, this.f69209e, this.f69211g);
        }
    }

    public CurveLineView(Context context) {
        this(context, null);
    }

    private void b(Canvas canvas) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(wb0.a.a(getContext(), 1.0f));
        paint.setColor(this.f69194v2);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{10.0f, 5.0f, 10.0f, 5.0f}, 1.0f);
        for (int i11 = 0; i11 < this.f69176k.size(); i11++) {
            canvas.drawLine(this.f69176k.get(i11).intValue(), 0.0f, this.f69176k.get(i11).intValue(), (((this.f69164a - 0) - this.f69188q4) - this.f69170e) - this.f69189r, paint);
        }
        if (this.V2) {
            canvas.drawLine(0.0f, (((this.f69164a - 0) - this.f69188q4) - this.f69170e) - this.f69189r, getWidth(), (((this.f69164a - 0) - this.f69188q4) - this.f69170e) - this.f69189r, paint);
        }
        if (this.f69185p3) {
            paint.setPathEffect(dashPathEffect);
            Path path = new Path();
            for (int i12 = 0; i12 < this.f69179o.size(); i12++) {
                if (((this.f69179o.size() - 1) - i12) % this.f69169d == 0) {
                    path.moveTo(0.0f, this.f69179o.get(i12).intValue());
                    path.lineTo(getWidth(), this.f69179o.get(i12).intValue());
                    canvas.drawPath(path, paint);
                }
            }
        }
        if (this.f69171f != null) {
            this.f69187q.setColor(this.f69199x2);
            for (int i13 = 0; i13 < this.f69171f.size(); i13++) {
                canvas.drawText(this.f69171f.get(i13), this.H + (this.I * i13), this.f69164a - this.f69189r, this.f69187q);
            }
        }
        if (this.M1.booleanValue()) {
            return;
        }
        for (int i14 = 0; i14 < this.f69179o.size(); i14++) {
            if (((this.f69179o.size() - 1) - i14) % this.f69169d == 0) {
                canvas.drawLine(0.0f, this.f69179o.get(i14).intValue(), getWidth(), this.f69179o.get(i14).intValue(), paint);
            }
        }
    }

    private void c(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(paint);
        paint2.setColor(Color.parseColor("#FFFFFF"));
        ArrayList<ArrayList<b>> arrayList = this.f69181p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f69181p.size(); i11++) {
            int[] iArr = this.V1;
            paint.setColor(iArr[i11 % iArr.length]);
            for (b bVar : this.f69181p.get(i11)) {
                canvas.drawCircle(bVar.f69205a, bVar.f69206b, this.W, paint);
                canvas.drawCircle(bVar.f69205a, bVar.f69206b, this.Q, paint2);
            }
        }
    }

    private void d(Canvas canvas) {
        if (this.f69175i2 != null) {
            Path path = new Path();
            int i11 = 0;
            float fIntValue = this.f69179o.get(0).intValue();
            float fIntValue2 = this.f69179o.get(r1.size() - 1).intValue();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(wb0.a.a(getContext(), 1.0f));
            paint.setColor(this.f69184p2);
            int i12 = 0;
            while (i12 < this.f69181p.size()) {
                int i13 = i11;
                while (i13 < this.f69181p.get(i12).size() - 1) {
                    int i14 = i13 + 1;
                    float f11 = this.f69181p.get(i12).get(i13).f69206b;
                    float f12 = this.f69181p.get(i12).get(i14).f69206b;
                    path.moveTo(this.f69181p.get(i12).get(i13).f69205a, this.f69181p.get(i12).get(i13).f69206b);
                    path.cubicTo((this.f69181p.get(i12).get(i13).f69205a + this.f69181p.get(i12).get(i14).f69205a) / 2.0f, f11, (this.f69181p.get(i12).get(i13).f69205a + this.f69181p.get(i12).get(i14).f69205a) / 2.0f, f12, this.f69181p.get(i12).get(i14).f69205a, this.f69181p.get(i12).get(i14).f69206b);
                    path.lineTo(this.f69181p.get(i12).get(i14).f69205a, fIntValue2);
                    path.lineTo(this.f69181p.get(i12).get(i13).f69205a, fIntValue2);
                    path.lineTo(this.f69181p.get(i12).get(i13).f69205a, this.f69181p.get(i12).get(i13).f69206b);
                    path.close();
                    canvas.save();
                    canvas.clipPath(path);
                    this.f69175i2.setBounds(this.f69181p.get(i12).get(i13).f69205a, (int) fIntValue, this.f69181p.get(i12).get(i14).f69205a, (int) fIntValue2);
                    this.f69175i2.draw(canvas);
                    canvas.restore();
                    path.rewind();
                    int i15 = i12;
                    Paint paint2 = paint;
                    float f13 = fIntValue2;
                    canvas.drawLine(this.f69181p.get(i12).get(i13).f69205a, this.f69181p.get(i12).get(i13).f69206b, this.f69181p.get(i12).get(i13).f69205a, f13, paint2);
                    canvas.drawLine(this.f69181p.get(i15).get(i14).f69205a, this.f69181p.get(i15).get(i14).f69206b, this.f69181p.get(i15).get(i14).f69205a, f13, paint2);
                    paint = paint2;
                    fIntValue2 = f13;
                    fIntValue = fIntValue;
                    i12 = i15;
                    i13 = i14;
                    i11 = 0;
                }
                i12++;
            }
        }
    }

    private void e(Canvas canvas) {
        Paint paint = new Paint();
        Path path = new Path();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(wb0.a.a(getContext(), 2.0f));
        for (int i11 = 0; i11 < this.f69181p.size(); i11++) {
            int[] iArr = this.V1;
            paint.setColor(iArr[i11 % iArr.length]);
            int i12 = 0;
            while (i12 < this.f69181p.get(i11).size() - 1) {
                int i13 = i12 + 1;
                float f11 = this.f69181p.get(i11).get(i12).f69206b;
                float f12 = this.f69181p.get(i11).get(i13).f69206b;
                path.moveTo(this.f69181p.get(i11).get(i12).f69205a, this.f69181p.get(i11).get(i12).f69206b);
                path.cubicTo((this.f69181p.get(i11).get(i12).f69205a + this.f69181p.get(i11).get(i13).f69205a) / 2.0f, f11, (this.f69181p.get(i11).get(i12).f69205a + this.f69181p.get(i11).get(i13).f69205a) / 2.0f, f12, this.f69181p.get(i11).get(i13).f69205a, this.f69181p.get(i11).get(i13).f69206b);
                i12 = i13;
            }
            canvas.drawPath(path, paint);
        }
    }

    private void f(Canvas canvas, long j11, Point point, String str) {
        ArrayList<ArrayList<String>> arrayList = this.f69173i;
        if ((arrayList != null && arrayList.isEmpty()) || str == null) {
            str = this.f69197x ? String.valueOf(j11) : String.valueOf(Math.round(j11));
        }
        wb0.a.a(getContext(), str.length() == 1 ? 8.0f : 5.0f);
        int i11 = point.x;
        int iA = point.y - wb0.a.a(getContext(), 5.0f);
        Rect rect = new Rect();
        this.f69191s.setColor(this.f69202y2);
        this.f69191s.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, i11, (iA - 12) - this.M, this.f69191s);
    }

    private b g(int i11, int i12) {
        if (this.f69181p.isEmpty()) {
            return null;
        }
        int i13 = this.I / 2;
        Region region = new Region();
        Iterator<ArrayList<b>> it = this.f69181p.iterator();
        while (it.hasNext()) {
            for (b bVar : it.next()) {
                int i14 = bVar.f69205a;
                int i15 = (int) bVar.f69206b;
                region.set(i14 - i13, i15 - i13, i14 + i13, i15 + i13);
                if (region.contains(i11, i12)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    private int getHorizontalGridNum() {
        int size = this.f69171f.size() - 1;
        if (size < 1) {
            return 1;
        }
        return size;
    }

    private int getPopupHeight() {
        Rect rect = new Rect();
        this.f69191s.getTextBounds("9", 0, 1, rect);
        return new Rect((-rect.width()) / 2, (((-rect.height()) - 12) - (this.L * 2)) - this.M, rect.width() / 2, (this.L - this.M) + this.A).height();
    }

    private int getVerticalGridlNum() {
        ArrayList<ArrayList<Long>> arrayList = this.f69172g;
        int iFloor = 4;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<ArrayList<Long>> it = this.f69172g.iterator();
            while (it.hasNext()) {
                Iterator<Long> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (iFloor < it2.next().longValue() + 1) {
                        iFloor = (int) Math.floor(r3.longValue() + 1);
                    }
                }
            }
        }
        return iFloor;
    }

    private int h(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i12 : size : Math.min(i12, size);
    }

    private float i(float f11, int i11) {
        return this.B + (((((((this.f69164a - r0) - this.f69170e) - this.f69188q4) + 0) - this.f69189r) * (i11 - f11)) / getVerticalGridlNum());
    }

    private int k(int i11) {
        return h(i11, 0);
    }

    private int l(int i11) {
        return h(i11, (this.I * getHorizontalGridNum()) + (this.H * 2));
    }

    private void m() {
        int verticalGridlNum = getVerticalGridlNum();
        q(verticalGridlNum);
        n(verticalGridlNum);
    }

    private void n(int i11) {
        ArrayList<ArrayList<Long>> arrayList = this.f69172g;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (this.f69181p.size() == 0) {
                for (int i12 = 0; i12 < this.f69172g.size(); i12++) {
                    this.f69181p.add(new ArrayList<>());
                }
            }
            for (int i13 = 0; i13 < this.f69172g.size(); i13++) {
                int size = this.f69181p.get(i13).isEmpty() ? 0 : this.f69181p.get(i13).size();
                for (int i14 = 0; i14 < this.f69172g.get(i13).size(); i14++) {
                    int iIntValue = this.f69176k.get(i14).intValue();
                    float fI = i(this.f69172g.get(i13).get(i14).longValue(), i11);
                    if (i14 > size - 1) {
                        this.f69181p.get(i13).add(new b(iIntValue, 0.0f, iIntValue, fI, this.f69172g.get(i13).get(i14).longValue(), i13));
                    } else {
                        ArrayList<ArrayList<String>> arrayList2 = this.f69173i;
                        if (arrayList2 == null || arrayList2.isEmpty()) {
                            this.f69181p.get(i13).set(i14, this.f69181p.get(i13).get(i14).b(iIntValue, fI, this.f69172g.get(i13).get(i14).longValue(), i13, null));
                        } else {
                            this.f69181p.get(i13).set(i14, this.f69181p.get(i13).get(i14).b(iIntValue, fI, this.f69172g.get(i13).get(i14).longValue(), i13, this.f69173i.get(i13).get(i14)));
                        }
                    }
                }
                int size2 = this.f69181p.get(i13).size() - this.f69172g.get(i13).size();
                for (int i15 = 0; i15 < size2; i15++) {
                    this.f69181p.get(i13).remove(this.f69181p.get(i13).size() - 1);
                }
            }
        }
        removeCallbacks(this.f69190r4);
        post(this.f69190r4);
    }

    private void o() {
        this.B = getPopupHeight() + this.W + this.Q + 2;
    }

    private void p(int i11) {
        this.f69176k.clear();
        for (int i12 = 0; i12 < i11 + 1; i12++) {
            this.f69176k.add(Integer.valueOf(this.H + (this.I * i12)));
        }
    }

    private void q(int i11) {
        this.f69179o.clear();
        for (int i12 = 0; i12 < i11 + 1; i12++) {
            ArrayList<Integer> arrayList = this.f69179o;
            int i13 = this.B;
            arrayList.add(Integer.valueOf(i13 + (((((((this.f69164a - i13) - this.f69170e) - this.f69188q4) - 0) - this.f69189r) * i12) / i11)));
        }
    }

    private void r(ArrayList<ArrayList<Integer>> arrayList, ArrayList<ArrayList<String>> arrayList2) {
        ArrayList<ArrayList<Long>> arrayList3 = new ArrayList<>();
        for (ArrayList<Integer> arrayList4 : arrayList) {
            ArrayList<Long> arrayList5 = new ArrayList<>();
            Iterator<Integer> it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList5.add(Long.valueOf(it.next().intValue()));
            }
            arrayList3.add(arrayList5);
        }
        this.f69173i = arrayList2;
        s(arrayList3, false);
    }

    private void s(ArrayList<ArrayList<Long>> arrayList, boolean z11) {
        this.f69203z = null;
        this.f69197x = z11;
        this.f69172g = arrayList;
        Iterator<ArrayList<Long>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().size() > this.f69171f.size()) {
                throw new RuntimeException("dacer.LineView error: dataList.size() > bottomTextList.size() !!!");
            }
        }
        float fLongValue = 0.0f;
        for (ArrayList<Long> arrayList2 : arrayList) {
            if (this.f69165b) {
                for (Long l11 : arrayList2) {
                    if (fLongValue < l11.longValue()) {
                        fLongValue = l11.longValue();
                    }
                }
            }
            this.f69169d = 1;
            while (true) {
                float f11 = fLongValue / 10.0f;
                int i11 = this.f69169d;
                if (f11 > i11) {
                    this.f69169d = i11 * 10;
                }
            }
        }
        m();
        this.f69196w = true;
        setMinimumWidth(0);
        postInvalidate();
    }

    private void setColorArray(int[] iArr) {
        this.V1 = iArr;
    }

    private void setMultiplyFloatDataList(ArrayList<ArrayList<Long>> arrayList) {
        s(arrayList, true);
    }

    public void j() {
        if (!this.f69186p4) {
            this.f69186p4 = true;
        }
        this.f69191s.setAntiAlias(true);
        this.f69191s.setColor(this.f69202y2);
        this.f69191s.setTextSize(wb0.a.j(getContext(), this.f69177m4));
        this.f69191s.setStrokeWidth(wb0.a.a(getContext(), this.f69178n4));
        this.f69191s.setTextAlign(Paint.Align.CENTER);
        this.f69187q.setAntiAlias(true);
        this.f69187q.setTextSize(wb0.a.j(getContext(), this.f69195v3));
        this.f69187q.setStrokeWidth(wb0.a.a(getContext(), this.f69180o4));
        this.f69187q.setTextAlign(Paint.Align.CENTER);
        this.f69187q.setStyle(Paint.Style.FILL);
        this.f69187q.setColor(this.f69199x2);
        o();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b bVar;
        b(canvas);
        d(canvas);
        e(canvas);
        c(canvas);
        for (int i11 = 0; i11 < this.f69181p.size(); i11++) {
            float fLongValue = ((Long) Collections.max(this.f69172g.get(i11))).longValue();
            float fLongValue2 = ((Long) Collections.min(this.f69172g.get(i11))).longValue();
            for (int i12 = 0; i12 < this.f69181p.get(i11).size(); i12++) {
                b bVar2 = this.f69181p.get(i11).get(i12);
                int i13 = this.f69201y1;
                if (i13 == 1) {
                    f(canvas, bVar2.f69207c, bVar2.c(this.f69167b2), bVar2.f69212h);
                } else if (i13 == 2) {
                    long j11 = bVar2.f69207c;
                    if (j11 == fLongValue) {
                        f(canvas, j11, bVar2.c(this.f69167b2), bVar2.f69212h);
                    }
                    long j12 = bVar2.f69207c;
                    if (j12 == fLongValue2) {
                        f(canvas, j12, bVar2.c(this.f69167b2), bVar2.f69212h);
                    }
                }
            }
        }
        if (!this.f69196w || (bVar = this.f69203z) == null) {
            return;
        }
        f(canvas, bVar.f69207c, bVar.c(this.f69167b2), "");
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int iL = l(i11);
        this.f69164a = k(i12);
        m();
        setMeasuredDimension(iL, this.f69164a);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (motionEvent.getAction() == 0) {
            this.f69200y = g((int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (motionEvent.getAction() == 1 && (bVar = this.f69200y) != null) {
            this.f69203z = bVar;
            this.f69200y = null;
            postInvalidate();
        }
        return true;
    }

    public void setBottomTextList(ArrayList<String> arrayList) {
        j();
        this.f69171f = arrayList;
        Rect rect = new Rect();
        this.f69189r = 0;
        String str = "";
        int iWidth = 0;
        for (String str2 : arrayList) {
            this.f69187q.getTextBounds(str2, 0, str2.length(), rect);
            if (this.f69170e < rect.height()) {
                this.f69170e = rect.height();
            }
            if (this.f69168c && iWidth < rect.width()) {
                iWidth = rect.width();
                str = str2;
            }
            if (this.f69189r < Math.abs(rect.bottom)) {
                this.f69189r = Math.abs(rect.bottom);
            }
        }
        if (this.f69168c) {
            if (this.I < iWidth) {
                this.I = ((int) this.f69187q.measureText(str, 0, 1)) + iWidth;
            }
            int i11 = iWidth / 2;
            if (this.H < i11) {
                this.H = i11;
            }
        }
        p(getHorizontalGridNum());
    }

    public void setBottomTextSize(float f11) {
        if (this.f69186p4) {
            return;
        }
        this.f69195v3 = f11;
        this.f69187q.setTextSize(wb0.a.j(getContext(), this.f69195v3));
    }

    public void setBottomTextWidth(float f11) {
        if (this.f69186p4) {
            return;
        }
        this.f69178n4 = f11;
    }

    public void setCurveLineColor(int i11) {
        if (this.f69186p4) {
            return;
        }
        setColorArray(new int[]{i11});
    }

    public void setDataList(ArrayList<String> arrayList, ArrayList<Integer> arrayList2) {
        ArrayList<ArrayList<Integer>> arrayList3 = new ArrayList<>();
        arrayList3.add(arrayList2);
        ArrayList<ArrayList<String>> arrayList4 = new ArrayList<>();
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList4.add(arrayList);
        }
        r(arrayList3, arrayList4);
    }

    public void setDrawCoordinateDotLine(boolean z11) {
        this.f69185p3 = z11;
    }

    public void setDrawDotLine(Boolean bool) {
        this.M1 = bool;
    }

    public void setFillPathBackgroundColor(int i11) {
        if (this.f69186p4) {
            return;
        }
        this.f69184p2 = i11;
    }

    public void setFillPathDrawable(Drawable drawable) {
        if (this.f69186p4 || drawable == null) {
            return;
        }
        this.f69175i2 = drawable;
    }

    public void setFloatDataList(ArrayList<Long> arrayList) {
        ArrayList<ArrayList<Long>> arrayList2 = new ArrayList<>();
        arrayList2.add(arrayList);
        setMultiplyFloatDataList(arrayList2);
    }

    public void setPopupBottomMarginTop(float f11) {
        if (this.f69186p4) {
            return;
        }
        this.f69188q4 = wb0.a.j(getContext(), f11);
    }

    public void setPopupTextSize(float f11) {
        if (this.f69186p4) {
            return;
        }
        this.f69177m4 = f11;
        this.f69191s.setTextSize(wb0.a.j(getContext(), this.f69177m4));
    }

    public void setPopupTextWidth(float f11) {
        if (this.f69186p4) {
            return;
        }
        this.f69180o4 = f11;
    }

    public void setShowPopup(int i11) {
        this.f69201y1 = i11;
    }

    public CurveLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69165b = true;
        this.f69168c = true;
        this.f69169d = 10;
        this.f69170e = 0;
        this.f69171f = new ArrayList<>();
        this.f69176k = new ArrayList<>();
        this.f69179o = new ArrayList<>();
        this.f69181p = new ArrayList<>();
        this.f69187q = new Paint();
        this.f69191s = new Paint();
        this.f69192v = 12;
        this.f69196w = true;
        this.A = wb0.a.a(getContext(), 2.0f);
        this.B = wb0.a.a(getContext(), 12.0f);
        this.H = wb0.a.a(getContext(), 46.0f);
        this.I = wb0.a.a(getContext(), 55.0f);
        this.L = wb0.a.a(getContext(), 2.0f);
        this.M = wb0.a.a(getContext(), 5.0f);
        this.P = 0;
        this.Q = wb0.a.a(getContext(), 2.0f);
        this.W = wb0.a.a(getContext(), 5.0f);
        this.f69182p0 = wb0.a.a(getContext(), 12.0f);
        this.f69166b1 = 4;
        this.f69174i1 = 1;
        int color = Color.parseColor("#f6f6f6");
        this.f69183p1 = color;
        int color2 = Color.parseColor("#9B9A9B");
        this.f69193v1 = color2;
        int color3 = Color.parseColor("#4acbd6");
        this.f69198x1 = color3;
        this.f69201y1 = 3;
        this.M1 = Boolean.FALSE;
        this.V1 = new int[]{Color.parseColor("#4acbd6")};
        this.f69167b2 = new Point();
        this.f69175i2 = null;
        this.f69184p2 = Color.parseColor("#a3dde7");
        this.f69194v2 = color;
        this.f69199x2 = color2;
        this.f69202y2 = color3;
        this.V2 = true;
        this.f69185p3 = false;
        this.f69195v3 = 14.0f;
        this.f69177m4 = 14.0f;
        this.f69178n4 = 2.0f;
        this.f69180o4 = 2.0f;
        this.f69186p4 = false;
        this.f69188q4 = wb0.a.j(getContext(), 10.0f);
        this.f69190r4 = new a();
        this.f69191s.setAntiAlias(true);
        this.f69191s.setColor(this.f69202y2);
        this.f69191s.setTextSize(wb0.a.j(getContext(), this.f69177m4));
        this.f69191s.setStrokeWidth(wb0.a.a(getContext(), this.f69178n4));
        this.f69191s.setTextAlign(Paint.Align.CENTER);
        this.f69187q.setAntiAlias(true);
        this.f69187q.setTextSize(wb0.a.j(getContext(), this.f69195v3));
        this.f69187q.setStrokeWidth(wb0.a.a(getContext(), this.f69180o4));
        this.f69187q.setTextAlign(Paint.Align.CENTER);
        this.f69187q.setStyle(Paint.Style.FILL);
        this.f69187q.setColor(this.f69199x2);
        o();
        this.f69175i2 = getContext().getResources().getDrawable(h.common_curve_gradient);
    }

    public void setFloatDataList(ArrayList<Long> arrayList, boolean z11) {
        ArrayList<ArrayList<Long>> arrayList2 = new ArrayList<>();
        arrayList2.add(arrayList);
        s(arrayList2, z11);
    }
}
