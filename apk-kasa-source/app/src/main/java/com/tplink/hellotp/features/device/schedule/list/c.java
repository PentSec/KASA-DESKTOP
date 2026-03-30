package com.tplink.hellotp.features.device.schedule.list;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceScheduleListContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J \u0010\f\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\u0004H&J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH&J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H&J\u0014\u0010\u0014\u001a\u00020\u00042\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H&¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/c;", "Lcom/tplink/hellotp/ui/mvp/c;", "", "show", "Lpf0/j;", "Pd", "A7", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "scheduleList", "", "fwVersion", "r5", "ze", "position", "m6", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "t1", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "k0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.c {

    /* JADX INFO: compiled from: DeviceScheduleListContract.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(c cVar, List list, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayAllSchedules");
            }
            if ((i12 & 2) != 0) {
                i11 = 1;
            }
            cVar.r5(list, i11);
        }
    }

    void A7(boolean z11);

    void Pd(boolean z11);

    void k0(IOTResponse<?> iOTResponse);

    void m6(int i11);

    void r5(List<? extends Schedule> list, int i11);

    void t1(int i11, boolean z11);

    void ze();
}
