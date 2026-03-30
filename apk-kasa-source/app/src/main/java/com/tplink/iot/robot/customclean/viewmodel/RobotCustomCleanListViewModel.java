package com.tplink.iot.robot.customclean.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCustomCleanRepository;
import cu.RobotCustomCleanItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;

/* JADX INFO: compiled from: RobotCustomCleanListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b/\u00100J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\u000b\u001a\u00020\u0002R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u001c\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R'\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R)\u0010+\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00040\u00040'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010%¨\u00061"}, d2 = {"Lcom/tplink/iot/robot/customclean/viewmodel/RobotCustomCleanListViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "onCleared", "", "sort", "q", "", "Lcu/c;", "list", "z", "r", "Landroid/app/Application;", "a", "Landroid/app/Application;", "mApplication", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "b", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "t", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "kotlin.jvm.PlatformType", "c", "Lpf0/f;", "v", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCustomCleanRepository;", "mRobotCustomCleanRepository", "Lio/reactivex/disposables/a;", "d", "u", "()Lio/reactivex/disposables/a;", "mCompositeDisposable", "Landroidx/lifecycle/LiveData;", "e", "s", "()Landroidx/lifecycle/LiveData;", "customCleanConfigListLiveData", "Landroidx/lifecycle/MutableLiveData;", "f", "w", "()Landroidx/lifecycle/MutableLiveData;", "mSortCustomListLiveData", "g", "y", "sortCustomListLiveData", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanListViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application mApplication;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotCustomCleanRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCompositeDisposable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f customCleanConfigListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSortCustomListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f sortCustomListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotCustomCleanListViewModel(Application mApplication, TPRobotDeviceContext deviceContext) {
        super(mApplication);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mApplication = mApplication;
        this.deviceContext = deviceContext;
        this.mRobotCustomCleanRepository = kotlin.b.b(new yf0.a<RobotCustomCleanRepository>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel$mRobotCustomCleanRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotCustomCleanRepository invoke() {
                return (RobotCustomCleanRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getDeviceContext(), RobotCustomCleanRepository.class);
            }
        });
        this.mCompositeDisposable = kotlin.b.b(new yf0.a<io.reactivex.disposables.a>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel$mCompositeDisposable$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final io.reactivex.disposables.a invoke() {
                return new io.reactivex.disposables.a();
            }
        });
        this.customCleanConfigListLiveData = kotlin.b.b(new RobotCustomCleanListViewModel$customCleanConfigListLiveData$2(this));
        this.mSortCustomListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel$mSortCustomListLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(Boolean.FALSE);
            }
        });
        this.sortCustomListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel$sortCustomListLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.w();
            }
        });
    }

    private final io.reactivex.disposables.a u() {
        return (io.reactivex.disposables.a) this.mCompositeDisposable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotCustomCleanRepository v() {
        return (RobotCustomCleanRepository) this.mRobotCustomCleanRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> w() {
        return (MutableLiveData) this.mSortCustomListLiveData.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        u().dispose();
    }

    public final void q(boolean z11) {
        w().postValue(Boolean.valueOf(z11));
    }

    public final void r() {
        u().c(v().u2().L0());
    }

    public final LiveData<List<RobotCustomCleanItem>> s() {
        Object value = this.customCleanConfigListLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-customCleanConfigListLiveData>(...)");
        return (LiveData) value;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final TPRobotDeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public final LiveData<Boolean> y() {
        return (LiveData) this.sortCustomListLiveData.getValue();
    }

    public final void z(List<RobotCustomCleanItem> list) {
        kotlin.jvm.internal.j.h(list, "list");
        List<RobotCustomCleanItem> list2 = list;
        ArrayList arrayList = new ArrayList(s.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((RobotCustomCleanItem) it.next()).getRuleId());
        }
        v().B2(arrayList);
    }
}
