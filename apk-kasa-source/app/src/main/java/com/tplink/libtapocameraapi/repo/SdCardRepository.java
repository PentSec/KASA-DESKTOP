package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.HardDiskInfo;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SdCardFormatProgress;
import com.tplink.libtapocameranetwork.model.SettingComposite;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class SdCardRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MutableLiveData<MultiChildCameraSDCardInfos> f66173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MutableLiveData<String> f66174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Boolean> f66175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Boolean> f66176e;

    class a implements df0.l<Response<SettingComposite>, HardDiskInfo> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HardDiskInfo apply(Response<SettingComposite> response) throws Exception {
            if (response.getResult() == null || response.getResult().getHardDiskInfo() == null) {
                throw new Exception("hardDiskInfo is null");
            }
            return response.getResult().getHardDiskInfo();
        }
    }

    public SdCardRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66173b = new MutableLiveData<>();
        this.f66174c = new MutableLiveData<>();
        this.f66175d = new MutableLiveData<>();
        this.f66176e = new MutableLiveData<>();
    }

    @Nullable
    public static String K(String str, String str2) {
        float f11;
        float f12;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        String str3 = "MB";
        if (str2.contains("KB")) {
            str2 = Q(str2) + "MB";
        } else if (str2.contains("B") && !str2.contains("KB") && !str2.contains("MB") && !str2.contains("GB")) {
            str2 = "0MB";
        }
        if (str.contains("KB")) {
            str = Q(str) + "MB";
        } else if (str.contains("B") && !str.contains("KB") && !str.contains("MB") && !str.contains("GB")) {
            str = "0MB";
        }
        float f13 = 0.0f;
        try {
            f11 = Float.parseFloat(str.substring(0, str.length() - 2));
            try {
                f12 = Float.parseFloat(str2.substring(0, str2.length() - 2));
            } catch (NumberFormatException e11) {
                e = e11;
                e.printStackTrace();
                f12 = 0.0f;
            }
        } catch (NumberFormatException e12) {
            e = e12;
            f11 = 0.0f;
        }
        String str4 = str.contains("GB") ? "GB" : "MB";
        String str5 = str2.contains("GB") ? "GB" : "MB";
        if ("GB".equals(str4)) {
            f13 = "GB".equals(str5) ? f11 - f12 : ((f11 * 1024.0f) - f12) / 1024.0f;
            str3 = "GB";
        } else if ("MB".equals(str5)) {
            f13 = f11 - f12;
        } else {
            str3 = "";
        }
        String strReplace = String.format("%.2f", Float.valueOf(f13), Locale.US);
        if (strReplace.contains(SSLClient.COMMA)) {
            strReplace = strReplace.replace(SSLClient.COMMA, ".");
        }
        return strReplace + str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean L(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Response response) throws Exception {
        this.f66175d.postValue(Boolean.valueOf(OptionSwitch.isOn(((RecordPlanInfo) response.getResult()).getEnabled())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean N(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(RecordPlanInfo recordPlanInfo, io.reactivex.disposables.b bVar) throws Exception {
        this.f66175d.postValue(Boolean.valueOf(OptionSwitch.isOn(recordPlanInfo.getEnabled())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(RecordPlanInfo recordPlanInfo, Throwable th2) throws Exception {
        this.f66175d.postValue(Boolean.valueOf(!OptionSwitch.isOn(recordPlanInfo.getEnabled())));
    }

    public static float Q(String str) {
        float f11;
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        try {
            if (str.contains("GB")) {
                f11 = Float.parseFloat(str.replace("GB", "").trim()) * 1024.0f;
            } else if (str.contains("MB")) {
                f11 = Float.parseFloat(str.replace("MB", "").trim());
            } else {
                if (!str.contains("KB")) {
                    return 0.0f;
                }
                f11 = Float.parseFloat(str.replace("KB", "").trim()) / 1024.0f;
            }
            return f11;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0.0f;
        }
    }

    public static String R(float f11) {
        return f11 >= 1024.0f ? String.format(Locale.US, "%.2f GB", Float.valueOf(f11 / 1024.0f)) : f11 < 1.0f ? String.format(Locale.US, "%.2f KB", Float.valueOf(f11 * 1024.0f)) : String.format(Locale.US, "%.2f MB", Float.valueOf(f11));
    }

    public ze0.q<Boolean> E() {
        T t11;
        m20.e8 e8VarT = (!((TPCameraDeviceContext) this.mThingContext).isSubDevice() || (t11 = this.mThingContext) == 0 || ((TPCameraDeviceContext) t11).getIoTDevice() == null) ? t() : this.mClientManager.X0(((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getParentDeviceIDMD5());
        return e8VarT.p2().E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ug
            @Override // df0.l
            public final Object apply(Object obj) {
                return SdCardRepository.L((Boolean) obj);
            }
        });
    }

    public int F(String str, String str2) {
        return (int) ((((double) Q(str)) * 100.0d) / ((double) Q(str2)));
    }

    public ze0.q<Response<RecordPlanInfo>> G() {
        return t().W3().G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.rg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66607a.M((Response) obj);
            }
        });
    }

    public ze0.q<HardDiskInfo> H() {
        return t().Y3().R0(jf0.a.c()).o0(bf0.a.a()).i0(new a());
    }

    public ze0.q<Response<MultiChildCameraSDCardInfos>> I(String str) {
        return t().F2().p(new ArrayList());
    }

    public ze0.q<SdCardFormatProgress> J() {
        return t().Z3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Response<EmptyMap>> S(String str) {
        return t().F2().j(str);
    }

    public ze0.q<Boolean> T(boolean z11) {
        return t().r8(z11).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.vg
            @Override // df0.l
            public final Object apply(Object obj) {
                return SdCardRepository.N((Boolean) obj);
            }
        });
    }

    public ze0.q<Response> U(final RecordPlanInfo recordPlanInfo) {
        return t().N8(recordPlanInfo).H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.sg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66627a.O(recordPlanInfo, (io.reactivex.disposables.b) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.tg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66647a.P(recordPlanInfo, (Throwable) obj);
            }
        });
    }
}
