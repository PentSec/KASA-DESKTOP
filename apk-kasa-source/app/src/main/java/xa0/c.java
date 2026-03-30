package xa0;

import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanErrorInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotAreaData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapDataValue;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMapResolutionUnitType;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotPathInfo;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapDrawableBeanBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jà\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH&J(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H&J*\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u001b2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H&¨\u0006%"}, d2 = {"Lxa0/c;", "", "", "mapId", "", "mapWidth", "mapHeight", "mapResolution", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "mapResolutionUnit", "", "mapData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataValue;", "mapDataValueList", "realPathData", "", "realOriginPos", "realChargePos", "realVacPos", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "realAreaList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanErrorInfo;", "realErrPoints", "mapPathId", "", "needVerticalFlip", "needDisplayBarrier", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "oldDrawableBean", "c", "startPos", "Lcom/tplink/libtprobotmapcommon/model/d;", "b", "drawableBean", "pathPointList", "Lpf0/j;", "a", "libtprobotmapparse_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c {

    /* JADX INFO: compiled from: MapDrawableBeanBuilder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RobotMapDrawableBean a(c cVar, String str, int i11, int i12, int i13, RobotMapResolutionUnitType robotMapResolutionUnitType, byte[] bArr, RobotMapDataValue robotMapDataValue, byte[] bArr2, List list, List list2, List list3, List list4, List list5, String str2, boolean z11, boolean z12, RobotMapDrawableBean robotMapDrawableBean, int i14, Object obj) {
            if (obj == null) {
                return cVar.c((i14 & 1) != 0 ? null : str, i11, i12, i13, robotMapResolutionUnitType, (i14 & 32) != 0 ? null : bArr, (i14 & 64) != 0 ? null : robotMapDataValue, (i14 & 128) != 0 ? null : bArr2, (i14 & 256) != 0 ? null : list, (i14 & 512) != 0 ? null : list2, (i14 & 1024) != 0 ? null : list3, (i14 & 2048) != 0 ? null : list4, (i14 & 4096) != 0 ? null : list5, (i14 & 8192) != 0 ? null : str2, (i14 & 16384) != 0 ? false : z11, (32768 & i14) != 0 ? true : z12, (i14 & 65536) != 0 ? null : robotMapDrawableBean);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildMapDrawableBean");
        }
    }

    void a(RobotMapDrawableBean robotMapDrawableBean, List<RobotPathInfo> list, boolean z11);

    List<RobotPathInfo> b(int startPos, byte[] realPathData, boolean needVerticalFlip);

    RobotMapDrawableBean c(String mapId, int mapWidth, int mapHeight, int mapResolution, RobotMapResolutionUnitType mapResolutionUnit, byte[] mapData, RobotMapDataValue mapDataValueList, byte[] realPathData, List<Integer> realOriginPos, List<Integer> realChargePos, List<Integer> realVacPos, List<RobotAreaData> realAreaList, List<CleanErrorInfo> realErrPoints, String mapPathId, boolean needVerticalFlip, boolean needDisplayBarrier, RobotMapDrawableBean oldDrawableBean);
}
