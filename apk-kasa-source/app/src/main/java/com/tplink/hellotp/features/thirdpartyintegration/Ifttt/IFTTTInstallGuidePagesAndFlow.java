package com.tplink.hellotp.features.thirdpartyintegration.Ifttt;

import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplinkra.common.utils.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IFTTTInstallGuidePagesAndFlow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, Integer> f21139a = new HashMap();

    public enum IFTTTPageState {
        BUTTON,
        SUBTEXT,
        BACK,
        EXIT,
        OPEN_IFTTT_APP
    }

    public IFTTTInstallGuidePagesAndFlow() {
        b();
    }

    private void b() {
        IFTTTPageState iFTTTPageState = IFTTTPageState.BUTTON;
        a(21, iFTTTPageState, -5);
        IFTTTPageState iFTTTPageState2 = IFTTTPageState.BACK;
        a(21, iFTTTPageState2, -2);
        a(20, iFTTTPageState2, -2);
        a(40, iFTTTPageState2, -3);
        a(41, iFTTTPageState2, -3);
        a(42, iFTTTPageState2, -3);
        a(43, iFTTTPageState2, -3);
        a(43, iFTTTPageState, -6);
        a(43, IFTTTPageState.SUBTEXT, -7);
    }

    public void a(int i11, IFTTTPageState iFTTTPageState, int i12) {
        this.f21139a.put(e(i11, iFTTTPageState), Integer.valueOf(i12));
    }

    public int c(int i11, IFTTTPageState iFTTTPageState) {
        Integer num;
        String strE = e(i11, iFTTTPageState);
        if (TextUtils.a(strE) || !this.f21139a.containsKey(strE) || (num = this.f21139a.get(strE)) == null) {
            return -4;
        }
        return num.intValue();
    }

    public List<BaseInstallGuideViewModel> d(int i11) {
        ArrayList arrayList = new ArrayList();
        if (i11 == 0) {
            arrayList.add(new BaseInstallGuideViewModel(p.before_we_start_title, p.ifttt_before_start_message, h.ifft_screen1));
            arrayList.add(new BaseInstallGuideViewModel(p.ifttt_use_unique_names_title, p.ifttt_use_unique_names_message, h.ifft_screen2));
        } else if (i11 == 1) {
            arrayList.add(new BaseInstallGuideViewModel(p.ifttt_open_app_title, p.ifttt_open_app_message, h.ifft_screen3));
            arrayList.add(new BaseInstallGuideViewModel(p.ifttt_connect_kasa_title, p.ifttt_connect_kasa_message, h.ifft_screen4));
            arrayList.add(new BaseInstallGuideViewModel(p.ifttt_pick_applets_title, p.ifttt_pick_applets_message, h.ifft_screen5));
            arrayList.add(new BaseInstallGuideViewModel(p.ifttt_create_applet_title, p.ifttt_create_applet_message, h.ifft_screen6));
        }
        return arrayList;
    }

    public String e(int i11, IFTTTPageState iFTTTPageState) {
        return i11 + iFTTTPageState.name();
    }
}
