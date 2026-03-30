package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.l;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface ProgressUpdater {
    @NonNull
    l<Void> updateProgress(@NonNull Context context, @NonNull UUID id2, @NonNull Data data);
}
