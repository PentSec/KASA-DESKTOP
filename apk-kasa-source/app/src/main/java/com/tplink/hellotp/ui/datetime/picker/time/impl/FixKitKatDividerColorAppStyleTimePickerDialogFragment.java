package com.tplink.hellotp.ui.datetime.picker.time.impl;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import androidx.annotation.Nullable;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.hellotp.ui.datetime.picker.time.AppStyleTimePickerDialogFragment;
import java.lang.reflect.Field;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class FixKitKatDividerColorAppStyleTimePickerDialogFragment extends AppStyleTimePickerDialogFragment {
    private void pd(TimePicker timePicker) {
        if (timePicker == null) {
            return;
        }
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("hour", "id", AppPlatform.ANDROID);
        int identifier2 = system.getIdentifier("minute", "id", AppPlatform.ANDROID);
        int identifier3 = system.getIdentifier("amPm", "id", AppPlatform.ANDROID);
        NumberPicker numberPicker = (NumberPicker) timePicker.findViewById(identifier);
        NumberPicker numberPicker2 = (NumberPicker) timePicker.findViewById(identifier2);
        NumberPicker numberPicker3 = (NumberPicker) timePicker.findViewById(identifier3);
        qd(numberPicker);
        qd(numberPicker2);
        qd(numberPicker3);
    }

    private void qd(NumberPicker numberPicker) {
        int childCount = numberPicker.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            try {
                Field declaredField = numberPicker.getClass().getDeclaredField("mSelectionDivider");
                declaredField.setAccessible(true);
                declaredField.set(numberPicker, new ColorDrawable(numberPicker.getResources().getColor(f.time_picker_dialog_color_accent)));
                numberPicker.invalidate();
            } catch (IllegalAccessException e11) {
                Log.w("setNumberPickerTxtClr", e11);
            } catch (IllegalArgumentException e12) {
                Log.w("setNumberPickerTxtClr", e12);
            } catch (NoSuchFieldException e13) {
                Log.w("setNumberPickerTxtClr", e13);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.datetime.picker.time.AppStyleTimePickerDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        pd((TimePicker) view.findViewById(i.time_picker));
    }
}
