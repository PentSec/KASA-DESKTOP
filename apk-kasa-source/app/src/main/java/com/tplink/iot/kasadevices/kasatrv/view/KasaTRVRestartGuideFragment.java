package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.View;
import android.widget.ImageView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentKasaTrvRestartGuideBinding;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVRestartGuideFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVRestartGuideFragment;", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "Lcom/tplink/iot/databinding/FragmentKasaTrvRestartGuideBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVRestartGuideFragment extends BaseRestartGuideFragment<FragmentKasaTrvRestartGuideBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f43344o = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(KasaTRVRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43344o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_trv_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentKasaTrvRestartGuideBinding fragmentKasaTrvRestartGuideBinding = (FragmentKasaTrvRestartGuideBinding) getMBinding();
        if (getMIsShowTopContent()) {
            TextViewPlus tvTitle = fragmentKasaTrvRestartGuideBinding.f33363i;
            kotlin.jvm.internal.j.g(tvTitle, "tvTitle");
            tvTitle.setVisibility(8);
            ImageView imgClose = fragmentKasaTrvRestartGuideBinding.f33358c;
            kotlin.jvm.internal.j.g(imgClose, "imgClose");
            imgClose.setVisibility(8);
        }
        TextViewPlus textViewPlus = fragmentKasaTrvRestartGuideBinding.f33362g;
        com.tplink.iot.Utils.w0.b(textViewPlus, textViewPlus.getText().toString(), String.valueOf(3), 1.3f);
        fragmentKasaTrvRestartGuideBinding.f33363i.setText(R.string.restart_your_device);
        fragmentKasaTrvRestartGuideBinding.f33358c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVRestartGuideFragment.gd(this.f44076a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
