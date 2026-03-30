package xe;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: KCActivityZoneUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f92732a = {0, 99, 99, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f92733b = {0, 0, 99, 99};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f92734c = {25, 75, 75, 25};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f92735d = {25, 25, 75, 75};

    public static DetectArea a(RectF rectF, List<hf.a> list) {
        float fWidth = 99.0f / rectF.width();
        float fHeight = 99.0f / rectF.height();
        int[] iArr = new int[list.size()];
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            hf.a aVar = list.get(i11);
            iArr[i11] = j(aVar, fWidth);
            iArr2[i11] = k(aVar, fHeight);
        }
        DetectArea detectArea = new DetectArea();
        detectArea.setXCoordinates(iArr);
        detectArea.setYCoordinates(iArr2);
        return detectArea;
    }

    @NonNull
    public static List<hf.a> b(RectF rectF, DetectArea detectArea) {
        float fWidth = rectF.width();
        float fHeight = rectF.height() / 99.0f;
        float[] fArrF = f(detectArea.getXCoordinates(), fWidth / 99.0f);
        float[] fArrF2 = f(detectArea.getYCoordinates(), fHeight);
        ArrayList arrayList = new ArrayList();
        int length = fArrF.length;
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(new hf.a(i11, fArrF[i11], fArrF2[i11]));
        }
        return arrayList;
    }

    public static List<DetectArea> c(RectF rectF, List<hf.c> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<hf.c> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(rectF, it.next().a()));
        }
        return arrayList;
    }

    private static int d(int i11, boolean z11) {
        return z11 ? f92734c[i11] : f92732a[i11];
    }

    private static int e(int i11, boolean z11) {
        return z11 ? f92735d[i11] : f92733b[i11];
    }

    private static float[] f(int[] iArr, float f11) {
        if (iArr == null || iArr.length <= 0) {
            return new float[1];
        }
        float[] fArr = new float[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            fArr[i11] = iArr[i11] * f11;
        }
        return fArr;
    }

    public static boolean g(DetectArea detectArea, boolean z11) {
        int[] xCoordinates;
        if (detectArea == null || (xCoordinates = detectArea.getXCoordinates()) == null) {
            return false;
        }
        for (int i11 = 0; i11 < xCoordinates.length; i11++) {
            if (d(i11, z11) != xCoordinates[i11]) {
                return false;
            }
        }
        int[] yCoordinates = detectArea.getYCoordinates();
        if (yCoordinates == null) {
            return false;
        }
        for (int i12 = 0; i12 < yCoordinates.length; i12++) {
            if (e(i12, z11) != yCoordinates[i12]) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(List<DetectArea> list) {
        return i(list, false);
    }

    public static boolean i(List<DetectArea> list, boolean z11) {
        if (list == null || list.isEmpty() || list.size() != 1) {
            return false;
        }
        return g(list.get(0), z11);
    }

    private static int j(hf.a aVar, float f11) {
        return (int) ((aVar.c() + 0.5f) * f11);
    }

    private static int k(hf.a aVar, float f11) {
        return (int) ((aVar.d() + 0.5f) * f11);
    }
}
