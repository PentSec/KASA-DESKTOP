package com.tplink.iot.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class TapoCareSubscribeDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f62790a;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pc(View view) {
        dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rc(View view) {
        View.OnClickListener onClickListener = this.f62790a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View viewInflate = layoutInflater.inflate(R.layout.dialog_tapo_care_subscribe, viewGroup, false);
        viewInflate.findViewById(R.id.dialog_negative_btn).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f63338a.Pc(view);
            }
        });
        viewInflate.findViewById(R.id.dialog_positive_btn).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f63354a.Rc(view);
            }
        });
        return viewInflate;
    }
}
