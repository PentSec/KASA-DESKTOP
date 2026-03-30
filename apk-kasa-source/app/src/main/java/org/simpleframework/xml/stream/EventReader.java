package org.simpleframework.xml.stream;

/* JADX INFO: loaded from: classes8.dex */
interface EventReader {
    EventNode next() throws Exception;

    EventNode peek() throws Exception;
}
