package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: compiled from: DataRewinder.java */
/* JADX INFO: loaded from: classes.dex */
public interface e<T> {

    /* JADX INFO: compiled from: DataRewinder.java */
    public interface a<T> {
        @NonNull
        e<T> a(@NonNull T t11);

        @NonNull
        Class<T> getDataClass();
    }

    void a();

    @NonNull
    T b() throws IOException;
}
