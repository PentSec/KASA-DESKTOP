package com.tplink.iot.viewmodel.lab;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import s7.b;
import yf0.l;

/* JADX INFO: compiled from: LabViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/viewmodel/lab/LabViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "getTpIoTClientManager", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tpIoTClientManager", "Landroidx/lifecycle/MediatorLiveData;", "", "b", "Landroidx/lifecycle/MediatorLiveData;", "q", "()Landroidx/lifecycle/MediatorLiveData;", "hasKasaDevice", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LabViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tpIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> hasKasaDevice;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabViewModel(Application application) {
        super(application);
        j.h(application, "application");
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.hasKasaDevice = mediatorLiveData;
        zp.a aVarG = u10.a.g();
        j.g(aVarG, "getCurrentAccountContext()");
        s7.a aVarA = b.a(aVarG, TPIoTClientManager.class);
        j.g(aVarA, "create(accountContext,\n …lientManager::class.java)");
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.tpIoTClientManager = tPIoTClientManager;
        MediatorLiveData<List<ALKasaDevice>> mediatorLiveDataD1 = tPIoTClientManager.D1();
        final l<List<ALKasaDevice>, pf0.j> lVar = new l<List<ALKasaDevice>, pf0.j>() { // from class: com.tplink.iot.viewmodel.lab.LabViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<ALKasaDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ALKasaDevice> list) {
                List<ALKasaDevice> list2 = list;
                LabViewModel.this.q().postValue(Boolean.valueOf(!(list2 == null || list2.isEmpty())));
            }
        };
        mediatorLiveData.addSource(mediatorLiveDataD1, new Observer() { // from class: com.tplink.iot.viewmodel.lab.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LabViewModel.p(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MediatorLiveData<Boolean> q() {
        return this.hasKasaDevice;
    }
}
