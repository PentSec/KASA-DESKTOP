package pk0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: compiled from: ServiceConnection.java */
/* JADX INFO: loaded from: classes8.dex */
public interface b {
    InputStream a();

    List b() throws IOException;

    int c() throws IOException;

    void d(String str, String str2) throws IOException;

    void disconnect() throws IOException;

    void e(String str) throws IOException;

    void f(int i11);

    InputStream g() throws IOException;

    OutputStream h() throws IOException;
}
