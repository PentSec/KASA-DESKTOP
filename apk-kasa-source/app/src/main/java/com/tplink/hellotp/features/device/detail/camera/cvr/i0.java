package com.tplink.hellotp.features.device.detail.camera.cvr;

import com.tplinkra.iot.events.EventConstants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraCVRContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0016\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/i0;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "recordInformation", "Lpf0/j;", "wg", "Ljava/util/Date;", "date", "k9", "", "Lcom/tplink/hellotp/ui/datepicker/b;", "viewModels", "mf", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRStatus;", "cvrStatus", "ig", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "b6", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface i0 extends com.tplink.hellotp.ui.mvp.c {
    void b6(boolean z11);

    void ig(CameraCVRStatus cameraCVRStatus);

    void k9(j0 j0Var, Date date);

    void mf(List<? extends com.tplink.hellotp.ui.datepicker.b> list);

    void wg(j0 j0Var);
}
