package com.tplink.libtpnetwork.enumerate;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: EnumSmartAvailability.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;", "", "", "isAvailable", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "UNAVAILABLE", "PART_AVAILABLE", "AVAILABLE", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumSmartAvailability {
    UNAVAILABLE,
    PART_AVAILABLE,
    AVAILABLE;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumSmartAvailability$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumSmartAvailability.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability$a;", "", "", "availableCount", "totalCount", "Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;", "a", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumSmartAvailability a(int availableCount, int totalCount) {
            return totalCount <= 0 ? EnumSmartAvailability.UNAVAILABLE : availableCount == 0 ? EnumSmartAvailability.UNAVAILABLE : availableCount < totalCount ? EnumSmartAvailability.PART_AVAILABLE : availableCount == totalCount ? EnumSmartAvailability.AVAILABLE : EnumSmartAvailability.UNAVAILABLE;
        }

        private Companion() {
        }
    }

    public static final EnumSmartAvailability fromCount(int i11, int i12) {
        return INSTANCE.a(i11, i12);
    }

    public final boolean isAvailable() {
        return this != UNAVAILABLE;
    }
}
