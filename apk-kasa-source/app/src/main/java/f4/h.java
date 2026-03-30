package f4;

import androidx.annotation.Nullable;
import com.google.android.gms.vision.barcode.Barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Barcode f75665a;

    public h(Barcode barcode) {
        this.f75665a = barcode;
    }

    @Override // f4.f
    @Nullable
    public final String zzc() {
        return this.f75665a.rawValue;
    }

    @Override // f4.f
    public final int zzf() {
        return this.f75665a.format;
    }

    @Override // f4.f
    public final int zzg() {
        return this.f75665a.valueFormat;
    }
}
