package com.tplink.libbaseui.base.utils;

import androidx.fragment.app.FragmentManager;
import com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;

/* JADX INFO: compiled from: TimePickerDialogUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static TimeScrollPickerDialog f64285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static TimeOffsetPickerDialog f64286b;

    public static void a(FragmentManager fragmentManager, int i11, boolean z11, boolean z12, int i12, TimeScrollPickerDialog.a aVar, String str) {
        TimeScrollPickerDialog timeScrollPickerDialog = f64285a;
        if (timeScrollPickerDialog == null || !timeScrollPickerDialog.isAdded()) {
            TimeScrollPickerDialog timeScrollPickerDialogJc = TimeScrollPickerDialog.Jc(i11, z11, z12, i12);
            f64285a = timeScrollPickerDialogJc;
            timeScrollPickerDialogJc.Pc(aVar);
            f64285a.show(fragmentManager, str);
        }
    }

    public static void b(FragmentManager fragmentManager, int i11, boolean z11, boolean z12, int i12, boolean z13, TimeScrollPickerDialog.a aVar, String str) {
        TimeScrollPickerDialog timeScrollPickerDialog = f64285a;
        if (timeScrollPickerDialog == null || !timeScrollPickerDialog.isAdded()) {
            TimeScrollPickerDialog timeScrollPickerDialogLc = TimeScrollPickerDialog.Lc(i11, z11, z12, i12, z13);
            f64285a = timeScrollPickerDialogLc;
            timeScrollPickerDialogLc.Pc(aVar);
            f64285a.show(fragmentManager, str);
        }
    }

    public static void c(FragmentManager fragmentManager, int i11, TimeOffsetPickerDialog.a aVar, String str) {
        d(fragmentManager, i11, false, aVar, str, -1);
    }

    public static void d(FragmentManager fragmentManager, int i11, boolean z11, TimeOffsetPickerDialog.a aVar, String str, int i12) {
        TimeOffsetPickerDialog timeOffsetPickerDialog = f64286b;
        if (timeOffsetPickerDialog == null || !timeOffsetPickerDialog.isAdded()) {
            TimeOffsetPickerDialog timeOffsetPickerDialogJc = TimeOffsetPickerDialog.Jc(i11, z11, i12);
            f64286b = timeOffsetPickerDialogJc;
            timeOffsetPickerDialogJc.Lc(aVar);
            f64286b.show(fragmentManager, str);
        }
    }
}
