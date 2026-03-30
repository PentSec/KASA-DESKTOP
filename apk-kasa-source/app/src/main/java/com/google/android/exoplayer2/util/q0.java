package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: UriUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    private static int[] a(String uriString) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(uriString)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = uriString.length();
        int iIndexOf2 = uriString.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = uriString.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = uriString.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = uriString.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i11 = iIndexOf5 + 2;
        if (i11 < iIndexOf3 && uriString.charAt(iIndexOf5 + 1) == '/' && uriString.charAt(i11) == '/') {
            iIndexOf = uriString.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    private static String b(StringBuilder uri, int offset, int limit) {
        int i11;
        int iLastIndexOf;
        if (offset >= limit) {
            return uri.toString();
        }
        if (uri.charAt(offset) == '/') {
            offset++;
        }
        int i12 = offset;
        int i13 = i12;
        while (i12 <= limit) {
            if (i12 == limit) {
                i11 = i12;
            } else if (uri.charAt(i12) == '/') {
                i11 = i12 + 1;
            } else {
                i12++;
            }
            int i14 = i13 + 1;
            if (i12 == i14 && uri.charAt(i13) == '.') {
                uri.delete(i13, i11);
                limit -= i11 - i13;
            } else {
                if (i12 == i13 + 2 && uri.charAt(i13) == '.' && uri.charAt(i14) == '.') {
                    iLastIndexOf = uri.lastIndexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR, i13 - 2) + 1;
                    int i15 = iLastIndexOf > offset ? iLastIndexOf : offset;
                    uri.delete(i15, i11);
                    limit -= i11 - i15;
                } else {
                    iLastIndexOf = i12 + 1;
                }
                i13 = iLastIndexOf;
            }
            i12 = i13;
        }
        return uri.toString();
    }

    public static String c(@Nullable String baseUri, @Nullable String referenceUri) {
        StringBuilder sb2 = new StringBuilder();
        if (baseUri == null) {
            baseUri = "";
        }
        if (referenceUri == null) {
            referenceUri = "";
        }
        int[] iArrA = a(referenceUri);
        if (iArrA[0] != -1) {
            sb2.append(referenceUri);
            b(sb2, iArrA[1], iArrA[2]);
            return sb2.toString();
        }
        int[] iArrA2 = a(baseUri);
        if (iArrA[3] == 0) {
            sb2.append((CharSequence) baseUri, 0, iArrA2[3]);
            sb2.append(referenceUri);
            return sb2.toString();
        }
        if (iArrA[2] == 0) {
            sb2.append((CharSequence) baseUri, 0, iArrA2[2]);
            sb2.append(referenceUri);
            return sb2.toString();
        }
        int i11 = iArrA[1];
        if (i11 != 0) {
            int i12 = iArrA2[0] + 1;
            sb2.append((CharSequence) baseUri, 0, i12);
            sb2.append(referenceUri);
            return b(sb2, iArrA[1] + i12, i12 + iArrA[2]);
        }
        if (referenceUri.charAt(i11) == '/') {
            sb2.append((CharSequence) baseUri, 0, iArrA2[1]);
            sb2.append(referenceUri);
            int i13 = iArrA2[1];
            return b(sb2, i13, iArrA[2] + i13);
        }
        int i14 = iArrA2[0] + 2;
        int i15 = iArrA2[1];
        if (i14 >= i15 || i15 != iArrA2[2]) {
            int iLastIndexOf = baseUri.lastIndexOf(47, iArrA2[2] - 1);
            int i16 = iLastIndexOf == -1 ? iArrA2[1] : iLastIndexOf + 1;
            sb2.append((CharSequence) baseUri, 0, i16);
            sb2.append(referenceUri);
            return b(sb2, iArrA2[1], i16 + iArrA[2]);
        }
        sb2.append((CharSequence) baseUri, 0, i15);
        sb2.append('/');
        sb2.append(referenceUri);
        int i17 = iArrA2[1];
        return b(sb2, i17, iArrA[2] + i17 + 1);
    }

    public static Uri d(@Nullable String baseUri, @Nullable String referenceUri) {
        return Uri.parse(c(baseUri, referenceUri));
    }
}
