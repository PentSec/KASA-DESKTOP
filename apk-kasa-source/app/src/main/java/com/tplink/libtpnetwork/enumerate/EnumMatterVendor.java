package com.tplink.libtpnetwork.enumerate;

import com.tplinkra.iot.events.EventConstants;
import eg0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: EnumMatterVendor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumMatterVendor;", "", "", "vendorId", "I", "getVendorId", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", EventConstants.Device.NAME_UNKNOWN, "GOOGLE_LLC", "APPLE_HOME", "APPLE_KEYCHAIN", "AMAZON_ALEXA", "AMAZON_PRIME_VIDEO", "SAMSUNG_SMARTTHINGS", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumMatterVendor {
    UNKNOWN(-1),
    GOOGLE_LLC(24582),
    APPLE_HOME(4937),
    APPLE_KEYCHAIN(4996),
    AMAZON_ALEXA(4631),
    AMAZON_PRIME_VIDEO(4993),
    SAMSUNG_SMARTTHINGS(4362);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, EnumMatterVendor> vendorIdToEnumVendorMap;
    private final int vendorId;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumMatterVendor$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumMatterVendor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumMatterVendor$a;", "", "", "vendorId", "Lcom/tplink/libtpnetwork/enumerate/EnumMatterVendor;", "a", "", "vendorIdToEnumVendorMap", "Ljava/util/Map;", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumMatterVendor a(int vendorId) {
            EnumMatterVendor enumMatterVendor = (EnumMatterVendor) EnumMatterVendor.vendorIdToEnumVendorMap.get(Integer.valueOf(vendorId));
            return enumMatterVendor == null ? EnumMatterVendor.UNKNOWN : enumMatterVendor;
        }

        private Companion() {
        }
    }

    static {
        EnumMatterVendor[] enumMatterVendorArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(h0.c(enumMatterVendorArrValues.length), 16));
        for (EnumMatterVendor enumMatterVendor : enumMatterVendorArrValues) {
            linkedHashMap.put(Integer.valueOf(enumMatterVendor.vendorId), enumMatterVendor);
        }
        vendorIdToEnumVendorMap = linkedHashMap;
    }

    EnumMatterVendor(int i11) {
        this.vendorId = i11;
    }

    public final int getVendorId() {
        return this.vendorId;
    }
}
