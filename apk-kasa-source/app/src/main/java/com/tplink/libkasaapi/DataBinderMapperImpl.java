package com.tplink.libkasaapi;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f65687a = new SparseIntArray(0);

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SparseArray<String> f65688a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            f65688a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HashMap<String, Integer> f65689a = new HashMap<>(0);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(15);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.tplink.iab.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libbasenetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libcloud.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libkasanetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtapocameranetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtapoiotnetwork.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtdp.DataBinderMapperImpl());
        arrayList.add(new com.tplink.libtpgoogleassistant.DataBinderMapperImpl());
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
        return a.f65688a.get(i11);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i11) {
        if (f65687a.get(i11) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.f65689a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i11) {
        if (viewArr == null || viewArr.length == 0 || f65687a.get(i11) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
