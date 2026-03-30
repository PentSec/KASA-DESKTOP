package com.tplink.iot.kasahome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.kasahome.CameraOffLineTroubleshootTapoStyleDialog;
import com.tplink.iot.view.quicksetup.base.d;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraOffLineTroubleshootTapoStyleDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002\u0017\u001aB\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/iot/kasahome/CameraOffLineTroubleshootTapoStyleDialog;", "Landroidx/fragment/app/DialogFragment;", "Lpf0/j;", "Tc", "Landroid/widget/TextView;", "textView", "gd", "Vc", "Uc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/iot/kasahome/CameraOffLineTroubleshootTapoStyleDialog$b;", "l", "cd", "a", "Landroid/view/View;", "troubleShootingContentView", "b", "Lcom/tplink/iot/kasahome/CameraOffLineTroubleshootTapoStyleDialog$b;", "removeDeviceListener", "", "c", "Ljava/lang/String;", Device.DEVICE_MODEL, "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraOffLineTroubleshootTapoStyleDialog extends DialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View troubleShootingContentView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private b removeDeviceListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f45523d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasahome.CameraOffLineTroubleshootTapoStyleDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraOffLineTroubleshootTapoStyleDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasahome/CameraOffLineTroubleshootTapoStyleDialog$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/iot/kasahome/CameraOffLineTroubleshootTapoStyleDialog;", "a", "", "EXTRA_DEVICE_MODEL", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final CameraOffLineTroubleshootTapoStyleDialog a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_DEVICE_MODEL", deviceContext.getDeviceModel());
            CameraOffLineTroubleshootTapoStyleDialog cameraOffLineTroubleshootTapoStyleDialog = new CameraOffLineTroubleshootTapoStyleDialog();
            cameraOffLineTroubleshootTapoStyleDialog.setArguments(bundle);
            return cameraOffLineTroubleshootTapoStyleDialog;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraOffLineTroubleshootTapoStyleDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/kasahome/CameraOffLineTroubleshootTapoStyleDialog$b;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    private final void Tc() {
        Bundle arguments = getArguments();
        this.deviceModel = arguments != null ? arguments.getString("EXTRA_DEVICE_MODEL") : null;
    }

    private final void Uc() {
        FeedbackActivity.Hh(requireActivity(), true);
    }

    private final void Vc() {
        String str = this.deviceModel;
        if (str != null) {
            d.s(requireActivity(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wc(CameraOffLineTroubleshootTapoStyleDialog this$0) {
        j.h(this$0, "this$0");
        this$0.Uc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(CameraOffLineTroubleshootTapoStyleDialog this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.removeDeviceListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(CameraOffLineTroubleshootTapoStyleDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    private final void gd(TextView textView) {
        String string = getString(R.string.reconnect_tip_content);
        j.g(string, "getString(R.string.reconnect_tip_content)");
        String string2 = getString(R.string.reconnect_tip, string);
        j.g(string2, "getString(R.string.reconnect_tip, content)");
        w0.g(textView, string2, string, ContextCompat.getColor(requireContext(), R.color.common_iot_green), new w0.i() { // from class: vs.d
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                CameraOffLineTroubleshootTapoStyleDialog.jd(this.f91734a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(CameraOffLineTroubleshootTapoStyleDialog this$0) {
        j.h(this$0, "this$0");
        this$0.Vc();
    }

    public void _$_clearFindViewByIdCache() {
        this.f45523d.clear();
    }

    public final void cd(b l11) {
        j.h(l11, "l");
        this.removeDeviceListener = l11;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.full_screen_dialog_theme);
        Tc();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(R.layout.dialog_camera_offline_troubleshoot_tapo_style, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.offline_troubleshooting_container);
        j.g(viewFindViewById, "view.findViewById(R.id.o…roubleshooting_container)");
        ViewStub viewStub = (ViewStub) viewFindViewById;
        viewStub.setLayoutResource(R.layout.layout_device_offline_troubleshooting_kasa_camera_new);
        this.troubleShootingContentView = viewStub.inflate();
        View viewFindViewById2 = view.findViewById(R.id.tv_contact_us);
        j.g(viewFindViewById2, "view.findViewById(R.id.tv_contact_us)");
        String string = getString(R.string.quicksetup_common_contact_us_end);
        j.g(string, "getString(R.string.quick…up_common_contact_us_end)");
        String string2 = getString(R.string.quicksetup_common_contact_us_problem, string);
        j.g(string2, "getString(R.string.quick…s_problem, contactNormal)");
        w0.g((TextView) viewFindViewById2, string2, string, ContextCompat.getColor(requireContext(), R.color.common_iot_green), new w0.i() { // from class: vs.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                CameraOffLineTroubleshootTapoStyleDialog.Wc(this.f91721a);
            }
        });
        View view2 = this.troubleShootingContentView;
        if (view2 != null && (textView = (TextView) view2.findViewById(R.id.tv_reconnect)) != null) {
            gd(textView);
        }
        ((Button) view.findViewById(R.id.btn_remove)).setOnClickListener(new View.OnClickListener() { // from class: vs.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CameraOffLineTroubleshootTapoStyleDialog.Yc(this.f91727a, view3);
            }
        });
        View viewFindViewById3 = view.findViewById(R.id.tool_bar);
        j.g(viewFindViewById3, "view.findViewById(R.id.tool_bar)");
        TitleBarView titleBarView = (TitleBarView) viewFindViewById3;
        View viewFindViewById4 = titleBarView.findViewById(R.id.text_title);
        j.g(viewFindViewById4, "toolbar.findViewById(R.id.text_title)");
        View viewFindViewById5 = titleBarView.findViewById(R.id.image_nav_icon);
        j.g(viewFindViewById5, "toolbar.findViewById(com…lotp.R.id.image_nav_icon)");
        ((TextView) viewFindViewById4).setText(getString(R.string.text_troubleshooting));
        viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: vs.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CameraOffLineTroubleshootTapoStyleDialog.Zc(this.f91730a, view3);
            }
        });
    }
}
