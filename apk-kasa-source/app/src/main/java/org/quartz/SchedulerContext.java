package org.quartz;

import java.util.Map;
import org.quartz.utils.StringKeyDirtyFlagMap;

/* JADX INFO: loaded from: classes8.dex */
public class SchedulerContext extends StringKeyDirtyFlagMap {
    private static final long serialVersionUID = -6659641334616491764L;

    public SchedulerContext() {
        super(15);
    }

    public SchedulerContext(Map<?, ?> map) {
        this();
        putAll(map);
    }
}
