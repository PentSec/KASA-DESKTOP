package com.mchange.v2.cfg;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: CombinedMultiPropertiesConfig.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g[] f10098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String[] f10099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f10100c;

    c(g[] gVarArr) {
        int i11;
        this.f10098a = gVarArr;
        LinkedList linkedList = new LinkedList();
        int length = gVarArr.length;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            String[] strArrD = gVarArr[length].d();
            for (int length2 = strArrD.length - 1; length2 >= 0; length2--) {
                String str = strArrD[length2];
                if (!linkedList.contains(str)) {
                    linkedList.add(0, str);
                }
            }
        }
        this.f10099b = (String[]) linkedList.toArray(new String[linkedList.size()]);
        LinkedList linkedList2 = new LinkedList();
        for (g gVar : gVarArr) {
            linkedList2.addAll(gVar.a());
        }
        this.f10100c = Collections.unmodifiableList(linkedList2);
    }

    private Map f() {
        HashMap map = new HashMap();
        int length = this.f10099b.length;
        for (int i11 = 0; i11 < length; i11++) {
            String str = this.f10099b[i11];
            map.put(str, c(str));
        }
        return Collections.unmodifiableMap(map);
    }

    @Override // com.mchange.v2.cfg.g
    public List a() {
        return this.f10100c;
    }

    @Override // com.mchange.v2.cfg.g
    public Properties b(String str) {
        LinkedList<Map.Entry> linkedList = new LinkedList();
        for (int length = this.f10098a.length - 1; length >= 0; length--) {
            Properties propertiesB = this.f10098a[length].b(str);
            if (propertiesB != null) {
                linkedList.addAll(0, propertiesB.entrySet());
            }
        }
        if (linkedList.size() == 0) {
            return null;
        }
        Properties properties = new Properties();
        for (Map.Entry entry : linkedList) {
            properties.put(entry.getKey(), entry.getValue());
        }
        return properties;
    }

    @Override // com.mchange.v2.cfg.g
    public Properties c(String str) {
        Properties properties = new Properties();
        int length = this.f10098a.length;
        for (int i11 = 0; i11 < length; i11++) {
            Properties propertiesC = this.f10098a[i11].c(str);
            if (propertiesC != null) {
                properties.putAll(propertiesC);
            }
        }
        if (properties.size() > 0) {
            return properties;
        }
        return null;
    }

    @Override // com.mchange.v2.cfg.g
    public String[] d() {
        return (String[]) this.f10099b.clone();
    }

    @Override // com.mchange.v2.cfg.g
    public String e(String str) {
        for (int length = this.f10098a.length - 1; length >= 0; length--) {
            String strE = this.f10098a[length].e(str);
            if (strE != null) {
                return strE;
            }
        }
        return null;
    }

    public a g() {
        return new a(d(), f(), a());
    }
}
