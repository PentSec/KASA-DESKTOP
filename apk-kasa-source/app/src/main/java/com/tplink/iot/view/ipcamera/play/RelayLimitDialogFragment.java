package com.tplink.iot.view.ipcamera.play;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class RelayLimitDialogFragment extends AppCompatDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f52373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f52374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f52376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DialogInterface.OnDismissListener f52377e;

    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Tc(View view) {
        Pc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uc(View view) {
        Rc();
    }

    void Pc() {
        dismissAllowingStateLoss();
        a aVar = this.f52373a;
        if (aVar != null) {
            aVar.a();
        }
    }

    void Rc() {
        dismissAllowingStateLoss();
        a aVar = this.f52373a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void Vc(String str) {
        this.f52375c = str;
        TextView textView = this.f52376d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void Wc(DialogInterface.OnDismissListener onDismissListener) {
        this.f52377e = onDismissListener;
    }

    public void Yc(a aVar) {
        this.f52373a = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View viewInflate = layoutInflater.inflate(R.layout.dialog_relay_limit, viewGroup);
        this.f52374b = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.message);
        this.f52376d = textView;
        textView.setText(this.f52375c);
        this.f52374b.findViewById(R.id.cancel_action).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.y3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52786a.Tc(view);
            }
        });
        this.f52374b.findViewById(R.id.continue_action).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.z3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52794a.Uc(view);
            }
        });
        com.tplink.iot.Utils.h1.b(true, this.f52374b, R.id.continue_action, R.id.cancel_action);
        return this.f52374b;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f52377e;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
