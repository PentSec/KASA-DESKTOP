package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.databinding.FragmentSelectCustomTimeBinding;
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectCustomTimeFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002?@B\u0007¢\u0006\u0004\b>\u00102J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016J\u0014\u0010\"\u001a\u00020\u00072\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 H\u0016J\u000e\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#J\u000e\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u001c\u00103\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b0\u0010*\u0012\u0004\b1\u00102R\u0016\u00105\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u0018\u00108\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:¨\u0006A"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment;", "Lcom/tplink/libbaseui/base/view/bottomsheet/MVVMBaseDialogFragment;", "Lcom/tplink/iot/databinding/FragmentSelectCustomTimeBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/ItemSunriseSunsetSetting$b;", "Lcom/tplink/libbaseui/base/widget/InnerTimePicker$a;", "Lcom/tplink/libbaseui/base/widget/TimeOffsetPickerDialog$a;", "Lpf0/j;", "Wc", "Vc", "", "visible", "kd", "", "offset", "", "Yc", "cd", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Landroid/view/View;", "v", "onClick", "view", "onOffsetSettingClick", "Lcom/tplink/libbaseui/base/widget/TimeOffsetPickerDialog;", "minutes", "I5", "R1", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Jc", "Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment$b;", "callback", "gd", "Landroidx/fragment/app/FragmentManager;", "fm", "jd", "i", "I", "mSunriseOffset", "k", "mSunsetOffset", "o", "mCustomMinutes", "p", "getMTimeType$annotations", "()V", "mTimeType", "q", "mRequestTimeType", "r", "Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment$b;", "mTimeSelectedCallback", "Pc", "()Z", "isHeightMatchParent", "Uc", "isTopRoundCorner", "<init>", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectCustomTimeFragment extends MVVMBaseDialogFragment<FragmentSelectCustomTimeBinding> implements View.OnClickListener, ItemSunriseSunsetSetting.b, InnerTimePicker.a, TimeOffsetPickerDialog.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mSunriseOffset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mSunsetOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mCustomMinutes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mTimeType;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private b mTimeSelectedCallback;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57075s = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mRequestTimeType = 1;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.SelectCustomTimeFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectCustomTimeFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment$a;", "", "", "timeType", "timeOffset", "requestTimeType", "Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment;", "a", "", "ARG_REQUEST_TIME_TYPE", "Ljava/lang/String;", "ARG_TIME_OFFSET", "ARG_TIME_TYPE", "REQUEST_END_TIME", "I", "REQUEST_START_TIME", "TAG", "TAG_SUNRISE_OFFSET_PICKER", "TAG_SUNSET_OFFSET_PICKER", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SelectCustomTimeFragment a(@SmartPeriodSetting.TimeType int timeType, int timeOffset, int requestTimeType) {
            SelectCustomTimeFragment selectCustomTimeFragment = new SelectCustomTimeFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("TimeTypeArg", timeType);
            bundle.putInt("TimeOffsetArg", timeOffset);
            bundle.putInt("RequestTimeTypeArg", requestTimeType);
            selectCustomTimeFragment.setArguments(bundle);
            return selectCustomTimeFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SelectCustomTimeFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/SelectCustomTimeFragment$b;", "", "", "timeType", "offsetMin", "requestTimeType", "Lpf0/j;", "da", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void da(@SmartPeriodSetting.TimeType int i11, int i12, int i13);
    }

    private final void Vc() {
        getMBinding().f34677b.setChecked(false);
        getMBinding().f34678c.setChecked(false);
        getMBinding().f34679d.setChecked(false);
    }

    private final void Wc() {
        Bundle arguments = getArguments();
        this.mTimeType = arguments != null ? arguments.getInt("TimeTypeArg", 0) : 0;
        Bundle arguments2 = getArguments();
        int i11 = arguments2 != null ? arguments2.getInt("TimeOffsetArg") : 0;
        int i12 = this.mTimeType;
        if (i12 == 0) {
            this.mCustomMinutes = i11;
        } else if (i12 == 1) {
            this.mSunriseOffset = i11;
        } else if (i12 == 2) {
            this.mSunsetOffset = i11;
        }
        Bundle arguments3 = getArguments();
        this.mRequestTimeType = arguments3 != null ? arguments3.getInt("RequestTimeTypeArg", 1) : 1;
    }

    private final String Yc(int offset) {
        String strQ = com.tplink.libbaseui.base.utils.y.q(getContext(), offset);
        kotlin.jvm.internal.j.g(strQ, "getTimeOffsetFormatStr(context, offset)");
        return strQ;
    }

    public static final SelectCustomTimeFragment Zc(@SmartPeriodSetting.TimeType int i11, int i12, int i13) {
        return INSTANCE.a(i11, i12, i13);
    }

    private final void cd() {
        int i11 = this.mTimeType;
        int i12 = i11 != 1 ? i11 != 2 ? this.mCustomMinutes : this.mSunsetOffset : this.mSunriseOffset;
        b bVar = this.mTimeSelectedCallback;
        if (bVar != null) {
            bVar.da(i11, i12, this.mRequestTimeType);
        }
        dismissAllowingStateLoss();
    }

    private final void kd(boolean z11) {
        InnerTimePicker innerTimePicker = getMBinding().f34676a;
        kotlin.jvm.internal.j.g(innerTimePicker, "mBinding.innerTimeSelectView");
        innerTimePicker.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog.a
    public void I5(TimeOffsetPickerDialog timeOffsetPickerDialog, int i11) {
        if (timeOffsetPickerDialog == null) {
            return;
        }
        if (kotlin.jvm.internal.j.c(timeOffsetPickerDialog.getTag(), "tag_sunrise_offset_picker")) {
            this.mSunriseOffset = i11;
            this.mTimeType = 1;
            getMBinding().f34678c.setOffset(Yc(i11));
        } else if (kotlin.jvm.internal.j.c(timeOffsetPickerDialog.getTag(), "tag_sunset_offset_picker")) {
            this.mSunsetOffset = i11;
            this.mTimeType = 2;
            getMBinding().f34679d.setOffset(Yc(i11));
        }
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment
    public void Jc(BottomSheetBehavior<?> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.setHideable(false);
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment
    /* JADX INFO: renamed from: Pc */
    public boolean getIsHeightMatchParent() {
        return true;
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
    public void R1() {
        this.mCustomMinutes = getMBinding().f34676a.getMinutesOfDay();
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment
    /* JADX INFO: renamed from: Uc */
    public boolean getIsTopRoundCorner() {
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment
    public void _$_clearFindViewByIdCache() {
        this.f57075s.clear();
    }

    public final void gd(b callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mTimeSelectedCallback = callback;
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_select_custom_time;
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment
    public void initView() {
        String string = this.mRequestTimeType == 2 ? getString(R.string.common_end_time) : getString(R.string.common_start_time);
        kotlin.jvm.internal.j.g(string, "if (mRequestTimeType == …mon_start_time)\n        }");
        getMBinding().f34683i.setText(string);
        getMBinding().d(this);
        getMBinding().f34677b.setOnOffsetSettingClickListener(this);
        getMBinding().f34678c.setOnOffsetSettingClickListener(this);
        getMBinding().f34679d.setOnOffsetSettingClickListener(this);
        InnerTimePicker innerTimePicker = getMBinding().f34676a;
        innerTimePicker.setOnTimePickerChangeListener(this);
        innerTimePicker.setMinuteOfDay(this.mCustomMinutes);
        Vc();
        int i11 = this.mTimeType;
        if (i11 == 1) {
            getMBinding().f34678c.setChecked(true);
            getMBinding().f34678c.setOffset(Yc(this.mSunriseOffset));
            kd(false);
        } else if (i11 != 2) {
            getMBinding().f34677b.setChecked(true);
            kd(true);
        } else {
            getMBinding().f34679d.setChecked(true);
            getMBinding().f34679d.setOffset(Yc(this.mSunsetOffset));
            kd(false);
        }
    }

    public final void jd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        if (fm2.findFragmentByTag("SelectCustomTimeFragment") != null) {
            return;
        }
        show(fm2, "SelectCustomTimeFragment");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_custom) {
            this.mTimeType = 0;
            Vc();
            getMBinding().f34677b.setChecked(true);
            kd(true);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sunrise) {
            this.mTimeType = 1;
            Vc();
            getMBinding().f34678c.setChecked(true);
            kd(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sunset) {
            this.mTimeType = 2;
            Vc();
            getMBinding().f34679d.setChecked(true);
            kd(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_close) {
            dismissAllowingStateLoss();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_save) {
            cd();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Wc();
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.MVVMBaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.ItemSunriseSunsetSetting.b
    public void onOffsetSettingClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sunrise) {
            com.tplink.libbaseui.base.utils.x.c(getChildFragmentManager(), this.mSunriseOffset, this, "tag_sunrise_offset_picker");
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_sunset) {
            com.tplink.libbaseui.base.utils.x.c(getChildFragmentManager(), this.mSunsetOffset, this, "tag_sunset_offset_picker");
        }
    }
}
