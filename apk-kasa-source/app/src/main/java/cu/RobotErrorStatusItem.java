package cu;

import com.tplink.iot.robot.detail.model.RobotErrorInfo;
import com.tplink.iot.robot.utils.RobotUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: cu.d, reason: from toString */
/* JADX INFO: compiled from: RobotErrorStatusItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcu/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "errorName", "", "b", "J", "getErrorId", "()J", "errorId", "c", "Z", "()Z", "hasFaq", "<init>", "(Ljava/lang/String;JZ)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotErrorStatusItem {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long errorId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasFaq;

    /* JADX INFO: renamed from: cu.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotErrorStatusItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcu/d$a;", "", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "error", "Lcu/d;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotErrorStatusItem a(RobotErrorInfo error) {
            j.h(error, "error");
            return new RobotErrorStatusItem(error.getErrorInfoText(), error.getErrorId(), RobotUtils.f48893a.h(error.getErrorCode()) != null);
        }

        private Companion() {
        }
    }

    public RobotErrorStatusItem(String errorName, long j11, boolean z11) {
        j.h(errorName, "errorName");
        this.errorName = errorName;
        this.errorId = j11;
        this.hasFaq = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorName() {
        return this.errorName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHasFaq() {
        return this.hasFaq;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotErrorStatusItem)) {
            return false;
        }
        RobotErrorStatusItem robotErrorStatusItem = (RobotErrorStatusItem) other;
        return j.c(this.errorName, robotErrorStatusItem.errorName) && this.errorId == robotErrorStatusItem.errorId && this.hasFaq == robotErrorStatusItem.hasFaq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.errorName.hashCode() * 31) + Long.hashCode(this.errorId)) * 31;
        boolean z11 = this.hasFaq;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "RobotErrorStatusItem(errorName=" + this.errorName + ", errorId=" + this.errorId + ", hasFaq=" + this.hasFaq + ')';
    }
}
