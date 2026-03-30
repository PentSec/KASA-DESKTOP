package j9;

import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;

/* JADX INFO: compiled from: AbstractActivitySearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<VM extends com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c> implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b<VM> {
    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public int getErrorCode() {
        return FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL;
    }
}
