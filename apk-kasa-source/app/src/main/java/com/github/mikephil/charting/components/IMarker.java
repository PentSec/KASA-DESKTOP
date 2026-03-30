package com.github.mikephil.charting.components;

import android.graphics.Canvas;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;

/* JADX INFO: loaded from: classes.dex */
public interface IMarker {
    void draw(Canvas canvas, float f11, float f12);

    MPPointF getOffset();

    MPPointF getOffsetForDrawingAtPoint(float f11, float f12);

    void refreshContent(Entry entry, Highlight highlight);
}
