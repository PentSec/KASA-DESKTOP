package com.tplinkra.iot.authorization;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class RoleBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f72736a = new HashSet();

    public Set<String> getRoleSet() {
        return new HashSet(this.f72736a);
    }

    public String getRoles() {
        Set<String> set = this.f72736a;
        if (set == null || set.size() == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f72736a.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(SSLClient.COLON);
        }
        sb2.deleteCharAt(sb2.length() - 1);
        return sb2.toString();
    }
}
