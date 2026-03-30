package lv;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: VoiceControlGuideStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class g implements kv.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<Integer> f82149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82150b;

    public g(MutableLiveData<Integer> mutableLiveData, int i11) {
        this.f82149a = mutableLiveData;
        this.f82150b = i11;
    }

    @Override // kv.b
    public void clear() {
        this.f82149a.postValue(null);
    }

    @Override // kv.b
    public String getFlag() {
        return "dialog_flag_voice_control_guide";
    }

    @Override // kv.b
    public int getPriority() {
        return 1000;
    }

    @Override // kv.b
    public void show() {
        this.f82149a.postValue(Integer.valueOf(this.f82150b));
    }
}
