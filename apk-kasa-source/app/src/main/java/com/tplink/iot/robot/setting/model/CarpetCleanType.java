package com.tplink.iot.robot.setting.model;

import com.google.firebase.messaging.Constants;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataEnum.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/setting/model/CarpetCleanType;", "", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "BOOST", "NORMAL", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum CarpetCleanType {
    BOOST { // from class: com.tplink.iot.robot.setting.model.CarpetCleanType.BOOST
        @Override // com.tplink.iot.robot.setting.model.CarpetCleanType
        public String getExplain() {
            String strB = q.b(R.string.robot_carpet_cleaning_boost_explain);
            j.g(strB, "getString(R.string.robot…t_cleaning_boost_explain)");
            return strB;
        }

        @Override // com.tplink.iot.robot.setting.model.CarpetCleanType
        public String getLabel() {
            String strB = q.b(R.string.robot_carpet_cleaning_boost);
            j.g(strB, "getString(R.string.robot_carpet_cleaning_boost)");
            return strB;
        }
    },
    NORMAL { // from class: com.tplink.iot.robot.setting.model.CarpetCleanType.NORMAL
        @Override // com.tplink.iot.robot.setting.model.CarpetCleanType
        public String getExplain() {
            String strB = q.b(R.string.robot_carpet_cleaning_normal_explain);
            j.g(strB, "getString(R.string.robot…_cleaning_normal_explain)");
            return strB;
        }

        @Override // com.tplink.iot.robot.setting.model.CarpetCleanType
        public String getLabel() {
            String strB = q.b(R.string.common_standard);
            j.g(strB, "getString(R.string.common_standard)");
            return strB;
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.model.CarpetCleanType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DataEnum.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/robot/setting/model/CarpetCleanType$a;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "Lcom/tplink/iot/robot/setting/model/CarpetCleanType;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final CarpetCleanType a(String label) {
            j.h(label, "label");
            return j.c(label, q.b(R.string.robot_carpet_cleaning_boost)) ? CarpetCleanType.BOOST : CarpetCleanType.NORMAL;
        }

        private Companion() {
        }
    }

    /* synthetic */ CarpetCleanType(String str, f fVar) {
        this(str);
    }

    public abstract /* synthetic */ String getExplain();

    public abstract /* synthetic */ String getLabel();

    public final String getValue() {
        return this.value;
    }

    CarpetCleanType(String str) {
        this.value = str;
    }
}
