package com.tplink.iot.kasadevices.kasatrv.view.base;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IoTMVVMAutoSizeBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "VDB", "Landroidx/databinding/ViewDataBinding;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class IoTMVVMAutoSizeBaseActivity<VDB extends ViewDataBinding> extends IoTMVVMBaseActivity<VDB> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f43546a = new LinkedHashMap();

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43546a.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43546a;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }
}
