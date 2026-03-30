package org.ksoap2.serialization;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: Marshal.java */
/* JADX INFO: loaded from: classes8.dex */
public interface g {
    void a(j jVar);

    void b(XmlSerializer xmlSerializer, Object obj) throws IOException;

    Object c(XmlPullParser xmlPullParser, String str, String str2, PropertyInfo propertyInfo) throws XmlPullParserException, IOException;
}
