package com.mchange.v3.hocon;

import com.mchange.v2.cfg.DelayedLogItem;
import com.mchange.v2.cfg.h;
import com.mchange.v3.hocon.HoconUtils;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: HoconPropertiesConfigSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.typesafe.config.Config b(java.lang.ClassLoader r16, java.lang.String r17, java.util.List<com.mchange.v2.cfg.DelayedLogItem> r18) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v3.hocon.a.b(java.lang.ClassLoader, java.lang.String, java.util.List):com.typesafe.config.Config");
    }

    @Override // com.mchange.v2.cfg.h
    public h.a a(String str) throws Exception {
        return c(a.class.getClassLoader(), str);
    }

    public h.a c(ClassLoader classLoader, String str) throws Exception {
        LinkedList linkedList = new LinkedList();
        HoconUtils.a aVarA = HoconUtils.a(b(classLoader, str, linkedList));
        Iterator<String> it = aVarA.f10248b.iterator();
        while (it.hasNext()) {
            linkedList.add(new DelayedLogItem(DelayedLogItem.Level.FINE, String.format("Value at path '%s' could not be converted to a String. Skipping.", it.next())));
        }
        return new h.a(aVarA.f10247a, linkedList);
    }
}
