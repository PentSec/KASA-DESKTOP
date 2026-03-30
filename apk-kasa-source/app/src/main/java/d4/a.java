package d4;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.sdkinternal.i;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GmsLogger f74378b = new GmsLogger("ModelFileHelper", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private static final String f74379c = String.format("com.google.mlkit.%s.models", "automl");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    private static final String f74380d = String.format("com.google.mlkit.%s.models", "translate");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private static final String f74381e = String.format("com.google.mlkit.%s.models", "base");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f74382a;

    public a(i iVar) {
        this.f74382a = iVar;
    }
}
