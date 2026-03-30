package com.tplink.hellotp.features.devicesettings.camera.activityzone.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.dialog.DetectionBottomSheetDialog;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionEnableResponse;
import gh.b;
import kotlinx.coroutines.j0;
import u7.h;
import u7.j;
import u7.p;
import u7.q;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DetectionBottomSheetDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f15980i = "EXTRA_DETECTION_TYPE";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f15981k = "EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SilentSwitch f15982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircularProgressView f15983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f15985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.domain.motiondetection.a f15986e = (com.tplink.hellotp.domain.motiondetection.a) i.u().h().get(com.tplink.hellotp.domain.motiondetection.a.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.domain.persondetection.a f15987f = (com.tplink.hellotp.domain.persondetection.a) i.u().h().get(com.tplink.hellotp.domain.persondetection.a.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f15988g;

    class a implements p000do.c<IOTResponse<SetPersonDetectionEnableResponse>> {
        a() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            DetectionBottomSheetDialog.this.i();
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<SetPersonDetectionEnableResponse> iOTResponse) {
            if (!td0.c.c(iOTResponse, SetPersonDetectionEnableResponse.class)) {
                DetectionBottomSheetDialog.this.i();
                return;
            }
            DetectionBottomSheetDialog.this.Yc();
            if (DetectionBottomSheetDialog.this.f15988g != null) {
                DetectionBottomSheetDialog.this.f15988g.q4();
                DetectionBottomSheetDialog.this.dismiss();
            }
        }
    }

    class b implements p000do.c<IOTResponse<SetMotionDetectEnableResponse>> {
        b() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            DetectionBottomSheetDialog.this.i();
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<SetMotionDetectEnableResponse> iOTResponse) {
            if (!td0.c.c(iOTResponse, SetMotionDetectEnableResponse.class)) {
                DetectionBottomSheetDialog.this.i();
                return;
            }
            DetectionBottomSheetDialog.this.Yc();
            if (DetectionBottomSheetDialog.this.f15988g != null) {
                DetectionBottomSheetDialog.this.f15988g.q4();
                DetectionBottomSheetDialog.this.dismiss();
            }
        }
    }

    public interface c {
        void q4();
    }

    public DetectionBottomSheetDialog() {
        j0 j0VarD = io.b.d(io.b.c());
        this.f15986e.c(j0VarD);
        this.f15987f.c(j0VarD);
    }

    private void Uc() {
        if (getArguments() != null) {
            if (getArguments().containsKey(f15981k)) {
                this.f15985d = i.u().c().z(getArguments().getString(f15981k));
            }
            if (getArguments().containsKey(f15980i)) {
                this.f15984c = getArguments().getInt(f15980i);
            }
        }
    }

    private int Vc() {
        return Zc() ? h.detection_list_person_detection : h.detection_list_motion_detection;
    }

    private int Wc() {
        return Zc() ? p.person_detection_ftt_person_detection_title : p.activity_center_filter_motion_detection;
    }

    private boolean Zc() {
        return this.f15984c == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void cd(BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        frameLayout.getLayoutParams().height = -1;
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        bottomSheetBehaviorFrom.setHideable(false);
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setDraggable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Yc();
        this.f15982a.setChecked(false, true);
        Toast.makeText(requireContext(), getString(p.error_try_again_later), 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(CompoundButton compoundButton, boolean z11) {
        if (z11) {
            pd();
            if (Zc()) {
                this.f15987f.A0(true, this.f15985d).c(new a());
            } else {
                this.f15986e.X(true, this.f15985d).c(new b());
            }
        }
    }

    public static DetectionBottomSheetDialog kd(String str, int i11) {
        DetectionBottomSheetDialog detectionBottomSheetDialog = new DetectionBottomSheetDialog();
        Bundle bundle = new Bundle();
        bundle.putString(f15981k, str);
        bundle.putInt(f15980i, i11);
        detectionBottomSheetDialog.setArguments(bundle);
        return detectionBottomSheetDialog;
    }

    public void Yc() {
        this.f15982a.setVisibility(0);
        this.f15983b.setVisibility(4);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return q.CustomBottomSheetDialog_RoundCorner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            this.f15988g = (c) context;
        } catch (ClassCastException unused) {
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Uc();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        if (dialogOnCreateDialog instanceof BottomSheetDialog) {
            final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
            bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ye.a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    DetectionBottomSheetDialog.cd(bottomSheetDialog, dialogInterface);
                }
            });
        }
        return dialogOnCreateDialog;
    }

    public void pd() {
        this.f15982a.setVisibility(4);
        this.f15983b.setVisibility(0);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(@NonNull Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), j.detection_bottom_sheet_dialog, null);
        dialog.setContentView(viewInflate);
        ((ImageView) viewInflate.findViewById(u7.i.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: ye.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f93327a.gd(view);
            }
        });
        ((TextView) viewInflate.findViewById(u7.i.detection_switch_des)).setText(getString(p.detection_area_activated_when_enable, getString(Wc())));
        View viewFindViewById = viewInflate.findViewById(u7.i.detection_switch);
        this.f15982a = (SilentSwitch) viewFindViewById.findViewById(u7.i.switch_view);
        this.f15983b = (CircularProgressView) viewFindViewById.findViewById(u7.i.progress_control_view);
        new gh.a(viewFindViewById).a(new b.C0502b().o(getResources().getString(Wc())).s(Vc()).u(new CompoundButton.OnCheckedChangeListener() { // from class: ye.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f93328a.jd(compoundButton, z11);
            }
        }).n());
    }
}
