package com.tplink.iot.robot.tab;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotTabViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR)\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotTabViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "a", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "getTPRobotDeviceContext", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "tPRobotDeviceContext", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tPIoTClientManager", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libtpnetwork/robotnetwork/bean/ALRobotDevice;", "c", "Lpf0/f;", "p", "()Landroidx/lifecycle/LiveData;", "deviceLiveData", "Landroid/app/Application;", "mApplication", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotTabViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext tPRobotDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tPIoTClientManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotTabViewModel(Application mApplication, TPRobotDeviceContext tPRobotDeviceContext) {
        super(mApplication);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(tPRobotDeviceContext, "tPRobotDeviceContext");
        this.tPRobotDeviceContext = tPRobotDeviceContext;
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n        TPAppClo…Manager::class.java\n    )");
        this.tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.deviceLiveData = kotlin.b.b(new RobotTabViewModel$deviceLiveData$2(this));
    }

    public final LiveData<List<ALRobotDevice>> p() {
        return (LiveData) this.deviceLiveData.getValue();
    }
}
