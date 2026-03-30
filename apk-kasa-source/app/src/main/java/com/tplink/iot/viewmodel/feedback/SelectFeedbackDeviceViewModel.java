package com.tplink.iot.viewmodel.feedback;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.viewmodel.feedback.SelectFeedbackDeviceViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import s7.b;

/* JADX INFO: loaded from: classes5.dex */
public class SelectFeedbackDeviceViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f58196b;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            SelectFeedbackDeviceViewModel.this.f58196b.postValue(list);
        }
    }

    public SelectFeedbackDeviceViewModel(@NonNull Application application) {
        super(application);
        this.f58196b = new MediatorLiveData<>();
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class);
        this.f58195a = tPIoTClientManager;
        this.f58196b.addSource(tPIoTClientManager.Q0(), new a());
    }

    private void q(BaseALIoTDevice baseALIoTDevice, List<BaseALIoTDevice> list, EnumFeedbackCategory enumFeedbackCategory) {
        if (enumFeedbackCategory == EnumFeedbackCategory.LIGHT_STRIP) {
            if (baseALIoTDevice.isTapoLightStrip()) {
                list.add(baseALIoTDevice);
                return;
            }
            return;
        }
        if (enumFeedbackCategory == EnumFeedbackCategory.BULB) {
            if (!enumFeedbackCategory.getDeviceType().equals(baseALIoTDevice.getEnumDeviceType()) || baseALIoTDevice.isTapoLightStrip()) {
                return;
            }
            list.add(baseALIoTDevice);
            return;
        }
        if (enumFeedbackCategory == EnumFeedbackCategory.KASA_LIGHT_STRIP) {
            if (baseALIoTDevice.isKasaLightStrip()) {
                list.add(baseALIoTDevice);
            }
        } else if (enumFeedbackCategory == EnumFeedbackCategory.KASA_BULB && enumFeedbackCategory.getDeviceType().equals(baseALIoTDevice.getEnumDeviceType()) && !baseALIoTDevice.isKasaLightStrip()) {
            list.add(baseALIoTDevice);
        }
    }

    private void r(BaseALIoTDevice baseALIoTDevice, List<BaseALIoTDevice> list, EnumFeedbackCategory enumFeedbackCategory) {
        if (enumFeedbackCategory == EnumFeedbackCategory.CAMERA) {
            if (!enumFeedbackCategory.getDeviceType().equals(baseALIoTDevice.getEnumDeviceType()) || baseALIoTDevice.isDoorbell()) {
                return;
            }
            list.add(baseALIoTDevice);
            return;
        }
        if (enumFeedbackCategory == EnumFeedbackCategory.KASA_CAMERA && enumFeedbackCategory.getDeviceType().equals(baseALIoTDevice.getEnumDeviceType())) {
            list.add(baseALIoTDevice);
        }
    }

    private void s(BaseALIoTDevice baseALIoTDevice, List<BaseALIoTDevice> list) {
        if (baseALIoTDevice.isDoorbell()) {
            list.add(baseALIoTDevice);
        }
    }

    private void t(BaseALIoTDevice baseALIoTDevice, List<BaseALIoTDevice> list, EnumFeedbackCategory enumFeedbackCategory) {
        if (enumFeedbackCategory == EnumFeedbackCategory.PLUG) {
            if (baseALIoTDevice.isTapoProtocolPlug()) {
                list.add(baseALIoTDevice);
                return;
            }
            return;
        }
        if (enumFeedbackCategory == EnumFeedbackCategory.SWITCH) {
            if (baseALIoTDevice.isTapoProtocolSwitch()) {
                list.add(baseALIoTDevice);
                return;
            } else {
                if (a0.s(baseALIoTDevice)) {
                    list.add(baseALIoTDevice);
                    return;
                }
                return;
            }
        }
        if (enumFeedbackCategory == EnumFeedbackCategory.KASA_PLUG) {
            if (baseALIoTDevice.isKasaPlug() && DeviceType.getDeviceTypeFrom(((ALKasaDevice) baseALIoTDevice).getDeviceContext()) == DeviceType.SMART_PLUG) {
                list.add(baseALIoTDevice);
                return;
            }
            return;
        }
        if (enumFeedbackCategory == EnumFeedbackCategory.KASA_SWITCH && baseALIoTDevice.isKasaPlug() && DeviceType.getDeviceTypeFrom(((ALKasaDevice) baseALIoTDevice).getDeviceContext()) == DeviceType.SMART_SWITCH) {
            list.add(baseALIoTDevice);
        }
    }

    private void u(BaseALIoTDevice baseALIoTDevice, List<BaseALIoTDevice> list, EnumFeedbackCategory enumFeedbackCategory) {
        if (enumFeedbackCategory == EnumFeedbackCategory.SENSOR) {
            if (baseALIoTDevice.isTapoSensor() && !a0.s(baseALIoTDevice)) {
                list.add(baseALIoTDevice);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int y(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        if (baseALIoTDevice == null || TextUtils.isEmpty(baseALIoTDevice.getDeviceName()) || baseALIoTDevice2 == null || TextUtils.isEmpty(baseALIoTDevice2.getDeviceName())) {
            return 1;
        }
        return baseALIoTDevice.getDeviceName().compareToIgnoreCase(baseALIoTDevice2.getDeviceName());
    }

    private void z(List<BaseALIoTDevice> list) {
        Collections.sort(list, new Comparator() { // from class: ly.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SelectFeedbackDeviceViewModel.y((BaseALIoTDevice) obj, (BaseALIoTDevice) obj2);
            }
        });
    }

    public List<BaseALIoTDevice> v(List<BaseALIoTDevice> list, String... strArr) {
        if (list == null || org.apache.commons.lang.a.d(strArr)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            EnumFeedbackCategory enumFeedbackCategoryFromCategory = EnumFeedbackCategory.fromCategory(str);
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_BULB || enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.KASA_BULB) {
                    q(baseALIoTDevice, arrayList, enumFeedbackCategoryFromCategory);
                } else if (enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_SENSOR) {
                    u(baseALIoTDevice, arrayList, enumFeedbackCategoryFromCategory);
                } else if (enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_PLUG || enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_REMODEL_KASA_PLUG || enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_SWITCH || enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH || enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.KASA_PLUG) {
                    t(baseALIoTDevice, arrayList, enumFeedbackCategoryFromCategory);
                } else if (enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_CAMERA || enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.KASA_CAMERA) {
                    r(baseALIoTDevice, arrayList, enumFeedbackCategoryFromCategory);
                } else if (enumFeedbackCategoryFromCategory.getDeviceType() == EnumDeviceType.TAPO_DOORBELL) {
                    s(baseALIoTDevice, arrayList);
                } else if (baseALIoTDevice.getEnumDeviceType().equals(enumFeedbackCategoryFromCategory.getDeviceType())) {
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        if (arrayList.size() > 1) {
            z(arrayList);
        }
        return arrayList;
    }

    public MediatorLiveData<List<BaseALIoTDevice>> w() {
        return this.f58196b;
    }
}
