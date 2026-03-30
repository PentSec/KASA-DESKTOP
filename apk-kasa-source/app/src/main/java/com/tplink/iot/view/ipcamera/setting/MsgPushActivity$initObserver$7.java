package com.tplink.iot.view.ipcamera.setting;

import androidx.databinding.Observable;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushViewModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: MsgPushActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/setting/MsgPushActivity$initObserver$7", "Landroidx/databinding/Observable$OnPropertyChangedCallback;", "Landroidx/databinding/Observable;", "sender", "", "propertyId", "Lpf0/j;", "onPropertyChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MsgPushActivity$initObserver$7 extends Observable.OnPropertyChangedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MsgPushActivity f53515a;

    MsgPushActivity$initObserver$7(MsgPushActivity msgPushActivity) {
        this.f53515a = msgPushActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.databinding.Observable.OnPropertyChangedCallback
    public void onPropertyChanged(Observable observable, int i11) {
        ze0.q qVarO0 = ze0.q.h0(0).o0(bf0.a.a());
        final MsgPushActivity msgPushActivity = this.f53515a;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushActivity$initObserver$7$onPropertyChanged$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                MsgPushViewModel msgPushViewModel = msgPushActivity.viewModel;
                if (msgPushViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    msgPushViewModel = null;
                }
                msgPushActivity.Ih(msgPushViewModel.f60159e.get());
            }
        };
        qVarO0.G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.m8
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushActivity$initObserver$7.b(lVar, obj);
            }
        }).L0();
    }
}
