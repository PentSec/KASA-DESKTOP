package com.tplink.libbaseui;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.databinding.ActivityCloudConnectBindingImpl;
import com.tplink.libbaseui.databinding.ActivityCloudConnectGetStateBindingImpl;
import com.tplink.libbaseui.databinding.ActivityCloudConnectSuccessBindingImpl;
import com.tplink.libbaseui.databinding.ActivityCloudConnectingBindingImpl;
import com.tplink.libbaseui.databinding.FragmentBottomPickerBindingImpl;
import com.tplink.libbaseui.databinding.FragmentColorLightSettingBindingImpl;
import com.tplink.libbaseui.databinding.FragmentColorTemperatureSettingBindingImpl;
import com.tplink.libbaseui.databinding.FragmentDeleteViewpointBindingImpl;
import com.tplink.libbaseui.databinding.LayoutAutoOffCountdownBindingImpl;
import com.tplink.libbaseui.databinding.LayoutFanSpeedLevelBindingImpl;
import com.tplink.libbaseui.databinding.LayoutHourMinPickerViewBindingImpl;
import com.tplink.libbaseui.databinding.LayoutLightStripControllerBindingImpl;
import com.tplink.libbaseui.databinding.LayoutLightStripDetailBgBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import rz.g;

/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f64081a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SparseArray<String> f64082a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            f64082a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "onClickListener");
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HashMap<String, Integer> f64083a;

        static {
            HashMap<String, Integer> map = new HashMap<>(13);
            f64083a = map;
            map.put("layout/activity_cloud_connect_0", Integer.valueOf(g.activity_cloud_connect));
            map.put("layout/activity_cloud_connect_get_state_0", Integer.valueOf(g.activity_cloud_connect_get_state));
            map.put("layout/activity_cloud_connect_success_0", Integer.valueOf(g.activity_cloud_connect_success));
            map.put("layout/activity_cloud_connecting_0", Integer.valueOf(g.activity_cloud_connecting));
            map.put("layout/fragment_bottom_picker_0", Integer.valueOf(g.fragment_bottom_picker));
            map.put("layout/fragment_color_light_setting_0", Integer.valueOf(g.fragment_color_light_setting));
            map.put("layout/fragment_color_temperature_setting_0", Integer.valueOf(g.fragment_color_temperature_setting));
            map.put("layout/fragment_delete_viewpoint_0", Integer.valueOf(g.fragment_delete_viewpoint));
            map.put("layout/layout_auto_off_countdown_0", Integer.valueOf(g.layout_auto_off_countdown));
            map.put("layout/layout_fan_speed_level_0", Integer.valueOf(g.layout_fan_speed_level));
            map.put("layout/layout_hour_min_picker_view_0", Integer.valueOf(g.layout_hour_min_picker_view));
            map.put("layout/layout_light_strip_controller_0", Integer.valueOf(g.layout_light_strip_controller));
            map.put("layout/layout_light_strip_detail_bg_0", Integer.valueOf(g.layout_light_strip_detail_bg));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(13);
        f64081a = sparseIntArray;
        sparseIntArray.put(g.activity_cloud_connect, 1);
        sparseIntArray.put(g.activity_cloud_connect_get_state, 2);
        sparseIntArray.put(g.activity_cloud_connect_success, 3);
        sparseIntArray.put(g.activity_cloud_connecting, 4);
        sparseIntArray.put(g.fragment_bottom_picker, 5);
        sparseIntArray.put(g.fragment_color_light_setting, 6);
        sparseIntArray.put(g.fragment_color_temperature_setting, 7);
        sparseIntArray.put(g.fragment_delete_viewpoint, 8);
        sparseIntArray.put(g.layout_auto_off_countdown, 9);
        sparseIntArray.put(g.layout_fan_speed_level, 10);
        sparseIntArray.put(g.layout_hour_min_picker_view, 11);
        sparseIntArray.put(g.layout_light_strip_controller, 12);
        sparseIntArray.put(g.layout_light_strip_detail_bg, 13);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(18);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.tplink.iab.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libbasenetwork.DataBinderMapperImpl());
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
        return a.f64082a.get(i11);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i11) {
        int i12 = f64081a.get(i11);
        if (i12 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i12) {
            case 1:
                if ("layout/activity_cloud_connect_0".equals(tag)) {
                    return new ActivityCloudConnectBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_cloud_connect is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_cloud_connect_get_state_0".equals(tag)) {
                    return new ActivityCloudConnectGetStateBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_cloud_connect_get_state is invalid. Received: " + tag);
            case 3:
                if ("layout/activity_cloud_connect_success_0".equals(tag)) {
                    return new ActivityCloudConnectSuccessBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_cloud_connect_success is invalid. Received: " + tag);
            case 4:
                if ("layout/activity_cloud_connecting_0".equals(tag)) {
                    return new ActivityCloudConnectingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_cloud_connecting is invalid. Received: " + tag);
            case 5:
                if ("layout/fragment_bottom_picker_0".equals(tag)) {
                    return new FragmentBottomPickerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bottom_picker is invalid. Received: " + tag);
            case 6:
                if ("layout/fragment_color_light_setting_0".equals(tag)) {
                    return new FragmentColorLightSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_color_light_setting is invalid. Received: " + tag);
            case 7:
                if ("layout/fragment_color_temperature_setting_0".equals(tag)) {
                    return new FragmentColorTemperatureSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_color_temperature_setting is invalid. Received: " + tag);
            case 8:
                if ("layout/fragment_delete_viewpoint_0".equals(tag)) {
                    return new FragmentDeleteViewpointBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_delete_viewpoint is invalid. Received: " + tag);
            case 9:
                if ("layout/layout_auto_off_countdown_0".equals(tag)) {
                    return new LayoutAutoOffCountdownBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_auto_off_countdown is invalid. Received: " + tag);
            case 10:
                if ("layout/layout_fan_speed_level_0".equals(tag)) {
                    return new LayoutFanSpeedLevelBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_fan_speed_level is invalid. Received: " + tag);
            case 11:
                if ("layout/layout_hour_min_picker_view_0".equals(tag)) {
                    return new LayoutHourMinPickerViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_hour_min_picker_view is invalid. Received: " + tag);
            case 12:
                if ("layout/layout_light_strip_controller_0".equals(tag)) {
                    return new LayoutLightStripControllerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_light_strip_controller is invalid. Received: " + tag);
            case 13:
                if ("layout/layout_light_strip_detail_bg_0".equals(tag)) {
                    return new LayoutLightStripDetailBgBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_light_strip_detail_bg is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.f64083a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i11) {
        if (viewArr == null || viewArr.length == 0 || f64081a.get(i11) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
