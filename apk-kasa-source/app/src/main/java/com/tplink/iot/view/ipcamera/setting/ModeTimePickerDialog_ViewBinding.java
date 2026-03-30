package com.tplink.iot.view.ipcamera.setting;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.iot.widget.CustomTimePicker;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ModeTimePickerDialog_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ModeTimePickerDialog f53475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f53476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f53477d;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ModeTimePickerDialog f53478c;

        a(ModeTimePickerDialog modeTimePickerDialog) {
            this.f53478c = modeTimePickerDialog;
        }

        @Override // b.b
        public void b(View view) {
            this.f53478c.onCancelClick();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ModeTimePickerDialog f53480c;

        b(ModeTimePickerDialog modeTimePickerDialog) {
            this.f53480c = modeTimePickerDialog;
        }

        @Override // b.b
        public void b(View view) {
            this.f53480c.onConfirmClick();
        }
    }

    @UiThread
    public ModeTimePickerDialog_ViewBinding(ModeTimePickerDialog modeTimePickerDialog, View view) {
        this.f53475b = modeTimePickerDialog;
        modeTimePickerDialog.startOrEndTv = (TextView) b.c.d(view, R.id.time_picker_star_or_end, "field 'startOrEndTv'", TextView.class);
        modeTimePickerDialog.timePicker = (CustomTimePicker) b.c.d(view, R.id.time_picker_tp, "field 'timePicker'", CustomTimePicker.class);
        View viewC = b.c.c(view, R.id.time_picker_cancel, "method 'onCancelClick'");
        this.f53476c = viewC;
        viewC.setOnClickListener(new a(modeTimePickerDialog));
        View viewC2 = b.c.c(view, R.id.time_picker_confirm, "method 'onConfirmClick'");
        this.f53477d = viewC2;
        viewC2.setOnClickListener(new b(modeTimePickerDialog));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        ModeTimePickerDialog modeTimePickerDialog = this.f53475b;
        if (modeTimePickerDialog == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f53475b = null;
        modeTimePickerDialog.startOrEndTv = null;
        modeTimePickerDialog.timePicker = null;
        this.f53476c.setOnClickListener(null);
        this.f53476c = null;
        this.f53477d.setOnClickListener(null);
        this.f53477d = null;
    }
}
