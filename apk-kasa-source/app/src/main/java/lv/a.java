package lv;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import java.util.List;

/* JADX INFO: compiled from: DiscoveryDeviceStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<List<TPDiscoverDevice>> f82141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<TPDiscoverDevice> f82142b;

    public a(MutableLiveData<List<TPDiscoverDevice>> mutableLiveData, List<TPDiscoverDevice> list) {
        this.f82141a = mutableLiveData;
        this.f82142b = list;
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_discovery_device";
    }

    @Override // kv.b
    public int getPriority() {
        return 1150;
    }

    @Override // kv.b
    public void show() {
        this.f82141a.postValue(this.f82142b);
    }

    @Override // kv.b
    public void clear() {
    }
}
