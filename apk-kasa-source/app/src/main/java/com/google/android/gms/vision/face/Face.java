package com.google.android.gms.vision.face;

import android.graphics.PointF;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class Face {
    public static final float UNCOMPUTED_PROBABILITY = -1.0f;
    private float height;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f7095id;
    private float width;
    private PointF zzcg;
    private float zzch;
    private float zzci;
    private float zzcj;
    private List<Landmark> zzck;
    private final List<Contour> zzcl;
    private float zzcm;
    private float zzcn;
    private float zzco;
    private final float zzcp;

    public Face(int i11, PointF pointF, float f11, float f12, float f13, float f14, float f15, Landmark[] landmarkArr, Contour[] contourArr, float f16, float f17, float f18, float f19) {
        this.f7095id = i11;
        this.zzcg = pointF;
        this.width = f11;
        this.height = f12;
        this.zzch = f13;
        this.zzci = f14;
        this.zzcj = f15;
        this.zzck = Arrays.asList(landmarkArr);
        this.zzcl = Arrays.asList(contourArr);
        this.zzcm = zza(f16);
        this.zzcn = zza(f17);
        this.zzco = zza(f18);
        this.zzcp = zza(f19);
    }

    private static float zza(float f11) {
        if (f11 < 0.0f || f11 > 1.0f) {
            return -1.0f;
        }
        return f11;
    }

    public List<Contour> getContours() {
        return this.zzcl;
    }

    @ShowFirstParty
    @KeepForSdk
    public float getEulerX() {
        return this.zzcj;
    }

    public float getEulerY() {
        return this.zzch;
    }

    public float getEulerZ() {
        return this.zzci;
    }

    public float getHeight() {
        return this.height;
    }

    public int getId() {
        return this.f7095id;
    }

    public float getIsLeftEyeOpenProbability() {
        return this.zzcm;
    }

    public float getIsRightEyeOpenProbability() {
        return this.zzcn;
    }

    public float getIsSmilingProbability() {
        return this.zzco;
    }

    public List<Landmark> getLandmarks() {
        return this.zzck;
    }

    public PointF getPosition() {
        PointF pointF = this.zzcg;
        return new PointF(pointF.x - (this.width / 2.0f), pointF.y - (this.height / 2.0f));
    }

    public float getWidth() {
        return this.width;
    }
}
