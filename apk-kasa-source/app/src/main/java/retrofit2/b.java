package retrofit2;

import java.io.IOException;
import okhttp3.Request;

/* JADX INFO: compiled from: Call.java */
/* JADX INFO: loaded from: classes8.dex */
public interface b<T> extends Cloneable {
    void cancel();

    /* JADX INFO: renamed from: clone */
    b<T> mo179clone();

    v<T> execute() throws IOException;

    void i(d<T> dVar);

    boolean isCanceled();

    Request request();
}
