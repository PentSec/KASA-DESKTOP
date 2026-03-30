package com.tplink.hellotp.ui.datetime.picker.time;

import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TimePicker;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class AppStyleTimePickerDialogFragment extends DialogFragment implements TimePickerDialog.OnTimeSetListener, TimePicker.OnTimeChangedListener, View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f22474e = "AppStyleTimePickerDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TimePickerDialog.OnTimeSetListener f22475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimePicker f22476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f22477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f22478d;

    class a extends Dialog {
        a(Context context, int i11) {
            super(context, i11);
        }

        @Override // android.app.Dialog, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i11, @NonNull KeyEvent keyEvent) {
            if (i11 != 4) {
                return super.onKeyUp(i11, keyEvent);
            }
            AppStyleTimePickerDialogFragment.this.getDialog().cancel();
            return true;
        }
    }

    @Nullable
    public static Fragment Jc(AppCompatActivity appCompatActivity, String str, Bundle bundle) {
        if (appCompatActivity == null || appCompatActivity.getSupportFragmentManager() == null) {
            return null;
        }
        AppStyleTimePickerDialogFragment appStyleTimePickerDialogFragmentWc = Wc(appCompatActivity.getSupportFragmentManager(), str);
        if (appStyleTimePickerDialogFragmentWc == null) {
            appStyleTimePickerDialogFragmentWc = cd(bundle);
        }
        if (!appStyleTimePickerDialogFragmentWc.isVisible()) {
            if (appStyleTimePickerDialogFragmentWc.isAdded()) {
                try {
                    appCompatActivity.getSupportFragmentManager().beginTransaction().remove(appStyleTimePickerDialogFragmentWc).commitNow();
                } catch (IllegalStateException e11) {
                    Log.e(f22474e, Log.getStackTraceString(e11));
                    return null;
                }
            }
            appStyleTimePickerDialogFragmentWc.setCancelable(false);
            appStyleTimePickerDialogFragmentWc.jd(appCompatActivity, str);
        }
        return appStyleTimePickerDialogFragmentWc;
    }

    public static Bundle Lc(int i11, int i12) {
        Bundle bundle = new Bundle();
        bundle.putInt("EXTRA_HOUR", i11);
        bundle.putInt("EXTRA_MINUTE", i12);
        return bundle;
    }

    private static AppStyleTimePickerDialogFragment Pc() {
        return new AppStyleTimePickerDialogFragment();
    }

    private int Rc() {
        return Tc(getArguments());
    }

    private int Tc(Bundle bundle) {
        if (bundle == null) {
            return 9;
        }
        return bundle.getInt("EXTRA_HOUR", 9);
    }

    private int Uc() {
        return Vc(getArguments());
    }

    private int Vc(Bundle bundle) {
        if (bundle == null) {
            return 0;
        }
        return bundle.getInt("EXTRA_MINUTE", 0);
    }

    @Nullable
    private static AppStyleTimePickerDialogFragment Wc(FragmentManager fragmentManager, String str) {
        return (AppStyleTimePickerDialogFragment) fragmentManager.findFragmentByTag(str);
    }

    private void Yc() {
        getDialog().dismiss();
    }

    private void Zc() {
        TimePickerDialog.OnTimeSetListener onTimeSetListener;
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.f22476b.validateInput() && (onTimeSetListener = this.f22475a) != null) {
                TimePicker timePicker = this.f22476b;
                onTimeSetListener.onTimeSet(timePicker, timePicker.getCurrentHour().intValue(), this.f22476b.getCurrentMinute().intValue());
            }
            getDialog().dismiss();
            return;
        }
        if (this.f22475a != null) {
            this.f22476b.clearFocus();
            TimePickerDialog.OnTimeSetListener onTimeSetListener2 = this.f22475a;
            TimePicker timePicker2 = this.f22476b;
            onTimeSetListener2.onTimeSet(timePicker2, timePicker2.getCurrentHour().intValue(), this.f22476b.getCurrentMinute().intValue());
        }
        getDialog().dismiss();
    }

    public static AppStyleTimePickerDialogFragment cd(Bundle bundle) {
        AppStyleTimePickerDialogFragment appStyleTimePickerDialogFragmentPc = Pc();
        appStyleTimePickerDialogFragmentPc.setArguments(bundle);
        return appStyleTimePickerDialogFragmentPc;
    }

    private void jd(AppCompatActivity appCompatActivity, String str) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        try {
            if (isVisible()) {
                return;
            }
            show(supportFragmentManager, str);
        } catch (IllegalStateException e11) {
            Log.w(f22474e, Log.getStackTraceString(e11));
        }
    }

    public void gd(TimePickerDialog.OnTimeSetListener onTimeSetListener) {
        this.f22475a = onTimeSetListener;
    }

    public void kd(int i11, int i12) {
        this.f22476b.setHour(i11);
        this.f22476b.setMinute(i12);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.button_negative) {
            Yc();
        } else if (id2 == i.button_positive) {
            Zc();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity(), q.TimePicker_DialogStyle);
        if (aVar.getWindow() != null) {
            aVar.getWindow().requestFeature(1);
        }
        return aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.dialog_app_style_time_picker, viewGroup);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("EXTRA_HOUR", this.f22476b.getCurrentHour().intValue());
        bundle.putInt("EXTRA_MINUTE", this.f22476b.getCurrentMinute().intValue());
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public void onTimeSet(TimePicker timePicker, int i11, int i12) {
        TimePickerDialog.OnTimeSetListener onTimeSetListener = this.f22475a;
        if (onTimeSetListener != null) {
            onTimeSetListener.onTimeSet(timePicker, i11, i12);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TimePicker timePicker = (TimePicker) view.findViewById(i.time_picker);
        this.f22476b = timePicker;
        timePicker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        this.f22476b.setOnTimeChangedListener(this);
        kd(Rc(), Uc());
        Button button = (Button) view.findViewById(i.button_positive);
        this.f22477c = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(i.button_negative);
        this.f22478d = button2;
        button2.setOnClickListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(@Nullable Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle == null) {
            return;
        }
        kd(Tc(bundle), Vc(bundle));
    }

    @Override // android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i11, int i12) {
    }
}
