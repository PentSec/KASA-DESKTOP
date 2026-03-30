package org.ksoap2.serialization;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Vector;
import org.ksoap2.SoapFault;
import org.ksoap2.SoapFault12;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: SoapSerializationEnvelope.java */
/* JADX INFO: loaded from: classes8.dex */
public class j extends ok0.b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final g f85830u = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Hashtable f85831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f85832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f85833m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f85834n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f85835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Hashtable f85836p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Hashtable f85837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f85838r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Hashtable f85839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Vector f85840t;

    public j(int i11) {
        super(i11);
        this.f85831k = new Hashtable();
        this.f85836p = new Hashtable();
        this.f85837q = new Hashtable();
        this.f85838r = true;
        this.f85839s = new Hashtable();
        i(this.f84216h, "Array", PropertyInfo.VECTOR_CLASS);
        f85830u.a(this);
    }

    private int l(String str, int i11, int i12) {
        if (str == null) {
            return i12;
        }
        try {
            return str.length() - i11 < 3 ? i12 : Integer.parseInt(str.substring(i11 + 1, str.length() - 1));
        } catch (Exception unused) {
            return i12;
        }
    }

    private void x(XmlSerializer xmlSerializer, d dVar) throws IOException {
        int attributeCount = dVar.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            AttributeInfo attributeInfo = new AttributeInfo();
            dVar.d(i11, attributeInfo);
            dVar.b(i11, attributeInfo);
            if (attributeInfo.getValue() != null) {
                xmlSerializer.attribute(attributeInfo.getNamespace(), attributeInfo.getName(), attributeInfo.getValue().toString());
            }
        }
    }

    private void z(XmlSerializer xmlSerializer, f fVar) throws IOException {
        Object objC;
        if (!(fVar instanceof e) || (objC = ((e) fVar).c()) == null) {
            return;
        }
        if (objC instanceof k) {
            ((k) objC).a(xmlSerializer);
        } else {
            xmlSerializer.cdsect(objC.toString());
        }
    }

    public void A(XmlSerializer xmlSerializer, f fVar) throws IOException {
        int iF = fVar.f();
        PropertyInfo propertyInfo = new PropertyInfo();
        for (int i11 = 0; i11 < iF; i11++) {
            Object objH = fVar.h(i11);
            fVar.a(i11, this.f85831k, propertyInfo);
            if (objH instanceof h) {
                f fVar2 = (h) objH;
                Object[] objArrM = m(null, fVar2);
                String str = (String) objArrM[1];
                String str2 = propertyInfo.name;
                String str3 = (str2 == null || str2.length() <= 0) ? (String) objArrM[1] : propertyInfo.name;
                String str4 = propertyInfo.namespace;
                String str5 = (str4 == null || str4.length() <= 0) ? (String) objArrM[0] : propertyInfo.namespace;
                xmlSerializer.startTag(str5, str3);
                if (!this.f85832l) {
                    String prefix = xmlSerializer.getPrefix(str5, true);
                    xmlSerializer.attribute(this.f84217i, "type", prefix + SSLClient.COLON + str);
                }
                B(xmlSerializer, fVar2);
                xmlSerializer.endTag(str5, str3);
            } else if ((propertyInfo.flags & 1) == 0) {
                Object objH2 = fVar.h(i11);
                if ((objH != null || !this.f85833m) && objH2 != i.f85825e) {
                    xmlSerializer.startTag(propertyInfo.namespace, propertyInfo.name);
                    C(xmlSerializer, objH2, propertyInfo);
                    xmlSerializer.endTag(propertyInfo.namespace, propertyInfo.name);
                }
            }
        }
        z(xmlSerializer, fVar);
    }

    public void B(XmlSerializer xmlSerializer, f fVar) throws IOException {
        if (fVar instanceof d) {
            x(xmlSerializer, (d) fVar);
        }
        A(xmlSerializer, fVar);
    }

    protected void C(XmlSerializer xmlSerializer, Object obj, PropertyInfo propertyInfo) throws IOException {
        StringBuilder sb2;
        if (obj == null || obj == i.f85826f) {
            xmlSerializer.attribute(this.f84217i, this.f84214f >= 120 ? "nil" : "null", "true");
            return;
        }
        Object[] objArrM = m(null, obj);
        if (!propertyInfo.multiRef && objArrM[2] == null) {
            if (!this.f85832l || obj.getClass() != propertyInfo.type) {
                String prefix = xmlSerializer.getPrefix((String) objArrM[0], true);
                xmlSerializer.attribute(this.f84217i, "type", prefix + SSLClient.COLON + objArrM[1]);
            }
            y(xmlSerializer, obj, propertyInfo, objArrM[3]);
            return;
        }
        int iIndexOf = this.f85840t.indexOf(obj);
        if (iIndexOf == -1) {
            iIndexOf = this.f85840t.size();
            this.f85840t.addElement(obj);
        }
        if (objArrM[2] == null) {
            sb2 = new StringBuilder();
            sb2.append("#o");
            sb2.append(iIndexOf);
        } else {
            sb2 = new StringBuilder();
            sb2.append("#");
            sb2.append(objArrM[2]);
        }
        xmlSerializer.attribute(null, "href", sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void D(org.xmlpull.v1.XmlSerializer r12, java.util.Vector r13, org.ksoap2.serialization.PropertyInfo r14) throws java.io.IOException {
        /*
            r11 = this;
            java.lang.String r0 = "item"
            r1 = 0
            if (r14 != 0) goto L8
            org.ksoap2.serialization.PropertyInfo r14 = org.ksoap2.serialization.PropertyInfo.OBJECT_TYPE
            goto Lf
        L8:
            java.lang.String r2 = r14.name
            if (r2 == 0) goto Lf
            java.lang.String r0 = r14.namespace
            goto L11
        Lf:
            r2 = r0
            r0 = r1
        L11:
            int r3 = r13.size()
            java.lang.Object r4 = r14.type
            java.lang.Object[] r1 = r11.m(r4, r1)
            boolean r4 = r11.f85832l
            java.lang.String r5 = "]"
            java.lang.String r6 = "["
            r7 = 1
            r8 = 0
            if (r4 != 0) goto L54
            java.lang.String r4 = r11.f84216h
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r10 = r1[r8]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r12.getPrefix(r10, r8)
            r9.append(r10)
            java.lang.String r10 = ":"
            r9.append(r10)
            r1 = r1[r7]
            r9.append(r1)
            r9.append(r6)
            r9.append(r3)
            r9.append(r5)
            java.lang.String r1 = r9.toString()
            java.lang.String r9 = "arrayType"
            r12.attribute(r4, r9, r1)
            goto L5a
        L54:
            if (r0 != 0) goto L5a
            r0 = r1[r8]
            java.lang.String r0 = (java.lang.String) r0
        L5a:
            r1 = r8
            r4 = r1
        L5c:
            if (r1 >= r3) goto L92
            java.lang.Object r9 = r13.elementAt(r1)
            if (r9 != 0) goto L66
            r4 = r7
            goto L8f
        L66:
            r12.startTag(r0, r2)
            if (r4 == 0) goto L85
            java.lang.String r4 = r11.f84216h
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r6)
            r9.append(r1)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "position"
            r12.attribute(r4, r10, r9)
            r4 = r8
        L85:
            java.lang.Object r9 = r13.elementAt(r1)
            r11.C(r12, r9, r14)
            r12.endTag(r0, r2)
        L8f:
            int r1 = r1 + 1
            goto L5c
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.ksoap2.serialization.j.D(org.xmlpull.v1.XmlSerializer, java.util.Vector, org.ksoap2.serialization.PropertyInfo):void");
    }

    @Override // ok0.b
    public void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        this.f84209a = null;
        xmlPullParser.nextTag();
        if (xmlPullParser.getEventType() == 2 && xmlPullParser.getNamespace().equals(this.f84215g) && xmlPullParser.getName().equals("Fault")) {
            SoapFault soapFault = this.f84214f < 120 ? new SoapFault(this.f84214f) : new SoapFault12(this.f84214f);
            soapFault.parse(xmlPullParser);
            this.f84209a = soapFault;
            return;
        }
        while (xmlPullParser.getEventType() == 2) {
            String attributeValue = xmlPullParser.getAttributeValue(this.f84216h, "root");
            Object objN = n(xmlPullParser, null, -1, xmlPullParser.getNamespace(), xmlPullParser.getName(), PropertyInfo.OBJECT_TYPE);
            if ("1".equals(attributeValue) || this.f84209a == null) {
                this.f84209a = objN;
            }
            xmlPullParser.nextTag();
        }
    }

    @Override // ok0.b
    public void g(XmlSerializer xmlSerializer) throws IOException {
        if (this.f84210b != null) {
            Vector vector = new Vector();
            this.f85840t = vector;
            vector.addElement(this.f84210b);
            Object[] objArrM = m(null, this.f84210b);
            xmlSerializer.startTag(this.f85834n ? "" : (String) objArrM[0], (String) objArrM[1]);
            if (this.f85834n) {
                xmlSerializer.attribute(null, "xmlns", (String) objArrM[0]);
            }
            if (this.f85838r) {
                Object obj = objArrM[2];
                xmlSerializer.attribute(null, "id", obj == null ? "o0" : (String) obj);
                xmlSerializer.attribute(this.f84216h, "root", "1");
            }
            y(xmlSerializer, this.f84210b, null, objArrM[3]);
            xmlSerializer.endTag(this.f85834n ? "" : (String) objArrM[0], (String) objArrM[1]);
        }
    }

    public void i(String str, String str2, Class cls) {
        j(str, str2, cls, null);
    }

    public void j(String str, String str2, Class cls, g gVar) {
        this.f85836p.put(new i(str, str2, null), gVar == null ? cls : gVar);
        this.f85837q.put(cls.getName(), new Object[]{str, str2, null, gVar});
    }

    protected String k(String str) {
        return str.substring(1);
    }

    public Object[] m(Object obj, Object obj2) {
        Object[] objArr;
        if (obj == null) {
            obj = ((obj2 instanceof h) || (obj2 instanceof i)) ? obj2 : obj2.getClass();
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return new Object[]{hVar.w(), hVar.v(), null, null};
        }
        if (!(obj instanceof i)) {
            return (!(obj instanceof Class) || obj == PropertyInfo.OBJECT_CLASS || (objArr = (Object[]) this.f85837q.get(((Class) obj).getName())) == null) ? new Object[]{this.f84218j, "anyType", null, null} : objArr;
        }
        i iVar = (i) obj;
        return new Object[]{iVar.s(), iVar.r(), null, f85830u};
    }

    public Object n(XmlPullParser xmlPullParser, Object obj, int i11, String str, String str2, PropertyInfo propertyInfo) throws XmlPullParserException, IOException {
        Object obj2;
        String name = xmlPullParser.getName();
        String attributeValue = xmlPullParser.getAttributeValue(null, "href");
        if (attributeValue == null) {
            String attributeValue2 = xmlPullParser.getAttributeValue(this.f84217i, "nil");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
            if (attributeValue2 == null) {
                attributeValue2 = xmlPullParser.getAttributeValue(this.f84217i, "null");
            }
            if (attributeValue2 == null || !ok0.b.e(attributeValue2)) {
                String attributeValue4 = xmlPullParser.getAttributeValue(this.f84217i, "type");
                if (attributeValue4 != null) {
                    int iIndexOf = attributeValue4.indexOf(58);
                    str2 = attributeValue4.substring(iIndexOf + 1);
                    str = xmlPullParser.getNamespace(iIndexOf == -1 ? "" : attributeValue4.substring(0, iIndexOf));
                } else if (str2 == null && str == null) {
                    if (xmlPullParser.getAttributeValue(this.f84216h, "arrayType") != null) {
                        str = this.f84216h;
                        str2 = "Array";
                    } else {
                        Object[] objArrM = m(propertyInfo.type, null);
                        String str3 = (String) objArrM[0];
                        str2 = (String) objArrM[1];
                        str = str3;
                    }
                }
                if (attributeValue4 == null) {
                    this.f85832l = true;
                }
                Object objO = o(xmlPullParser, str, str2, propertyInfo);
                if (objO == null) {
                    objO = r(xmlPullParser, str, str2);
                }
                obj2 = objO;
            } else {
                xmlPullParser.nextTag();
                xmlPullParser.require(3, null, name);
                obj2 = null;
            }
            if (attributeValue3 != null) {
                t(attributeValue3, obj2);
            }
        } else {
            if (obj == null) {
                throw new RuntimeException("href at root level?!?");
            }
            String strK = k(attributeValue);
            obj2 = this.f85839s.get(strK);
            if (obj2 == null || (obj2 instanceof c)) {
                c cVar = new c();
                cVar.f85818a = (c) obj2;
                cVar.f85819b = obj;
                cVar.f85820c = i11;
                this.f85839s.put(strK, cVar);
                obj2 = null;
            }
            xmlPullParser.nextTag();
            xmlPullParser.require(3, null, name);
        }
        xmlPullParser.require(3, null, name);
        return obj2;
    }

    public Object o(XmlPullParser xmlPullParser, String str, String str2, PropertyInfo propertyInfo) throws XmlPullParserException, IOException {
        Object objNewInstance;
        Object obj = this.f85836p.get(new i(str, str2, null));
        if (obj == null) {
            return null;
        }
        if (obj instanceof g) {
            return ((g) obj).c(xmlPullParser, str, str2, propertyInfo);
        }
        if (obj instanceof h) {
            objNewInstance = ((h) obj).z();
        } else if (obj == h.class) {
            objNewInstance = new h(str, str2);
        } else {
            try {
                objNewInstance = ((Class) obj).newInstance();
            } catch (Exception e11) {
                throw new RuntimeException(e11.toString());
            }
        }
        if (objNewInstance instanceof d) {
            d dVar = (d) objNewInstance;
            int attributeCount = xmlPullParser.getAttributeCount();
            for (int i11 = 0; i11 < attributeCount; i11++) {
                AttributeInfo attributeInfo = new AttributeInfo();
                attributeInfo.setName(xmlPullParser.getAttributeName(i11));
                attributeInfo.setValue(xmlPullParser.getAttributeValue(i11));
                attributeInfo.setNamespace(xmlPullParser.getAttributeNamespace(i11));
                attributeInfo.setType(xmlPullParser.getAttributeType(i11));
                dVar.g(attributeInfo);
            }
        }
        if (objNewInstance instanceof h) {
            q(xmlPullParser, (h) objNewInstance);
        } else if (objNewInstance instanceof f) {
            if (objNewInstance instanceof e) {
                ((e) objNewInstance).i(xmlPullParser.getText() != null ? xmlPullParser.getText() : "");
            }
            p(xmlPullParser, (f) objNewInstance);
        } else {
            if (!(objNewInstance instanceof Vector)) {
                throw new RuntimeException("no deserializer for " + objNewInstance.getClass());
            }
            s(xmlPullParser, (Vector) objNewInstance, propertyInfo.elementType);
        }
        return objNewInstance;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:15|(4:21|(3:24|(2:33|74)(2:32|75)|34)|73|(2:36|(4:(2:38|(2:79|77)(0))|50|69|68)(3:67|43|44))(2:45|(2:47|(1:49))(0)))(1:20)|64|50|69|68|13) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0115, code lost:
    
        if ((r18 instanceof org.ksoap2.serialization.e) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0117, code lost:
    
        r0 = (org.ksoap2.serialization.e) r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011e, code lost:
    
        if (r17.getText() != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0120, code lost:
    
        r1 = r17.getText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0126, code lost:
    
        r0.i(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0129, code lost:
    
        r0 = r17.nextTag();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void p(org.xmlpull.v1.XmlPullParser r17, org.ksoap2.serialization.f r18) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.ksoap2.serialization.j.p(org.xmlpull.v1.XmlPullParser, org.ksoap2.serialization.f):void");
    }

    protected void q(XmlPullParser xmlPullParser, h hVar) throws XmlPullParserException, IOException {
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            hVar.j(xmlPullParser.getAttributeName(i11), xmlPullParser.getAttributeValue(i11));
        }
        p(xmlPullParser, hVar);
    }

    protected Object r(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        a iVar;
        String text;
        String name = xmlPullParser.getName();
        String namespace = xmlPullParser.getNamespace();
        Vector vector = new Vector();
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            AttributeInfo attributeInfo = new AttributeInfo();
            attributeInfo.setName(xmlPullParser.getAttributeName(i11));
            attributeInfo.setValue(xmlPullParser.getAttributeValue(i11));
            attributeInfo.setNamespace(xmlPullParser.getAttributeNamespace(i11));
            attributeInfo.setType(xmlPullParser.getAttributeType(i11));
            vector.addElement(attributeInfo);
        }
        xmlPullParser.next();
        if (xmlPullParser.getEventType() == 4) {
            text = xmlPullParser.getText();
            iVar = new i(str, str2, text);
            for (int i12 = 0; i12 < vector.size(); i12++) {
                iVar.l((AttributeInfo) vector.elementAt(i12));
            }
            xmlPullParser.next();
        } else {
            iVar = null;
            if (xmlPullParser.getEventType() == 3) {
                a hVar = new h(str, str2);
                for (int i13 = 0; i13 < vector.size(); i13++) {
                    hVar.l((AttributeInfo) vector.elementAt(i13));
                }
                iVar = hVar;
                text = null;
            } else {
                text = null;
            }
        }
        if (xmlPullParser.getEventType() == 2) {
            if (text != null && text.trim().length() != 0) {
                throw new RuntimeException("Malformed input: Mixed content");
            }
            h hVar2 = new h(str, str2);
            for (int i14 = 0; i14 < vector.size(); i14++) {
                hVar2.l((AttributeInfo) vector.elementAt(i14));
            }
            while (xmlPullParser.getEventType() != 3) {
                hVar2.s(xmlPullParser.getNamespace(), xmlPullParser.getName(), n(xmlPullParser, hVar2, hVar2.f(), null, null, PropertyInfo.OBJECT_TYPE));
                xmlPullParser.nextTag();
            }
            iVar = hVar2;
        }
        xmlPullParser.require(3, namespace, name);
        return iVar;
    }

    protected void s(XmlPullParser xmlPullParser, Vector vector, PropertyInfo propertyInfo) throws XmlPullParserException, IOException {
        boolean z11;
        String str;
        String str2;
        int size = vector.size();
        String attributeValue = xmlPullParser.getAttributeValue(this.f84216h, "arrayType");
        int i11 = 0;
        if (attributeValue != null) {
            int iIndexOf = attributeValue.indexOf(58);
            int iIndexOf2 = attributeValue.indexOf("[", iIndexOf);
            String strSubstring = attributeValue.substring(iIndexOf + 1, iIndexOf2);
            String namespace = xmlPullParser.getNamespace(iIndexOf == -1 ? "" : attributeValue.substring(0, iIndexOf));
            int iL = l(attributeValue, iIndexOf2, -1);
            if (iL != -1) {
                vector.setSize(iL);
                str = namespace;
                size = iL;
                str2 = strSubstring;
                z11 = false;
            } else {
                str = namespace;
                size = iL;
                z11 = true;
                str2 = strSubstring;
            }
        } else {
            z11 = true;
            str = null;
            str2 = null;
        }
        PropertyInfo propertyInfo2 = propertyInfo == null ? PropertyInfo.OBJECT_TYPE : propertyInfo;
        xmlPullParser.nextTag();
        int iL2 = l(xmlPullParser.getAttributeValue(this.f84216h, "offset"), 0, 0);
        while (xmlPullParser.getEventType() != 3) {
            int iL3 = l(xmlPullParser.getAttributeValue(this.f84216h, "position"), i11, iL2);
            if (z11 && iL3 >= size) {
                size = iL3 + 1;
                vector.setSize(size);
            }
            vector.setElementAt(n(xmlPullParser, vector, iL3, str, str2, propertyInfo2), iL3);
            iL2 = iL3 + 1;
            xmlPullParser.nextTag();
            size = size;
            i11 = 0;
        }
        xmlPullParser.require(3, null, null);
    }

    protected void t(String str, Object obj) {
        Object obj2 = this.f85839s.get(str);
        if (obj2 instanceof c) {
            c cVar = (c) obj2;
            do {
                Object obj3 = cVar.f85819b;
                if (obj3 instanceof f) {
                    ((f) obj3).e(cVar.f85820c, obj);
                } else {
                    ((Vector) obj3).setElementAt(obj, cVar.f85820c);
                }
                cVar = cVar.f85818a;
            } while (cVar != null);
        } else if (obj2 != null) {
            throw new RuntimeException("double ID");
        }
        this.f85839s.put(str, obj);
    }

    public void u(boolean z11) {
        this.f85838r = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void v(XmlSerializer xmlSerializer, ArrayList arrayList) throws IOException {
        f fVar = (f) arrayList;
        int size = arrayList.size();
        PropertyInfo propertyInfo = new PropertyInfo();
        for (int i11 = 0; i11 < size; i11++) {
            Object objH = fVar.h(i11);
            fVar.a(i11, this.f85831k, propertyInfo);
            if (objH instanceof h) {
                f fVar2 = (h) objH;
                Object[] objArrM = m(null, fVar2);
                String str = (String) objArrM[1];
                String str2 = propertyInfo.name;
                String str3 = (str2 == null || str2.length() <= 0) ? (String) objArrM[1] : propertyInfo.name;
                String str4 = propertyInfo.namespace;
                String str5 = (str4 == null || str4.length() <= 0) ? (String) objArrM[0] : propertyInfo.namespace;
                xmlSerializer.startTag(str5, str3);
                if (!this.f85832l) {
                    String prefix = xmlSerializer.getPrefix(str5, true);
                    xmlSerializer.attribute(this.f84217i, "type", prefix + SSLClient.COLON + str);
                }
                B(xmlSerializer, fVar2);
                xmlSerializer.endTag(str5, str3);
            } else if ((propertyInfo.flags & 1) == 0) {
                Object objH2 = fVar.h(i11);
                if ((objH != null || !this.f85833m) && objH2 != i.f85825e) {
                    xmlSerializer.startTag(propertyInfo.namespace, propertyInfo.name);
                    C(xmlSerializer, objH2, propertyInfo);
                    xmlSerializer.endTag(propertyInfo.namespace, propertyInfo.name);
                }
            }
        }
        z(xmlSerializer, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void w(XmlSerializer xmlSerializer, f fVar) throws IOException {
        if (fVar instanceof d) {
            x(xmlSerializer, (d) fVar);
        }
        v(xmlSerializer, (ArrayList) fVar);
    }

    protected void y(XmlSerializer xmlSerializer, Object obj, PropertyInfo propertyInfo, Object obj2) throws IOException {
        if (obj2 != null) {
            ((g) obj2).b(xmlSerializer, obj);
            return;
        }
        if ((obj instanceof f) || obj == i.f85826f || obj == i.f85825e) {
            if (obj instanceof ArrayList) {
                w(xmlSerializer, (f) obj);
                return;
            } else {
                B(xmlSerializer, (f) obj);
                return;
            }
        }
        if (obj instanceof d) {
            x(xmlSerializer, (d) obj);
        } else {
            if (obj instanceof Vector) {
                D(xmlSerializer, (Vector) obj, propertyInfo.elementType);
                return;
            }
            throw new RuntimeException("Cannot serialize: " + obj);
        }
    }
}
