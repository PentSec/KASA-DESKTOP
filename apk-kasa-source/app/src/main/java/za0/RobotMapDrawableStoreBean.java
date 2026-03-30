package za0;

import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: za0.a, reason: from toString */
/* JADX INFO: compiled from: RobotMapDrawableStoreBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Lza0/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "a", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "()Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "mapHash", "<init>", "(Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;Ljava/lang/String;)V", "libtprobotmapstore_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotMapDrawableStoreBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final RobotMapDrawableBean drawableBean;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String mapHash;

    public RobotMapDrawableStoreBean(RobotMapDrawableBean drawableBean, String str) {
        j.h(drawableBean, "drawableBean");
        this.drawableBean = drawableBean;
        this.mapHash = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RobotMapDrawableBean getDrawableBean() {
        return this.drawableBean;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMapHash() {
        return this.mapHash;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapDrawableStoreBean)) {
            return false;
        }
        RobotMapDrawableStoreBean robotMapDrawableStoreBean = (RobotMapDrawableStoreBean) other;
        return j.c(this.drawableBean, robotMapDrawableStoreBean.drawableBean) && j.c(this.mapHash, robotMapDrawableStoreBean.mapHash);
    }

    public int hashCode() {
        int iHashCode = this.drawableBean.hashCode() * 31;
        String str = this.mapHash;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RobotMapDrawableStoreBean(drawableBean=" + this.drawableBean + ", mapHash=" + this.mapHash + ')';
    }
}
