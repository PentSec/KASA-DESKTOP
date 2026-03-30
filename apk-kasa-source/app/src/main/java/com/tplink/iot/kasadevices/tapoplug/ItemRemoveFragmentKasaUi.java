package com.tplink.iot.kasadevices.tapoplug;

import ac0.a;
import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.FragmentDeviceRemoveKasaUiBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItemRemoveFragmentKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/ItemRemoveFragmentKasaUi;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentDeviceRemoveKasaUiBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Zc", "cd", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "initView", "Landroid/view/View;", "v", "onClick", "", "getTagName", "g", "Ljava/lang/String;", "mDeviceOrGroupId", "", "i", "Z", "mIsGroup", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ItemRemoveFragmentKasaUi extends BaseBottomSheetFragment<FragmentDeviceRemoveKasaUiBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsGroup;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f44901k = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceOrGroupId = "";

    private final void Zc() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_or_group_id", "") : null;
        this.mDeviceOrGroupId = string != null ? string : "";
        Bundle arguments2 = getArguments();
        boolean z11 = false;
        if (arguments2 != null && arguments2.getBoolean("is_group", false)) {
            z11 = true;
        }
        this.mIsGroup = z11;
    }

    private final void cd() {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(a.h(this.mDeviceOrGroupId));
        if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isTapoProtocolSwitch()) {
            return;
        }
        getMBinding().f32620p.setText(getString(R.string.remove_device_from_group));
        getMBinding().f32618k.setText(getString(R.string.remove_device_instr));
        getMBinding().f32615f.setText(getString(R.string.remove_device_common_tips1));
        getMBinding().f32617i.setText(getString(R.string.remove_device_tip_third_party_services));
        getMBinding().f32616g.setText(getString(R.string.remove_device_common_tips3));
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f44901k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_device_remove_kasa_ui;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public String getTagName() {
        return "DeviceRemoveFragment";
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f32610a.setOnClickListener(this);
        getMBinding().f32611b.setOnClickListener(this);
        Zc();
        cd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.close_button) {
            dismissAllowingStateLoss();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove_device) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
