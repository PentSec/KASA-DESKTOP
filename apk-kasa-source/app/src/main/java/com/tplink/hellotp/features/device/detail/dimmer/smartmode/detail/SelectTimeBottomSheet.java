package com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel;
import com.tplinkra.iot.devices.common.Schedule;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SelectTimeBottomSheet extends BottomSheetDialogFragment implements TimePickerSlidingPanel.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f13631e = "SelectTimeBottomSheet";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f13632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f13633g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TimePickerSlidingPanel f13634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f13637d;

    public interface a {
        void Qa(boolean z11, int i11);
    }

    static {
        String simpleName = SelectTimeBottomSheet.class.getSimpleName();
        f13632f = simpleName + "_EXTRA_IS_START_TIME";
        f13633g = simpleName + "_EXTRA_TIME";
    }

    private void Lc() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f13632f;
            if (arguments.containsKey(str)) {
                String str2 = f13633g;
                if (arguments.containsKey(str2)) {
                    this.f13635b = arguments.getBoolean(str, false);
                    this.f13636c = arguments.getInt(str2);
                    return;
                }
            }
        }
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pc(View view) {
        a aVar = this.f13637d;
        if (aVar != null) {
            aVar.Qa(this.f13635b, this.f13634a.getMinutes());
        }
        dismiss();
    }

    public static SelectTimeBottomSheet Rc(boolean z11, int i11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f13632f, z11);
        bundle.putInt(f13633g, i11);
        SelectTimeBottomSheet selectTimeBottomSheet = new SelectTimeBottomSheet();
        selectTimeBottomSheet.setArguments(bundle);
        return selectTimeBottomSheet;
    }

    public void Tc(a aVar) {
        this.f13637d = aVar;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        Lc();
        View viewInflate = View.inflate(getContext(), j.bottom_sheet_select_smart_mode_time, null);
        this.f13634a = (TimePickerSlidingPanel) viewInflate.findViewById(i.routine_time_picker);
        Schedule schedule = new Schedule();
        schedule.setMin(Integer.valueOf(this.f13636c % 1440));
        this.f13634a.d(false, false, schedule, null, new TimePickerSlidingPanel.b() { // from class: pc.p
            @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel.b
            public final void v4(int i12) {
                this.f86427a.v4(i12);
            }
        }, true);
        viewInflate.findViewById(i.button_done).setOnClickListener(new View.OnClickListener() { // from class: pc.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f86428a.Pc(view);
            }
        });
        dialog.setContentView(viewInflate);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel.b
    public void v4(int i11) {
    }
}
