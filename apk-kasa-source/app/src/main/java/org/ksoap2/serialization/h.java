package org.ksoap2.serialization;

import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: compiled from: SoapObject.java */
/* JADX INFO: loaded from: classes8.dex */
public class h extends a implements f, e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f85821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f85822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Vector f85823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object f85824e;

    public h() {
        this("", "");
    }

    @Override // org.ksoap2.serialization.f
    public void a(int i11, Hashtable hashtable, PropertyInfo propertyInfo) {
        x(i11, propertyInfo);
    }

    @Override // org.ksoap2.serialization.e
    public Object c() {
        return this.f85824e;
    }

    @Override // org.ksoap2.serialization.f
    public void e(int i11, Object obj) {
        Object objElementAt = this.f85823d.elementAt(i11);
        if (objElementAt instanceof PropertyInfo) {
            ((PropertyInfo) objElementAt).setValue(obj);
        }
    }

    public boolean equals(Object obj) {
        int size;
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!this.f85822c.equals(hVar.f85822c) || !this.f85821b.equals(hVar.f85821b) || (size = this.f85823d.size()) != hVar.f85823d.size()) {
            return false;
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (!hVar.y(this.f85823d.elementAt(i11), i11)) {
                return false;
            }
        }
        return n(hVar);
    }

    @Override // org.ksoap2.serialization.f
    public int f() {
        return this.f85823d.size();
    }

    @Override // org.ksoap2.serialization.f
    public Object h(int i11) {
        Object objElementAt = this.f85823d.elementAt(i11);
        return objElementAt instanceof PropertyInfo ? ((PropertyInfo) objElementAt).getValue() : (h) objElementAt;
    }

    @Override // org.ksoap2.serialization.e
    public void i(Object obj) {
        this.f85824e = obj;
    }

    public h r(String str, Object obj) {
        PropertyInfo propertyInfo = new PropertyInfo();
        propertyInfo.name = str;
        propertyInfo.type = obj == null ? PropertyInfo.OBJECT_CLASS : obj.getClass();
        propertyInfo.value = obj;
        return t(propertyInfo);
    }

    public h s(String str, String str2, Object obj) {
        PropertyInfo propertyInfo = new PropertyInfo();
        propertyInfo.name = str2;
        propertyInfo.namespace = str;
        propertyInfo.type = obj == null ? PropertyInfo.OBJECT_CLASS : obj.getClass();
        propertyInfo.value = obj;
        return t(propertyInfo);
    }

    public h t(PropertyInfo propertyInfo) {
        this.f85823d.addElement(propertyInfo);
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("" + this.f85822c + "{");
        for (int i11 = 0; i11 < f(); i11++) {
            Object objElementAt = this.f85823d.elementAt(i11);
            if (objElementAt instanceof PropertyInfo) {
                stringBuffer.append("");
                stringBuffer.append(((PropertyInfo) objElementAt).getName());
                stringBuffer.append("=");
                stringBuffer.append(h(i11));
                stringBuffer.append("; ");
            } else {
                stringBuffer.append(((h) objElementAt).toString());
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public h u(h hVar) {
        this.f85823d.addElement(hVar);
        return this;
    }

    public String v() {
        return this.f85822c;
    }

    public String w() {
        return this.f85821b;
    }

    public void x(int i11, PropertyInfo propertyInfo) {
        Object objElementAt = this.f85823d.elementAt(i11);
        if (!(objElementAt instanceof PropertyInfo)) {
            propertyInfo.name = null;
            propertyInfo.namespace = null;
            propertyInfo.flags = 0;
            propertyInfo.type = null;
            propertyInfo.elementType = null;
            propertyInfo.value = objElementAt;
            propertyInfo.multiRef = false;
            return;
        }
        PropertyInfo propertyInfo2 = (PropertyInfo) objElementAt;
        propertyInfo.name = propertyInfo2.name;
        propertyInfo.namespace = propertyInfo2.namespace;
        propertyInfo.flags = propertyInfo2.flags;
        propertyInfo.type = propertyInfo2.type;
        propertyInfo.elementType = propertyInfo2.elementType;
        propertyInfo.value = propertyInfo2.value;
        propertyInfo.multiRef = propertyInfo2.multiRef;
    }

    public boolean y(Object obj, int i11) {
        if (i11 >= f()) {
            return false;
        }
        Object objElementAt = this.f85823d.elementAt(i11);
        if ((obj instanceof PropertyInfo) && (objElementAt instanceof PropertyInfo)) {
            PropertyInfo propertyInfo = (PropertyInfo) obj;
            PropertyInfo propertyInfo2 = (PropertyInfo) objElementAt;
            return propertyInfo.getName().equals(propertyInfo2.getName()) && propertyInfo.getValue().equals(propertyInfo2.getValue());
        }
        if ((obj instanceof h) && (objElementAt instanceof h)) {
            return ((h) obj).equals((h) objElementAt);
        }
        return false;
    }

    public h z() {
        h hVar = new h(this.f85821b, this.f85822c);
        for (int i11 = 0; i11 < this.f85823d.size(); i11++) {
            Object objElementAt = this.f85823d.elementAt(i11);
            if (objElementAt instanceof PropertyInfo) {
                hVar.t((PropertyInfo) ((PropertyInfo) this.f85823d.elementAt(i11)).clone());
            } else if (objElementAt instanceof h) {
                hVar.u(((h) objElementAt).z());
            }
        }
        for (int i12 = 0; i12 < getAttributeCount(); i12++) {
            AttributeInfo attributeInfo = new AttributeInfo();
            d(i12, attributeInfo);
            hVar.l(attributeInfo);
        }
        return hVar;
    }

    public h(String str, String str2) {
        this.f85823d = new Vector();
        this.f85821b = str;
        this.f85822c = str2;
    }
}
