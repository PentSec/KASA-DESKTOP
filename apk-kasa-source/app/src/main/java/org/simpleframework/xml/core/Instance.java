package org.simpleframework.xml.core;

/* JADX INFO: loaded from: classes8.dex */
interface Instance {
    Object getInstance() throws Exception;

    Class getType();

    boolean isReference();

    Object setInstance(Object obj) throws Exception;
}
