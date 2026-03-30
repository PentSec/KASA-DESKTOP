package com.tplinkra.common.db;

import com.tplinkra.common.db.HasID;

/* JADX INFO: loaded from: classes7.dex */
public interface Converter<DB extends HasID, IOT> {
    IOT a(DB db2);
}
