package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: XmlPullParserUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    @Nullable
    public static String a(XmlPullParser xpp, String attributeName) {
        int attributeCount = xpp.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            if (xpp.getAttributeName(i11).equals(attributeName)) {
                return xpp.getAttributeValue(i11);
            }
        }
        return null;
    }

    public static boolean b(XmlPullParser xpp) throws XmlPullParserException {
        return xpp.getEventType() == 3;
    }

    public static boolean c(XmlPullParser xpp, String name) throws XmlPullParserException {
        return b(xpp) && xpp.getName().equals(name);
    }

    public static boolean d(XmlPullParser xpp) throws XmlPullParserException {
        return xpp.getEventType() == 2;
    }

    public static boolean e(XmlPullParser xpp, String name) throws XmlPullParserException {
        return d(xpp) && xpp.getName().equals(name);
    }
}
