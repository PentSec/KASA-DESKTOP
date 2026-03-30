package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.wheelpickerview.LoopView;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class TimeWheelDialog extends DialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoopView f53688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LoopView f53689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f53690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53692e;

    private void initView() {
        LoopView loopView = this.f53688a;
        Context context = getContext();
        Objects.requireNonNull(context);
        loopView.setCenterTextColor(ContextCompat.getColor(context, R.color.color_1CC6FF));
        LoopView loopView2 = this.f53689b;
        Context context2 = getContext();
        Objects.requireNonNull(context2);
        loopView2.setCenterTextColor(ContextCompat.getColor(context2, R.color.color_1CC6FF));
        TextView textView = this.f53690c;
        Context context3 = getContext();
        Objects.requireNonNull(context3);
        textView.setTextColor(ContextCompat.getColor(context3, R.color.color_1CC6FF));
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 24; i11++) {
            arrayList.add(i11 > 9 ? String.valueOf(i11) : "0" + i11);
        }
        this.f53688a.setItems(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < 60; i12++) {
            arrayList2.add(i12 > 9 ? String.valueOf(i12) : "0" + i12);
        }
        this.f53689b.setItems(arrayList2);
        this.f53688a.setInitPosition(this.f53691d);
        this.f53689b.setInitPosition(this.f53692e);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.dialog_negative_btn) {
            dismiss();
        } else {
            if (id2 != R.id.dialog_positive_btn) {
                return;
            }
            this.f53688a.getSelectedItem();
            this.f53689b.getSelectedItem();
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.common_wheel_view, viewGroup, false);
        this.f53688a = (LoopView) viewInflate.findViewById(R.id.loopView_hour);
        this.f53689b = (LoopView) viewInflate.findViewById(R.id.loopView_minute);
        this.f53690c = (TextView) viewInflate.findViewById(R.id.tv_space);
        viewInflate.findViewById(R.id.dialog_negative_btn).setOnClickListener(this);
        viewInflate.findViewById(R.id.dialog_positive_btn).setOnClickListener(this);
        initView();
        return viewInflate;
    }
}
