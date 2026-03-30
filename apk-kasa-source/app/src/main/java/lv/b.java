package lv;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: LongPressTipStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<Boolean> f82143a;

    public b(MutableLiveData<Boolean> mutableLiveData) {
        this.f82143a = mutableLiveData;
    }

    @Override // kv.b
    public void clear() {
        this.f82143a.postValue(null);
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_long_press";
    }

    @Override // kv.b
    public int getPriority() {
        return 1200;
    }

    @Override // kv.b
    public void show() {
        this.f82143a.postValue(Boolean.TRUE);
    }
}
