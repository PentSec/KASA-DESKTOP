package com.tplink.libwidgetui;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libwidgetui.databinding.ActivitySingleShortcutAppwidgetConfigureBindingImpl;
import com.tplink.libwidgetui.databinding.ItemShortcutSelectBindingImpl;
import com.tplink.libwidgetui.databinding.KasaActivitySingleShortcutAppwidgetConfigureBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import zc0.e;

/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f71414a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SparseArray<String> f71415a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            f71415a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "onClickListener");
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HashMap<String, Integer> f71416a;

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            f71416a = map;
            map.put("layout/activity_single_shortcut_appwidget_configure_0", Integer.valueOf(e.activity_single_shortcut_appwidget_configure));
            map.put("layout/item_shortcut_select_0", Integer.valueOf(e.item_shortcut_select));
            map.put("layout/kasa_activity_single_shortcut_appwidget_configure_0", Integer.valueOf(e.kasa_activity_single_shortcut_appwidget_configure));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f71414a = sparseIntArray;
        sparseIntArray.put(e.activity_single_shortcut_appwidget_configure, 1);
        sparseIntArray.put(e.item_shortcut_select, 2);
        sparseIntArray.put(e.kasa_activity_single_shortcut_appwidget_configure, 3);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(19);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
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
        return a.f71415a.get(i11);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i11) {
        int i12 = f71414a.get(i11);
        if (i12 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i12 == 1) {
            if ("layout/activity_single_shortcut_appwidget_configure_0".equals(tag)) {
                return new ActivitySingleShortcutAppwidgetConfigureBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for activity_single_shortcut_appwidget_configure is invalid. Received: " + tag);
        }
        if (i12 == 2) {
            if ("layout/item_shortcut_select_0".equals(tag)) {
                return new ItemShortcutSelectBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for item_shortcut_select is invalid. Received: " + tag);
        }
        if (i12 != 3) {
            return null;
        }
        if ("layout/kasa_activity_single_shortcut_appwidget_configure_0".equals(tag)) {
            return new KasaActivitySingleShortcutAppwidgetConfigureBindingImpl(dataBindingComponent, view);
        }
        throw new IllegalArgumentException("The tag for kasa_activity_single_shortcut_appwidget_configure is invalid. Received: " + tag);
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.f71416a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i11) {
        if (viewArr == null || viewArr.length == 0 || f71414a.get(i11) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
