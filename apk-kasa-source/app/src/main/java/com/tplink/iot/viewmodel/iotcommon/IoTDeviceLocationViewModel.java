package com.tplink.iot.viewmodel.iotcommon;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class IoTDeviceLocationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FamilyManagerRepository f58607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<BaseALIoTDevice> f58608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<n<RoomBean>> f58610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPBaseDeviceContext f58611f;

    class a implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPBaseDeviceContext f58612a;

        a(TPBaseDeviceContext tPBaseDeviceContext) {
            this.f58612a = tPBaseDeviceContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            IoTDeviceLocationViewModel.this.f58608c.postValue(IoTDeviceLocationViewModel.this.v(this.f58612a.getDeviceIdMD5(), list));
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15009) {
                IoTDeviceLocationViewModel.this.f58610e.postValue(new n(15009, null));
            } else {
                IoTDeviceLocationViewModel.this.f58610e.postValue(new n(1, null));
            }
        }
    }

    class c implements df0.g<RoomBean> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(RoomBean roomBean) throws Exception {
            IoTDeviceLocationViewModel.this.f58610e.postValue(new n(0, roomBean));
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            IoTDeviceLocationViewModel.this.f58609d.postValue(Boolean.FALSE);
        }
    }

    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            IoTDeviceLocationViewModel.this.f58609d.postValue(Boolean.TRUE);
        }
    }

    class f implements df0.g<Throwable> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            IoTDeviceLocationViewModel.this.f58609d.postValue(Boolean.FALSE);
        }
    }

    class g implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f58620b;

        g(String str, String str2) {
            this.f58619a = str;
            this.f58620b = str2;
        }

        @Override // df0.a
        public void run() throws Exception {
            IoTDeviceLocationViewModel.this.f58607b.r1(Collections.singletonList(IoTDeviceLocationViewModel.this.f58611f.getDeviceId()), this.f58619a, this.f58620b);
            IoTDeviceLocationViewModel.this.f58609d.postValue(Boolean.TRUE);
        }
    }

    class h implements df0.g<Throwable> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            IoTDeviceLocationViewModel.this.f58609d.postValue(Boolean.FALSE);
        }
    }

    class i implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f58623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f58624b;

        i(String str, String str2) {
            this.f58623a = str;
            this.f58624b = str2;
        }

        @Override // df0.a
        public void run() throws Exception {
            IoTDeviceLocationViewModel.this.f58607b.r1(Collections.singletonList(IoTDeviceLocationViewModel.this.f58611f.getDeviceId()), this.f58623a, this.f58624b);
            IoTDeviceLocationViewModel.this.f58609d.postValue(Boolean.TRUE);
        }
    }

    public IoTDeviceLocationViewModel(@NonNull Application application, TPBaseDeviceContext tPBaseDeviceContext) {
        super(application);
        this.f58608c = new MediatorLiveData<>();
        this.f58609d = new SingleLiveEvent<>();
        this.f58610e = new MediatorLiveData<>();
        this.f58611f = tPBaseDeviceContext;
        this.f58606a = (TPIoTClientManager) s7.b.a(tPBaseDeviceContext.getAccountContext(), TPIoTClientManager.class);
        this.f58607b = (FamilyManagerRepository) s7.b.a(tPBaseDeviceContext.getAccountContext(), FamilyManagerRepository.class);
        this.f58608c.addSource(this.f58606a.Q0(), new a(tPBaseDeviceContext));
    }

    private void E(String str, String str2) {
        String id2 = this.f58606a.i1() != null ? this.f58606a.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            this.f58609d.postValue(Boolean.FALSE);
            return;
        }
        String strA = A(str2);
        PowerStripRepository powerStripRepository = (PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ac0.a.h(str), PowerStripRepository.class);
        ArrayList arrayList = new ArrayList();
        List<BaseALIoTDevice> value = powerStripRepository.G1().getValue();
        if (value != null && !value.isEmpty()) {
            Iterator<BaseALIoTDevice> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
        }
        this.f58607b.Q(arrayList, id2, strA, str2, TextUtils.isEmpty(strA), false).l(new g(id2, strA)).m(new f()).C();
    }

    private void F(String str, String str2) {
        String id2 = this.f58606a.i1() != null ? this.f58606a.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            this.f58609d.postValue(Boolean.FALSE);
            return;
        }
        String strA = A(str2);
        SwitchStripRepository switchStripRepository = (SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ac0.a.h(str), SwitchStripRepository.class);
        ArrayList arrayList = new ArrayList();
        List<BaseALIoTDevice> value = switchStripRepository.O1().getValue();
        if (value != null && !value.isEmpty()) {
            Iterator<BaseALIoTDevice> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
        }
        this.f58607b.Q(arrayList, id2, strA, str2, TextUtils.isEmpty(strA), false).l(new i(id2, strA)).m(new h()).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseALIoTDevice v(String str, List<BaseALIoTDevice> list) {
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.getDeviceIdMD5().equals(str)) {
                    return baseALIoTDevice;
                }
            }
        }
        return null;
    }

    public String A(String str) {
        List<RoomInfo> listY = y();
        if (listY == null || listY.isEmpty()) {
            return null;
        }
        for (RoomInfo roomInfo : listY) {
            if (TextUtils.equals(roomInfo.getName(), str)) {
                return roomInfo.getId();
            }
        }
        return null;
    }

    public LiveData<Boolean> B() {
        return this.f58609d;
    }

    public boolean C() {
        TPBaseDeviceContext tPBaseDeviceContext = this.f58611f;
        return (tPBaseDeviceContext == null || tPBaseDeviceContext.getIoTDevice() == null || (!this.f58611f.getIoTDevice().isTapoProtocolSwitch() && !this.f58611f.getIoTDevice().isTapoPowerStrip() && !this.f58611f.getIoTDevice().isTapoSensor())) ? false : true;
    }

    public void D(String str, String str2) {
        if (z.l(this.f58611f.getIoTDevice())) {
            E(str, str2);
            return;
        }
        if (qs.a.f87274a.h(this.f58611f.getDeviceId())) {
            F(str, str2);
            return;
        }
        String id2 = this.f58606a.i1() != null ? this.f58606a.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            this.f58609d.postValue(Boolean.FALSE);
        } else {
            String strA = A(str2);
            this.f58607b.j1(str, id2, strA, str2, TextUtils.isEmpty(strA), false).l(new e()).m(new d()).C();
        }
    }

    public void u(String str) {
        String id2 = this.f58606a.i1() != null ? this.f58606a.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) {
            this.f58610e.postValue(new n<>(1, null));
        }
        this.f58607b.z1(id2, null, str, true).G(new c()).E(new b()).L0();
    }

    public LiveData<n<RoomBean>> w() {
        return this.f58610e;
    }

    public List<RoomInfo> y() {
        if (this.f58606a.i1() != null) {
            return this.f58606a.i1().getRooms();
        }
        return null;
    }

    public String z() {
        if (this.f58611f.getIoTDevice() != null) {
            return this.f58611f.getIoTDevice().getRoomId();
        }
        return null;
    }
}
