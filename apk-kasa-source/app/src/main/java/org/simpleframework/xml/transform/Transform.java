package org.simpleframework.xml.transform;

/* JADX INFO: loaded from: classes8.dex */
public interface Transform<T> {
    T read(String str) throws Exception;

    String write(T t11) throws Exception;
}
