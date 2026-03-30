package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import android.util.Log;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotEmptyingSettingsViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotEmptyingSettingsViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "", DefaultStatesBean.KEY_STATE, "", RtspHeaders.Values.MODE, "Lpf0/j;", "o1", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Landroid/app/Application;", "application", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "p0", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotEmptyingSettingsViewModel extends RobotSettingViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotEmptyingSettingsViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(RobotEmptyingSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void o1(Boolean state, Integer mode) {
        ze0.q<Boolean> qVarV3 = w0().V3(state, mode);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotEmptyingSettingsViewModel$setAutoEmptying$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarA = qVarV3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.m
            @Override // df0.g
            public final void accept(Object obj) {
                RobotEmptyingSettingsViewModel.p1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.n
            @Override // df0.a
            public final void run() {
                RobotEmptyingSettingsViewModel.q1(this.f48579a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotEmptyingSettingsViewModel$setAutoEmptying$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.y0().setValue(0);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.o
            @Override // df0.g
            public final void accept(Object obj) {
                RobotEmptyingSettingsViewModel.r1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotEmptyingSettingsViewModel$setAutoEmptying$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Log.e("RobotEmptyingSettingsViewModel", "setAutoEmptying: ", it);
                RobotEmptyingSettingsViewModel robotEmptyingSettingsViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotEmptyingSettingsViewModel.R0(it);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.p
            @Override // df0.g
            public final void accept(Object obj) {
                RobotEmptyingSettingsViewModel.s1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setAutoEmptying(stat…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }
}
