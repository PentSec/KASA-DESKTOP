package com.tplink.iot.mfa.login.view;

import com.tplink.cloud.bean.account.RegisterType;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: CodeMethod.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/mfa/login/view/CodeMethod;", "", "", "type", "I", "getType", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "PUSH", RegisterType.EMAIL, EventConstants.Device.NAME_UNKNOWN, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum CodeMethod {
    PUSH(1),
    EMAIL(2),
    UNKNOWN(0);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int type;

    /* JADX INFO: renamed from: com.tplink.iot.mfa.login.view.CodeMethod$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CodeMethod.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/mfa/login/view/CodeMethod$a;", "", "", "type", "Lcom/tplink/iot/mfa/login/view/CodeMethod;", "a", "(Ljava/lang/Integer;)Lcom/tplink/iot/mfa/login/view/CodeMethod;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CodeMethod a(Integer type) {
            for (CodeMethod codeMethod : CodeMethod.values()) {
                int type2 = codeMethod.getType();
                if (type != null && type2 == type.intValue()) {
                    return codeMethod;
                }
            }
            return CodeMethod.UNKNOWN;
        }

        private Companion() {
        }
    }

    CodeMethod(int i11) {
        this.type = i11;
    }

    public static final CodeMethod fromValue(Integer num) {
        return INSTANCE.a(num);
    }

    public final int getType() {
        return this.type;
    }
}
