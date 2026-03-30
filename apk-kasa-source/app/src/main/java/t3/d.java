package t3;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ContentMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public interface d {
    @Nullable
    static Uri c(d contentMetadata) {
        String strB = contentMetadata.b("exo_redir", null);
        if (strB == null) {
            return null;
        }
        return Uri.parse(strB);
    }

    static long d(d contentMetadata) {
        return contentMetadata.a("exo_len", -1L);
    }

    long a(String key, long defaultValue);

    @Nullable
    String b(String key, @Nullable String defaultValue);
}
