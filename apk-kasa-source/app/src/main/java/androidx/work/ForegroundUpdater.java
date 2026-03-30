package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.l;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface ForegroundUpdater {
    @NonNull
    l<Void> setForegroundAsync(@NonNull Context context, @NonNull UUID id2, @NonNull ForegroundInfo foregroundInfo);
}
