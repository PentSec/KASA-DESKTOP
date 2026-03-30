package org.ksoap2.serialization;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: DM.java */
/* JADX INFO: loaded from: classes8.dex */
class b implements g {
    b() {
    }

    @Override // org.ksoap2.serialization.g
    public void a(j jVar) {
        jVar.j(jVar.f84218j, "int", PropertyInfo.INTEGER_CLASS, this);
        jVar.j(jVar.f84218j, "long", PropertyInfo.LONG_CLASS, this);
        jVar.j(jVar.f84218j, "string", PropertyInfo.STRING_CLASS, this);
        jVar.j(jVar.f84218j, "boolean", PropertyInfo.BOOLEAN_CLASS, this);
    }

    @Override // org.ksoap2.serialization.g
    public void b(XmlSerializer xmlSerializer, Object obj) throws IOException {
        int i11 = 0;
        if (obj instanceof a) {
            a aVar = (a) obj;
            int attributeCount = aVar.getAttributeCount();
            while (i11 < attributeCount) {
                AttributeInfo attributeInfo = new AttributeInfo();
                aVar.d(i11, attributeInfo);
                try {
                    aVar.b(i11, attributeInfo);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (attributeInfo.getValue() != null) {
                    xmlSerializer.attribute(attributeInfo.getNamespace(), attributeInfo.getName(), attributeInfo.getValue() != null ? attributeInfo.getValue().toString() : "");
                }
                i11++;
            }
        } else if (obj instanceof d) {
            d dVar = (d) obj;
            int attributeCount2 = dVar.getAttributeCount();
            while (i11 < attributeCount2) {
                AttributeInfo attributeInfo2 = new AttributeInfo();
                dVar.d(i11, attributeInfo2);
                try {
                    dVar.b(i11, attributeInfo2);
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                if (attributeInfo2.getValue() != null) {
                    xmlSerializer.attribute(attributeInfo2.getNamespace(), attributeInfo2.getName(), attributeInfo2.getValue() != null ? attributeInfo2.getValue().toString() : "");
                }
                i11++;
            }
        }
        if (obj instanceof k) {
            ((k) obj).a(xmlSerializer);
        } else {
            xmlSerializer.text(obj.toString());
        }
    }

    @Override // org.ksoap2.serialization.g
    public Object c(XmlPullParser xmlPullParser, String str, String str2, PropertyInfo propertyInfo) throws XmlPullParserException, IOException {
        String strNextText = xmlPullParser.nextText();
        char cCharAt = str2.charAt(0);
        if (cCharAt == 'b') {
            return new Boolean(ok0.b.e(strNextText));
        }
        if (cCharAt == 'i') {
            return new Integer(Integer.parseInt(strNextText));
        }
        if (cCharAt == 'l') {
            return new Long(Long.parseLong(strNextText));
        }
        if (cCharAt == 's') {
            return strNextText;
        }
        throw new RuntimeException();
    }
}
