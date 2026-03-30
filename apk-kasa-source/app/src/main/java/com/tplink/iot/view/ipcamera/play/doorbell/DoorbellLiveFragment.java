package com.tplink.iot.view.ipcamera.play.doorbell;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentDoorbellLiveBinding;
import com.tplink.iot.view.ipcamera.play.CameraAudioDialogFragment;
import com.tplink.iot.view.ipcamera.play.MicrophoneControlDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import df0.g;
import org.apache.commons.lang.b;
import p20.a;
import vo.d;
import vv.f;
import w10.e;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellLiveFragment extends BaseFragment implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f52534c = "DoorbellLiveFragment";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DoorbellViewModel f52535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TalkViewModel f52536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FragmentDoorbellLiveBinding f52537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraAudioDialogFragment f52538g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(Bitmap bitmap) throws Exception {
        if (bitmap != null) {
            this.f52537f.f32686e.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(DialogInterface dialogInterface) {
        this.f52535d.Q.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            TSnackbar.A(TSnackbar.t(this), str, 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(a aVar) {
        if (aVar != null && b.d((Boolean) aVar.a()) && this.f52538g != null && this.f52535d.Q.get()) {
            this.f52535d.Q.set(false);
            this.f52538g.dismiss();
        }
    }

    private void kd() {
        if (this.f52535d.Q.get()) {
            this.f52535d.K();
            this.f52538g.dismiss();
            return;
        }
        this.f52538g = MicrophoneControlDialogFragment.pd(false);
        Context context = getContext();
        if (context != null) {
            this.f52538g.Rc(this.f52537f.f32695s, wb0.a.a(context, 74.0f), -wb0.a.a(context, 36.0f));
        }
        this.f52535d.Q.set(true);
        this.f52538g.show(getChildFragmentManager(), "CameraAudioDialog");
        this.f52538g.jd(new DialogInterface.OnDismissListener() { // from class: aw.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f869a.cd(dialogInterface);
            }
        });
    }

    private void rd() {
        this.f52536e.m0(this);
        this.f52535d.Z.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f871a.gd((p20.a) obj);
            }
        });
        this.f52535d.f59104y1.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f872a.jd((p20.a) obj);
            }
        });
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tap_btn /* 2131368454 */:
            case R.id.tap_hint /* 2131368455 */:
                pd();
                break;
            case R.id.tool_pic /* 2131368781 */:
                this.f52535d.a0();
                break;
            case R.id.tool_sound /* 2131368786 */:
                kd();
                break;
            case R.id.tool_video /* 2131368789 */:
                this.f52535d.o0();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52537f = (FragmentDoorbellLiveBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_doorbell_live, viewGroup, false);
        this.f52535d = (DoorbellViewModel) ViewModelProviders.of(requireActivity()).get(DoorbellViewModel.class);
        TalkViewModel talkViewModel = (TalkViewModel) ViewModelProviders.of(requireActivity()).get(TalkViewModel.class);
        this.f52536e = talkViewModel;
        talkViewModel.a0(this.f52535d.f59079a);
        this.f52537f.e(this.f52535d);
        this.f52537f.d(this);
        rd();
        String strJ = e.j(this.f52535d.f59079a);
        if (TextUtils.isEmpty(strJ)) {
            this.f52537f.f32686e.setBackgroundResource(R.mipmap.loading_d230);
        } else {
            d.c(getContext(), strJ).o0(bf0.a.a()).G(new g() { // from class: aw.e
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f870a.Zc((Bitmap) obj);
                }
            }).L0();
        }
        return this.f52537f.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        pd();
        this.f52536e.X();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.f52535d.f59086f.get()) {
            this.f52535d.o0();
        }
        qd();
    }

    public void pd() {
        this.f52535d.d0(ContextCompat.getDrawable(getContext(), R.drawable.bg_camera_preferences));
        this.f52535d.h0(this.f52537f.f32688g);
    }

    public void qd() {
        this.f52535d.k0();
    }
}
