package com.google.android.gms.vision.text;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.SparseArray;
import com.google.android.gms.internal.vision.zzab;
import com.google.android.gms.internal.vision.zzah;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class TextBlock implements Text {
    private Point[] cornerPoints;
    private zzah[] zzei;
    private List<Line> zzej;
    private String zzek;
    private Rect zzel;

    TextBlock(SparseArray<zzah> sparseArray) {
        this.zzei = new zzah[sparseArray.size()];
        int i11 = 0;
        while (true) {
            zzah[] zzahVarArr = this.zzei;
            if (i11 >= zzahVarArr.length) {
                return;
            }
            zzahVarArr[i11] = sparseArray.valueAt(i11);
            i11++;
        }
    }

    @Override // com.google.android.gms.vision.text.Text
    public Rect getBoundingBox() {
        if (this.zzel == null) {
            this.zzel = zzc.zza(this);
        }
        return this.zzel;
    }

    @Override // com.google.android.gms.vision.text.Text
    public List<? extends Text> getComponents() {
        if (this.zzei.length == 0) {
            return new ArrayList(0);
        }
        if (this.zzej == null) {
            this.zzej = new ArrayList(this.zzei.length);
            for (zzah zzahVar : this.zzei) {
                this.zzej.add(new Line(zzahVar));
            }
        }
        return this.zzej;
    }

    @Override // com.google.android.gms.vision.text.Text
    public Point[] getCornerPoints() {
        zzah[] zzahVarArr;
        TextBlock textBlock = this;
        if (textBlock.cornerPoints == null) {
            char c11 = 0;
            if (textBlock.zzei.length == 0) {
                textBlock.cornerPoints = new Point[0];
            } else {
                int iMax = Integer.MIN_VALUE;
                int i11 = 0;
                int iMin = Integer.MAX_VALUE;
                int iMin2 = Integer.MAX_VALUE;
                int iMax2 = Integer.MIN_VALUE;
                while (true) {
                    zzahVarArr = textBlock.zzei;
                    if (i11 >= zzahVarArr.length) {
                        break;
                    }
                    zzab zzabVar = zzahVarArr[i11].zzeq;
                    zzab zzabVar2 = zzahVarArr[c11].zzeq;
                    int i12 = -zzabVar2.left;
                    int i13 = -zzabVar2.top;
                    double dSin = Math.sin(Math.toRadians(zzabVar2.zzeo));
                    double dCos = Math.cos(Math.toRadians(zzabVar2.zzeo));
                    Point[] pointArr = new Point[4];
                    Point point = new Point(zzabVar.left, zzabVar.top);
                    pointArr[c11] = point;
                    point.offset(i12, i13);
                    Point point2 = pointArr[c11];
                    int i14 = point2.x;
                    int i15 = point2.y;
                    int i16 = iMax2;
                    int i17 = (int) ((((double) i14) * dCos) + (((double) i15) * dSin));
                    int i18 = (int) ((((double) (-i14)) * dSin) + (((double) i15) * dCos));
                    point2.x = i17;
                    point2.y = i18;
                    pointArr[1] = new Point(zzabVar.width + i17, i18);
                    pointArr[2] = new Point(zzabVar.width + i17, zzabVar.height + i18);
                    pointArr[3] = new Point(i17, i18 + zzabVar.height);
                    iMax2 = i16;
                    iMin = iMin;
                    for (int i19 = 0; i19 < 4; i19++) {
                        Point point3 = pointArr[i19];
                        iMin = Math.min(iMin, point3.x);
                        iMax = Math.max(iMax, point3.x);
                        iMin2 = Math.min(iMin2, point3.y);
                        iMax2 = Math.max(iMax2, point3.y);
                    }
                    i11++;
                    c11 = 0;
                    textBlock = this;
                }
                int i21 = iMax2;
                int i22 = iMin;
                zzab zzabVar3 = zzahVarArr[c11].zzeq;
                int i23 = zzabVar3.left;
                int i24 = zzabVar3.top;
                double dSin2 = Math.sin(Math.toRadians(zzabVar3.zzeo));
                double dCos2 = Math.cos(Math.toRadians(zzabVar3.zzeo));
                Point[] pointArr2 = {new Point(i22, iMin2), new Point(iMax, iMin2), new Point(iMax, i21), new Point(i22, i21)};
                for (int i25 = 0; i25 < 4; i25++) {
                    Point point4 = pointArr2[i25];
                    int i26 = point4.x;
                    int i27 = point4.y;
                    point4.x = (int) ((((double) i26) * dCos2) - (((double) i27) * dSin2));
                    point4.y = (int) ((((double) i26) * dSin2) + (((double) i27) * dCos2));
                    point4.offset(i23, i24);
                }
                textBlock = this;
                textBlock.cornerPoints = pointArr2;
            }
        }
        return textBlock.cornerPoints;
    }

    @Override // com.google.android.gms.vision.text.Text
    public String getLanguage() {
        String str = this.zzek;
        if (str != null) {
            return str;
        }
        HashMap map = new HashMap();
        for (zzah zzahVar : this.zzei) {
            map.put(zzahVar.zzek, Integer.valueOf((map.containsKey(zzahVar.zzek) ? ((Integer) map.get(zzahVar.zzek)).intValue() : 0) + 1));
        }
        String str2 = (String) ((Map.Entry) Collections.max(map.entrySet(), new zza(this))).getKey();
        this.zzek = str2;
        if (str2 == null || str2.isEmpty()) {
            this.zzek = "und";
        }
        return this.zzek;
    }

    @Override // com.google.android.gms.vision.text.Text
    public String getValue() {
        zzah[] zzahVarArr = this.zzei;
        if (zzahVarArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(zzahVarArr[0].zzet);
        for (int i11 = 1; i11 < this.zzei.length; i11++) {
            sb2.append("\n");
            sb2.append(this.zzei[i11].zzet);
        }
        return sb2.toString();
    }
}
