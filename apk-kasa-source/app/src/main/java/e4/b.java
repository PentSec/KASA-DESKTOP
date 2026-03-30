package e4;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzen;
import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private static final Map<Integer, zzen> f74919c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f74921b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f74922a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f74923b;

        @NonNull
        public b a() {
            return new b(this.f74922a, this.f74923b);
        }
    }

    static {
        HashMap map = new HashMap();
        f74919c = map;
        map.put(1, zzen.CODE_128);
        map.put(2, zzen.CODE_39);
        map.put(4, zzen.CODE_93);
        map.put(8, zzen.CODABAR);
        map.put(16, zzen.DATA_MATRIX);
        map.put(32, zzen.EAN_13);
        map.put(64, zzen.EAN_8);
        map.put(128, zzen.ITF);
        map.put(256, zzen.QR_CODE);
        map.put(512, zzen.UPC_A);
        map.put(1024, zzen.UPC_E);
        map.put(2048, zzen.PDF417);
        map.put(4096, zzen.AZTEC);
    }

    private b(int i11, Executor executor) {
        this.f74920a = i11;
        this.f74921b = executor;
    }

    public final int a() {
        return this.f74920a;
    }

    public final Executor b() {
        return this.f74921b;
    }

    public final zzdv.zza c() {
        ArrayList arrayList = new ArrayList();
        if (this.f74920a == 0) {
            arrayList.addAll(f74919c.values());
        } else {
            for (Map.Entry<Integer, zzen> entry : f74919c.entrySet()) {
                if ((this.f74920a & entry.getKey().intValue()) != 0) {
                    arrayList.add(entry.getValue());
                }
            }
        }
        return (zzdv.zza) ((zzga) zzdv.zza.zza().zza(arrayList).zzg());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f74920a == ((b) obj).f74920a;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f74920a));
    }
}
