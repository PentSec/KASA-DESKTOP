package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import k.i;

/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f.d f2515x;

    e(com.airbnb.lottie.g gVar, Layer layer) {
        super(gVar, layer);
        f.d dVar = new f.d(gVar, this, new i("__container", layer.l(), false));
        this.f2515x = dVar;
        dVar.f(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.model.layer.a
    protected void D(i.d dVar, int i11, List<i.d> list, i.d dVar2) {
        this.f2515x.g(dVar, i11, list, dVar2);
    }

    @Override // com.airbnb.lottie.model.layer.a, f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        super.b(rectF, matrix, z11);
        this.f2515x.b(rectF, this.f2494m, z11);
    }

    @Override // com.airbnb.lottie.model.layer.a
    void t(@NonNull Canvas canvas, Matrix matrix, int i11) {
        this.f2515x.d(canvas, matrix, i11);
    }
}
