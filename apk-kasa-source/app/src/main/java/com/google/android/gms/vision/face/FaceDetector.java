package com.google.android.gms.vision.face;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.internal.vision.zzu;
import com.google.android.gms.vision.Detector;
import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.face.internal.client.zzb;
import com.google.android.gms.vision.face.internal.client.zzf;
import com.google.android.gms.vision.zzc;
import java.nio.ByteBuffer;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class FaceDetector extends Detector<Face> {
    public static final int ACCURATE_MODE = 1;
    public static final int ALL_CLASSIFICATIONS = 1;
    public static final int ALL_LANDMARKS = 1;
    public static final int CONTOUR_LANDMARKS = 2;
    public static final int FAST_MODE = 0;
    public static final int NO_CLASSIFICATIONS = 0;
    public static final int NO_LANDMARKS = 0;
    public static final int SELFIE_MODE = 2;
    private final Object lock;
    private final zzc zzcr;
    private final zzb zzcs;
    private boolean zzct;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
    public static class Builder {
        private final Context zzg;
        private int landmarkType = 0;
        private boolean zzcv = false;
        private int zzcw = 0;
        private boolean trackingEnabled = true;
        private int mode = 0;
        private float proportionalMinFaceSize = -1.0f;

        public Builder(Context context) {
            this.zzg = context;
        }

        public FaceDetector build() {
            zzf zzfVar = new zzf();
            zzfVar.mode = this.mode;
            zzfVar.landmarkType = this.landmarkType;
            zzfVar.zzcw = this.zzcw;
            zzfVar.zzcv = this.zzcv;
            zzfVar.trackingEnabled = this.trackingEnabled;
            zzfVar.proportionalMinFaceSize = this.proportionalMinFaceSize;
            if (FaceDetector.zza(zzfVar)) {
                return new FaceDetector(new zzb(this.zzg, zzfVar));
            }
            throw new IllegalArgumentException("Invalid build options");
        }

        public Builder setClassificationType(int i11) {
            if (i11 == 0 || i11 == 1) {
                this.zzcw = i11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Invalid classification type: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder setLandmarkType(int i11) {
            if (i11 == 0 || i11 == 1 || i11 == 2) {
                this.landmarkType = i11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(34);
            sb2.append("Invalid landmark type: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder setMinFaceSize(float f11) {
            if (f11 >= 0.0f && f11 <= 1.0f) {
                this.proportionalMinFaceSize = f11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid proportional face size: ");
            sb2.append(f11);
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder setMode(int i11) {
            if (i11 == 0 || i11 == 1 || i11 == 2) {
                this.mode = i11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(25);
            sb2.append("Invalid mode: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder setProminentFaceOnly(boolean z11) {
            this.zzcv = z11;
            return this;
        }

        public Builder setTrackingEnabled(boolean z11) {
            this.trackingEnabled = z11;
            return this;
        }
    }

    private FaceDetector() {
        this.zzcr = new zzc();
        this.lock = new Object();
        this.zzct = true;
        throw new IllegalStateException("Default constructor called");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zza(zzf zzfVar) {
        boolean z11;
        if (zzfVar.mode == 2 || zzfVar.landmarkType != 2) {
            z11 = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z11 = false;
        }
        if (zzfVar.landmarkType != 2 || zzfVar.zzcw != 1) {
            return z11;
        }
        Log.e("FaceDetector", "Classification is not supported with contour.");
        return false;
    }

    @Override // com.google.android.gms.vision.Detector
    public final SparseArray<Face> detect(Frame frame) {
        ByteBuffer grayscaleImageData;
        Face[] faceArrZzb;
        if (frame == null) {
            throw new IllegalArgumentException("No frame supplied.");
        }
        if (frame.getPlanes() == null || frame.getPlanes().length != 3) {
            if (frame.getBitmap() != null) {
                Bitmap bitmap = frame.getBitmap();
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i11 = width * height;
                grayscaleImageData = ByteBuffer.allocateDirect(((((width + 1) / 2) * ((height + 1) / 2)) << 1) + i11);
                int i12 = i11;
                for (int i13 = 0; i13 < i11; i13++) {
                    int i14 = i13 % width;
                    int i15 = i13 / width;
                    int pixel = bitmap.getPixel(i14, i15);
                    float fRed = Color.red(pixel);
                    float fGreen = Color.green(pixel);
                    float fBlue = Color.blue(pixel);
                    grayscaleImageData.put(i13, (byte) ((0.299f * fRed) + (0.587f * fGreen) + (0.114f * fBlue)));
                    if (i15 % 2 == 0 && i14 % 2 == 0) {
                        int i16 = i12 + 1;
                        grayscaleImageData.put(i12, (byte) (((-0.169f) * fRed) + ((-0.331f) * fGreen) + (fBlue * 0.5f) + 128.0f));
                        i12 = i16 + 1;
                        grayscaleImageData.put(i16, (byte) ((fRed * 0.5f) + (fGreen * (-0.419f)) + (fBlue * (-0.081f)) + 128.0f));
                    }
                }
            } else {
                grayscaleImageData = frame.getGrayscaleImageData();
            }
            synchronized (this.lock) {
                if (!this.zzct) {
                    throw new IllegalStateException("Cannot use detector after release()");
                }
                faceArrZzb = this.zzcs.zzb(grayscaleImageData, zzu.zzd(frame));
            }
        } else {
            synchronized (this.lock) {
                if (!this.zzct) {
                    throw new IllegalStateException("Cannot use detector after release()");
                }
                faceArrZzb = this.zzcs.zza(frame.getPlanes(), zzu.zzd(frame));
            }
        }
        HashSet hashSet = new HashSet();
        SparseArray<Face> sparseArray = new SparseArray<>(faceArrZzb.length);
        int iMax = 0;
        for (Face face : faceArrZzb) {
            int id2 = face.getId();
            iMax = Math.max(iMax, id2);
            if (hashSet.contains(Integer.valueOf(id2))) {
                id2 = iMax + 1;
                iMax = id2;
            }
            hashSet.add(Integer.valueOf(id2));
            sparseArray.append(this.zzcr.zzb(id2), face);
        }
        return sparseArray;
    }

    protected final void finalize() throws Throwable {
        try {
            synchronized (this.lock) {
                if (this.zzct) {
                    Log.w("FaceDetector", "FaceDetector was not released with FaceDetector.release()");
                    release();
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.google.android.gms.vision.Detector
    public final boolean isOperational() {
        return this.zzcs.isOperational();
    }

    @Override // com.google.android.gms.vision.Detector
    public final void release() {
        super.release();
        synchronized (this.lock) {
            if (this.zzct) {
                this.zzcs.zzp();
                this.zzct = false;
            }
        }
    }

    @Override // com.google.android.gms.vision.Detector
    public final boolean setFocus(int i11) {
        boolean zZzd;
        int iZzc = this.zzcr.zzc(i11);
        synchronized (this.lock) {
            if (!this.zzct) {
                throw new RuntimeException("Cannot use detector after release()");
            }
            zZzd = this.zzcs.zzd(iZzc);
        }
        return zZzd;
    }

    private FaceDetector(zzb zzbVar) {
        this.zzcr = new zzc();
        this.lock = new Object();
        this.zzct = true;
        this.zzcs = zzbVar;
    }
}
