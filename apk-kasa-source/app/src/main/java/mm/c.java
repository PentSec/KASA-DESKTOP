package mm;

import com.tplink.hellotp.features.smartactions.SmartActionType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import nm.d;
import nm.e;

/* JADX INFO: compiled from: SmartActionsRuleSchemaResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lmm/c;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: mm.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartActionsRuleSchemaResolver.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lmm/c$a;", "", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "smartActionType", "Llm/a;", "ruleBuilder", "Lmm/b;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: mm.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmartActionsRuleSchemaResolver.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0611a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f82996a;

            static {
                int[] iArr = new int[SmartActionType.values().length];
                try {
                    iArr[SmartActionType.MOTION_SENSING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SmartActionType.SCHEDULE_SCENE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SmartActionType.AUTO_OFF_TIMER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SmartActionType.CONTROL_WITH_SWITCH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f82996a = iArr;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final b a(SmartActionType smartActionType, lm.a ruleBuilder) {
            j.h(smartActionType, "smartActionType");
            j.h(ruleBuilder, "ruleBuilder");
            int i11 = C0611a.f82996a[smartActionType.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new e(ruleBuilder) : new nm.b(ruleBuilder) : new nm.a(ruleBuilder) : new d(ruleBuilder) : new nm.c(ruleBuilder);
        }

        private Companion() {
        }
    }
}
