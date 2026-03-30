package com.google.android.gms.vision;

import android.util.SparseArray;
import com.google.android.gms.vision.Detector;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class MultiProcessor<T> implements Detector.Processor<T> {
    private int zzat;
    private Factory<T> zzbe;
    private SparseArray<zza> zzbf;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public static class Builder<T> {
        private MultiProcessor<T> zzbh;

        public Builder(Factory<T> factory) {
            MultiProcessor<T> multiProcessor = new MultiProcessor<>();
            this.zzbh = multiProcessor;
            if (factory == null) {
                throw new IllegalArgumentException("No factory supplied.");
            }
            ((MultiProcessor) multiProcessor).zzbe = factory;
        }

        public MultiProcessor<T> build() {
            return this.zzbh;
        }

        public Builder<T> setMaxGapFrames(int i11) {
            if (i11 >= 0) {
                ((MultiProcessor) this.zzbh).zzat = i11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(28);
            sb2.append("Invalid max gap: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public interface Factory<T> {
        Tracker<T> create(T t11);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    class zza {
        private Tracker<T> zzas;
        private int zzaw;

        private zza(MultiProcessor multiProcessor) {
            this.zzaw = 0;
        }

        static /* synthetic */ int zzb(zza zzaVar) {
            int i11 = zzaVar.zzaw;
            zzaVar.zzaw = i11 + 1;
            return i11;
        }

        static /* synthetic */ int zza(zza zzaVar, int i11) {
            zzaVar.zzaw = 0;
            return 0;
        }
    }

    private MultiProcessor() {
        this.zzbf = new SparseArray<>();
        this.zzat = 3;
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void receiveDetections(Detector.Detections<T> detections) {
        SparseArray<T> detectedItems = detections.getDetectedItems();
        for (int i11 = 0; i11 < detectedItems.size(); i11++) {
            int iKeyAt = detectedItems.keyAt(i11);
            T tValueAt = detectedItems.valueAt(i11);
            if (this.zzbf.get(iKeyAt) == null) {
                zza zzaVar = new zza();
                zzaVar.zzas = this.zzbe.create(tValueAt);
                zzaVar.zzas.onNewItem(iKeyAt, tValueAt);
                this.zzbf.append(iKeyAt, zzaVar);
            }
        }
        SparseArray<T> detectedItems2 = detections.getDetectedItems();
        HashSet hashSet = new HashSet();
        for (int i12 = 0; i12 < this.zzbf.size(); i12++) {
            int iKeyAt2 = this.zzbf.keyAt(i12);
            if (detectedItems2.get(iKeyAt2) == null) {
                zza zzaVarValueAt = this.zzbf.valueAt(i12);
                zza.zzb(zzaVarValueAt);
                if (zzaVarValueAt.zzaw >= this.zzat) {
                    zzaVarValueAt.zzas.onDone();
                    hashSet.add(Integer.valueOf(iKeyAt2));
                } else {
                    zzaVarValueAt.zzas.onMissing(detections);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.zzbf.delete(((Integer) it.next()).intValue());
        }
        SparseArray<T> detectedItems3 = detections.getDetectedItems();
        for (int i13 = 0; i13 < detectedItems3.size(); i13++) {
            int iKeyAt3 = detectedItems3.keyAt(i13);
            T tValueAt2 = detectedItems3.valueAt(i13);
            zza zzaVar2 = this.zzbf.get(iKeyAt3);
            zza.zza(zzaVar2, 0);
            zzaVar2.zzas.onUpdate(detections, tValueAt2);
        }
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void release() {
        for (int i11 = 0; i11 < this.zzbf.size(); i11++) {
            this.zzbf.valueAt(i11).zzas.onDone();
        }
        this.zzbf.clear();
    }
}
