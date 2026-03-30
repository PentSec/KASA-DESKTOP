package com.mchange.v2.cfg;

import com.mchange.v2.cfg.DelayedLogItem;
import com.mchange.v2.cfg.h;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Properties;

/* JADX INFO: compiled from: BasicPropertiesConfigSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {
    @Override // com.mchange.v2.cfg.h
    public h.a a(String str) throws Exception {
        InputStream resourceAsStream = g.class.getResourceAsStream(str);
        if (resourceAsStream == null) {
            throw new FileNotFoundException(String.format("Resource not found at path '%s'.", str));
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
        Properties properties = new Properties();
        LinkedList linkedList = new LinkedList();
        try {
            properties.load(bufferedInputStream);
            return new h.a(properties, linkedList);
        } finally {
            try {
                bufferedInputStream.close();
            } catch (IOException e11) {
                linkedList.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, "An IOException occurred while closing InputStream from resource path '" + str + "'.", e11));
            }
        }
    }
}
