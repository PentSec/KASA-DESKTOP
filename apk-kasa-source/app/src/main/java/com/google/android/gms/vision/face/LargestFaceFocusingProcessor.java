package com.google.android.gms.vision.face;

import android.util.SparseArray;
import com.google.android.gms.vision.Detector;
import com.google.android.gms.vision.FocusingProcessor;
import com.google.android.gms.vision.Tracker;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class LargestFaceFocusingProcessor extends FocusingProcessor<Face> {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
    public static class Builder {
        private LargestFaceFocusingProcessor zzcx;

        public Builder(Detector<Face> detector, Tracker<Face> tracker) {
            this.zzcx = new LargestFaceFocusingProcessor(detector, tracker);
        }

        public LargestFaceFocusingProcessor build() {
            return this.zzcx;
        }

        public Builder setMaxGapFrames(int i11) {
            this.zzcx.zza(i11);
            return this;
        }
    }

    public LargestFaceFocusingProcessor(Detector<Face> detector, Tracker<Face> tracker) {
        super(detector, tracker);
    }

    @Override // com.google.android.gms.vision.FocusingProcessor
    public int selectFocus(Detector.Detections<Face> detections) {
        SparseArray<Face> detectedItems = detections.getDetectedItems();
        if (detectedItems.size() == 0) {
            throw new IllegalArgumentException("No faces for selectFocus.");
        }
        int iKeyAt = detectedItems.keyAt(0);
        float width = detectedItems.valueAt(0).getWidth();
        for (int i11 = 1; i11 < detectedItems.size(); i11++) {
            int iKeyAt2 = detectedItems.keyAt(i11);
            float width2 = detectedItems.valueAt(i11).getWidth();
            if (width2 > width) {
                iKeyAt = iKeyAt2;
                width = width2;
            }
        }
        return iKeyAt;
    }
}
