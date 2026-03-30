package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    private final boolean inside;
    private final float size;

    public TriangleEdgeTreatment(float f11, boolean z11) {
        this.size = f11;
        this.inside = z11;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f11, float f12, float f13, @NonNull ShapePath shapePath) {
        shapePath.lineTo(f12 - (this.size * f13), 0.0f);
        shapePath.lineTo(f12, (this.inside ? this.size : -this.size) * f13);
        shapePath.lineTo(f12 + (this.size * f13), 0.0f);
        shapePath.lineTo(f11, 0.0f);
    }
}
