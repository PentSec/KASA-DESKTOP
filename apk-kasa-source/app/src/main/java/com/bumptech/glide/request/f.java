package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import o0.k;

/* JADX INFO: compiled from: RequestListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface f<R> {
    boolean a(R r11, Object obj, k<R> kVar, DataSource dataSource, boolean z11);

    boolean j(@Nullable GlideException glideException, Object obj, k<R> kVar, boolean z11);
}
