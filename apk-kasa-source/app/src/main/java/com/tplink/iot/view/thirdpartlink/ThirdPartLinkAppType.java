package com.tplink.iot.view.thirdpartlink;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: ThirdPartLinkType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "TAPO", "KASA", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum ThirdPartLinkAppType {
    TAPO(AppType.TAPO),
    KASA(AppType.KASA);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String value;

    /* JADX INFO: renamed from: com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThirdPartLinkType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType$a;", "", "", "value", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ThirdPartLinkAppType a(String value) {
            for (ThirdPartLinkAppType thirdPartLinkAppType : ThirdPartLinkAppType.values()) {
                if (t.r(thirdPartLinkAppType.getValue(), value, true)) {
                    return thirdPartLinkAppType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    ThirdPartLinkAppType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setValue(String str) {
        j.h(str, "<set-?>");
        this.value = str;
    }
}
