package com.google.android.exoplayer2.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: CaptionStyleCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f6248g = new b(-1, ViewCompat.MEASURED_STATE_MASK, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Typeface f6254f;

    public b(int foregroundColor, int backgroundColor, int windowColor, int edgeType, int edgeColor, @Nullable Typeface typeface) {
        this.f6249a = foregroundColor;
        this.f6250b = backgroundColor;
        this.f6251c = windowColor;
        this.f6252d = edgeType;
        this.f6253e = edgeColor;
        this.f6254f = typeface;
    }

    @RequiresApi(19)
    public static b a(CaptioningManager.CaptionStyle captionStyle) {
        return com.google.android.exoplayer2.util.s0.f6669a >= 21 ? c(captionStyle) : b(captionStyle);
    }

    @RequiresApi(19)
    private static b b(CaptioningManager.CaptionStyle captionStyle) {
        return new b(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @RequiresApi(21)
    private static b c(CaptioningManager.CaptionStyle captionStyle) {
        return new b(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f6248g.f6249a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f6248g.f6250b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f6248g.f6251c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f6248g.f6252d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f6248g.f6253e, captionStyle.getTypeface());
    }
}
