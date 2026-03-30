package com.google.android.gms.vision;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.vision.Detector;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FocusingProcessor<T> implements Detector.Processor<T> {
    private Tracker<T> zzas;
    private int zzav;
    private Detector<T> zzx;
    private int zzat = 3;
    private boolean zzau = false;
    private int zzaw = 0;

    public FocusingProcessor(Detector<T> detector, Tracker<T> tracker) {
        this.zzx = detector;
        this.zzas = tracker;
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void receiveDetections(Detector.Detections<T> detections) {
        SparseArray<T> detectedItems = detections.getDetectedItems();
        if (detectedItems.size() == 0) {
            if (this.zzaw == this.zzat) {
                this.zzas.onDone();
                this.zzau = false;
            } else {
                this.zzas.onMissing(detections);
            }
            this.zzaw++;
            return;
        }
        this.zzaw = 0;
        if (this.zzau) {
            T t11 = detectedItems.get(this.zzav);
            if (t11 != null) {
                this.zzas.onUpdate(detections, t11);
                return;
            } else {
                this.zzas.onDone();
                this.zzau = false;
            }
        }
        int iSelectFocus = selectFocus(detections);
        T t12 = detectedItems.get(iSelectFocus);
        if (t12 == null) {
            StringBuilder sb2 = new StringBuilder(35);
            sb2.append("Invalid focus selected: ");
            sb2.append(iSelectFocus);
            Log.w("FocusingProcessor", sb2.toString());
            return;
        }
        this.zzau = true;
        this.zzav = iSelectFocus;
        this.zzx.setFocus(iSelectFocus);
        this.zzas.onNewItem(this.zzav, t12);
        this.zzas.onUpdate(detections, t12);
    }

    @Override // com.google.android.gms.vision.Detector.Processor
    public void release() {
        this.zzas.onDone();
    }

    public abstract int selectFocus(Detector.Detections<T> detections);

    protected final void zza(int i11) {
        if (i11 >= 0) {
            this.zzat = i11;
            return;
        }
        StringBuilder sb2 = new StringBuilder(28);
        sb2.append("Invalid max gap: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }
}
