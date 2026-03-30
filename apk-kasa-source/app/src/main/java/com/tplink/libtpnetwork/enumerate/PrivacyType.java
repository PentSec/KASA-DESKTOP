package com.tplink.libtpnetwork.enumerate;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: PrivacyType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/PrivacyType;", "", "", "getPrivacyCode", "privacyCode", "I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "WEEKLY_REPORT", "DAILY_SUMMARY", "COMING_LATER", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum PrivacyType {
    WEEKLY_REPORT(0),
    DAILY_SUMMARY(1),
    COMING_LATER(100);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int privacyCode;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.PrivacyType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrivacyType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/PrivacyType$a;", "", "", "privacyCode", "Lcom/tplink/libtpnetwork/enumerate/PrivacyType;", "a", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final PrivacyType a(int privacyCode) {
            PrivacyType privacyType = PrivacyType.WEEKLY_REPORT;
            if (privacyCode == privacyType.privacyCode) {
                return privacyType;
            }
            PrivacyType privacyType2 = PrivacyType.DAILY_SUMMARY;
            if (privacyCode == privacyType2.privacyCode) {
                return privacyType2;
            }
            return null;
        }

        private Companion() {
        }
    }

    PrivacyType(int i11) {
        this.privacyCode = i11;
    }

    public final int getPrivacyCode() {
        return this.privacyCode;
    }
}
