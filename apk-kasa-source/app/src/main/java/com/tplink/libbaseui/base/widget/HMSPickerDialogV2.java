package com.tplink.libbaseui.base.widget;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: HMSPickerDialogV2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b.\u0010/J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u0016\u0010\u0016\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010 \u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010)\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\"R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\"¨\u00061"}, d2 = {"Lcom/tplink/libbaseui/base/widget/HMSPickerDialogV2;", "Landroidx/appcompat/app/AppCompatDialogFragment;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "view", "Lpf0/j;", "Uc", "Rc", "Landroid/app/Dialog;", "dialog", "Tc", "", "time", "Zc", "Landroid/os/Bundle;", "savedInstanceState", "onCreateDialog", "getTheme", "v", "onClick", "a", "Landroid/view/View;", "cancelView", "b", "doneView", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "c", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "hourPicker", "d", "minPicker", "e", "secPicker", "f", "I", "currentTime", "g", "MAX_VALUE", "i", "mMinTimeInSec", "k", "mHourInScrolling", "o", "mMinuteInScrolling", "p", "mSecondInScrolling", "<init>", "()V", "r", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HMSPickerDialogV2 extends AppCompatDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View cancelView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View doneView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private NumberPickerView hourPicker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private NumberPickerView minPicker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private NumberPickerView secPicker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mMinTimeInSec;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mHourInScrolling;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mMinuteInScrolling;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mSecondInScrolling;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f64570q = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int currentTime = 60;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int MAX_VALUE = 86399;

    private final void Rc() {
        int i11 = (this.mHourInScrolling * 60 * 60) + (this.mMinuteInScrolling * 60) + this.mSecondInScrolling;
        int i12 = this.mMinTimeInSec;
        if (i11 < i12) {
            Zc(i12);
        }
    }

    private final void Tc(Dialog dialog) {
        View view = LayoutInflater.from(getContext()).inflate(rz.g.dialog_h_m_s_picker, (ViewGroup) null);
        dialog.requestWindowFeature(1);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                kotlin.jvm.internal.j.g(attributes, "attributes");
                attributes.width = -1;
                attributes.height = -2;
                window.setAttributes(attributes);
            }
            window.setGravity(80);
            window.setWindowAnimations(rz.j.BottomDialog);
        }
        kotlin.jvm.internal.j.g(view, "view");
        Uc(view);
    }

    private final void Uc(View view) {
        View viewFindViewById = view.findViewById(rz.f.tv_cancel);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.tv_cancel)");
        this.cancelView = viewFindViewById;
        View viewFindViewById2 = view.findViewById(rz.f.tv_done);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.tv_done)");
        this.doneView = viewFindViewById2;
        View view2 = this.cancelView;
        NumberPickerView numberPickerView = null;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("cancelView");
            view2 = null;
        }
        view2.setOnClickListener(this);
        View view3 = this.doneView;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("doneView");
            view3 = null;
        }
        view3.setOnClickListener(this);
        View viewFindViewById3 = view.findViewById(rz.f.hour_picker);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.hour_picker)");
        NumberPickerView numberPickerView2 = (NumberPickerView) viewFindViewById3;
        this.hourPicker = numberPickerView2;
        if (numberPickerView2 == null) {
            kotlin.jvm.internal.j.y("hourPicker");
            numberPickerView2 = null;
        }
        numberPickerView2.setWrapSelectorWheel(false);
        View viewFindViewById4 = view.findViewById(rz.f.min_picker);
        kotlin.jvm.internal.j.g(viewFindViewById4, "view.findViewById(R.id.min_picker)");
        NumberPickerView numberPickerView3 = (NumberPickerView) viewFindViewById4;
        this.minPicker = numberPickerView3;
        if (numberPickerView3 == null) {
            kotlin.jvm.internal.j.y("minPicker");
            numberPickerView3 = null;
        }
        numberPickerView3.setWrapSelectorWheel(false);
        View viewFindViewById5 = view.findViewById(rz.f.sec_picker);
        kotlin.jvm.internal.j.g(viewFindViewById5, "view.findViewById(R.id.sec_picker)");
        NumberPickerView numberPickerView4 = (NumberPickerView) viewFindViewById5;
        this.secPicker = numberPickerView4;
        if (numberPickerView4 == null) {
            kotlin.jvm.internal.j.y("secPicker");
            numberPickerView4 = null;
        }
        numberPickerView4.setWrapSelectorWheel(false);
        NumberPickerView numberPickerView5 = this.hourPicker;
        if (numberPickerView5 == null) {
            kotlin.jvm.internal.j.y("hourPicker");
            numberPickerView5 = null;
        }
        numberPickerView5.S(v.b());
        NumberPickerView numberPickerView6 = this.minPicker;
        if (numberPickerView6 == null) {
            kotlin.jvm.internal.j.y("minPicker");
            numberPickerView6 = null;
        }
        numberPickerView6.S(v.h());
        NumberPickerView numberPickerView7 = this.secPicker;
        if (numberPickerView7 == null) {
            kotlin.jvm.internal.j.y("secPicker");
            numberPickerView7 = null;
        }
        numberPickerView7.S(v.o());
        NumberPickerView numberPickerView8 = this.hourPicker;
        if (numberPickerView8 == null) {
            kotlin.jvm.internal.j.y("hourPicker");
            numberPickerView8 = null;
        }
        numberPickerView8.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: com.tplink.libbaseui.base.widget.g
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView9, int i11, int i12) {
                HMSPickerDialogV2.Vc(this.f65127a, numberPickerView9, i11, i12);
            }
        });
        NumberPickerView numberPickerView9 = this.minPicker;
        if (numberPickerView9 == null) {
            kotlin.jvm.internal.j.y("minPicker");
            numberPickerView9 = null;
        }
        numberPickerView9.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: com.tplink.libbaseui.base.widget.h
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView10, int i11, int i12) {
                HMSPickerDialogV2.Wc(this.f65128a, numberPickerView10, i11, i12);
            }
        });
        NumberPickerView numberPickerView10 = this.secPicker;
        if (numberPickerView10 == null) {
            kotlin.jvm.internal.j.y("secPicker");
        } else {
            numberPickerView = numberPickerView10;
        }
        numberPickerView.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: com.tplink.libbaseui.base.widget.i
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView11, int i11, int i12) {
                HMSPickerDialogV2.Yc(this.f65129a, numberPickerView11, i11, i12);
            }
        });
        Zc(this.currentTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vc(HMSPickerDialogV2 this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mHourInScrolling = i12;
        this$0.Rc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wc(HMSPickerDialogV2 this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mMinuteInScrolling = i12;
        this$0.Rc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(HMSPickerDialogV2 this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSecondInScrolling = i12;
        this$0.Rc();
    }

    private final void Zc(int i11) {
        if (i11 <= 0 || i11 > this.MAX_VALUE) {
            return;
        }
        int i12 = i11 / 3600;
        int i13 = i11 % 3600;
        int i14 = i13 / 60;
        int i15 = i13 % 60;
        NumberPickerView numberPickerView = this.hourPicker;
        NumberPickerView numberPickerView2 = null;
        if (numberPickerView == null) {
            kotlin.jvm.internal.j.y("hourPicker");
            numberPickerView = null;
        }
        numberPickerView.setValue(i12);
        NumberPickerView numberPickerView3 = this.minPicker;
        if (numberPickerView3 == null) {
            kotlin.jvm.internal.j.y("minPicker");
            numberPickerView3 = null;
        }
        numberPickerView3.setValue(i14);
        NumberPickerView numberPickerView4 = this.secPicker;
        if (numberPickerView4 == null) {
            kotlin.jvm.internal.j.y("secPicker");
        } else {
            numberPickerView2 = numberPickerView4;
        }
        numberPickerView2.setValue(i15);
        this.mHourInScrolling = i12;
        this.mMinuteInScrolling = i14;
        this.mSecondInScrolling = i15;
    }

    public void _$_clearFindViewByIdCache() {
        this.f64570q.clear();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return rz.j.BottomDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        View view = this.cancelView;
        View view2 = null;
        if (view == null) {
            kotlin.jvm.internal.j.y("cancelView");
            view = null;
        }
        if (kotlin.jvm.internal.j.c(v11, view)) {
            dismiss();
            return;
        }
        View view3 = this.doneView;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("doneView");
        } else {
            view2 = view3;
        }
        if (kotlin.jvm.internal.j.c(v11, view2)) {
            dismiss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        this.currentTime = arguments != null ? arguments.getInt("TimeArg") : this.currentTime;
        Bundle arguments2 = getArguments();
        this.mMinTimeInSec = arguments2 != null ? arguments2.getInt("MinTimeInSecArg") : 0;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        kotlin.jvm.internal.j.g(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Tc(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
