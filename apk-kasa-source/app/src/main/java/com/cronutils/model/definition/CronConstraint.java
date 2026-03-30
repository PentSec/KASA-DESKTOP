package com.cronutils.model.definition;

import com.cronutils.model.Cron;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class CronConstraint implements Serializable {
    private String description;

    public CronConstraint(String str) {
        this.description = str;
    }

    public String getDescription() {
        return this.description;
    }

    public abstract boolean validate(Cron cron);
}
