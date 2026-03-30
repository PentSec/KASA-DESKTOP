package lv;

import androidx.lifecycle.MutableLiveData;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: compiled from: TwoFATipStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<Boolean> f82147a;

    public e(MutableLiveData<Boolean> mutableLiveData) {
        this.f82147a = mutableLiveData;
    }

    @Override // kv.b
    public void clear() {
        this.f82147a.postValue(null);
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_mfa_tip";
    }

    @Override // kv.b
    public int getPriority() {
        return TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS;
    }

    @Override // kv.b
    public void show() {
        this.f82147a.postValue(Boolean.TRUE);
    }
}
