package com.tplink.iot.robot.setting.model;

import com.google.firebase.messaging.Constants;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataEnum.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/setting/model/AutoEmptyingType;", "", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "LIGHT", "SMART", "BALANCED", "MAX", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum AutoEmptyingType {
    LIGHT { // from class: com.tplink.iot.robot.setting.model.AutoEmptyingType.LIGHT
        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getExplain() {
            String strB = q.b(R.string.robot_auto_empty_light_explain);
            j.g(strB, "getString(R.string.robot_auto_empty_light_explain)");
            return strB;
        }

        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getLabel() {
            String strB = q.b(R.string.robot_auto_empty_light);
            j.g(strB, "getString(R.string.robot_auto_empty_light)");
            return strB;
        }
    },
    SMART { // from class: com.tplink.iot.robot.setting.model.AutoEmptyingType.SMART
        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getExplain() {
            String strB = q.b(R.string.robot_auto_empty_smart_explain);
            j.g(strB, "getString(R.string.robot_auto_empty_smart_explain)");
            return strB;
        }

        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getLabel() {
            String strB = q.b(R.string.robot_auto_empty_smart);
            j.g(strB, "getString(R.string.robot_auto_empty_smart)");
            return strB;
        }
    },
    BALANCED { // from class: com.tplink.iot.robot.setting.model.AutoEmptyingType.BALANCED
        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getExplain() {
            String strB = q.b(R.string.robot_auto_empty_balanced_explain);
            j.g(strB, "getString(R.string.robot…o_empty_balanced_explain)");
            return strB;
        }

        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getLabel() {
            String strB = q.b(R.string.robot_auto_empty_balanced);
            j.g(strB, "getString(R.string.robot_auto_empty_balanced)");
            return strB;
        }
    },
    MAX { // from class: com.tplink.iot.robot.setting.model.AutoEmptyingType.MAX
        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getExplain() {
            String strB = q.b(R.string.robot_auto_empty_max_explain);
            j.g(strB, "getString(R.string.robot_auto_empty_max_explain)");
            return strB;
        }

        @Override // com.tplink.iot.robot.setting.model.AutoEmptyingType
        public String getLabel() {
            String strB = q.b(R.string.robot_auto_empty_max);
            j.g(strB, "getString(R.string.robot_auto_empty_max)");
            return strB;
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.model.AutoEmptyingType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/robot/setting/model/AutoEmptyingType$a;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "Lcom/tplink/iot/robot/setting/model/AutoEmptyingType;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final AutoEmptyingType a(String label) {
            j.h(label, "label");
            AutoEmptyingType autoEmptyingType = AutoEmptyingType.LIGHT;
            if (j.c(label, autoEmptyingType.getLabel())) {
                return autoEmptyingType;
            }
            AutoEmptyingType autoEmptyingType2 = AutoEmptyingType.SMART;
            if (j.c(label, autoEmptyingType2.getLabel())) {
                return autoEmptyingType2;
            }
            AutoEmptyingType autoEmptyingType3 = AutoEmptyingType.BALANCED;
            if (j.c(label, autoEmptyingType3.getLabel())) {
                return autoEmptyingType3;
            }
            AutoEmptyingType autoEmptyingType4 = AutoEmptyingType.MAX;
            return j.c(label, autoEmptyingType4.getLabel()) ? autoEmptyingType4 : autoEmptyingType3;
        }

        private Companion() {
        }
    }

    /* synthetic */ AutoEmptyingType(int i11, f fVar) {
        this(i11);
    }

    public abstract /* synthetic */ String getExplain();

    public abstract /* synthetic */ String getLabel();

    public final int getValue() {
        return this.value;
    }

    AutoEmptyingType(int i11) {
        this.value = i11;
    }
}
