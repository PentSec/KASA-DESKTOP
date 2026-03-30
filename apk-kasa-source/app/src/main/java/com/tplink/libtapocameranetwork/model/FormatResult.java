package com.tplink.libtapocameranetwork.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FormatResult;", "", "raw", "", "(Ljava/lang/String;ILjava/lang/String;)V", "WAITING", "SUCCESS", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum FormatResult {
    WAITING("waiting"),
    SUCCESS(FirebaseAnalytics.Param.SUCCESS);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String raw;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FormatResult$Companion;", "", "()V", "fromString", "Lcom/tplink/libtapocameranetwork/model/FormatResult;", "raw", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final FormatResult fromString(String raw) {
            j.h(raw, "raw");
            for (FormatResult formatResult : FormatResult.values()) {
                if (j.c(formatResult.raw, raw)) {
                    return formatResult;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    FormatResult(String str) {
        this.raw = str;
    }

    public static final FormatResult fromString(String str) {
        return INSTANCE.fromString(str);
    }
}
