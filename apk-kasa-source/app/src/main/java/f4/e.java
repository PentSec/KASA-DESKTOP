package f4;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzeg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzem;
import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.android.gms.vision.barcode.BarcodeDetector;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.internal.BarcodeScannerOptionsParcel;
import com.google.mlkit.vision.common.internal.VisionImageMetadataParcel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.google.mlkit.common.sdkinternal.g<List<e4.a>, g4.a> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final h4.d f75656j = h4.d.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    private static boolean f75657k = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f75658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e4.b f75659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzeg f75660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h4.a f75661g = new h4.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private a f75662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private BarcodeDetector f75663i;

    public e(@NonNull com.google.mlkit.common.sdkinternal.i iVar, @NonNull e4.b bVar) {
        Preconditions.checkNotNull(iVar, "MlKitContext can not be null");
        Preconditions.checkNotNull(bVar, "BarcodeScannerOptions can not be null");
        this.f75658d = iVar.b();
        this.f75659e = bVar;
        this.f75660f = (zzeg) iVar.a(zzeg.class);
    }

    private static synchronized Frame k(@NonNull g4.a aVar) throws MlKitException {
        if (aVar.d() == -1) {
            return new Frame.Builder().setBitmap(aVar.b()).setRotation(aVar.g()).build();
        }
        if (aVar.d() == 17) {
            return new Frame.Builder().setImageData(aVar.c(), aVar.h(), aVar.e(), 17).setRotation(h4.b.a(aVar.g())).build();
        }
        if (aVar.d() == 842094169) {
            return new Frame.Builder().setImageData(h4.c.d().b(aVar, false), aVar.h(), aVar.e(), 17).setRotation(h4.b.a(aVar.g())).build();
        }
        if (aVar.d() == 35) {
            return new Frame.Builder().setImageData(aVar.f()[0].getBuffer(), aVar.h(), aVar.e(), 17).setRotation(h4.b.a(aVar.g())).build();
        }
        return new Frame.Builder().setBitmap(h4.c.d().c(aVar)).build();
    }

    @WorkerThread
    private final void l(final zzbv zzbvVar, long j11, @NonNull final g4.a aVar, @Nullable List<e4.a> list) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            for (e4.a aVar2 : list) {
                arrayList.add(aVar2.d());
                arrayList2.add(aVar2.e());
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j11;
        this.f75660f.zza(new zzeg.zza(this, jElapsedRealtime, zzbvVar, arrayList, arrayList2, aVar) { // from class: f4.d

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final e f75650a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f75651b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final zzbv f75652c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final List f75653d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final List f75654e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final g4.a f75655f;

            {
                this.f75650a = this;
                this.f75651b = jElapsedRealtime;
                this.f75652c = zzbvVar;
                this.f75653d = arrayList;
                this.f75654e = arrayList2;
                this.f75655f = aVar;
            }

            @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeg.zza
            public final zzbl.zzad.zza zza() {
                return this.f75650a.i(this.f75651b, this.f75652c, this.f75653d, this.f75654e, this.f75655f);
            }
        }, zzbw.ON_DEVICE_BARCODE_DETECT);
        zzbl.zzc.zzb.zza zzaVarZza = zzbl.zzc.zzb.zza().zza(zzbvVar).zza(f75657k);
        h4.d dVar = f75656j;
        this.f75660f.zza((zzbl.zzc.zzb) ((zzga) zzaVarZza.zza(zzem.zza(dVar.b(aVar), dVar.c(aVar))).zza(this.f75659e.c()).zza(arrayList).zzb(arrayList2).zzg()), jElapsedRealtime, zzbw.AGGREGATED_ON_DEVICE_BARCODE_DETECTION, new zzeg.zzb(this) { // from class: f4.g

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final e f75664a;

            {
                this.f75664a = this;
            }

            @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeg.zzb
            public final zzbl.zzad.zza zza(Object obj, int i11, zzbl.zzab zzabVar) {
                return this.f75664a.j((zzbl.zzc.zzb) obj, i11, zzabVar);
            }
        });
    }

    @Nullable
    @VisibleForTesting
    private final a m() throws MlKitException {
        if (DynamiteModule.getLocalVersion(this.f75658d, ModuleDescriptor.MODULE_ID) <= 0) {
            return null;
        }
        try {
            return j.asInterface(DynamiteModule.load(this.f75658d, DynamiteModule.PREFER_LOCAL, ModuleDescriptor.MODULE_ID).instantiate("com.google.mlkit.vision.barcode.BarcodeScannerCreator")).newBarcodeScanner(new BarcodeScannerOptionsParcel(this.f75659e.a()));
        } catch (RemoteException | DynamiteModule.LoadingException e11) {
            throw new MlKitException("Failed to load barcode scanner module.", 14, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.mlkit.common.sdkinternal.g
    @WorkerThread
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final synchronized List<e4.a> h(@NonNull g4.a aVar) throws MlKitException {
        ArrayList arrayList;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f75661g.a(aVar);
        Frame frameK = k(aVar);
        arrayList = new ArrayList();
        if (this.f75662h != null) {
            try {
                Iterator it = ((List) ObjectWrapper.unwrap(this.f75662h.a(ObjectWrapper.wrap(frameK), new VisionImageMetadataParcel(frameK.getMetadata().getWidth(), frameK.getMetadata().getHeight(), 0, SystemClock.elapsedRealtime(), frameK.getMetadata().getRotation())))).iterator();
                while (it.hasNext()) {
                    arrayList.add(new e4.a((f) it.next()));
                }
            } catch (RemoteException e11) {
                throw new MlKitException("Failed to run barcode scanner.", 14, e11);
            }
        } else {
            BarcodeDetector barcodeDetector = this.f75663i;
            if (barcodeDetector == null) {
                l(zzbv.UNKNOWN_ERROR, jElapsedRealtime, aVar, null);
                throw new MlKitException("Model source is unavailable. Please load the model resource first.", 14);
            }
            if (!barcodeDetector.isOperational()) {
                l(zzbv.MODEL_NOT_DOWNLOADED, jElapsedRealtime, aVar, null);
                throw new MlKitException("Waiting for the barcode scanning model to be downloaded. Please wait.", 14);
            }
            SparseArray<Barcode> sparseArrayDetect = this.f75663i.detect(frameK);
            for (int i11 = 0; i11 < sparseArrayDetect.size(); i11++) {
                arrayList.add(new e4.a(new h(sparseArrayDetect.get(sparseArrayDetect.keyAt(i11)))));
            }
        }
        l(zzbv.NO_ERROR, jElapsedRealtime, aVar, arrayList);
        f75657k = false;
        return arrayList;
    }

    private final boolean o() {
        return this.f75662h != null;
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    @WorkerThread
    public final synchronized void b() throws MlKitException {
        if (this.f75662h == null) {
            this.f75662h = m();
        }
        a aVar = this.f75662h;
        if (aVar == null) {
            if (this.f75663i == null) {
                this.f75663i = new BarcodeDetector.Builder(this.f75658d).setBarcodeFormats(this.f75659e.a()).build();
            }
        } else {
            try {
                aVar.a_();
            } catch (RemoteException e11) {
                throw new MlKitException("Failed to start barcode scanner pipeline.", 14, e11);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018 A[Catch: all -> 0x0022, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0006, B:10:0x0012, B:11:0x0014, B:13:0x0018, B:14:0x001d, B:9:0x000b), top: B:20:0x0001, inners: #1 }] */
    @Override // com.google.mlkit.common.sdkinternal.k
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void d() {
        /*
            r4 = this;
            monitor-enter(r4)
            f4.a r0 = r4.f75662h     // Catch: java.lang.Throwable -> L22
            r1 = 0
            if (r0 == 0) goto L14
            r0.zzb()     // Catch: android.os.RemoteException -> La java.lang.Throwable -> L22
            goto L12
        La:
            r0 = move-exception
            java.lang.String r2 = "BarcodeScannerTask"
            java.lang.String r3 = "Failed to stop barcode scanner pipeline."
            android.util.Log.e(r2, r3, r0)     // Catch: java.lang.Throwable -> L22
        L12:
            r4.f75662h = r1     // Catch: java.lang.Throwable -> L22
        L14:
            com.google.android.gms.vision.barcode.BarcodeDetector r0 = r4.f75663i     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L1d
            r0.release()     // Catch: java.lang.Throwable -> L22
            r4.f75663i = r1     // Catch: java.lang.Throwable -> L22
        L1d:
            r0 = 1
            f4.e.f75657k = r0     // Catch: java.lang.Throwable -> L22
            monitor-exit(r4)
            return
        L22:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.e.d():void");
    }

    final /* synthetic */ zzbl.zzad.zza i(long j11, zzbv zzbvVar, List list, List list2, g4.a aVar) {
        return zzbl.zzad.zzb().zza(o()).zza(zzbl.zzao.zza().zza(zzbl.zzaf.zza().zza(j11).zza(zzbvVar).zza(f75657k).zzb(true).zzc(true)).zza(this.f75659e.c()).zza(list).zzb(list2).zza(zzem.zza(aVar.d(), f75656j.c(aVar))));
    }

    final /* synthetic */ zzbl.zzad.zza j(zzbl.zzc.zzb zzbVar, int i11, zzbl.zzab zzabVar) {
        return zzbl.zzad.zzb().zza(o()).zza(zzbl.zzc.zza().zza(i11).zza(zzbVar).zza(zzabVar));
    }
}
