package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Dimension;
import androidx.annotation.Nullable;
import h3.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout implements h3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<h3.a> f6207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f6208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6213g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6214i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f6215k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f6216o;

    interface a {
        void a(List<h3.a> cues, b style, float defaultTextSize, int defaultTextSizeType, float bottomPaddingFraction);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private void A(int textSizeType, float textSize) {
        this.f6209c = textSizeType;
        this.f6210d = textSize;
        B();
    }

    private void B() {
        this.f6215k.a(getCuesWithStylingPreferencesApplied(), this.f6208b, this.f6210d, this.f6209c, this.f6211e);
    }

    private h3.a d(h3.a cue) {
        a.b bVarA = cue.a();
        if (!this.f6212f) {
            w0.e(bVarA);
        } else if (!this.f6213g) {
            w0.f(bVarA);
        }
        return bVarA.a();
    }

    private List<h3.a> getCuesWithStylingPreferencesApplied() {
        if (this.f6212f && this.f6213g) {
            return this.f6207a;
        }
        ArrayList arrayList = new ArrayList(this.f6207a.size());
        for (int i11 = 0; i11 < this.f6207a.size(); i11++) {
            arrayList.add(d(this.f6207a.get(i11)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (com.google.android.exoplayer2.util.s0.f6669a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private b getUserCaptionStyle() {
        if (com.google.android.exoplayer2.util.s0.f6669a < 19 || isInEditMode()) {
            return b.f6248g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? b.f6248g : b.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T view) {
        removeView(this.f6216o);
        View view2 = this.f6216o;
        if (view2 instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view2).g();
        }
        this.f6216o = view;
        this.f6215k = view;
        addView(view);
    }

    public void setApplyEmbeddedFontSizes(boolean applyEmbeddedFontSizes) {
        this.f6213g = applyEmbeddedFontSizes;
        B();
    }

    public void setApplyEmbeddedStyles(boolean applyEmbeddedStyles) {
        this.f6212f = applyEmbeddedStyles;
        B();
    }

    public void setBottomPaddingFraction(float bottomPaddingFraction) {
        this.f6211e = bottomPaddingFraction;
        B();
    }

    public void setCues(@Nullable List<h3.a> cues) {
        if (cues == null) {
            cues = Collections.emptyList();
        }
        this.f6207a = cues;
        B();
    }

    public void setFixedTextSize(@Dimension int unit, float size) {
        Context context = getContext();
        A(2, TypedValue.applyDimension(unit, size, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void setFractionalTextSize(float fractionOfHeight) {
        setFractionalTextSize(fractionOfHeight, false);
    }

    public void setStyle(b style) {
        this.f6208b = style;
        B();
    }

    public void setUserDefaultStyle() {
        setStyle(getUserCaptionStyle());
    }

    public void setUserDefaultTextSize() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setViewType(int viewType) {
        if (this.f6214i == viewType) {
            return;
        }
        if (viewType == 1) {
            setView(new CanvasSubtitleOutput(getContext()));
        } else {
            if (viewType != 2) {
                throw new IllegalArgumentException();
            }
            setView(new WebViewSubtitleOutput(getContext()));
        }
        this.f6214i = viewType;
    }

    @Override // h3.j
    public void t(List<h3.a> cues) {
        setCues(cues);
    }

    public SubtitleView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f6207a = Collections.emptyList();
        this.f6208b = b.f6248g;
        this.f6209c = 0;
        this.f6210d = 0.0533f;
        this.f6211e = 0.08f;
        this.f6212f = true;
        this.f6213g = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context);
        this.f6215k = canvasSubtitleOutput;
        this.f6216o = canvasSubtitleOutput;
        addView(canvasSubtitleOutput);
        this.f6214i = 1;
    }

    public void setFractionalTextSize(float f11, boolean z11) {
        A(z11 ? 1 : 0, f11);
    }
}
