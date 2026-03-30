package com.tplink.iot.devices.dimmerplug.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentWifiSwitchWhatIsThisBinding;
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DimmerPlugWhatIsThisFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugWhatIsThisFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchWhatIsThisBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugWhatIsThisFragment extends BaseBottomSheetFragment<FragmentWifiSwitchWhatIsThisBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f39847g = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(DimmerPlugWhatIsThisFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(DimmerPlugWhatIsThisFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.devices.dimmerplug.view.DimmerPlugFindMinLightLevelActivity");
        ((DimmerPlugFindMinLightLevelActivity) activity).gotoActivity(DeviceTypeListActivity.class);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f39847g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_what_is_this;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topSpacedPixels(wb0.a.a(getContext(), 44.0f)).cancelable(true).skipCollapsed(true).fullscreen(false).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f36101a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugWhatIsThisFragment.gd(this.f39892a, view);
            }
        });
        Context context = getContext();
        if (context != null) {
            TextView textView = getMBinding().f36102b;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.additional_information_can_be_found_by_visiting_support);
            kotlin.jvm.internal.j.g(string, "getString(R.string.addit…ound_by_visiting_support)");
            String str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.visiting_support)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            com.tplink.iot.Utils.w0.j(textView, str, getString(R.string.visiting_support), ContextCompat.getColor(context, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.devices.dimmerplug.view.w0
                @Override // com.tplink.iot.Utils.w0.i
                public final void d() {
                    DimmerPlugWhatIsThisFragment.jd(this.f39894a);
                }
            });
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
