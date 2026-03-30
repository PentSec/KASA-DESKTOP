package com.tplink.iot.kasahome.view.dialog;

import ac0.a;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentTapoDeviceRemoveKasaPromptBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TapoDeviceRemoveKasaPromptFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002./B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\r\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\n0\fH\u0002J\u0012\u0010\u000e\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\n0\fH\u0002J\u0012\u0010\u000f\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\n0\fH\u0002J\u0012\u0010\u0010\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\n0\fH\u0002J\u0016\u0010\u0013\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002J\"\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u0004H\u0016J\u0012\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010!\u001a\u00020\nH\u0016J\u000e\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u00060"}, d2 = {"Lcom/tplink/iot/kasahome/view/dialog/TapoDeviceRemoveKasaPromptFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTapoDeviceRemoveKasaPromptBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "kd", "qd", "rd", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "pd", "", "Zc", "jd", "cd", "gd", "", "textList", "yd", "", "number", "text", "", "visible", "ud", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "initView", "Landroid/view/View;", "v", "onClick", "getTagName", "Lcom/tplink/iot/kasahome/view/dialog/TapoDeviceRemoveKasaPromptFragment$b;", "callback", "td", "g", "Ljava/lang/String;", "mDeviceId", "i", "Lcom/tplink/iot/kasahome/view/dialog/TapoDeviceRemoveKasaPromptFragment$b;", "mOnItemRemoveCallback", "<init>", "()V", "o", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoDeviceRemoveKasaPromptFragment extends BaseBottomSheetFragment<FragmentTapoDeviceRemoveKasaPromptBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private b mOnItemRemoveCallback;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f45755k = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceId = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasahome.view.dialog.TapoDeviceRemoveKasaPromptFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoDeviceRemoveKasaPromptFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasahome/view/dialog/TapoDeviceRemoveKasaPromptFragment$a;", "", "", "deviceId", "Lcom/tplink/iot/kasahome/view/dialog/TapoDeviceRemoveKasaPromptFragment;", "a", "ARG_DEVICE_ID", "Ljava/lang/String;", "", "MAX_TIP_NUMBER", "I", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final TapoDeviceRemoveKasaPromptFragment a(String deviceId) {
            j.h(deviceId, "deviceId");
            TapoDeviceRemoveKasaPromptFragment tapoDeviceRemoveKasaPromptFragment = new TapoDeviceRemoveKasaPromptFragment();
            Bundle bundle = new Bundle();
            bundle.putString("Arg.DeviceId", deviceId);
            tapoDeviceRemoveKasaPromptFragment.setArguments(bundle);
            return tapoDeviceRemoveKasaPromptFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TapoDeviceRemoveKasaPromptFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasahome/view/dialog/TapoDeviceRemoveKasaPromptFragment$b;", "", "", "deviceId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(String str);
    }

    private final void Zc(List<String> list) {
        String string = getString(R.string.remove_device_common_tips1);
        j.g(string, "getString(R.string.remove_device_common_tips1)");
        list.add(string);
    }

    private final void cd(List<String> list) {
        String string = getString(R.string.remove_device_common_tips3);
        j.g(string, "getString(R.string.remove_device_common_tips3)");
        list.add(string);
    }

    private final void gd(List<String> list) {
        String string = getString(R.string.remove_devices_common_from_owner);
        j.g(string, "getString(R.string.remov…evices_common_from_owner)");
        list.add(string);
    }

    private final void jd(List<String> list) {
        String string = m.i() ? getString(R.string.smart_plug_kp125_remove_detail_3) : getString(R.string.remove_devices_tip_third_party_services);
        j.g(string, "if (BuildConfigUtils.isK…tip_third_party_services)");
        list.add(string);
    }

    private final void kd() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("Arg.DeviceId", "") : null;
        this.mDeviceId = string != null ? string : "";
    }

    private final String pd(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            String string = getString(R.string.common_unknown_device);
            j.g(string, "getString(R.string.common_unknown_device)");
            return string;
        }
        if (baseALIoTDevice.isHub()) {
            String string2 = getString(R.string.smart_hub);
            j.g(string2, "getString(R.string.smart_hub)");
            return string2;
        }
        if (baseALIoTDevice.isTapoProtocolEnergy()) {
            String string3 = getString(R.string.smart_thermostat);
            j.g(string3, "getString(R.string.smart_thermostat)");
            return string3;
        }
        if (baseALIoTDevice.isTapoProtocolPlug()) {
            String string4 = getString(R.string.smart_plug);
            j.g(string4, "getString(R.string.smart_plug)");
            return string4;
        }
        if (baseALIoTDevice.isTapoProtocolSwitch()) {
            String string5 = getString(R.string.smart_switch);
            j.g(string5, "getString(R.string.smart_switch)");
            return string5;
        }
        if (baseALIoTDevice.isTapoSensor()) {
            String string6 = getString(R.string.smart_sensor_tapo);
            j.g(string6, "getString(R.string.smart_sensor_tapo)");
            return string6;
        }
        String string7 = getString(R.string.home_menu_add_device);
        j.g(string7, "getString(R.string.home_menu_add_device)");
        return string7;
    }

    private final void qd() {
        List<TCDeviceUserInfoBean> userInfo;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(a.h(this.mDeviceId));
        String strPd = pd(baseALIoTDeviceW0);
        getMBinding().f35713v.setTitleText(getString(R.string.smart_device_remove_title, strPd));
        getMBinding().f35712s.setText(getString(R.string.smart_device_remove_desc, strPd));
        if (baseALIoTDeviceW0 == null) {
            yd(r.i());
            return;
        }
        boolean z11 = !baseALIoTDeviceW0.isUserRoleTypeDevice();
        ArrayList arrayList = new ArrayList();
        if (baseALIoTDeviceW0.isHub()) {
            String string = getString(R.string.remove_device_hub);
            j.g(string, "getString(R.string.remove_device_hub)");
            arrayList.add(string);
            String string2 = getString(R.string.remove_device_hub_remove_child);
            j.g(string2, "getString(R.string.remove_device_hub_remove_child)");
            arrayList.add(string2);
            jd(arrayList);
            cd(arrayList);
        } else if (baseALIoTDeviceW0.isTapoProtocolSwitch()) {
            if (z11 && !m.i()) {
                String string3 = getString(R.string.remove_device_double_switch);
                j.g(string3, "getString(R.string.remove_device_double_switch)");
                arrayList.add(string3);
            }
            Zc(arrayList);
            jd(arrayList);
            cd(arrayList);
        } else if ((baseALIoTDeviceW0.isTapoPowerStrip() && z11) || ((baseALIoTDeviceW0 instanceof ALKasaDevice) && td0.b.y(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext()))) {
            String string4 = getString(R.string.remove_device_outlet);
            j.g(string4, "getString(R.string.remove_device_outlet)");
            arrayList.add(string4);
            Zc(arrayList);
            jd(arrayList);
            cd(arrayList);
        } else {
            Zc(arrayList);
            jd(arrayList);
            cd(arrayList);
        }
        if (baseALIoTDeviceW0.isCamera() && z11 && yz.b.g() && yz.b.h(baseALIoTDeviceW0.getDeviceIdMD5())) {
            String string5 = getString(R.string.remove_device_camera_if_has_subscription);
            j.g(string5, "getString(R.string.remov…mera_if_has_subscription)");
            arrayList.add(string5);
        }
        if (!baseALIoTDeviceW0.isKasa()) {
            DeviceManagerInfoBean deviceManagerInfo = baseALIoTDeviceW0.getDeviceManagerInfo();
            if (z11 && ((deviceManagerInfo == null || (userInfo = deviceManagerInfo.getUserInfo()) == null) ? 1 : userInfo.size()) - 1 > 0) {
                gd(arrayList);
            }
        }
        yd(arrayList);
    }

    private final void rd() {
        List<TCDeviceUserInfoBean> userInfo;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(a.h(this.mDeviceId));
        String strPd = pd(baseALIoTDeviceW0);
        getMBinding().f35713v.setTitleText(getString(R.string.smart_device_remove_title, strPd));
        getMBinding().f35712s.setText(getString(R.string.smart_device_remove_desc, strPd));
        if (baseALIoTDeviceW0 == null) {
            yd(r.i());
            return;
        }
        boolean z11 = !baseALIoTDeviceW0.isUserRoleTypeDevice();
        ArrayList arrayList = new ArrayList();
        if (baseALIoTDeviceW0.isHub()) {
            String string = getString(R.string.remove_device_hub);
            j.g(string, "getString(R.string.remove_device_hub)");
            arrayList.add(string);
            String string2 = getString(R.string.remove_device_hub_remove_child);
            j.g(string2, "getString(R.string.remove_device_hub_remove_child)");
            arrayList.add(string2);
            cd(arrayList);
            jd(arrayList);
        } else if (baseALIoTDeviceW0.isTapoProtocolSwitch()) {
            if (baseALIoTDeviceW0.isTapoSwitchStrip()) {
                String string3 = getString(R.string.remove_device_double_switch);
                j.g(string3, "getString(R.string.remove_device_double_switch)");
                arrayList.add(string3);
            } else {
                Zc(arrayList);
            }
            jd(arrayList);
            cd(arrayList);
        } else if ((baseALIoTDeviceW0.isTapoPowerStrip() && z11) || ((baseALIoTDeviceW0 instanceof ALKasaDevice) && td0.b.y(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext()))) {
            String string4 = getString(R.string.smart_plug_two_outlet_remove_detail_1);
            j.g(string4, "getString(R.string.smart…o_outlet_remove_detail_1)");
            arrayList.add(string4);
            String string5 = getString(R.string.smart_device_remove_detail_2);
            j.g(string5, "getString(R.string.smart_device_remove_detail_2)");
            arrayList.add(string5);
            jd(arrayList);
        } else if (baseALIoTDeviceW0.isTapoRemodelKasaPlug()) {
            String string6 = getString(R.string.smart_plug_two_outlet_remove_detail_1);
            j.g(string6, "getString(R.string.smart…o_outlet_remove_detail_1)");
            arrayList.add(string6);
            String string7 = getString(R.string.smart_device_remove_detail_2);
            j.g(string7, "getString(R.string.smart_device_remove_detail_2)");
            arrayList.add(string7);
            jd(arrayList);
        } else if (baseALIoTDeviceW0.isTapoSensor()) {
            Zc(arrayList);
            String string8 = getString(R.string.remove_device_tip_third_party_services);
            j.g(string8, "getString(R.string.remov…tip_third_party_services)");
            arrayList.add(string8);
            cd(arrayList);
        } else {
            Zc(arrayList);
            cd(arrayList);
            jd(arrayList);
        }
        if (baseALIoTDeviceW0.isCamera() && z11 && yz.b.g() && yz.b.h(baseALIoTDeviceW0.getDeviceIdMD5())) {
            String string9 = getString(R.string.remove_device_camera_if_has_subscription);
            j.g(string9, "getString(R.string.remov…mera_if_has_subscription)");
            arrayList.add(string9);
        }
        if (!baseALIoTDeviceW0.isKasa()) {
            DeviceManagerInfoBean deviceManagerInfo = baseALIoTDeviceW0.getDeviceManagerInfo();
            if (z11 && ((deviceManagerInfo == null || (userInfo = deviceManagerInfo.getUserInfo()) == null) ? 1 : userInfo.size()) - 1 > 0) {
                gd(arrayList);
            }
        }
        yd(arrayList);
    }

    public static final TapoDeviceRemoveKasaPromptFragment sd(String str) {
        return INSTANCE.a(str);
    }

    private final void ud(int i11, String str, boolean z11) {
        if (i11 == 1) {
            AppCompatImageView appCompatImageView = getMBinding().f35703e;
            j.g(appCompatImageView, "mBinding.imageBulletOneIcon");
            appCompatImageView.setVisibility(z11 ? 0 : 8);
            TextViewPlus showNumberPointView$lambda$0 = getMBinding().f35709p;
            j.g(showNumberPointView$lambda$0, "showNumberPointView$lambda$0");
            showNumberPointView$lambda$0.setVisibility(z11 ? 0 : 8);
            showNumberPointView$lambda$0.setText(str);
            return;
        }
        if (i11 == 2) {
            AppCompatImageView appCompatImageView2 = getMBinding().f35705g;
            j.g(appCompatImageView2, "mBinding.imageBulletTwoIcon");
            appCompatImageView2.setVisibility(z11 ? 0 : 8);
            TextViewPlus showNumberPointView$lambda$1 = getMBinding().f35711r;
            j.g(showNumberPointView$lambda$1, "showNumberPointView$lambda$1");
            showNumberPointView$lambda$1.setVisibility(z11 ? 0 : 8);
            showNumberPointView$lambda$1.setText(str);
            return;
        }
        if (i11 == 3) {
            AppCompatImageView appCompatImageView3 = getMBinding().f35704f;
            j.g(appCompatImageView3, "mBinding.imageBulletThreeIcon");
            appCompatImageView3.setVisibility(z11 ? 0 : 8);
            TextViewPlus showNumberPointView$lambda$2 = getMBinding().f35710q;
            j.g(showNumberPointView$lambda$2, "showNumberPointView$lambda$2");
            showNumberPointView$lambda$2.setVisibility(z11 ? 0 : 8);
            showNumberPointView$lambda$2.setText(str);
            return;
        }
        if (i11 == 4) {
            AppCompatImageView appCompatImageView4 = getMBinding().f35702d;
            j.g(appCompatImageView4, "mBinding.imageBulletFourIcon");
            appCompatImageView4.setVisibility(z11 ? 0 : 8);
            TextViewPlus showNumberPointView$lambda$3 = getMBinding().f35708o;
            j.g(showNumberPointView$lambda$3, "showNumberPointView$lambda$3");
            showNumberPointView$lambda$3.setVisibility(z11 ? 0 : 8);
            showNumberPointView$lambda$3.setText(str);
            return;
        }
        if (i11 != 5) {
            return;
        }
        AppCompatImageView appCompatImageView5 = getMBinding().f35701c;
        j.g(appCompatImageView5, "mBinding.imageBulletFiveIcon");
        appCompatImageView5.setVisibility(z11 ? 0 : 8);
        TextViewPlus showNumberPointView$lambda$4 = getMBinding().f35707k;
        j.g(showNumberPointView$lambda$4, "showNumberPointView$lambda$4");
        showNumberPointView$lambda$4.setVisibility(z11 ? 0 : 8);
        showNumberPointView$lambda$4.setText(str);
    }

    private final void yd(List<String> list) {
        for (int i11 = 1; i11 < 6; i11++) {
            int i12 = i11 - 1;
            if (i12 >= 0 && i12 < list.size()) {
                ud(i11, list.get(i12), true);
            } else {
                ud(i11, "", false);
            }
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f45755k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_tapo_device_remove_kasa_prompt;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(false).fullscreen(true).skipCollapsed(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public String getTagName() {
        return "TapoDeviceRemovePromptFragment";
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
        View viewFindViewById = getMBinding().getRoot().findViewById(R.id.image_nav_icon);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        kd();
        if (m.i()) {
            rd();
        } else {
            qd();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_icon) {
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_delete_device) {
            b bVar = this.mOnItemRemoveCallback;
            if (bVar != null) {
                bVar.a(this.mDeviceId);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void td(b callback) {
        j.h(callback, "callback");
        this.mOnItemRemoveCallback = callback;
    }
}
