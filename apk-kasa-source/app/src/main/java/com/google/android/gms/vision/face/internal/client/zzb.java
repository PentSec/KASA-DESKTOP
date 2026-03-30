package com.google.android.gms.vision.face.internal.client;

import android.content.Context;
import android.graphics.PointF;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.vision.zzbj;
import com.google.android.gms.internal.vision.zzs;
import com.google.android.gms.internal.vision.zzu;
import com.google.android.gms.internal.vision.zzw;
import com.google.android.gms.vision.face.Contour;
import com.google.android.gms.vision.face.Face;
import com.google.android.gms.vision.face.Landmark;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzb extends zzs<zzh> {
    private final zzf zzdg;

    public zzb(Context context, zzf zzfVar) {
        super(context, "FaceNativeHandle", "face");
        zzbj.init(context);
        this.zzdg = zzfVar;
        zzq();
    }

    @RequiresApi(19)
    public final Face[] zza(Image.Plane[] planeArr, zzu zzuVar) {
        if (!isOperational()) {
            Log.e("FaceNativeHandle", "Native handle is not ready to be used.");
            return new Face[0];
        }
        if (planeArr != null && planeArr.length != 3) {
            throw new IllegalArgumentException("Only android.graphics.ImageFormat#YUV_420_888 is supported which should have 3 planes.");
        }
        try {
            FaceParcel[] faceParcelArrZza = zzq().zza(ObjectWrapper.wrap(planeArr[0].getBuffer()), ObjectWrapper.wrap(planeArr[1].getBuffer()), ObjectWrapper.wrap(planeArr[2].getBuffer()), planeArr[0].getPixelStride(), planeArr[1].getPixelStride(), planeArr[2].getPixelStride(), planeArr[0].getRowStride(), planeArr[1].getRowStride(), planeArr[2].getRowStride(), zzuVar);
            Face[] faceArr = new Face[faceParcelArrZza.length];
            for (int i11 = 0; i11 < faceParcelArrZza.length; i11++) {
                faceArr[i11] = zza(faceParcelArrZza[i11]);
            }
            return faceArr;
        } catch (RemoteException e11) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e11);
            return new Face[0];
        }
    }

    public final Face[] zzb(ByteBuffer byteBuffer, zzu zzuVar) {
        if (!isOperational()) {
            return new Face[0];
        }
        try {
            FaceParcel[] faceParcelArrZzc = zzq().zzc(ObjectWrapper.wrap(byteBuffer), zzuVar);
            Face[] faceArr = new Face[faceParcelArrZzc.length];
            for (int i11 = 0; i11 < faceParcelArrZzc.length; i11++) {
                faceArr[i11] = zza(faceParcelArrZzc[i11]);
            }
            return faceArr;
        } catch (RemoteException e11) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e11);
            return new Face[0];
        }
    }

    public final boolean zzd(int i11) {
        if (!isOperational()) {
            return false;
        }
        try {
            return zzq().zzd(i11);
        } catch (RemoteException e11) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e11);
            return false;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzs
    protected final void zzo() throws RemoteException {
        zzq().zzn();
    }

    private final Face zza(FaceParcel faceParcel) {
        Landmark[] landmarkArr;
        Contour[] contourArr;
        int i11 = faceParcel.f7096id;
        PointF pointF = new PointF(faceParcel.centerX, faceParcel.centerY);
        float f11 = faceParcel.width;
        float f12 = faceParcel.height;
        float f13 = faceParcel.zzdh;
        float f14 = faceParcel.zzdi;
        float f15 = faceParcel.zzdj;
        LandmarkParcel[] landmarkParcelArr = faceParcel.zzdk;
        if (landmarkParcelArr == null) {
            landmarkArr = new Landmark[0];
        } else {
            Landmark[] landmarkArr2 = new Landmark[landmarkParcelArr.length];
            int i12 = 0;
            while (i12 < landmarkParcelArr.length) {
                LandmarkParcel landmarkParcel = landmarkParcelArr[i12];
                landmarkArr2[i12] = new Landmark(new PointF(landmarkParcel.f7097x, landmarkParcel.f7098y), landmarkParcel.type);
                i12++;
                landmarkParcelArr = landmarkParcelArr;
            }
            landmarkArr = landmarkArr2;
        }
        zza[] zzaVarArr = faceParcel.zzdl;
        if (zzaVarArr == null) {
            contourArr = new Contour[0];
        } else {
            Contour[] contourArr2 = new Contour[zzaVarArr.length];
            for (int i13 = 0; i13 < zzaVarArr.length; i13++) {
                zza zzaVar = zzaVarArr[i13];
                contourArr2[i13] = new Contour(zzaVar.zzdf, zzaVar.type);
            }
            contourArr = contourArr2;
        }
        return new Face(i11, pointF, f11, f12, f13, f14, f15, landmarkArr, contourArr, faceParcel.zzcm, faceParcel.zzcn, faceParcel.zzco, faceParcel.zzcp);
    }

    @Override // com.google.android.gms.internal.vision.zzs
    protected final /* synthetic */ zzh zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException {
        zzi zziVarAsInterface;
        if (zzw.zza(context, "com.google.android.gms.vision.dynamite.face")) {
            zziVarAsInterface = zzl.asInterface(dynamiteModule.instantiate("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator"));
        } else {
            zziVarAsInterface = zzl.asInterface(dynamiteModule.instantiate("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator"));
        }
        if (zziVarAsInterface == null) {
            return null;
        }
        return zziVarAsInterface.newFaceDetector(ObjectWrapper.wrap(context), this.zzdg);
    }
}
