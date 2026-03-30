package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.l;
import g.p;

/* JADX INFO: compiled from: SolidLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends a {
    private final Path A;
    private final Layer B;

    @Nullable
    private g.a<ColorFilter, ColorFilter> C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final RectF f2516x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f2517y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float[] f2518z;

    f(com.airbnb.lottie.g gVar, Layer layer) {
        super(gVar, layer);
        this.f2516x = new RectF();
        e.a aVar = new e.a();
        this.f2517y = aVar;
        this.f2518z = new float[8];
        this.A = new Path();
        this.B = layer;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(layer.m());
    }

    @Override // com.airbnb.lottie.model.layer.a, i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        super.a(t11, cVar);
        if (t11 == l.C) {
            if (cVar == null) {
                this.C = null;
            } else {
                this.C = new p(cVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        super.b(rectF, matrix, z11);
        this.f2516x.set(0.0f, 0.0f, this.B.o(), this.B.n());
        this.f2494m.mapRect(this.f2516x);
        rectF.set(this.f2516x);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i11) {
        int iAlpha = Color.alpha(this.B.m());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i11 / 255.0f) * (((iAlpha / 255.0f) * (this.f2503v.h() == null ? 100 : this.f2503v.h().h().intValue())) / 100.0f) * 255.0f);
        this.f2517y.setAlpha(iIntValue);
        g.a<ColorFilter, ColorFilter> aVar = this.C;
        if (aVar != null) {
            this.f2517y.setColorFilter(aVar.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f2518z;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.B.o();
            float[] fArr2 = this.f2518z;
            fArr2[3] = 0.0f;
            fArr2[4] = this.B.o();
            this.f2518z[5] = this.B.n();
            float[] fArr3 = this.f2518z;
            fArr3[6] = 0.0f;
            fArr3[7] = this.B.n();
            matrix.mapPoints(this.f2518z);
            this.A.reset();
            Path path = this.A;
            float[] fArr4 = this.f2518z;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.A;
            float[] fArr5 = this.f2518z;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.A;
            float[] fArr6 = this.f2518z;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.A;
            float[] fArr7 = this.f2518z;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.A;
            float[] fArr8 = this.f2518z;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.A.close();
            canvas.drawPath(this.A, this.f2517y);
        }
    }
}
