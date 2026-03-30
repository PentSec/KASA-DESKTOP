package lv;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: NewFunctionGuidanceStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<Boolean> f82144a;

    public c(MutableLiveData<Boolean> mutableLiveData) {
        this.f82144a = mutableLiveData;
    }

    @Override // kv.b
    public void clear() {
        this.f82144a.postValue(null);
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_new_function_guidance";
    }

    @Override // kv.b
    public int getPriority() {
        return 1000;
    }

    @Override // kv.b
    public void show() {
        this.f82144a.postValue(Boolean.TRUE);
    }
}
