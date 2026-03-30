package com.tplink.hellotp.features.onboarding.wifisetup.nodetectednetworks;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Pair;
import cl.b;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import yk.c;
import yk.d;

/* JADX INFO: loaded from: classes3.dex */
public class NoNetworkDetectedFragment extends AbstractMvpFragment<b, cl.a> implements b, View.OnClickListener, d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f19939q = "NoNetworkDetectedFragment";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19940r = NoNetworkDetectedFragment.class.getSimpleName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f19941i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yk.a f19942k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private yk.b f19943o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ButtonWithProgress f19944p;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    private void pb(boolean z11) {
        if (z11) {
            ln.b.g((AppCompatActivity) getActivity(), f19940r);
        } else {
            ln.b.b((AppCompatActivity) getActivity(), f19940r);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public cl.a i1() {
        c cVar = this.f19941i;
        if (cVar != null) {
            return new cl.c(cVar.getDeviceContext(), td0.c.o(zd0.a.t(this.f21517a)));
        }
        return null;
    }

    @Override // yk.d
    public void Xb(c cVar) {
        this.f19941i = cVar;
    }

    @Override // cl.b
    public void ca(ScanNetwork scanNetwork) {
        yk.b bVar;
        pb(true);
        if (scanNetwork == null || scanNetwork.getAccessPointList() == null || scanNetwork.getAccessPointList().isEmpty() || (bVar = this.f19943o) == null) {
            this.f19944p.b();
            Toast.makeText(getContext(), getString(p.request_failed_dialog_message), 1).show();
        } else {
            bVar.yg(scanNetwork);
            this.f19943o.kd();
        }
    }

    @Override // yk.d
    public String f() {
        return f19939q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.a) {
            this.f19942k = (yk.a) activity;
        }
        if (activity instanceof yk.b) {
            this.f19943o = (yk.b) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c cVar;
        int id2 = view.getId();
        if (id2 == i.button_rescan) {
            pb(false);
            this.f19944p.c(true);
            getPresenter().K();
        } else {
            if (id2 == i.button_join_hidden_network) {
                yk.a aVar = this.f19942k;
                if (aVar != null) {
                    aVar.tg();
                    return;
                }
                return;
            }
            if (id2 != i.button_exit || (cVar = this.f19941i) == null) {
                return;
            }
            cVar.P2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_no_network_detcted, viewGroup, false);
        this.f21518b = viewInflate;
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) viewInflate.findViewById(i.button_rescan);
        this.f19944p = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this);
        this.f19944p.setButtonText(getString(p.button_rescan));
        TextViewPlus textViewPlus = (TextViewPlus) this.f21518b.findViewById(i.button_join_hidden_network);
        textViewPlus.setAnimationRes(new Pair<>(Integer.valueOf(h.btn_with_border_animation_pressed), Integer.valueOf(h.btn_with_border_animation_unpressed)));
        textViewPlus.setOnClickListener(this);
        this.f21518b.findViewById(i.button_exit).setOnClickListener(this);
        this.f21518b.setOnTouchListener(new a());
        return this.f21518b;
    }
}
