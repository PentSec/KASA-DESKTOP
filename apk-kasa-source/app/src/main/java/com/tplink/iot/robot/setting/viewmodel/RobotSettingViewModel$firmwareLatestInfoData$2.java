package com.tplink.iot.robot.setting.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotSettingViewModel$firmwareLatestInfoData$2 extends Lambda implements yf0.a<LiveData<ThingFirmware>> {
    final /* synthetic */ RobotSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotSettingViewModel$firmwareLatestInfoData$2(RobotSettingViewModel robotSettingViewModel) {
        super(0);
        this.this$0 = robotSettingViewModel;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<ThingFirmware> invoke() {
        return Transformations.map(this.this$0.w0().getFirmwareLatestInfoData(), new Function() { // from class: com.tplink.iot.robot.setting.viewmodel.p4
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotSettingViewModel$firmwareLatestInfoData$2.b((ThingFirmware) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThingFirmware b(ThingFirmware thingFirmware) {
        return thingFirmware;
    }
}
