package com.tplink.iot.devices.wifiswitch.view.dimmingcalibration;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentWifiSwitchWhatIsThisBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchWhatIsThisFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/dimmingcalibration/WiFiSwitchWhatIsThisFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchWhatIsThisBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchWhatIsThisFragment extends BaseBottomSheetFragment<FragmentWifiSwitchWhatIsThisBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f41926g = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(WiFiSwitchWhatIsThisFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(Context context, WiFiSwitchWhatIsThisFragment this$0) {
        kotlin.jvm.internal.j.h(context, "$context");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivity(new Intent(context, (Class<?>) FeedbackActivity.class));
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f41926g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_what_is_this;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().cancelable(true).skipCollapsed(true).fullscreen(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f36101a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchWhatIsThisFragment.gd(this.f41957a, view);
            }
        });
        TextView textView = getMBinding().f36102b;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.additional_information_can_be_found_by_visiting_support);
        kotlin.jvm.internal.j.g(string, "getString(R.string.addit…ound_by_visiting_support)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.visiting_support)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView.setText(str);
        final Context context = getContext();
        if (context != null) {
            TextView textView2 = getMBinding().f36102b;
            String string2 = getString(R.string.additional_information_can_be_found_by_visiting_support);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.addit…ound_by_visiting_support)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{getString(R.string.visiting_support)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            w0.j(textView2, str2, getString(R.string.visiting_support), ContextCompat.getColor(context, R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.devices.wifiswitch.view.dimmingcalibration.n0
                @Override // com.tplink.iot.Utils.w0.i
                public final void d() {
                    WiFiSwitchWhatIsThisFragment.jd(context, this);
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
