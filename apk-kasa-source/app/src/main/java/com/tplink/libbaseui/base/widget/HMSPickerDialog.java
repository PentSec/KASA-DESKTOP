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

/* JADX INFO: compiled from: HMSPickerDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 32\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\fH\u0016R\u0016\u0010\u0017\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010$\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u0010.\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010#R\u0016\u00100\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010#¨\u00064"}, d2 = {"Lcom/tplink/libbaseui/base/widget/HMSPickerDialog;", "Landroidx/appcompat/app/AppCompatDialogFragment;", "Landroid/view/View$OnClickListener;", "", "time", "Lpf0/j;", "gd", "Tc", "Rc", "Landroid/app/Dialog;", "dialog", "Uc", "Landroid/view/View;", "view", "cd", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "onCreateDialog", "v", "onClick", "a", "Landroid/view/View;", "cancelView", "b", "doneView", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "c", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "hourPicker", "d", "minPicker", "e", "secPicker", "f", "I", "currentTime", "g", "MAX_VALUE", "", "i", "Ljava/lang/String;", "mTag", "k", "hourPickerScrollState", "o", "minPickerScrollState", "p", "secPickerScrollState", "<init>", "()V", "r", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HMSPickerDialog extends AppCompatDialogFragment implements View.OnClickListener {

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

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int hourPickerScrollState;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int minPickerScrollState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int secPickerScrollState;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f64557q = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int currentTime = 60;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int MAX_VALUE = 86399;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mTag = "";

    private final void Rc() {
        if (kotlin.jvm.internal.j.c(this.mTag, "tag_action_delay_offset") && this.hourPickerScrollState == 0 && this.minPickerScrollState == 0 && this.secPickerScrollState == 0 && Tc() == 0) {
            NumberPickerView numberPickerView = this.minPicker;
            if (numberPickerView == null) {
                kotlin.jvm.internal.j.y("minPicker");
                numberPickerView = null;
            }
            numberPickerView.Y(1);
        }
    }

    private final int Tc() {
        NumberPickerView numberPickerView = this.hourPicker;
        NumberPickerView numberPickerView2 = null;
        if (numberPickerView == null) {
            kotlin.jvm.internal.j.y("hourPicker");
            numberPickerView = null;
        }
        int value = 3600 * numberPickerView.getValue();
        NumberPickerView numberPickerView3 = this.minPicker;
        if (numberPickerView3 == null) {
            kotlin.jvm.internal.j.y("minPicker");
            numberPickerView3 = null;
        }
        int value2 = value + (60 * numberPickerView3.getValue());
        NumberPickerView numberPickerView4 = this.secPicker;
        if (numberPickerView4 == null) {
            kotlin.jvm.internal.j.y("secPicker");
        } else {
            numberPickerView2 = numberPickerView4;
        }
        return value2 + numberPickerView2.getValue();
    }

    private final void Uc(Dialog dialog) {
        View viewInflate;
        if (n00.a.d(getContext())) {
            viewInflate = LayoutInflater.from(getContext()).inflate(rz.g.dialog_h_m_s_picker_rtl, (ViewGroup) null);
            kotlin.jvm.internal.j.g(viewInflate, "{\n            LayoutInfl…cker_rtl, null)\n        }");
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(rz.g.dialog_h_m_s_picker, (ViewGroup) null);
            kotlin.jvm.internal.j.g(viewInflate, "{\n            LayoutInfl…s_picker, null)\n        }");
        }
        dialog.requestWindowFeature(1);
        dialog.setContentView(viewInflate);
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
        cd(viewInflate);
        Vc();
    }

    private final void Vc() {
        NumberPickerView numberPickerView = this.hourPicker;
        NumberPickerView numberPickerView2 = null;
        if (numberPickerView == null) {
            kotlin.jvm.internal.j.y("hourPicker");
            numberPickerView = null;
        }
        numberPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.libbaseui.base.widget.d
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView3, int i11) {
                HMSPickerDialog.Wc(this.f65088a, numberPickerView3, i11);
            }
        });
        NumberPickerView numberPickerView3 = this.minPicker;
        if (numberPickerView3 == null) {
            kotlin.jvm.internal.j.y("minPicker");
            numberPickerView3 = null;
        }
        numberPickerView3.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.libbaseui.base.widget.e
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView4, int i11) {
                HMSPickerDialog.Yc(this.f65094a, numberPickerView4, i11);
            }
        });
        NumberPickerView numberPickerView4 = this.secPicker;
        if (numberPickerView4 == null) {
            kotlin.jvm.internal.j.y("secPicker");
        } else {
            numberPickerView2 = numberPickerView4;
        }
        numberPickerView2.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.libbaseui.base.widget.f
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView5, int i11) {
                HMSPickerDialog.Zc(this.f65126a, numberPickerView5, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wc(HMSPickerDialog this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.hourPickerScrollState = i11;
        this$0.Rc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(HMSPickerDialog this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.minPickerScrollState = i11;
        this$0.Rc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(HMSPickerDialog this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.secPickerScrollState = i11;
        this$0.Rc();
    }

    private final void cd(View view) {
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
        } else {
            numberPickerView = numberPickerView7;
        }
        numberPickerView.S(v.o());
        gd(this.currentTime);
    }

    private final void gd(int i11) {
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
    }

    public void _$_clearFindViewByIdCache() {
        this.f64557q.clear();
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
        if (arguments != null) {
            this.currentTime = arguments.getInt("time") == 0 ? 60 : arguments.getInt("time");
            String string = arguments.getString("tag");
            if (string == null) {
                string = "";
            } else {
                kotlin.jvm.internal.j.g(string, "getString(BUNDLI_FLAG_TAG) ?: \"\"");
            }
            this.mTag = string;
        }
        Dialog dialog = new Dialog(requireActivity(), rz.j.BottomDialog);
        Uc(dialog);
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
