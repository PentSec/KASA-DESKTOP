package com.google.android.exoplayer2.ui;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: AdOverlayInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f6246c;

    public a(View view, int purpose) {
        this(view, purpose, null);
    }

    public a(View view, int purpose, @Nullable String detailedReason) {
        this.f6244a = view;
        this.f6245b = purpose;
        this.f6246c = detailedReason;
    }
}
