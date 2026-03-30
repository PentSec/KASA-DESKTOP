package h4;

import android.annotation.TargetApi;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final GmsLogger f77035a = new GmsLogger("MLKitImageUtils", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f77036b = new d();

    private d() {
    }

    @KeepForSdk
    public static d a() {
        return f77036b;
    }

    @KeepForSdk
    public int b(@NonNull g4.a aVar) {
        return aVar.d();
    }

    @KeepForSdk
    @TargetApi(19)
    public int c(@NonNull g4.a aVar) {
        if (aVar.d() == -1) {
            return aVar.b().getAllocationByteCount();
        }
        if (aVar.d() == 17 || aVar.d() == 842094169) {
            return aVar.c().limit();
        }
        if (aVar.d() == 35) {
            return (aVar.f()[0].getBuffer().limit() * 3) / 2;
        }
        return 0;
    }
}
