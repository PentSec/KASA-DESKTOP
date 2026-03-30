package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class DetectionCloseDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f53323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f53324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f53325c;

    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pc(View view) {
        this.f53323a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rc(View view) {
        this.f53323a.a();
    }

    public void Tc(a aVar) {
        this.f53323a = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_detect_close, viewGroup);
        this.f53324b = (TextView) viewInflate.findViewById(R.id.open_detection);
        this.f53325c = (TextView) viewInflate.findViewById(R.id.cancel);
        this.f53324b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.d3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54171a.Pc(view);
            }
        });
        this.f53325c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.e3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54192a.Rc(view);
            }
        });
        return viewInflate;
    }
}
