package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.layer.Layer;
import g.p;
import java.util.ArrayList;
import java.util.List;
import n.j;

/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.airbnb.lottie.model.layer.a {
    private final RectF A;
    private Paint B;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private g.a<Float, Float> f2508x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List<com.airbnb.lottie.model.layer.a> f2509y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f2510z;

    /* JADX INFO: compiled from: CompositionLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2511a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f2511a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2511a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(com.airbnb.lottie.g gVar, Layer layer, List<Layer> list, com.airbnb.lottie.e eVar) {
        int i11;
        com.airbnb.lottie.model.layer.a aVar;
        super(gVar, layer);
        this.f2509y = new ArrayList();
        this.f2510z = new RectF();
        this.A = new RectF();
        this.B = new Paint();
        j.b bVarS = layer.s();
        if (bVarS != null) {
            g.a<Float, Float> aVarA = bVarS.a();
            this.f2508x = aVarA;
            i(aVarA);
            this.f2508x.a(this);
        } else {
            this.f2508x = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(eVar.j().size());
        int size = list.size() - 1;
        com.airbnb.lottie.model.layer.a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            com.airbnb.lottie.model.layer.a aVarU = com.airbnb.lottie.model.layer.a.u(layer2, gVar, eVar);
            if (aVarU != null) {
                longSparseArray.put(aVarU.v().b(), aVarU);
                if (aVar2 != null) {
                    aVar2.E(aVarU);
                    aVar2 = null;
                } else {
                    this.f2509y.add(0, aVarU);
                    int i12 = a.f2511a[layer2.f().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        aVar2 = aVarU;
                    }
                }
            }
            size--;
        }
        for (i11 = 0; i11 < longSparseArray.size(); i11++) {
            com.airbnb.lottie.model.layer.a aVar3 = (com.airbnb.lottie.model.layer.a) longSparseArray.get(longSparseArray.keyAt(i11));
            if (aVar3 != null && (aVar = (com.airbnb.lottie.model.layer.a) longSparseArray.get(aVar3.v().h())) != null) {
                aVar3.F(aVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    protected void D(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        for (int i12 = 0; i12 < this.f2509y.size(); i12++) {
            this.f2509y.get(i12).g(dVar, i11, list, dVar2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void G(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        super.G(f11);
        if (this.f2508x != null) {
            f11 = ((this.f2508x.h().floatValue() * this.f2496o.a().h()) - this.f2496o.a().o()) / (this.f2495n.n().e() + 0.01f);
        }
        if (this.f2508x == null) {
            f11 -= this.f2496o.p();
        }
        if (this.f2496o.t() != 0.0f) {
            f11 /= this.f2496o.t();
        }
        for (int size = this.f2509y.size() - 1; size >= 0; size--) {
            this.f2509y.get(size).G(f11);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        super.a(t11, cVar);
        if (t11 == l.A) {
            if (cVar == null) {
                g.a<Float, Float> aVar = this.f2508x;
                if (aVar != null) {
                    aVar.m(null);
                    return;
                }
                return;
            }
            p pVar = new p(cVar);
            this.f2508x = pVar;
            pVar.a(this);
            i(this.f2508x);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        super.b(rectF, matrix, z11);
        for (int size = this.f2509y.size() - 1; size >= 0; size--) {
            this.f2510z.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f2509y.get(size).b(this.f2510z, this.f2494m, true);
            rectF.union(this.f2510z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    void t(Canvas canvas, Matrix matrix, int i11) {
        com.airbnb.lottie.d.a("CompositionLayer#draw");
        this.A.set(0.0f, 0.0f, this.f2496o.j(), this.f2496o.i());
        matrix.mapRect(this.A);
        boolean z11 = this.f2495n.G() && this.f2509y.size() > 1 && i11 != 255;
        if (z11) {
            this.B.setAlpha(i11);
            j.m(canvas, this.A, this.B);
        } else {
            canvas.save();
        }
        if (z11) {
            i11 = 255;
        }
        for (int size = this.f2509y.size() - 1; size >= 0; size--) {
            if (!this.A.isEmpty() ? canvas.clipRect(this.A) : true) {
                this.f2509y.get(size).d(canvas, matrix, i11);
            }
        }
        canvas.restore();
        com.airbnb.lottie.d.b("CompositionLayer#draw");
    }
}
