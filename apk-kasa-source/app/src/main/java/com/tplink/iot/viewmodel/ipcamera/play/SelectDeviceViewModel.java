package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SelectDeviceViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<a> f59372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ALCameraDevice> f59373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f59374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, MutableLiveData<x40.f<String>>> f59375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Integer> f59376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<String> f59377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f59378g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f59379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f59380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f59381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f59382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f59383e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f59384f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ObservableBoolean f59385g;

        a(boolean z11, boolean z12, boolean z13, String str, String str2, String str3) {
            ObservableBoolean observableBoolean = new ObservableBoolean();
            this.f59385g = observableBoolean;
            this.f59381c = z11;
            this.f59379a = z12;
            this.f59380b = z13;
            this.f59382d = str == null ? "" : str;
            this.f59383e = str2;
            this.f59384f = str3;
            observableBoolean.set(z12 || z11);
        }
    }

    public SelectDeviceViewModel(@NonNull Application application) {
        super(application);
        this.f59372a = new ArrayList<>();
        this.f59373b = new ArrayList();
        this.f59375d = new HashMap();
        this.f59376e = new MutableLiveData<>();
    }

    private String B(String str) {
        return str == null ? "" : vv.d.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int F(ALCameraDevice aLCameraDevice, ALCameraDevice aLCameraDevice2) {
        return aLCameraDevice.getDeviceAlias().compareTo(aLCameraDevice2.getDeviceAlias());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(ALCameraDevice aLCameraDevice, com.tplink.libtpmediaother.database.model.c cVar) {
        cVar.q(aLCameraDevice.getDeviceAlias());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(String str, String str2, com.tplink.libtpmediaother.database.model.c cVar) {
        this.f59372a.add(new a(str.equals(str2), true, true, B(cVar.j()), cVar.b(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(String str, com.tplink.libtpmediaother.database.model.c cVar) {
        this.f59372a.add(new a(false, false, false, B(cVar.j()), cVar.b(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(a aVar, com.tplink.libtpmediaother.database.model.c cVar) {
        aVar.f59382d = B(cVar.j());
    }

    public ArrayList<a> A() {
        return this.f59372a;
    }

    public ArrayList<String> C() {
        return this.f59378g;
    }

    public MutableLiveData<Integer> D() {
        return this.f59376e;
    }

    public void E(ArrayList<String> arrayList, final String str) {
        this.f59377f = new ArrayList<>();
        this.f59378g = new ArrayList<>();
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        if (tPIoTClientManager.a1().getValue() != null) {
            this.f59373b.addAll(tPIoTClientManager.a1().getValue());
        }
        Collections.sort(this.f59373b, new Comparator() { // from class: com.tplink.iot.viewmodel.ipcamera.play.e5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SelectDeviceViewModel.F((ALCameraDevice) obj, (ALCameraDevice) obj2);
            }
        });
        this.f59374c = arrayList;
        if (arrayList == null) {
            this.f59376e.setValue(0);
        } else {
            this.f59376e.setValue(Integer.valueOf(arrayList.size()));
        }
        this.f59375d.clear();
        if (arrayList != null) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                this.f59375d.put(it.next(), new MediatorLiveData());
            }
        }
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (final ALCameraDevice aLCameraDevice : this.f59373b) {
            String deviceIdMD5 = aLCameraDevice.getDeviceIdMD5();
            arrayList2.add(deviceIdMD5);
            z70.o.F(deviceIdMD5, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f5
                @Override // h80.b
                public final void a(Object obj) {
                    SelectDeviceViewModel.G(aLCameraDevice, (com.tplink.libtpmediaother.database.model.c) obj);
                }
            });
            if (!g80.d.h(deviceIdMD5)) {
                arrayList3.add(deviceIdMD5);
            }
        }
        if (arrayList != null) {
            for (final String str2 : arrayList) {
                z70.o.p(str2, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g5
                    @Override // h80.b
                    public final void a(Object obj) {
                        this.f59527a.H(str2, str, (com.tplink.libtpmediaother.database.model.c) obj);
                    }
                });
            }
        }
        for (final String str3 : arrayList2) {
            if (arrayList == null || !arrayList.contains(str3)) {
                if (!arrayList3.contains(str3)) {
                    z70.o.p(str3, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h5
                        @Override // h80.b
                        public final void a(Object obj) {
                            this.f59537a.I(str3, (com.tplink.libtpmediaother.database.model.c) obj);
                        }
                    });
                }
            }
        }
    }

    public int K(String str) {
        Iterator<a> it = this.f59372a.iterator();
        int i11 = -1;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            final a next = it.next();
            i11++;
            if (next.f59384f.equalsIgnoreCase(str)) {
                z70.o.p(str, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i5
                    @Override // h80.b
                    public final void a(Object obj) {
                        this.f59546a.J(next, (com.tplink.libtpmediaother.database.model.c) obj);
                    }
                });
                break;
            }
        }
        return i11;
    }

    public void t(int i11) {
        u(this.f59372a.get(i11));
    }

    public void u(a aVar) {
        boolean z11 = !aVar.f59385g.get();
        aVar.f59385g.set(z11);
        MutableLiveData<Integer> mutableLiveData = this.f59376e;
        mutableLiveData.setValue(Integer.valueOf(((Integer) g80.i.f(mutableLiveData, 0)).intValue() + (z11 ? 1 : -1)));
        String str = aVar.f59384f;
        List<String> list = this.f59374c;
        boolean zContains = list != null ? list.contains(str) : false;
        if (!z11 && zContains) {
            this.f59378g.add(str);
        } else if (z11 && !zContains) {
            this.f59377f.add(str);
        }
        if (z11 || !this.f59377f.contains(str)) {
            return;
        }
        this.f59377f.remove(str);
    }

    public Intent v() {
        Intent intent = new Intent();
        intent.putExtra("incremental_mac_list", this.f59377f);
        intent.putExtra("reduced_mac_list", this.f59378g);
        return intent;
    }

    public void w(Intent intent) {
        E(intent.getStringArrayListExtra("added_mac_list"), intent.getStringExtra("persisted_mac"));
    }

    public String y(int i11) {
        return getApplication().getString(R.string.common_ok) + " (" + i11 + "/32)";
    }

    public ArrayList<String> z() {
        return this.f59377f;
    }
}
