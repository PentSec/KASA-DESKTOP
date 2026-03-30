package com.tplink.hellotp.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: TextWatcherAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f22599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f22600b;

    /* JADX INFO: compiled from: TextWatcherAdapter.java */
    public interface a {
        void a(EditText editText, String str);
    }

    public l(EditText editText, a aVar) {
        this.f22599a = editText;
        this.f22600b = aVar;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f22600b.a(this.f22599a, charSequence.toString());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
