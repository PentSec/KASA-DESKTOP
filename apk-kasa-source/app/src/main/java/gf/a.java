package gf;

import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.List;

/* JADX INFO: compiled from: DetectAreaCompareUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f76590a = {0, 99, 99, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f76591b = {0, 0, 99, 99};

    public static boolean a(List<DetectArea> list, List<DetectArea> list2, int i11) {
        if (list == null || list2 == null || list.size() != list2.size()) {
            qb0.a.d("DetectAreaCompareUtils", "not equals for area size...");
            return false;
        }
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            int[] xCoordinates = list.get(i12).getXCoordinates();
            int[] yCoordinates = list.get(i12).getYCoordinates();
            int[] xCoordinates2 = list2.get(i12).getXCoordinates();
            int[] yCoordinates2 = list2.get(i12).getYCoordinates();
            if (xCoordinates == null || yCoordinates == null || xCoordinates2 == null || yCoordinates2 == null || xCoordinates.length != xCoordinates2.length || yCoordinates.length != yCoordinates2.length) {
                qb0.a.d("DetectAreaCompareUtils", "not equals for Coordinates length...");
                return false;
            }
            int length = xCoordinates.length;
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = xCoordinates2[i13];
                int i15 = xCoordinates[i13];
                if (i14 <= i15 + i11 && i14 >= i15 - i11) {
                    int i16 = yCoordinates2[i13];
                    int i17 = yCoordinates[i13];
                    if (i16 <= i17 + i11 && i16 >= i17 - i11) {
                    }
                }
                qb0.a.d("DetectAreaCompareUtils", "not equals for out of offset range");
                return false;
            }
        }
        qb0.a.d("DetectAreaCompareUtils", "equals...");
        return true;
    }

    public static boolean b(DetectArea detectArea, int i11) {
        int[] xCoordinates;
        if (detectArea == null || (xCoordinates = detectArea.getXCoordinates()) == null) {
            return false;
        }
        for (int i12 = 0; i12 < xCoordinates.length; i12++) {
            int i13 = f76590a[i12];
            int i14 = xCoordinates[i12];
            if (i14 > i13 + i11 || i14 < i13 - i11) {
                return false;
            }
        }
        int[] yCoordinates = detectArea.getYCoordinates();
        if (yCoordinates == null) {
            return false;
        }
        for (int i15 = 0; i15 < yCoordinates.length; i15++) {
            int i16 = f76591b[i15];
            int i17 = yCoordinates[i15];
            if (i17 > i16 + i11 || i17 < i16 - i11) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(List<DetectArea> list, int i11) {
        if (list == null || list.isEmpty() || list.size() != 1) {
            return false;
        }
        return b(list.get(0), i11);
    }
}
