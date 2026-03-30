package com.tplinkra.common.json;

import com.google.gson.a;
import com.google.gson.b;
import com.tplinkra.common.compliance.ComplianceIgnore;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceAwareExclusionStrategy implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Boolean> f72340a = new HashMap();

    public ComplianceAwareExclusionStrategy() {
        c();
    }

    private void c() {
        Map<String, Boolean> map = this.f72340a;
        String lowerCase = "id".toLowerCase();
        Boolean bool = Boolean.TRUE;
        map.put(lowerCase, bool);
        this.f72340a.put("accountId".toLowerCase(), bool);
    }

    @Override // com.google.gson.a
    public boolean a(Class<?> cls) {
        return false;
    }

    @Override // com.google.gson.a
    public boolean b(b bVar) {
        Boolean bool;
        ComplianceIgnore complianceIgnore = (ComplianceIgnore) bVar.a(ComplianceIgnore.class);
        if (complianceIgnore != null) {
            return complianceIgnore.ignore();
        }
        if ((!bVar.c().equals("id") || bVar.b() == Long.TYPE) && (bool = this.f72340a.get(bVar.c().toLowerCase())) != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
