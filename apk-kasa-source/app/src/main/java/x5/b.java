package x5;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: compiled from: ReaderUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static void a(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }
}
