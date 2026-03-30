package org.quartz;

import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public final class TriggerKey extends Key<TriggerKey> {
    private static final long serialVersionUID = 8070357886703449660L;

    public TriggerKey(String str) {
        super(str, null);
    }

    public static TriggerKey triggerKey(String str) {
        return new TriggerKey(str, null);
    }

    public TriggerKey(String str, String str2) {
        super(str, str2);
    }

    public static TriggerKey triggerKey(String str, String str2) {
        return new TriggerKey(str, str2);
    }
}
