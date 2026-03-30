package com.tplink.iot.view.home.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentDebugTextContentBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import g80.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import qz.b;
import qz.c;
import qz.d;

/* JADX INFO: compiled from: DeviceOfflineReasonFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0017J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/home/dialog/DeviceOfflineReasonFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentDebugTextContentBinding;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "g", "Ljava/lang/String;", "mDeviceIdMD5", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceOfflineReasonFragment extends BaseBottomSheetFragment<FragmentDebugTextContentBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f50769i = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f50769i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_debug_text_content;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).skipCollapsed(true).fullscreen(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        getMBinding().f32555b.setText("设备离线原因");
        c cVarC = d.c(this.mDeviceIdMD5);
        b bVarB = cVarC != null ? cVarC.b() : null;
        if (bVarB == null) {
            getMBinding().f32554a.setText("null");
            return;
        }
        if (bVarB instanceof b.g) {
            getMBinding().f32554a.setText(((b.g) bVarB).getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            return;
        }
        if (bVarB instanceof b.C0694b) {
            getMBinding().f32554a.setText(((b.C0694b) bVarB).getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            return;
        }
        if (bVarB instanceof b.c) {
            TextView textView = getMBinding().f32554a;
            StringBuilder sb2 = new StringBuilder();
            b.c cVar = (b.c) bVarB;
            sb2.append(cVar.getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            sb2.append(". 错误码：");
            sb2.append(cVar.getErrCode());
            sb2.append("\n\n");
            sb2.append(l.a(cVarC.getThrowable()));
            textView.setText(sb2.toString());
            return;
        }
        if (bVarB instanceof b.f) {
            TextView textView2 = getMBinding().f32554a;
            StringBuilder sb3 = new StringBuilder();
            b.f fVar = (b.f) bVarB;
            sb3.append(fVar.getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            sb3.append(". 错误码：");
            sb3.append(fVar.getErrCode());
            sb3.append("\n\n");
            sb3.append(l.a(cVarC.getThrowable()));
            textView2.setText(sb3.toString());
            return;
        }
        if (bVarB instanceof b.d) {
            TextView textView3 = getMBinding().f32554a;
            StringBuilder sb4 = new StringBuilder();
            b.d dVar = (b.d) bVarB;
            sb4.append(dVar.getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            sb4.append(". 错误码：");
            sb4.append(dVar.getErrCode());
            sb4.append("\n\n");
            sb4.append(l.a(cVarC.getThrowable()));
            textView3.setText(sb4.toString());
            return;
        }
        if (bVarB instanceof b.a) {
            TextView textView4 = getMBinding().f32554a;
            StringBuilder sb5 = new StringBuilder();
            b.a aVar = (b.a) bVarB;
            sb5.append(aVar.getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            sb5.append(". 错误码：");
            sb5.append(aVar.getErrCode());
            sb5.append("\n\n");
            sb5.append(l.a(cVarC.getThrowable()));
            textView4.setText(sb5.toString());
            return;
        }
        if (bVarB instanceof b.e) {
            TextView textView5 = getMBinding().f32554a;
            StringBuilder sb6 = new StringBuilder();
            b.e eVar = (b.e) bVarB;
            sb6.append(eVar.getCom.tplink.cloud.bean.push.params.NotificationMsgParam.MessageQueryDirection.DESC java.lang.String());
            sb6.append(". 错误码：");
            sb6.append(eVar.getErrCode());
            sb6.append("\n\n");
            sb6.append(l.a(cVarC.getThrowable()));
            textView5.setText(sb6.toString());
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
