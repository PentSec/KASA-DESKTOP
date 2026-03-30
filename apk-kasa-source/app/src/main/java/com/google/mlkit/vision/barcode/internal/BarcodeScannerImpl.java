package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzeg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.d;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import e4.b;
import f4.e;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class BarcodeScannerImpl extends MobileVisionBase<List<e4.a>> implements BarcodeScanner {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e4.b f8377f = new b.a().a();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final zzeg f8378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f4.b f8379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f8380c;

        a(zzeg zzegVar, f4.b bVar, d dVar) {
            this.f8378a = zzegVar;
            this.f8379b = bVar;
            this.f8380c = dVar;
        }

        public final BarcodeScannerImpl a(@NonNull e4.b bVar) {
            return new BarcodeScannerImpl(this.f8378a, bVar, this.f8379b.get(bVar), this.f8380c.a(bVar.b()));
        }
    }

    @VisibleForTesting
    BarcodeScannerImpl(@NonNull zzeg zzegVar, @NonNull e4.b bVar, @NonNull e eVar, @NonNull Executor executor) {
        super(eVar, executor);
        zzegVar.zza(zzbl.zzad.zzb().zza((zzbl.zzao) ((zzga) zzbl.zzao.zza().zza(bVar.c()).zzg())), zzbw.ON_DEVICE_BARCODE_CREATE);
    }

    @Override // com.google.mlkit.vision.barcode.BarcodeScanner
    @NonNull
    public Task<List<e4.a>> x(@NonNull g4.a aVar) {
        return super.a(aVar);
    }
}
