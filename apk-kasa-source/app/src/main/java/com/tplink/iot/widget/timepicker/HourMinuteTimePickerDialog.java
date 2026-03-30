package com.tplink.iot.widget.timepicker;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.DialogHourMinuteTimePickerBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.iot.widget.timepicker.HourMinuteTimePickerDialog;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HourMinuteTimePickerDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0013\u0016B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/DialogHourMinuteTimePickerBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$a;", "callback", "Pc", "a", "I", "mInitMinutes", "b", "Ljava/lang/Integer;", "mMinimumMin", "c", "mDefaultMin", "d", "Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$a;", "mCallback", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HourMinuteTimePickerDialog extends BaseBottomSheetDialog<DialogHourMinuteTimePickerBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mInitMinutes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Integer mMinimumMin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer mDefaultMin;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f63626e = new LinkedHashMap();

    /* JADX INFO: compiled from: HourMinuteTimePickerDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$a;", "", "", "minutes", "Lpf0/j;", "W8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void W8(int i11);
    }

    /* JADX INFO: renamed from: com.tplink.iot.widget.timepicker.HourMinuteTimePickerDialog$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HourMinuteTimePickerDialog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$b;", "", "", "initMinutes", "minimumMin", "defaultMin", "Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$a;", "callback", "Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog;", "a", "(ILjava/lang/Integer;Ljava/lang/Integer;Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog$a;)Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerDialog;", "", "ARG_DEFAULT_MINUTES", "Ljava/lang/String;", "ARG_INIT_MINUTES", "ARG_MINIMUM_MINUTES", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final HourMinuteTimePickerDialog a(int initMinutes, Integer minimumMin, Integer defaultMin, a callback) {
            Bundle bundle = new Bundle();
            bundle.putInt("HMPicker.InitMinutesArg", initMinutes);
            if (minimumMin != null) {
                bundle.putInt("HMPicker.MinMinutesArg", minimumMin.intValue());
            }
            if (defaultMin != null) {
                bundle.putInt("HMPicker.DefMinutesArg", defaultMin.intValue());
            }
            HourMinuteTimePickerDialog hourMinuteTimePickerDialog = new HourMinuteTimePickerDialog();
            hourMinuteTimePickerDialog.setArguments(bundle);
            if (callback != null) {
                hourMinuteTimePickerDialog.Pc(callback);
            }
            return hourMinuteTimePickerDialog;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lc(DialogHourMinuteTimePickerBinding this_run, HourMinuteTimePickerDialog this$0) {
        j.h(this_run, "$this_run");
        j.h(this$0, "this$0");
        this_run.f30849a.setTimeInMinutes(this$0.mInitMinutes);
    }

    public final void Pc(a callback) {
        j.h(callback, "callback");
        this.mCallback = callback;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f63626e.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f63626e;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.dialog_hour_minute_time_picker;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).skipCollapsed(true).cancelable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        final DialogHourMinuteTimePickerBinding mBinding = getMBinding();
        mBinding.d(this);
        Integer num = this.mMinimumMin;
        if (num != null) {
            mBinding.f30849a.setMinimumMinutes(num.intValue());
        }
        Integer num2 = this.mDefaultMin;
        if (num2 != null) {
            mBinding.f30849a.setDefaultMinutes(num2.intValue());
        }
        mBinding.f30849a.post(new Runnable() { // from class: pz.a
            @Override // java.lang.Runnable
            public final void run() {
                HourMinuteTimePickerDialog.Lc(mBinding, this);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_cancel) {
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_done) {
            int timeInMinutes = getMBinding().f30849a.getTimeInMinutes();
            a aVar = this.mCallback;
            if (aVar != null) {
                aVar.W8(timeInMinutes);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mInitMinutes = arguments.getInt("HMPicker.InitMinutesArg", 0);
            Object obj = arguments.get("HMPicker.MinMinutesArg");
            this.mMinimumMin = obj instanceof Integer ? (Integer) obj : null;
            Object obj2 = arguments.get("HMPicker.DefMinutesArg");
            this.mDefaultMin = obj2 instanceof Integer ? (Integer) obj2 : null;
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
