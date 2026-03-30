package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationCloseDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f53555a;

    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pc(View view) {
        a aVar = this.f53555a;
        if (aVar != null) {
            aVar.b();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rc(View view) {
        a aVar = this.f53555a;
        if (aVar != null) {
            aVar.a();
        }
        dismiss();
    }

    public void Tc(a aVar) {
        this.f53555a = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_notivication_close, (ViewGroup) null);
        viewInflate.findViewById(R.id.open_setting).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.l9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54460a.Pc(view);
            }
        });
        viewInflate.findViewById(R.id.cancel).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.m9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54475a.Rc(view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        getDialog().getWindow().setLayout(a30.d.a(340, getContext()), -2);
        super.onStart();
    }
}
