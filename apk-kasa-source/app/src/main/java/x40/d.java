package x40;

import com.tplink.libtpappcommonmedia.bean.detect.DetectRect;
import com.tplink.libtpappcommonmedia.bean.detect.DetectSEIPayload;
import com.tplink.libtpappcommonmedia.bean.detect.DetectUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DetectSEIParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    private boolean b(List<DetectUnit> rectUnits) {
        Iterator<DetectUnit> it = rectUnits.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().type > 3) {
                i11++;
            }
        }
        return i11 != 0 && i11 < rectUnits.size();
    }

    public float a(DetectUnit unit1, DetectUnit unit2) {
        int i11 = unit1.left;
        int i12 = unit1.right;
        if (i11 < i12 && unit1.top < unit1.bottom) {
            int i13 = unit2.left;
            int i14 = unit2.right;
            if (i13 < i14 && unit2.top < unit2.bottom) {
                float fMin = Math.min(i12, i14) - Math.max(unit1.left, unit2.left);
                float fMin2 = Math.min(unit1.bottom, unit2.bottom) - Math.max(unit1.top, unit2.top);
                if (fMin > 0.0f && fMin2 > 0.0f) {
                    float f11 = fMin * fMin2;
                    return f11 / (((((unit1.right - unit1.left) * (unit1.bottom - unit1.top)) + ((unit2.right - unit2.left) * (unit2.bottom - unit2.top))) - f11) + 1.0E-6f);
                }
            }
        }
        return 0.0f;
    }

    public List<DetectUnit> c(byte[] sei) {
        boolean z11;
        List<DetectUnit> arrayList = new ArrayList<>();
        if (sei != null && sei.length > 8 && (sei[0] & 255) == 0 && (sei[1] & 255) == 0 && (sei[2] & 255) == 0 && (sei[3] & 255) == 1 && (sei[4] & 31) == 6 && (sei[5] & 31) == 5) {
            int i11 = 0;
            int i12 = 6;
            for (int i13 = 6; i13 < sei.length - 6; i13++) {
                i12++;
                byte b11 = sei[i13];
                i11 += b11 & 255;
                if ((b11 & 255) != 255) {
                    break;
                }
            }
            if (i11 == sei.length - (i12 + 1)) {
                DetectSEIPayload detectSEIPayload = new DetectSEIPayload(sei, i12, i11);
                detectSEIPayload.readUUID();
                detectSEIPayload.readHeader();
                detectSEIPayload.readUnit();
                arrayList = detectSEIPayload.rectUnits;
            }
        }
        if (!b(arrayList)) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList<DetectUnit> arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (DetectUnit detectUnit : arrayList) {
            if (detectUnit.type > 3) {
                arrayList4.add(detectUnit);
            } else {
                arrayList3.add(detectUnit);
            }
        }
        for (DetectUnit detectUnit2 : arrayList3) {
            Iterator it = arrayList4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                if (a(detectUnit2, (DetectUnit) it.next()) > 0.2f) {
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                arrayList2.add(detectUnit2);
            }
        }
        arrayList2.addAll(arrayList4);
        return arrayList2;
    }

    public DetectRect d(DetectUnit detectUnit, int pixelOfWidth, int pixelOfHeight) {
        int i11 = detectUnit.left;
        int i12 = (i11 * pixelOfWidth) / 10000;
        int i13 = detectUnit.top;
        return new DetectRect(i12, (i13 * pixelOfHeight) / 10000, ((detectUnit.right - i11) * pixelOfWidth) / 10000, ((detectUnit.bottom - i13) * pixelOfHeight) / 10000, detectUnit.type, pixelOfWidth, pixelOfHeight);
    }
}
