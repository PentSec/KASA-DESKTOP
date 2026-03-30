package com.tplinkra.common.db;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public interface DBObject {
    Date getCreatedOn();

    Date getUpdatedOn();

    void setCreatedOn(Date date);

    void setUpdatedOn(Date date);
}
