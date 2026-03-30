package r9;

import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;

/* JADX INFO: compiled from: AbstractActivitySearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<VM extends e> implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c<VM> {
    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public int getErrorCode() {
        return FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL;
    }
}
