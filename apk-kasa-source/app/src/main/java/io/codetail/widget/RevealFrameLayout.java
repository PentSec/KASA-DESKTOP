package io.codetail.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public class RevealFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Path f78701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f78702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f78704d;

    public RevealFrameLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j11) {
        if (this.f78703c) {
            throw null;
        }
        return super.drawChild(canvas, view, j11);
    }

    public float getRevealRadius() {
        return this.f78704d;
    }

    public void setRevealRadius(float f11) {
        this.f78704d = f11;
        throw null;
    }

    public RevealFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RevealFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f78702b = new Rect();
        this.f78701a = new Path();
    }
}
