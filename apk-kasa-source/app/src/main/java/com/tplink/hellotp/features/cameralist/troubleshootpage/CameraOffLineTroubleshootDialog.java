package com.tplink.hellotp.features.cameralist.troubleshootpage;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.cameralist.troubleshootpage.CameraOffLineTroubleshootDialog;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.bulletpointtips.BulletPointTipsView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import hn.BulletPointTipItemViewModel;
import ja.CameraOfflineTroubleshootViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import td0.b;
import u7.h;
import u7.i;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: CameraOffLineTroubleshootDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J&\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/cameralist/troubleshootpage/CameraOffLineTroubleshootDialog;", "Landroidx/fragment/app/DialogFragment;", "Lpf0/j;", "Pc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lja/c;", "a", "Lja/c;", "viewModel", "<init>", "()V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraOffLineTroubleshootDialog extends DialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CameraOfflineTroubleshootViewModel viewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f12296b = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.cameralist.troubleshootpage.CameraOffLineTroubleshootDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraOffLineTroubleshootDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/cameralist/troubleshootpage/CameraOffLineTroubleshootDialog$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/content/res/Resources;", "resources", "Lcom/tplink/hellotp/features/cameralist/troubleshootpage/CameraOffLineTroubleshootDialog;", "b", "Lja/c;", "a", "", "EXTRA_VIEW_MODEL", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final CameraOfflineTroubleshootViewModel a(DeviceContext deviceContext, Resources resources) {
            j.h(deviceContext, "deviceContext");
            j.h(resources, "resources");
            if (!b.z(deviceContext) || !b.x(deviceContext)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new BulletPointTipItemViewModel(h.ic_step_one_icon, resources.getString(p.kc_devicelist_offline_content1_1), resources.getString(p.kc_devicelist_offline_content1_2)));
                arrayList.add(new BulletPointTipItemViewModel(h.ic_step_two_icon, resources.getString(p.kc_devicelist_offline_content2_1), resources.getString(p.kc_devicelist_offline_content2_2)));
                String string = resources.getString(p.button_troubleshooting);
                j.g(string, "resources.getString(R.st…g.button_troubleshooting)");
                return new CameraOfflineTroubleshootViewModel(string, arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new BulletPointTipItemViewModel(h.ic_step_one_icon, null, resources.getString(p.kc300_offline_troubleshoot1)));
            arrayList2.add(new BulletPointTipItemViewModel(h.ic_step_two_icon, null, resources.getString(p.kc300_offline_troubleshoot2)));
            arrayList2.add(new BulletPointTipItemViewModel(h.ic_step_three_icon, null, resources.getString(p.kc300_offline_troubleshoot3)));
            String string2 = resources.getString(p.button_troubleshooting);
            j.g(string2, "resources.getString(R.st…g.button_troubleshooting)");
            return new CameraOfflineTroubleshootViewModel(string2, arrayList2);
        }

        public final CameraOffLineTroubleshootDialog b(DeviceContext deviceContext, Resources resources) {
            j.h(deviceContext, "deviceContext");
            j.h(resources, "resources");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_VIEW_MODEL", Utils.A0(a(deviceContext, resources)));
            CameraOffLineTroubleshootDialog cameraOffLineTroubleshootDialog = new CameraOffLineTroubleshootDialog();
            cameraOffLineTroubleshootDialog.setArguments(bundle);
            return cameraOffLineTroubleshootDialog;
        }

        private Companion() {
        }
    }

    private final void Pc() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("EXTRA_VIEW_MODEL") : null;
        if (string != null) {
            this.viewModel = (CameraOfflineTroubleshootViewModel) Utils.C(string, CameraOfflineTroubleshootViewModel.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(CameraOffLineTroubleshootDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tc(CameraOffLineTroubleshootDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    public void _$_clearFindViewByIdCache() {
        this.f12296b.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f12296b;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
        Pc();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.dialog_camera_off_troubleshoot, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        CameraOfflineTroubleshootViewModel cameraOfflineTroubleshootViewModel = this.viewModel;
        if (cameraOfflineTroubleshootViewModel != null) {
            ((BulletPointTipsView) _$_findCachedViewById(i.bullet_tips_list)).y(cameraOfflineTroubleshootViewModel.a());
            TitleBarView titleBarView = (TitleBarView) _$_findCachedViewById(i.tool_bar);
            TextView textView = (TextView) titleBarView.findViewById(i.text_title);
            View viewFindViewById = titleBarView.findViewById(i.image_nav_icon);
            textView.setText(cameraOfflineTroubleshootViewModel.getTitle());
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: ja.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CameraOffLineTroubleshootDialog.Rc(this.f79911a, view2);
                }
            });
        }
        ((TextViewPlus) _$_findCachedViewById(i.button_primary)).setOnClickListener(new View.OnClickListener() { // from class: ja.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CameraOffLineTroubleshootDialog.Tc(this.f79912a, view2);
            }
        });
    }
}
