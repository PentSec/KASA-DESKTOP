package org.apache.commons.collections4.properties;

import ah0.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class SortedProperties extends Properties {
    private static final long serialVersionUID = 1;

    @Override // java.util.Hashtable, java.util.Dictionary
    public synchronized Enumeration<Object> keys() {
        ArrayList arrayList;
        Set<Object> setKeySet = keySet();
        arrayList = new ArrayList(setKeySet.size());
        Iterator<Object> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        Collections.sort(arrayList);
        return new m(arrayList.iterator());
    }
}
