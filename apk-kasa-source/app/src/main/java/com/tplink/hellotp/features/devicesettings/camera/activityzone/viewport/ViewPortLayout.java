package com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.a0;
import hf.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class ViewPortLayout extends View {
    private PointF A;
    private Path B;
    private float H;
    private float I;
    private int L;
    private int M;
    private int M1;
    private float P;
    private float Q;
    private int V1;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PorterDuffXfermode f16215b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f16216b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f16217b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BlurMaskFilter f16218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f16219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<c> f16220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<c, Integer> f16221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f16222g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f16223i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private float f16224i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f16225i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f16226k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f16227o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f16228p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f16229p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f16230p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f16231q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f16232r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16233s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f16234v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f16235v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f16236w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f16237x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private float f16238x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Matrix f16239y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private TouchArea f16240y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RectF f16241z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f16242a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeFloat(this.f16242a);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f16242a = parcel.readFloat();
        }
    }

    private enum TouchArea {
        OUT_OF_BOUNDS,
        CENTER,
        HANDLE
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16244a;

        static {
            int[] iArr = new int[TouchArea.values().length];
            f16244a = iArr;
            try {
                iArr[TouchArea.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16244a[TouchArea.HANDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16244a[TouchArea.OUT_OF_BOUNDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface b {
        void a(c cVar);

        void b(c cVar, boolean z11);

        void c(c cVar);

        void d();

        void e(c cVar);
    }

    public ViewPortLayout(Context context) {
        super(context);
        this.f16214a = false;
        this.f16215b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f16218c = new BlurMaskFilter(4.0f, BlurMaskFilter.Blur.NORMAL);
        this.f16220e = new ArrayList();
        this.f16221f = new HashMap();
        this.f16239y = null;
        this.A = new PointF();
        this.L = 0;
        this.M = 0;
        this.P = 1.0f;
        this.Q = 0.0f;
        this.W = 0.0f;
        this.f16229p0 = 0.0f;
        this.f16235v1 = 2.0f;
        this.f16240y1 = TouchArea.OUT_OF_BOUNDS;
        this.M1 = 0;
        this.V1 = -1;
        this.f16217b2 = false;
        this.f16225i2 = false;
        D(context, null, 0);
    }

    private float A(float f11, float f12, float f13) {
        return f11 % 180.0f == 0.0f ? f12 : f13;
    }

    @Nullable
    private c B(MotionEvent motionEvent) {
        for (int size = this.f16220e.size() - 1; size >= 0; size--) {
            c cVar = this.f16220e.get(size);
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            boolean zF = F(x11, y11, cVar);
            if (E(x11, y11, cVar) || zF) {
                return cVar;
            }
        }
        return null;
    }

    private void C(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.ViewPortLayout, i11, 0);
        try {
            try {
                this.f16233s = typedArrayObtainStyledAttributes.getColor(r.ViewPortLayout_vpl_overlay_color, -1157627904);
                this.f16234v = typedArrayObtainStyledAttributes.getColor(r.ViewPortLayout_vpl_frame_color, -1);
                this.f16237x = typedArrayObtainStyledAttributes.getColor(r.ViewPortLayout_vpl_frame_selected_color, -49023);
                this.f16216b1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ViewPortLayout_vpl_handle_size, o(14));
                this.M1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ViewPortLayout_vpl_touch_padding, 0);
                this.f16224i1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ViewPortLayout_vpl_min_frame_size, o(50));
                this.f16230p1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ViewPortLayout_vpl_initial_frame_size, o(200));
                this.f16235v1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(r.ViewPortLayout_vpl_frame_stroke_weight, o(1));
                int i12 = r.ViewPortLayout_vpl_initial_frame_scale;
                this.f16238x1 = m(typedArrayObtainStyledAttributes.getFloat(i12, 1.0f), 0.01f, 1.0f, 1.0f);
                this.f16238x1 = m(typedArrayObtainStyledAttributes.getFloat(i12, 1.0f), 0.01f, 1.0f, 1.0f);
                this.f16217b2 = typedArrayObtainStyledAttributes.getBoolean(r.ViewPortLayout_vpl_disable_touch_event, false);
                this.f16225i2 = typedArrayObtainStyledAttributes.getBoolean(r.ViewPortLayout_vpl_white_handle_shadows, false);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void D(Context context, @Nullable AttributeSet attributeSet, int i11) {
        setWillNotDraw(false);
        setLayerType(2, null);
        this.f16216b1 = o(14);
        this.f16224i1 = o(50);
        this.f16235v1 = o(1);
        this.f16227o = new Paint(1);
        this.f16226k = new Paint(1);
        this.f16228p = new Paint(1);
        this.f16231q = new Paint(1);
        this.f16223i = new Paint(1);
        this.f16232r = new Paint(1);
        this.f16239y = new Matrix();
        this.B = new Path();
        this.P = 1.0f;
        this.f16238x1 = 1.0f;
        this.f16234v = -1;
        this.f16237x = -49023;
        this.f16236w = -2130755455;
        this.f16233s = -1157627904;
        if (attributeSet != null) {
            C(context, attributeSet, i11);
        }
    }

    private boolean E(float f11, float f12, c cVar) {
        List<hf.a> listA = cVar.a();
        if (listA == null || listA.isEmpty()) {
            return false;
        }
        return hf.b.a(new PointF(f11, f12), listA);
    }

    private boolean F(float f11, float f12, c cVar) {
        return w(f11, f12, cVar) != null;
    }

    private boolean G(c cVar) {
        return getSelectedViewPort() == cVar || (getSelectedViewPort() != null && getSelectedViewPort().equals(cVar));
    }

    private void H(float f11, float f12, c cVar) {
        boolean z11;
        boolean z12;
        List<hf.a> listA = cVar.a();
        if (listA == null || listA.isEmpty()) {
            return;
        }
        Iterator<hf.a> it = listA.iterator();
        while (true) {
            z11 = true;
            if (!it.hasNext()) {
                z12 = false;
                break;
            } else if (!k(it.next().c() + f11)) {
                z12 = true;
                break;
            }
        }
        if (!z12) {
            Iterator<hf.a> it2 = listA.iterator();
            while (it2.hasNext()) {
                it2.next().e(f11);
            }
        }
        Iterator<hf.a> it3 = listA.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z11 = false;
                break;
            } else if (!l(it3.next().d() + f12)) {
                break;
            }
        }
        if (z11) {
            return;
        }
        Iterator<hf.a> it4 = listA.iterator();
        while (it4.hasNext()) {
            it4.next().f(f12);
        }
    }

    private void I(float f11, float f12, c cVar) {
        hf.a aVarW = w(this.H, this.I, cVar);
        if (aVarW == null) {
            return;
        }
        aVarW.e(f11);
        aVarW.f(f12);
        j(aVarW);
    }

    private void J(int i11, List<c> list) {
        int size = list.size() - 1;
        if (i11 <= size) {
            Collections.rotate(list.subList(i11, size + 1), -1);
        } else {
            Collections.rotate(list.subList(size, i11 + 1), 1);
        }
    }

    private void K() {
        this.f16240y1 = TouchArea.OUT_OF_BOUNDS;
        this.V1 = -1;
        invalidate();
    }

    private void L(MotionEvent motionEvent, c cVar) {
        invalidate();
        this.H = motionEvent.getX();
        this.I = motionEvent.getY();
        this.V1 = motionEvent.getPointerId(0);
        this.f16240y1 = h(motionEvent.getX(), motionEvent.getY(), cVar);
    }

    private boolean M(MotionEvent motionEvent, c cVar) {
        int iFindPointerIndex = motionEvent.findPointerIndex(this.V1);
        float x11 = motionEvent.getX() - this.H;
        float y11 = motionEvent.getY() - this.I;
        if (x11 == 0.0f && y11 == 0.0f) {
            return false;
        }
        if (iFindPointerIndex != -1) {
            x11 = motionEvent.getX(iFindPointerIndex) - this.H;
            y11 = motionEvent.getY(iFindPointerIndex) - this.I;
        }
        int i11 = a.f16244a[this.f16240y1.ordinal()];
        if (i11 == 1) {
            H(x11, y11, cVar);
        } else if (i11 == 2) {
            I(x11, y11, cVar);
        }
        invalidate();
        this.H = motionEvent.getX();
        this.I = motionEvent.getY();
        return true;
    }

    private void N(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (motionEvent.getPointerId(actionIndex) == this.V1) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.H = motionEvent.getX(i11);
            this.I = motionEvent.getY(i11);
            this.V1 = motionEvent.getPointerId(i11);
        }
    }

    private void O(MotionEvent motionEvent) {
        this.f16240y1 = TouchArea.OUT_OF_BOUNDS;
        this.V1 = -1;
        invalidate();
    }

    private void P(RectF rectF) {
        float fA = a0.a(10.0f, getContext());
        int i11 = 0;
        while (i11 < this.f16220e.size()) {
            if (!i(rectF, this.f16220e.get(i11))) {
                rectF.offset(fA, fA);
                i11 = 0;
            }
            i11++;
        }
    }

    private void T() {
        this.f16239y.reset();
        Matrix matrix = this.f16239y;
        PointF pointF = this.A;
        matrix.setTranslate(pointF.x - (this.W * 0.5f), pointF.y - (this.f16229p0 * 0.5f));
        Matrix matrix2 = this.f16239y;
        float f11 = this.P;
        PointF pointF2 = this.A;
        matrix2.postScale(f11, f11, pointF2.x, pointF2.y);
        Matrix matrix3 = this.f16239y;
        float f12 = this.Q;
        PointF pointF3 = this.A;
        matrix3.postRotate(f12, pointF3.x, pointF3.y);
    }

    private void U(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return;
        }
        setCenter(new PointF(getPaddingLeft() + (i11 * 0.5f), getPaddingTop() + (i12 * 0.5f)));
        setScale(f(i11, i12, this.Q));
        T();
        this.f16241z = d(new RectF(0.0f, 0.0f, this.W, this.f16229p0), this.f16239y);
        this.f16214a = true;
        invalidate();
    }

    private RectF d(RectF rectF, Matrix matrix) {
        RectF rectF2 = new RectF();
        matrix.mapRect(rectF2, rectF);
        return rectF2;
    }

    private RectF e(RectF rectF) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF.width() / rectF.height();
        float f11 = fWidth / fHeight;
        float f12 = rectF.left;
        float f13 = rectF.top;
        float f14 = rectF.right;
        float f15 = rectF.bottom;
        if (f11 >= fWidth2) {
            float f16 = (f13 + f15) * 0.5f;
            float fWidth3 = (rectF.width() / f11) * 0.5f;
            f15 = f16 + fWidth3;
            f13 = f16 - fWidth3;
        } else if (f11 < fWidth2) {
            float f17 = (f12 + f14) * 0.5f;
            float fHeight2 = rectF.height() * f11 * 0.5f;
            f14 = f17 + fHeight2;
            f12 = f17 - fHeight2;
        }
        float f18 = f14 - f12;
        float f19 = f15 - f13;
        float f21 = f12 + (f18 / 2.0f);
        float f22 = f13 + (f19 / 2.0f);
        float f23 = this.f16238x1;
        float f24 = (f18 * f23) / 2.0f;
        float f25 = (f19 * f23) / 2.0f;
        return new RectF(f21 - f24, f22 - f25, f21 + f24, f22 + f25);
    }

    private float f(int i11, int i12, float f11) {
        float f12 = i11;
        this.W = f12;
        float f13 = i12;
        this.f16229p0 = f13;
        if (f12 <= 0.0f) {
            this.W = f12;
        }
        if (f13 <= 0.0f) {
            this.f16229p0 = f13;
        }
        float f14 = f12 / f13;
        float fZ = z(f11) / x(f11);
        if (fZ >= f14) {
            return f12 / z(f11);
        }
        if (fZ < f14) {
            return f13 / x(f11);
        }
        return 1.0f;
    }

    @Nullable
    private RectF g(List<hf.a> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        hf.a aVar = list.get(0);
        float fC = aVar.c();
        float fC2 = aVar.c();
        float fD = aVar.d();
        float fD2 = aVar.d();
        for (int i11 = 1; i11 < list.size(); i11++) {
            hf.a aVar2 = list.get(i11);
            fC = Math.min(fC, aVar2.c());
            fC2 = Math.max(fC2, aVar2.c());
            fD = Math.min(fD, aVar2.d());
            fD2 = Math.max(fD2, aVar2.d());
        }
        return new RectF(fC, fD, fC2, fD2);
    }

    private TouchArea h(float f11, float f12, c cVar) {
        if (F(f11, f12, cVar)) {
            TouchArea touchArea = TouchArea.HANDLE;
            this.f16240y1 = touchArea;
            return touchArea;
        }
        if (!E(f11, f12, cVar)) {
            return TouchArea.OUT_OF_BOUNDS;
        }
        TouchArea touchArea2 = TouchArea.CENTER;
        this.f16240y1 = touchArea2;
        return touchArea2;
    }

    private boolean i(RectF rectF, c cVar) {
        RectF rectFG = g(cVar.a());
        if (rectFG == null) {
            return false;
        }
        float fA = a0.a(10.0f, getContext());
        if (Math.abs(rectF.left - rectFG.left) <= fA) {
            return false;
        }
        if (Math.abs(rectF.top - rectFG.top) <= fA) {
            return false;
        }
        if (Math.abs(rectF.right - rectFG.right) <= fA) {
            return false;
        }
        return !((Math.abs(rectF.bottom - rectFG.bottom) > fA ? 1 : (Math.abs(rectF.bottom - rectFG.bottom) == fA ? 0 : -1)) <= 0);
    }

    private void j(hf.a aVar) {
        if (aVar == null) {
            return;
        }
        float fC = aVar.c() - this.f16241z.left;
        float fC2 = aVar.c() - this.f16241z.right;
        float fD = aVar.d() - this.f16241z.top;
        float fD2 = aVar.d() - this.f16241z.bottom;
        if (fC < 0.0f) {
            aVar.a(fC);
        }
        if (fC2 > 0.0f) {
            aVar.a(fC2);
        }
        if (fD < 0.0f) {
            aVar.b(fD);
        }
        if (fD2 > 0.0f) {
            aVar.b(fD2);
        }
    }

    private boolean k(float f11) {
        RectF rectF = this.f16241z;
        return f11 - rectF.left >= 0.0f && f11 - rectF.right <= 0.0f;
    }

    private boolean l(float f11) {
        RectF rectF = this.f16241z;
        return f11 - rectF.top >= 0.0f && f11 - rectF.bottom <= 0.0f;
    }

    private float m(float f11, float f12, float f13, float f14) {
        return (f11 < f12 || f11 > f13) ? f14 : f11;
    }

    private List<hf.a> n(RectF rectF) {
        ArrayList arrayList = new ArrayList();
        hf.a aVar = new hf.a(0, rectF.left, rectF.top);
        hf.a aVar2 = new hf.a(1, rectF.right, rectF.top);
        hf.a aVar3 = new hf.a(2, rectF.right, rectF.bottom);
        hf.a aVar4 = new hf.a(3, rectF.left, rectF.bottom);
        arrayList.add(aVar);
        arrayList.add(aVar2);
        arrayList.add(aVar3);
        arrayList.add(aVar4);
        return arrayList;
    }

    private int o(int i11) {
        return (int) a0.a(i11, getContext());
    }

    @NonNull
    private Path p(c cVar, Path path) {
        List<hf.a> listA = cVar.a();
        if (listA != null && !listA.isEmpty()) {
            if (listA.size() != 1) {
                hf.a aVar = listA.get(0);
                path.moveTo(aVar.c(), aVar.d());
                for (int i11 = 1; i11 < listA.size(); i11++) {
                    hf.a aVar2 = listA.get(i11);
                    path.lineTo(aVar2.c(), aVar2.d());
                }
                path.close();
            }
        }
        return path;
    }

    private void q(Canvas canvas, c cVar, Path path) {
        this.f16227o.setAntiAlias(true);
        this.f16227o.setFilterBitmap(true);
        this.f16227o.setStyle(Paint.Style.STROKE);
        if (G(cVar)) {
            this.f16227o.setColor(this.f16237x);
        } else if (this.f16221f.get(cVar) != null) {
            this.f16227o.setColor(this.f16221f.get(cVar).intValue());
        } else {
            this.f16227o.setColor(this.f16234v);
        }
        this.f16227o.setStrokeWidth(this.f16235v1);
        canvas.drawPath(path, this.f16227o);
        if (G(cVar)) {
            t(canvas, cVar);
        }
    }

    private void r(Canvas canvas, Path path) {
        this.f16232r.setStyle(Paint.Style.FILL);
        this.f16232r.setXfermode(this.f16215b);
        canvas.drawPath(path, this.f16232r);
    }

    private void s(Canvas canvas, c cVar) {
        float fD;
        int i11;
        this.f16231q.setStyle(Paint.Style.FILL);
        this.f16231q.setColor(this.f16225i2 ? -1 : -1157627904);
        List<hf.a> listA = cVar.a();
        if (listA == null) {
            return;
        }
        for (hf.a aVar : listA) {
            float fC = aVar.c();
            if (this.f16225i2) {
                fD = aVar.d();
                int i12 = this.f16216b1;
                i11 = i12 + (i12 / 4);
            } else {
                fD = aVar.d() + 2.0f;
                i11 = this.f16216b1;
            }
            canvas.drawCircle(fC, fD, i11, this.f16231q);
        }
    }

    private void setCenter(PointF pointF) {
        this.A = pointF;
    }

    private void setScale(float f11) {
        this.P = f11;
    }

    private void t(Canvas canvas, c cVar) {
        s(canvas, cVar);
        this.f16228p.setStyle(Paint.Style.FILL);
        this.f16228p.setColor(this.f16237x);
        List<hf.a> listA = cVar.a();
        if (listA == null) {
            return;
        }
        for (hf.a aVar : listA) {
            canvas.drawCircle(aVar.c(), aVar.d(), this.f16216b1, this.f16228p);
        }
    }

    private void u(Canvas canvas) {
        this.f16223i.setAntiAlias(true);
        this.f16223i.setFilterBitmap(true);
        this.f16223i.setColor(this.f16233s);
        this.f16223i.setAlpha(BR.maybeLater);
        this.f16223i.setMaskFilter(this.f16218c);
        this.f16223i.setStyle(Paint.Style.FILL);
        canvas.drawRect(this.f16241z, this.f16223i);
    }

    private void v(Canvas canvas) {
        for (c cVar : this.f16220e) {
            this.B.reset();
            r(canvas, p(cVar, this.B));
        }
        for (c cVar2 : this.f16220e) {
            this.B.reset();
            q(canvas, cVar2, p(cVar2, this.B));
        }
    }

    @Nullable
    private hf.a w(float f11, float f12, c cVar) {
        List<hf.a> listA;
        if (cVar != null && (listA = cVar.a()) != null && !listA.isEmpty()) {
            float f13 = (this.f16216b1 * 2) + this.M1;
            for (hf.a aVar : listA) {
                float fC = aVar.c() - f11;
                float fD = aVar.d() - f12;
                if (Math.sqrt((fC * fC) + (fD * fD)) < f13) {
                    return aVar;
                }
            }
        }
        return null;
    }

    private float x(float f11) {
        return y(f11, this.W, this.f16229p0);
    }

    private float y(float f11, float f12, float f13) {
        return f11 % 180.0f == 0.0f ? f13 : f12;
    }

    private float z(float f11) {
        return A(f11, this.W, this.f16229p0);
    }

    public void Q() {
        this.f16220e.clear();
        this.f16221f.clear();
        this.f16222g = null;
    }

    public void R() {
        S(getLatestViewPort());
    }

    public void S(@Nullable c cVar) {
        if (cVar != null) {
            this.f16220e.remove(cVar);
            if (this.f16221f.containsKey(cVar)) {
                this.f16221f.remove(cVar);
            }
            if (cVar == getSelectedViewPort()) {
                setSelectedViewPort(null);
            }
            b bVar = this.f16219d;
            if (bVar != null) {
                bVar.e(cVar);
            }
        }
    }

    public void V() {
        invalidate();
    }

    public void a() {
        float f11 = this.f16230p1 / 2.0f;
        PointF pointF = this.A;
        float f12 = pointF.x;
        float f13 = pointF.y;
        RectF rectFD = d(new RectF(f12 - f11, f13 - f11, f12 + f11, f13 + f11), new Matrix());
        P(rectFD);
        c cVar = new c(n(e(rectFD)));
        setSelectedViewPort(cVar);
        this.f16220e.add(cVar);
        b bVar = this.f16219d;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }

    public void b(List<hf.a> list) {
        c cVar = new c(list);
        this.f16220e.add(cVar);
        b bVar = this.f16219d;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }

    public void c(List<hf.a> list, boolean z11) {
        c cVar = new c(list);
        this.f16220e.add(cVar);
        this.f16221f.put(cVar, Integer.valueOf(z11 ? -7970575 : -16724812));
        b bVar = this.f16219d;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }

    @Nullable
    public RectF getContentRect() {
        return this.f16241z;
    }

    @Nullable
    public c getLatestViewPort() {
        if (this.f16220e.isEmpty()) {
            return null;
        }
        return this.f16220e.get(r0.size() - 1);
    }

    public c getSelectedViewPort() {
        return this.f16222g;
    }

    public int getViewPortCount() {
        return this.f16220e.size();
    }

    @NonNull
    public List<c> getViewPorts() {
        return this.f16220e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f16214a) {
            T();
            u(canvas);
            v(canvas);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        U(this.L, this.M);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        setMeasuredDimension(size, size2);
        this.L = (size - getPaddingLeft()) - getPaddingRight();
        this.M = (size2 - getPaddingTop()) - getPaddingBottom();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f16238x1 = savedState.f16242a;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f16242a = this.f16238x1;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c selectedViewPort;
        if (!this.f16214a || this.f16217b2) {
            return false;
        }
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 2 || actionMasked == 3 || actionMasked == 1) {
            selectedViewPort = getSelectedViewPort();
        } else {
            selectedViewPort = B(motionEvent);
            if (selectedViewPort == null) {
                this.f16240y1 = TouchArea.OUT_OF_BOUNDS;
                if (this.f16225i2) {
                    this.f16222g = null;
                    b bVar = this.f16219d;
                    if (bVar != null) {
                        bVar.d();
                    }
                    V();
                }
                return false;
            }
            setSelectedViewPort(selectedViewPort);
        }
        V();
        if (actionMasked == 0) {
            L(motionEvent, selectedViewPort);
            return this.f16240y1 != TouchArea.OUT_OF_BOUNDS;
        }
        if (actionMasked == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            O(motionEvent);
            b bVar2 = this.f16219d;
            if (bVar2 != null) {
                bVar2.b(selectedViewPort, false);
            }
            return true;
        }
        if (actionMasked == 2) {
            boolean zM = M(motionEvent, selectedViewPort);
            if (this.f16240y1 != TouchArea.OUT_OF_BOUNDS) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            b bVar3 = this.f16219d;
            if (bVar3 != null && zM) {
                bVar3.b(selectedViewPort, true);
            }
            return true;
        }
        if (actionMasked != 3) {
            if (actionMasked != 6) {
                return false;
            }
            N(motionEvent);
            return true;
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        K();
        b bVar4 = this.f16219d;
        if (bVar4 != null) {
            bVar4.b(selectedViewPort, false);
        }
        return true;
    }

    public void setFrameColorBlue() {
        this.f16234v = -7970575;
        this.f16236w = -7970575;
        this.f16237x = -7970575;
    }

    public void setFrameColorGreen() {
        this.f16234v = -16724812;
        this.f16236w = -16724812;
        this.f16237x = -16724812;
    }

    public void setSelectedViewPort(c cVar) {
        int iIndexOf;
        this.f16222g = cVar;
        if (cVar != null && (iIndexOf = getViewPorts().indexOf(cVar)) != -1) {
            J(iIndexOf, getViewPorts());
        }
        b bVar = this.f16219d;
        if (bVar != null) {
            bVar.c(cVar);
        }
    }

    public void setViewPortLayoutListener(b bVar) {
        this.f16219d = bVar;
    }

    public ViewPortLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16214a = false;
        this.f16215b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f16218c = new BlurMaskFilter(4.0f, BlurMaskFilter.Blur.NORMAL);
        this.f16220e = new ArrayList();
        this.f16221f = new HashMap();
        this.f16239y = null;
        this.A = new PointF();
        this.L = 0;
        this.M = 0;
        this.P = 1.0f;
        this.Q = 0.0f;
        this.W = 0.0f;
        this.f16229p0 = 0.0f;
        this.f16235v1 = 2.0f;
        this.f16240y1 = TouchArea.OUT_OF_BOUNDS;
        this.M1 = 0;
        this.V1 = -1;
        this.f16217b2 = false;
        this.f16225i2 = false;
        D(context, attributeSet, 0);
    }

    public ViewPortLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16214a = false;
        this.f16215b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f16218c = new BlurMaskFilter(4.0f, BlurMaskFilter.Blur.NORMAL);
        this.f16220e = new ArrayList();
        this.f16221f = new HashMap();
        this.f16239y = null;
        this.A = new PointF();
        this.L = 0;
        this.M = 0;
        this.P = 1.0f;
        this.Q = 0.0f;
        this.W = 0.0f;
        this.f16229p0 = 0.0f;
        this.f16235v1 = 2.0f;
        this.f16240y1 = TouchArea.OUT_OF_BOUNDS;
        this.M1 = 0;
        this.V1 = -1;
        this.f16217b2 = false;
        this.f16225i2 = false;
        D(context, attributeSet, i11);
    }
}
