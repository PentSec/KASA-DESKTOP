package com.tplink.iot.kasahome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import s7.b;
import yf0.l;

/* JADX INFO: compiled from: KasaDevicesClassifyViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002J\u0014\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasahome/viewmodel/KasaDevicesClassifyViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libtpnetwork/enumerate/EnumClassifyType;", "r", "types", "Lpf0/j;", "s", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "classifyRepo", "Landroidx/lifecycle/MediatorLiveData;", "b", "Landroidx/lifecycle/MediatorLiveData;", "classifyTypesLiveData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaDevicesClassifyViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FamilyManagerRepository classifyRepo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<EnumClassifyType>> classifyTypesLiveData;

    public KasaDevicesClassifyViewModel() {
        MediatorLiveData<List<EnumClassifyType>> mediatorLiveData = new MediatorLiveData<>();
        this.classifyTypesLiveData = mediatorLiveData;
        zp.a aVarG = u10.a.g();
        j.g(aVarG, "getCurrentAccountContext()");
        s7.a aVarA = b.a(aVarG, FamilyManagerRepository.class);
        j.g(aVarA, "create(\n            acco…ory::class.java\n        )");
        FamilyManagerRepository familyManagerRepository = (FamilyManagerRepository) aVarA;
        this.classifyRepo = familyManagerRepository;
        LiveData liveDataZ = familyManagerRepository.Z();
        final l<List<EnumClassifyType>, pf0.j> lVar = new l<List<EnumClassifyType>, pf0.j>() { // from class: com.tplink.iot.kasahome.viewmodel.KasaDevicesClassifyViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<EnumClassifyType> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<EnumClassifyType> list) {
                KasaDevicesClassifyViewModel.this.classifyTypesLiveData.postValue(list);
            }
        };
        mediatorLiveData.addSource(liveDataZ, new Observer() { // from class: com.tplink.iot.kasahome.viewmodel.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaDevicesClassifyViewModel.p(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<List<EnumClassifyType>> r() {
        return this.classifyTypesLiveData;
    }

    public final void s(List<? extends EnumClassifyType> types) {
        j.h(types, "types");
        this.classifyRepo.l1(types);
    }
}
