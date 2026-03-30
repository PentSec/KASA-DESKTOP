package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class e<K, V> {

    @GuardedBy("instances")
    private final Map<K, V> zza = new HashMap();

    @KeepForSdk
    protected abstract V create(K k11);

    @KeepForSdk
    public V get(K k11) {
        synchronized (this.zza) {
            if (this.zza.containsKey(k11)) {
                return this.zza.get(k11);
            }
            V vCreate = create(k11);
            this.zza.put(k11, vCreate);
            return vCreate;
        }
    }
}
