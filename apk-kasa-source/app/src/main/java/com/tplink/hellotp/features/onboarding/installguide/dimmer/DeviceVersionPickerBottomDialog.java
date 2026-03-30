package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceVersionPickerBottomDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduleWheelView f19039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnDismissListener f19040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f19041c = {"V1", "V2"};

    class a implements am.a {
        a() {
        }

        @Override // am.a
        public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
            lj.a.b().d(DeviceVersionPickerBottomDialog.this.f19041c[DeviceVersionPickerBottomDialog.this.f19039a.getCurrentItem()]);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceVersionPickerBottomDialog.this.dismiss();
        }
    }

    private int Pc() {
        String strA = lj.a.b().a();
        if (strA == null) {
            lj.a.b().d(this.f19041c[0]);
            return 0;
        }
        int i11 = 0;
        while (true) {
            String[] strArr = this.f19041c;
            if (i11 >= strArr.length) {
                return 0;
            }
            if (strArr[i11].equals(strA)) {
                return i11;
            }
            i11++;
        }
    }

    private wd0.a<String> Rc() {
        return new wd0.a<>(this.f19041c);
    }

    public void Tc(DialogInterface.OnDismissListener onDismissListener) {
        this.f19040b = onDismissListener;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.dialog_device_version_picker, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f19040b;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ScheduleWheelView scheduleWheelView = (ScheduleWheelView) view.findViewById(i.version_picker);
        this.f19039a = scheduleWheelView;
        scheduleWheelView.setValueTextSize(20.0f);
        this.f19039a.setItemTextSize(20.0f);
        this.f19039a.setCenterDrawable(getResources().getDrawable(h.rule_wheel_time_picker_center));
        this.f19039a.setAdapter(Rc());
        this.f19039a.o(new a());
        ((TextView) view.findViewById(i.tv_done)).setOnClickListener(new b());
        this.f19039a.setCurrentItem(Pc());
    }
}
