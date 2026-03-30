package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.SubtitleView;
import h3.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class CanvasSubtitleOutput extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<t0> f6012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<h3.a> f6013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f6016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6017f;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    private static h3.a b(h3.a cue) {
        a.b bVarP = cue.a().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        if (cue.f76987f == 0) {
            bVarP.h(1.0f - cue.f76986e, 0);
        } else {
            bVarP.h((-cue.f76986e) - 1.0f, 1);
        }
        int i11 = cue.f76988g;
        if (i11 == 0) {
            bVarP.i(2);
        } else if (i11 == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void a(List<h3.a> cues, b style, float textSize, int textSizeType, float bottomPaddingFraction) {
        this.f6013b = cues;
        this.f6016e = style;
        this.f6015d = textSize;
        this.f6014c = textSizeType;
        this.f6017f = bottomPaddingFraction;
        while (this.f6012a.size() < cues.size()) {
            this.f6012a.add(new t0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<h3.a> list = this.f6013b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i11 = paddingBottom - paddingTop;
        float fH = w0.h(this.f6014c, this.f6015d, height, i11);
        if (fH <= 0.0f) {
            return;
        }
        int size = list.size();
        int i12 = 0;
        while (i12 < size) {
            h3.a aVarB = list.get(i12);
            if (aVarB.f76997p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            h3.a aVar = aVarB;
            int i13 = paddingBottom;
            this.f6012a.get(i12).b(aVar, this.f6016e, fH, w0.h(aVar.f76995n, aVar.f76996o, height, i11), this.f6017f, canvas, paddingLeft, paddingTop, width, i13);
            i12++;
            size = size;
            i11 = i11;
            paddingBottom = i13;
            width = width;
        }
    }

    public CanvasSubtitleOutput(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f6012a = new ArrayList();
        this.f6013b = Collections.emptyList();
        this.f6014c = 0;
        this.f6015d = 0.0533f;
        this.f6016e = b.f6248g;
        this.f6017f = 0.08f;
    }
}
