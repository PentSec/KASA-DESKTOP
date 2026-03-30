package com.tplink.iot.view.ipcamera.memories;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class MemoryDeleteDialogFragment extends DialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f51854a;

    interface a {
        void a();

        void b();
    }

    public static MemoryDeleteDialogFragment Jc() {
        return new MemoryDeleteDialogFragment();
    }

    public void Lc(a aVar) {
        this.f51854a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.dialog_memory_delete_no_btn /* 2131363635 */:
                a aVar = this.f51854a;
                if (aVar != null) {
                    aVar.a();
                }
                break;
            case R.id.dialog_memory_delete_yes_btn /* 2131363636 */:
                a aVar2 = this.f51854a;
                if (aVar2 != null) {
                    aVar2.b();
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_memory_delete, viewGroup, false);
        viewInflate.findViewById(R.id.dialog_memory_delete_no_btn).setOnClickListener(this);
        viewInflate.findViewById(R.id.dialog_memory_delete_yes_btn).setOnClickListener(this);
        return viewInflate;
    }
}
