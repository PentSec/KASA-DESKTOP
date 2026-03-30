package cu;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: cu.c, reason: from toString */
/* JADX INFO: compiled from: RobotCustomCleanItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\bB+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcu/c;", "", "", "mapId", "ruleId", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "selected", "a", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setMapId", "(Ljava/lang/String;)V", "b", "e", "setRuleId", "d", "setName", "Z", "f", "()Z", "g", "(Z)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotCustomCleanItem {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String mapId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String ruleId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean selected;

    /* JADX INFO: renamed from: cu.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCustomCleanItem.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcu/c$a;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "info", "Lcu/c;", "a", "", "DEFAULT_ID_ADD_CUSTOM", "Ljava/lang/String;", "DEFAULT_ID_ROOM_CLEAN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotCustomCleanItem a(CustomCleanRuleInfo info) {
            String string;
            j.h(info, "info");
            Integer mapId = info.getMapId();
            if (mapId == null || (string = mapId.toString()) == null) {
                return null;
            }
            String strValueOf = String.valueOf(info.getId());
            String ruleName = info.getRuleName();
            if (ruleName == null) {
                ruleName = "";
            }
            return new RobotCustomCleanItem(string, strValueOf, ruleName, false, 8, null);
        }

        private Companion() {
        }
    }

    public RobotCustomCleanItem(String str, String ruleId, String name, boolean z11) {
        j.h(ruleId, "ruleId");
        j.h(name, "name");
        this.mapId = str;
        this.ruleId = ruleId;
        this.name = name;
        this.selected = z11;
    }

    public static /* synthetic */ RobotCustomCleanItem b(RobotCustomCleanItem robotCustomCleanItem, String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = robotCustomCleanItem.mapId;
        }
        if ((i11 & 2) != 0) {
            str2 = robotCustomCleanItem.ruleId;
        }
        if ((i11 & 4) != 0) {
            str3 = robotCustomCleanItem.name;
        }
        if ((i11 & 8) != 0) {
            z11 = robotCustomCleanItem.selected;
        }
        return robotCustomCleanItem.a(str, str2, str3, z11);
    }

    public final RobotCustomCleanItem a(String mapId, String ruleId, String name, boolean selected) {
        j.h(ruleId, "ruleId");
        j.h(name, "name");
        return new RobotCustomCleanItem(mapId, ruleId, name, selected);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRuleId() {
        return this.ruleId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCustomCleanItem)) {
            return false;
        }
        RobotCustomCleanItem robotCustomCleanItem = (RobotCustomCleanItem) other;
        return j.c(this.mapId, robotCustomCleanItem.mapId) && j.c(this.ruleId, robotCustomCleanItem.ruleId) && j.c(this.name, robotCustomCleanItem.name) && this.selected == robotCustomCleanItem.selected;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final void g(boolean z11) {
        this.selected = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        String str = this.mapId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.ruleId.hashCode()) * 31) + this.name.hashCode()) * 31;
        boolean z11 = this.selected;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "RobotCustomCleanItem(mapId=" + this.mapId + ", ruleId=" + this.ruleId + ", name=" + this.name + ", selected=" + this.selected + ')';
    }

    public /* synthetic */ RobotCustomCleanItem(String str, String str2, String str3, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
        this(str, str2, str3, (i11 & 8) != 0 ? false : z11);
    }
}
