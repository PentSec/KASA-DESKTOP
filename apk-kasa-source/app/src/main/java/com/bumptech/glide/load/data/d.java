package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: DataFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public interface d<T> {

    /* JADX INFO: compiled from: DataFetcher.java */
    public interface a<T> {
        void b(@Nullable T t11);

        void c(@NonNull Exception exc);
    }

    void a();

    void cancel();

    @NonNull
    DataSource d();

    void e(@NonNull Priority priority, @NonNull a<? super T> aVar);

    @NonNull
    Class<T> getDataClass();
}
