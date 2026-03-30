package cu;

import android.content.Context;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPromptStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: cu.f, reason: from toString */
/* JADX INFO: compiled from: RobotPromptInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\r\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcu/f;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "promptCode", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "promptInfo", "", "J", "()J", "promptId", "<init>", "(ILjava/lang/String;J)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotPromptInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int promptCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String promptInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long promptId;

    /* JADX INFO: renamed from: cu.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotPromptInfo.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcu/f$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPromptStatus;", "prompt", "Lcu/f;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotPromptInfo a(Context context, RobotPromptStatus prompt) {
            j.h(context, "context");
            j.h(prompt, "prompt");
            String strJ = RobotUtils.f48893a.j(context, prompt.getPromptCode());
            if (strJ != null) {
                return new RobotPromptInfo(prompt.getPromptCode(), strJ, prompt.getPromptId());
            }
            return null;
        }

        private Companion() {
        }
    }

    public RobotPromptInfo(int i11, String promptInfo, long j11) {
        j.h(promptInfo, "promptInfo");
        this.promptCode = i11;
        this.promptInfo = promptInfo;
        this.promptId = j11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getPromptCode() {
        return this.promptCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getPromptId() {
        return this.promptId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPromptInfo() {
        return this.promptInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotPromptInfo)) {
            return false;
        }
        RobotPromptInfo robotPromptInfo = (RobotPromptInfo) other;
        return this.promptCode == robotPromptInfo.promptCode && j.c(this.promptInfo, robotPromptInfo.promptInfo) && this.promptId == robotPromptInfo.promptId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.promptCode) * 31) + this.promptInfo.hashCode()) * 31) + Long.hashCode(this.promptId);
    }

    public String toString() {
        return "RobotPromptInfo(promptCode=" + this.promptCode + ", promptInfo=" + this.promptInfo + ", promptId=" + this.promptId + ')';
    }
}
