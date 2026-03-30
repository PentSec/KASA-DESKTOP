package lv;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: UserRateDialogStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<Boolean> f82148a;

    public f(MutableLiveData<Boolean> mutableLiveData) {
        this.f82148a = mutableLiveData;
    }

    @Override // kv.b
    public void clear() {
        this.f82148a.postValue(null);
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_user_rate";
    }

    @Override // kv.b
    public int getPriority() {
        return 0;
    }

    @Override // kv.b
    public void show() {
        this.f82148a.postValue(Boolean.TRUE);
    }
}
