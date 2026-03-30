package qc;

import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import oc.SmartModeViewModel;

/* JADX INFO: compiled from: SmartModeListContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH&J\b\u0010\u000f\u001a\u00020\u0005H&¨\u0006\u0010"}, d2 = {"Lqc/c;", "Lcom/tplink/hellotp/ui/mvp/c;", "", "Loc/d;", "smartModeViewModelList", "Lpf0/j;", "O6", "", "position", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "fg", "i", "deleteSuccess", "Q0", "a1", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.c {
    void O6(List<SmartModeViewModel> list);

    void Q0(boolean z11);

    void a1();

    void fg(int i11, boolean z11);

    void i();
}
