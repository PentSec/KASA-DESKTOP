package com.cronutils.model.field;

/* JADX INFO: loaded from: classes.dex */
public enum CronFieldName {
    SECOND(0),
    MINUTE(1),
    HOUR(2),
    DAY_OF_MONTH(3),
    MONTH(4),
    DAY_OF_WEEK(5),
    YEAR(6),
    DAY_OF_YEAR(7);

    private int order;

    CronFieldName(int i11) {
        this.order = i11;
    }

    public int getOrder() {
        return this.order;
    }
}
