package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import java.io.IOException;

/* JADX INFO: compiled from: AssetPathFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f2753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f2754c;

    public b(AssetManager assetManager, String str) {
        this.f2753b = assetManager;
        this.f2752a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public void a() {
        T t11 = this.f2754c;
        if (t11 == null) {
            return;
        }
        try {
            b(t11);
        } catch (IOException unused) {
        }
    }

    protected abstract void b(T t11) throws IOException;

    protected abstract T c(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(@NonNull Priority priority, @NonNull d.a<? super T> aVar) {
        try {
            T tC = c(this.f2753b, this.f2752a);
            this.f2754c = tC;
            aVar.b(tC);
        } catch (IOException e11) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e11);
            }
            aVar.c(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
