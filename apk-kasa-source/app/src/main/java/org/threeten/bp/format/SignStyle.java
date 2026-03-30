package org.threeten.bp.format;

/* JADX INFO: loaded from: classes8.dex */
public enum SignStyle {
    NORMAL,
    ALWAYS,
    NEVER,
    NOT_NEGATIVE,
    EXCEEDS_PAD;

    boolean parse(boolean z11, boolean z12, boolean z13) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return (z11 && z12) ? false : true;
        }
        if (iOrdinal == 1 || iOrdinal == 4) {
            return true;
        }
        return (z12 || z13) ? false : true;
    }
}
