package io.codetail.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public class RevealLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Path f78705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f78706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f78708d;

    public RevealLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j11) {
        if (this.f78707c) {
            throw null;
        }
        return super.drawChild(canvas, view, j11);
    }

    public float getRevealRadius() {
        return this.f78708d;
    }

    public void setRevealRadius(float f11) {
        this.f78708d = f11;
        throw null;
    }

    public RevealLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RevealLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        this.f78706b = new Rect();
        this.f78705a = new Path();
    }
}
