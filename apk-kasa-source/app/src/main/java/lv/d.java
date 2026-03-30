package lv;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: TapoCareDowngradeStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<nt.f> f82145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private nt.f f82146b;

    public d(MutableLiveData<nt.f> mutableLiveData, nt.f fVar) {
        this.f82145a = mutableLiveData;
        this.f82146b = fVar;
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_tapo_care_downgrade";
    }

    @Override // kv.b
    public int getPriority() {
        return 1300;
    }

    @Override // kv.b
    public void show() {
        this.f82145a.postValue(this.f82146b);
    }

    @Override // kv.b
    public void clear() {
    }
}
