package com.tplink.hellotp.features.smartactions;

import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "", "Lcom/tplink/hellotp/features/rules/RouterRuleType;", "toRouterRuleType", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "MOTION_SENSING", "CONTROL_WITH_SWITCH", "SCHEDULE_SCENE", "AUTO_OFF_TIMER", EventConstants.Device.NAME_UNKNOWN, "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum SmartActionType {
    MOTION_SENSING("motion_sensing"),
    CONTROL_WITH_SWITCH("control_with_switch"),
    SCHEDULE_SCENE("schedule_scene"),
    AUTO_OFF_TIMER("auto_off_timer"),
    UNKNOWN("unknown");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.smartactions.SmartActionType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartActionType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/SmartActionType$a;", "", "Lcom/tplink/hellotp/features/rules/RouterRuleType;", "routerRuleType", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "b", "", "value", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.smartactions.SmartActionType$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmartActionType.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0349a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21122a;

            static {
                int[] iArr = new int[RouterRuleType.values().length];
                try {
                    iArr[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RouterRuleType.CONTROL_WITH_SWITCH_RULE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RouterRuleType.SCENE_RULE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[RouterRuleType.TIMER_RULE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f21122a = iArr;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SmartActionType a(String value) {
            for (SmartActionType smartActionType : SmartActionType.values()) {
                if (j.c(smartActionType.getValue(), value)) {
                    return smartActionType;
                }
            }
            return SmartActionType.UNKNOWN;
        }

        public final SmartActionType b(RouterRuleType routerRuleType) {
            j.h(routerRuleType, "routerRuleType");
            int i11 = C0349a.f21122a[routerRuleType.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? SmartActionType.UNKNOWN : SmartActionType.AUTO_OFF_TIMER : SmartActionType.SCHEDULE_SCENE : SmartActionType.CONTROL_WITH_SWITCH : SmartActionType.MOTION_SENSING;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartActionType.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21123a;

        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[SmartActionType.MOTION_SENSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartActionType.CONTROL_WITH_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartActionType.SCHEDULE_SCENE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SmartActionType.AUTO_OFF_TIMER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21123a = iArr;
        }
    }

    SmartActionType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    public final RouterRuleType toRouterRuleType() {
        int i11 = b.f21123a[ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? RouterRuleType.UNKNOWN_RULE : RouterRuleType.TIMER_RULE : RouterRuleType.SCENE_RULE : RouterRuleType.CONTROL_WITH_SWITCH_RULE : RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE;
    }
}
