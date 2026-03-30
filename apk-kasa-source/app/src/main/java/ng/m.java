package ng;

import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DoNotDisturbScheduleListContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0016\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u000e\u001a\u00020\u0002H&J\b\u0010\u000f\u001a\u00020\u0002H&¨\u0006\u0010"}, d2 = {"Lng/m;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lpf0/j;", "t", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Q7", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "scheduleList", "i4", "", "position", "t1", "T8", "Ab", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface m extends com.tplink.hellotp.ui.mvp.c {
    void Ab();

    void Q7(boolean z11);

    void T8();

    void i4(List<? extends Schedule> list);

    void t();

    void t1(int i11, boolean z11);
}
