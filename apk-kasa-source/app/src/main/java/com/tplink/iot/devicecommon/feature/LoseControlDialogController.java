package com.tplink.iot.devicecommon.feature;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet;
import com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoseControlDialogController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J.\u0010\u000e\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lkotlin/Function0;", "Lpf0/j;", "onRemoveClick", "Lcom/tplink/iot/view/home/dialog/HomeOfflineDeviceActionSheet$a;", "e", "Lcom/tplink/iot/kasahome/dialog/KasaHomeOfflineDeviceActionSheet$a;", "d", "f", "h", "", "a", "Z", "mIsDeviceOfflineDialogShown", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LoseControlDialogController {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mIsDeviceOfflineDialogShown;

    private final KasaHomeOfflineDeviceActionSheet.a d(final FragmentActivity fragmentActivity, final BaseALIoTDevice baseALIoTDevice, final yf0.a<pf0.j> aVar) {
        return new KasaHomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.devicecommon.feature.LoseControlDialogController$getKasaOfflineActionCallback$1
            @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet.a
            public void a() {
                String deviceId = baseALIoTDevice.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "device.deviceId");
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "activity.supportFragmentManager");
                final LoseControlDialogController loseControlDialogController = this;
                final BaseALIoTDevice baseALIoTDevice2 = baseALIoTDevice;
                final yf0.a<pf0.j> aVar2 = aVar;
                ss.d.b(deviceId, supportFragmentManager, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LoseControlDialogController$getKasaOfflineActionCallback$1$onRemoveClick$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        loseControlDialogController.f(baseALIoTDevice2);
                        yf0.a<pf0.j> aVar3 = aVar2;
                        if (aVar3 != null) {
                            aVar3.invoke();
                        }
                    }
                });
            }
        };
    }

    private final HomeOfflineDeviceActionSheet.a e(final FragmentActivity fragmentActivity, final BaseALIoTDevice baseALIoTDevice, final yf0.a<pf0.j> aVar) {
        return new HomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.devicecommon.feature.LoseControlDialogController$getOfflineActionCallback$1
            @Override // com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet.a
            public void a() {
                String deviceId = baseALIoTDevice.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "device.deviceId");
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "activity.supportFragmentManager");
                final LoseControlDialogController loseControlDialogController = this;
                final BaseALIoTDevice baseALIoTDevice2 = baseALIoTDevice;
                final yf0.a<pf0.j> aVar2 = aVar;
                com.tplink.iot.devicecommon.utils.c.b(deviceId, supportFragmentManager, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LoseControlDialogController$getOfflineActionCallback$1$onRemoveClick$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        loseControlDialogController.f(baseALIoTDevice2);
                        yf0.a<pf0.j> aVar3 = aVar2;
                        if (aVar3 != null) {
                            aVar3.invoke();
                        }
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.isCamera() || baseALIoTDevice.isCameraHub()) {
            ((CameraAPIRepository) s7.b.a(u10.a.g(), CameraAPIRepository.class)).n(baseALIoTDevice.getDeviceIdMD5());
        } else {
            ((HomeRepository) s7.b.a(u10.a.g(), HomeRepository.class)).p(kotlin.collections.q.d(baseALIoTDevice));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i(LoseControlDialogController loseControlDialogController, FragmentActivity fragmentActivity, BaseALIoTDevice baseALIoTDevice, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        loseControlDialogController.h(fragmentActivity, baseALIoTDevice, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(LoseControlDialogController this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsDeviceOfflineDialogShown = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(LoseControlDialogController this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mIsDeviceOfflineDialogShown = false;
    }

    public final void g(FragmentActivity fragmentActivity, BaseALIoTDevice baseALIoTDevice) {
        i(this, fragmentActivity, baseALIoTDevice, null, 4, null);
    }

    public final void h(FragmentActivity fragmentActivity, BaseALIoTDevice baseALIoTDevice, yf0.a<pf0.j> aVar) {
        if (fragmentActivity == null || baseALIoTDevice == null || this.mIsDeviceOfflineDialogShown) {
            return;
        }
        this.mIsDeviceOfflineDialogShown = true;
        if (com.tplink.libbaseui.base.core.m.i()) {
            com.tplink.iot.viewmodel.home.m.v(fragmentActivity, baseALIoTDevice.getDeviceId(), d(fragmentActivity, baseALIoTDevice, aVar), new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.devicecommon.feature.q
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LoseControlDialogController.j(this.f39116a, dialogInterface);
                }
            });
        } else {
            com.tplink.iot.viewmodel.home.m.l(fragmentActivity, baseALIoTDevice.getDeviceId(), e(fragmentActivity, baseALIoTDevice, aVar), new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.devicecommon.feature.r
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LoseControlDialogController.k(this.f39117a, dialogInterface);
                }
            });
        }
    }
}
