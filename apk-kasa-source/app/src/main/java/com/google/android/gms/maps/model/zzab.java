package com.google.android.gms.maps.model;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.maps.zzal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzab extends zzal {
    final /* synthetic */ TileProvider zza;

    zzab(TileOverlayOptions tileOverlayOptions, TileProvider tileProvider) {
        this.zza = tileProvider;
    }

    @Override // com.google.android.gms.internal.maps.zzam
    @Nullable
    public final Tile zzb(int i11, int i12, int i13) {
        return this.zza.getTile(i11, i12, i13);
    }
}
