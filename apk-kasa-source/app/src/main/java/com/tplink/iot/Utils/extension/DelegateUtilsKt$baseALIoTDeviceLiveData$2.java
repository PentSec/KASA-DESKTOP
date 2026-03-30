package com.tplink.iot.Utils.extension;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DelegateUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0001J%\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0096\u0002R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/tplink/iot/Utils/extension/DelegateUtilsKt$baseALIoTDeviceLiveData$2", "Lbg0/d;", "", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "thisRef", "Lfg0/j;", "property", "e", "Landroidx/lifecycle/MediatorLiveData;", "a", "Landroidx/lifecycle/MediatorLiveData;", "mBaseALIoTDeviceLiveData", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DelegateUtilsKt$baseALIoTDeviceLiveData$2 implements bg0.d<Object, LiveData<BaseALIoTDevice>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<BaseALIoTDevice> mBaseALIoTDeviceLiveData;

    DelegateUtilsKt$baseALIoTDeviceLiveData$2(final TPBaseDeviceContext<?> tPBaseDeviceContext) {
        MediatorLiveData<BaseALIoTDevice> mediatorLiveData = new MediatorLiveData<>();
        this.mBaseALIoTDeviceLiveData = mediatorLiveData;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataO1 = ((TPIoTClientManager) s7.b.a(tPBaseDeviceContext.getAccountContext(), TPIoTClientManager.class)).o1();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.Utils.extension.DelegateUtilsKt$baseALIoTDeviceLiveData$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                Object next;
                if (list != null) {
                    TPBaseDeviceContext<?> tPBaseDeviceContext2 = tPBaseDeviceContext;
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (kotlin.jvm.internal.j.c(((BaseALIoTDevice) next).getDeviceIdMD5(), tPBaseDeviceContext2.getDeviceIdMD5())) {
                                break;
                            }
                        }
                    }
                    BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) next;
                    if (baseALIoTDevice != null) {
                        this.mBaseALIoTDeviceLiveData.postValue(baseALIoTDevice);
                    }
                }
            }
        };
        mediatorLiveData.addSource(mutableLiveDataO1, new Observer() { // from class: com.tplink.iot.Utils.extension.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DelegateUtilsKt$baseALIoTDeviceLiveData$2.c(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // bg0.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LiveData<BaseALIoTDevice> getValue(Object thisRef, fg0.j<?> property) {
        kotlin.jvm.internal.j.h(thisRef, "thisRef");
        kotlin.jvm.internal.j.h(property, "property");
        return this.mBaseALIoTDeviceLiveData;
    }
}
