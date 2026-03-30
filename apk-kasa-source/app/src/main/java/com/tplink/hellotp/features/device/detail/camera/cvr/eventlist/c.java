package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CVREventListComponentContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&J\u0016\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/c;", "Lcom/tplink/hellotp/ui/mvp/c;", "", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "viewModels", "Lpf0/j;", "c2", "Lr8/b;", StreamControlType.RESPONSE, "T0", "", "string", "a", "Y3", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.c {
    void T0(r8.b bVar);

    void Y3(List<CVREventItemViewModel> list);

    void a(String str);

    void c2(List<CVREventItemViewModel> list);
}
