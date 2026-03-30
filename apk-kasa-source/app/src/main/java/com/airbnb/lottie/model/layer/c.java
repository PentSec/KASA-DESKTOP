package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.l;
import g.p;
import n.j;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    @Nullable
    private g.a<ColorFilter, ColorFilter> A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Paint f2512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Rect f2513y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Rect f2514z;

    c(com.airbnb.lottie.g gVar, Layer layer) {
        super(gVar, layer);
        this.f2512x = new e.a(3);
        this.f2513y = new Rect();
        this.f2514z = new Rect();
    }

    @Nullable
    private Bitmap J() {
        return this.f2495n.r(this.f2496o.k());
    }

    @Override // com.airbnb.lottie.model.layer.a, i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        super.a(t11, cVar);
        if (t11 == l.C) {
            if (cVar == null) {
                this.A = null;
            } else {
                this.A = new p(cVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        super.b(rectF, matrix, z11);
        if (J() != null) {
            rectF.set(0.0f, 0.0f, r3.getWidth() * j.e(), r3.getHeight() * j.e());
            this.f2494m.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(@NonNull Canvas canvas, Matrix matrix, int i11) {
        Bitmap bitmapJ = J();
        if (bitmapJ == null || bitmapJ.isRecycled()) {
            return;
        }
        float fE = j.e();
        this.f2512x.setAlpha(i11);
        g.a<ColorFilter, ColorFilter> aVar = this.A;
        if (aVar != null) {
            this.f2512x.setColorFilter(aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f2513y.set(0, 0, bitmapJ.getWidth(), bitmapJ.getHeight());
        this.f2514z.set(0, 0, (int) (bitmapJ.getWidth() * fE), (int) (bitmapJ.getHeight() * fE));
        canvas.drawBitmap(bitmapJ, this.f2513y, this.f2514z, this.f2512x);
        canvas.restore();
    }
}
