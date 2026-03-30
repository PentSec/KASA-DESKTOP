package org.ksoap2.serialization;

import java.util.Vector;

/* JADX INFO: compiled from: AttributeContainer.java */
/* JADX INFO: loaded from: classes8.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Vector f85817a = new Vector();

    private Integer m(String str) {
        for (int i11 = 0; i11 < this.f85817a.size(); i11++) {
            if (str.equals(((AttributeInfo) this.f85817a.elementAt(i11)).getName())) {
                return new Integer(i11);
            }
        }
        return null;
    }

    @Override // org.ksoap2.serialization.d
    public void d(int i11, AttributeInfo attributeInfo) {
        AttributeInfo attributeInfo2 = (AttributeInfo) this.f85817a.elementAt(i11);
        attributeInfo.name = attributeInfo2.name;
        attributeInfo.namespace = attributeInfo2.namespace;
        attributeInfo.flags = attributeInfo2.flags;
        attributeInfo.type = attributeInfo2.type;
        attributeInfo.elementType = attributeInfo2.elementType;
        attributeInfo.value = attributeInfo2.getValue();
    }

    @Override // org.ksoap2.serialization.d
    public int getAttributeCount() {
        return this.f85817a.size();
    }

    public void j(String str, Object obj) {
        k(null, str, obj);
    }

    public void k(String str, String str2, Object obj) {
        AttributeInfo attributeInfo = new AttributeInfo();
        attributeInfo.name = str2;
        attributeInfo.namespace = str;
        attributeInfo.type = obj == null ? PropertyInfo.OBJECT_CLASS : obj.getClass();
        attributeInfo.value = obj;
        l(attributeInfo);
    }

    public void l(AttributeInfo attributeInfo) {
        this.f85817a.addElement(attributeInfo);
    }

    protected boolean n(a aVar) {
        int attributeCount = getAttributeCount();
        if (attributeCount != aVar.getAttributeCount()) {
            return false;
        }
        for (int i11 = 0; i11 < attributeCount; i11++) {
            AttributeInfo attributeInfo = (AttributeInfo) this.f85817a.elementAt(i11);
            Object value = attributeInfo.getValue();
            if (!aVar.q(attributeInfo.getName()) || !value.equals(aVar.p(attributeInfo.getName()))) {
                return false;
            }
        }
        return true;
    }

    public Object o(int i11) {
        return ((AttributeInfo) this.f85817a.elementAt(i11)).getValue();
    }

    public Object p(String str) {
        Integer numM = m(str);
        if (numM != null) {
            return o(numM.intValue());
        }
        return null;
    }

    public boolean q(String str) {
        return m(str) != null;
    }

    @Override // org.ksoap2.serialization.d
    public void g(AttributeInfo attributeInfo) {
    }

    @Override // org.ksoap2.serialization.d
    public void b(int i11, AttributeInfo attributeInfo) {
    }
}
