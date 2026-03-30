package x;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: x.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifDecoder.java */
    public interface InterfaceC0792a {
        @NonNull
        byte[] a(int i11);

        @NonNull
        Bitmap b(int i11, int i12, @NonNull Bitmap.Config config);

        @NonNull
        int[] c(int i11);

        void d(@NonNull Bitmap bitmap);

        void e(@NonNull byte[] bArr);

        void f(@NonNull int[] iArr);
    }

    void a(@NonNull Bitmap.Config config);

    void b();

    int c();

    void clear();

    int d();

    @Nullable
    Bitmap e();

    void f();

    int g();

    @NonNull
    ByteBuffer getData();

    int h();
}
