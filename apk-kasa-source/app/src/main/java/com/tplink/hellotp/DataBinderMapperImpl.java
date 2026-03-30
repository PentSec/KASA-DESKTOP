package com.tplink.hellotp;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.databinding.ActivityKasaDebugBindingImpl;
import com.tplink.hellotp.databinding.ActivityLinkTapoWithKasaBindingImpl;
import com.tplink.hellotp.databinding.ActivityLinkieOnSettingBindingImpl;
import com.tplink.hellotp.databinding.FragmentBindTrvDevicesBindingImpl;
import com.tplink.hellotp.databinding.FragmentKasaBulbFadeOnOffBindingImpl;
import com.tplink.hellotp.databinding.ViewDevicePowerButton3BindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f10553a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SparseArray<String> f10554a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(3);
            f10554a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "onClickListener");
            sparseArray.put(2, "onLongClickListener");
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HashMap<String, Integer> f10555a;

        static {
            HashMap<String, Integer> map = new HashMap<>(6);
            f10555a = map;
            map.put("layout/activity_kasa_debug_0", Integer.valueOf(j.activity_kasa_debug));
            map.put("layout/activity_link_tapo_with_kasa_0", Integer.valueOf(j.activity_link_tapo_with_kasa));
            map.put("layout/activity_linkie_on_setting_0", Integer.valueOf(j.activity_linkie_on_setting));
            map.put("layout/fragment_bind_trv_devices_0", Integer.valueOf(j.fragment_bind_trv_devices));
            map.put("layout/fragment_kasa_bulb_fade_on_off_0", Integer.valueOf(j.fragment_kasa_bulb_fade_on_off));
            map.put("layout/view_device_power_button3_0", Integer.valueOf(j.view_device_power_button3));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        f10553a = sparseIntArray;
        sparseIntArray.put(j.activity_kasa_debug, 1);
        sparseIntArray.put(j.activity_link_tapo_with_kasa, 2);
        sparseIntArray.put(j.activity_linkie_on_setting, 3);
        sparseIntArray.put(j.fragment_bind_trv_devices, 4);
        sparseIntArray.put(j.fragment_kasa_bulb_fade_on_off, 5);
        sparseIntArray.put(j.view_device_power_button3, 6);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.caverock.androidsvg.DataBinderMapperImpl());
        arrayList.add(new com.tplink.iab.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libbasenetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libbaseui.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libcloud.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libcommonapi.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libkasaapi.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libkasanetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtapocameraapi.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtapocameranetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtapoiotapi.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtapoiotnetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtdp.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtplivemedia.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtpnetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtpp2plocalserver.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtpvodmedia.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libutility.DataBinderMapperImpl());
        arrayList.add(new com.tplinkra.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i11) {
        return a.f10554a.get(i11);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i11) {
        int i12 = f10553a.get(i11);
        if (i12 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i12) {
            case 1:
                if ("layout/activity_kasa_debug_0".equals(tag)) {
                    return new ActivityKasaDebugBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_kasa_debug is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_link_tapo_with_kasa_0".equals(tag)) {
                    return new ActivityLinkTapoWithKasaBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_link_tapo_with_kasa is invalid. Received: " + tag);
            case 3:
                if ("layout/activity_linkie_on_setting_0".equals(tag)) {
                    return new ActivityLinkieOnSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_linkie_on_setting is invalid. Received: " + tag);
            case 4:
                if ("layout/fragment_bind_trv_devices_0".equals(tag)) {
                    return new FragmentBindTrvDevicesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bind_trv_devices is invalid. Received: " + tag);
            case 5:
                if ("layout/fragment_kasa_bulb_fade_on_off_0".equals(tag)) {
                    return new FragmentKasaBulbFadeOnOffBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_kasa_bulb_fade_on_off is invalid. Received: " + tag);
            case 6:
                if ("layout/view_device_power_button3_0".equals(tag)) {
                    return new ViewDevicePowerButton3BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_device_power_button3 is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.f10555a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i11) {
        if (viewArr == null || viewArr.length == 0 || f10553a.get(i11) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
