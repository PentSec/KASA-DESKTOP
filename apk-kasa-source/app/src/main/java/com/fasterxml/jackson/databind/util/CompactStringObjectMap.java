package com.fasterxml.jackson.databind.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class CompactStringObjectMap implements Serializable {
    private static final CompactStringObjectMap EMPTY = new CompactStringObjectMap(1, 0, new Object[4]);
    private static final long serialVersionUID = 1;
    private final Object[] _hashArea;
    private final int _hashMask;
    private final int _spillCount;

    private CompactStringObjectMap(int i11, int i12, Object[] objArr) {
        this._hashMask = i11;
        this._spillCount = i12;
        this._hashArea = objArr;
    }

    private final Object _find2(String str, int i11, Object obj) {
        if (obj == null) {
            return null;
        }
        int i12 = this._hashMask + 1;
        int i13 = ((i11 >> 1) + i12) << 1;
        Object obj2 = this._hashArea[i13];
        if (str.equals(obj2)) {
            return this._hashArea[i13 + 1];
        }
        if (obj2 != null) {
            int i14 = (i12 + (i12 >> 1)) << 1;
            int i15 = this._spillCount + i14;
            while (i14 < i15) {
                Object obj3 = this._hashArea[i14];
                if (obj3 == str || str.equals(obj3)) {
                    return this._hashArea[i14 + 1];
                }
                i14 += 2;
            }
        }
        return null;
    }

    public static <T> CompactStringObjectMap construct(Map<String, T> map) {
        if (map.isEmpty()) {
            return EMPTY;
        }
        int iFindSize = findSize(map.size());
        int i11 = iFindSize - 1;
        int i12 = (iFindSize >> 1) + iFindSize;
        Object[] objArrCopyOf = new Object[i12 * 2];
        int i13 = 0;
        for (Map.Entry<String, T> entry : map.entrySet()) {
            String key = entry.getKey();
            int iHashCode = key.hashCode() & i11;
            int i14 = iHashCode + iHashCode;
            if (objArrCopyOf[i14] != null) {
                i14 = ((iHashCode >> 1) + iFindSize) << 1;
                if (objArrCopyOf[i14] != null) {
                    i14 = (i12 << 1) + i13;
                    i13 += 2;
                    if (i14 >= objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                    }
                }
            }
            objArrCopyOf[i14] = key;
            objArrCopyOf[i14 + 1] = entry.getValue();
        }
        return new CompactStringObjectMap(i11, i13, objArrCopyOf);
    }

    private static final int findSize(int i11) {
        if (i11 <= 5) {
            return 8;
        }
        if (i11 <= 12) {
            return 16;
        }
        int i12 = 32;
        while (i12 < i11 + (i11 >> 2)) {
            i12 += i12;
        }
        return i12;
    }

    public Object find(String str) {
        int iHashCode = str.hashCode() & this._hashMask;
        int i11 = iHashCode << 1;
        Object obj = this._hashArea[i11];
        return (obj == str || str.equals(obj)) ? this._hashArea[i11 + 1] : _find2(str, iHashCode, obj);
    }

    public Object findCaseInsensitive(String str) {
        int length = this._hashArea.length;
        for (int i11 = 0; i11 < length; i11 += 2) {
            Object obj = this._hashArea[i11];
            if (obj != null && ((String) obj).equalsIgnoreCase(str)) {
                return this._hashArea[i11 + 1];
            }
        }
        return null;
    }

    public List<String> keys() {
        int length = this._hashArea.length;
        ArrayList arrayList = new ArrayList(length >> 2);
        for (int i11 = 0; i11 < length; i11 += 2) {
            Object obj = this._hashArea[i11];
            if (obj != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }
}
