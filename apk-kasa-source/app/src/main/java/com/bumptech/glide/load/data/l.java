package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: LocalUriFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f2776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f2777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f2778c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f2777b = contentResolver;
        this.f2776a = uri;
    }

    @Override // com.bumptech.glide.load.data.d
    public void a() {
        T t11 = this.f2778c;
        if (t11 != null) {
            try {
                b(t11);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void b(T t11) throws IOException;

    protected abstract T c(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(@NonNull Priority priority, @NonNull d.a<? super T> aVar) {
        try {
            T tC = c(this.f2776a, this.f2777b);
            this.f2778c = tC;
            aVar.b(tC);
        } catch (FileNotFoundException e11) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e11);
            }
            aVar.c(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
