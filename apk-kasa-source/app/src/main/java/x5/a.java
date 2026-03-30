package x5;

import i6.c;
import i6.d;
import i6.g;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f92494a = d.e(a.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static InputStream f92495b = new ByteArrayInputStream(new byte[0]);

    private a() {
    }

    public static void a(InputStream inputStream) {
        b(inputStream, f92494a);
    }

    public static void b(InputStream inputStream, g gVar) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                if (gVar.f(c.f77867l)) {
                    gVar.i(c.f77867l, "InputStream close FAILED.", e11);
                }
            }
        }
    }
}
