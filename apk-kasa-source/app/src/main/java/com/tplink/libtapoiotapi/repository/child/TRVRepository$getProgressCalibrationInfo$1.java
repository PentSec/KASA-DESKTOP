package com.tplink.libtapoiotapi.repository.child;

import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.sub.result.SubDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/ProgressCalibrationInfoResult;", "progressCalibrationInfo", "Lze0/t;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/ProgressCalibrationInfoResult;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TRVRepository$getProgressCalibrationInfo$1 extends Lambda implements yf0.l<ProgressCalibrationInfoResult, ze0.t<? extends ProgressCalibrationInfoResult>> {
    final /* synthetic */ TRVRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TRVRepository$getProgressCalibrationInfo$1(TRVRepository tRVRepository) {
        super(1);
        this.this$0 = tRVRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProgressCalibrationInfoResult b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ProgressCalibrationInfoResult) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends ProgressCalibrationInfoResult> invoke(final ProgressCalibrationInfoResult progressCalibrationInfo) {
        kotlin.jvm.internal.j.h(progressCalibrationInfo, "progressCalibrationInfo");
        if (progressCalibrationInfo.getStatus() != 0) {
            return ze0.q.h0(progressCalibrationInfo);
        }
        ze0.q<? extends DeviceRunningInfoResult> deviceRunningInfo = this.this$0.getDeviceRunningInfo();
        final yf0.l<DeviceRunningInfoResult, ProgressCalibrationInfoResult> lVar = new yf0.l<DeviceRunningInfoResult, ProgressCalibrationInfoResult>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getProgressCalibrationInfo$1.1
            {
                super(1);
            }

            @Override // yf0.l
            public final ProgressCalibrationInfoResult invoke(DeviceRunningInfoResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                int status = progressCalibrationInfo.getStatus();
                if (it instanceof SubDeviceRunningInfoResult) {
                    List<EnumTRVState> trvStates = ((SubDeviceRunningInfoResult) it).getTrvStates();
                    boolean z11 = false;
                    if (trvStates != null && trvStates.contains(EnumTRVState.DEVICE_ERROR)) {
                        z11 = true;
                    }
                    if (z11) {
                        status = -1;
                    }
                }
                return new ProgressCalibrationInfoResult(status);
            }
        };
        return deviceRunningInfo.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.oa
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository$getProgressCalibrationInfo$1.b(lVar, obj);
            }
        }).t0(progressCalibrationInfo);
    }
}
