package com.tplink.hellotp.features.device.camera.mediaplayer;

import an.h;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.f;
import com.tplink.hellotp.util.o;
import com.tplink.hellotp.util.r;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import java.util.Calendar;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCameraMediaPlayerFragment extends TPFragment implements View.OnClickListener, ab.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected static final String f12624s = "AbstractCameraMediaPlayerFragment";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f12625v = AbstractCameraMediaPlayerFragment.class.getSimpleName() + ".TAG_CLIP_IN_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected CameraMediaData f12626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    protected TextView f12627g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    protected TextView f12628i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected View f12629k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected View f12630o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected View f12631p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected d f12632q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c.a f12633r = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractCameraMediaPlayerFragment.this.De();
        }
    }

    class b implements c.a {

        class a extends an.c {
            a() {
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                AbstractCameraMediaPlayerFragment.this.Cd();
            }
        }

        b() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void a() {
            AbstractCameraMediaPlayerFragment.this.fe();
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void b() {
            if (AbstractCameraMediaPlayerFragment.this.getActivity() == null) {
                return;
            }
            if (h.c(AbstractCameraMediaPlayerFragment.this.getActivity())) {
                AbstractCameraMediaPlayerFragment.this.Cd();
            } else {
                AbstractCameraMediaPlayerFragment.this.le(new a());
            }
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void c() {
            AbstractCameraMediaPlayerFragment.this.xe();
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void d() {
            AbstractCameraMediaPlayerFragment.this.re();
        }
    }

    class c implements h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ an.c f12637a;

        c(an.c cVar) {
            this.f12637a = cVar;
        }

        @Override // an.h.c
        public void we() {
            an.c cVar = this.f12637a;
            if (cVar != null) {
                cVar.b(null);
            }
        }
    }

    public interface d {
        void B5(CameraMediaData cameraMediaData);

        void D0(CameraMediaData cameraMediaData, NavDirection navDirection);

        void g1(CameraMediaData cameraMediaData, CameraActivityOptions cameraActivityOptions);

        void s0(CameraMediaData cameraMediaData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        if (getActivity() == null || f.INSTANCE.a(getActivity(), Gd(), Ld(Gd()))) {
            return;
        }
        b(getString(p.clip_download_failed_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void De() {
        if (this.f21519c) {
            new com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c(getActivity(), this.f12633r, true, Sd()).f();
        }
    }

    private String Od(Long l11) {
        if (getResources() == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l11.longValue());
        return DateFormat.getDateFormat(getContext()).format((Object) calendar.getTime()) + "  " + DateFormat.getTimeFormat(getContext()).format((Object) calendar.getTime());
    }

    private void Wd() {
        d dVar = this.f12632q;
        if (dVar != null) {
            dVar.s0(this.f12626f);
        }
    }

    private void ce() {
        d dVar = this.f12632q;
        if (dVar != null) {
            dVar.D0(this.f12626f, NavDirection.NEXT);
        }
    }

    private void de() {
        d dVar = this.f12632q;
        if (dVar != null) {
            dVar.D0(this.f12626f, NavDirection.PREV);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(an.c cVar) {
        if (getActivity() == null) {
            return;
        }
        h.a(getActivity(), getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_download_video_message), new c(cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        d dVar;
        CameraMediaData cameraMediaData = this.f12626f;
        if (cameraMediaData == null || TextUtils.isEmpty(cameraMediaData.e()) || (dVar = this.f12632q) == null) {
            return;
        }
        dVar.B5(this.f12626f);
    }

    private void ve() {
        x(AlertStyleDialogFragment.gd(getResources().getString(p.video_clip_unavailable_title), getResources().getString(p.play_video_clip_unavailable_text), AlertStyleDialogFragment.Tc(getContext())), f12625v);
    }

    protected void Dd() {
        Bundle arguments = getArguments();
        if (arguments == null || this.f12626f != null) {
            return;
        }
        this.f12626f = (CameraMediaData) o.c(arguments, "EXTRA_CLIP_DATA", CameraMediaData.class);
    }

    public abstract int Ed();

    protected abstract String Gd();

    protected abstract String Ld(String str);

    public void O0(CameraMediaData cameraMediaData) {
        if (cameraMediaData == null) {
            return;
        }
        this.f12626f = cameraMediaData;
        if (this.f21519c) {
            ne(cameraMediaData);
            pe(cameraMediaData);
            ve();
        }
    }

    @Override // ab.a
    public void Q1(NavDirection navDirection, boolean z11) {
        View view;
        if (navDirection == NavDirection.PREV) {
            View view2 = this.f12629k;
            if (view2 == null) {
                return;
            }
            view2.setEnabled(!z11);
            return;
        }
        if (navDirection != NavDirection.NEXT || (view = this.f12630o) == null) {
            return;
        }
        view.setEnabled(!z11);
    }

    protected abstract boolean Sd();

    protected void b(String str) {
        if (this.f21519c) {
            return;
        }
        Toast.makeText(getActivity(), str, 0).show();
    }

    protected abstract void fe();

    protected abstract void je(CameraMediaData cameraMediaData);

    public void me(d dVar) {
        this.f12632q = dVar;
    }

    protected void ne(CameraMediaData cameraMediaData) {
        if (cameraMediaData == null || cameraMediaData.h() == null || this.f12628i == null) {
            return;
        }
        String strOd = Od(cameraMediaData.h());
        if (TextUtils.isEmpty(strOd)) {
            return;
        }
        this.f12628i.setText(strOd);
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.button_prev) {
            de();
        } else if (id2 == i.button_next) {
            ce();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dd();
        return layoutInflater.inflate(Ed(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        pe(this.f12626f);
        ne(this.f12626f);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f12627g = (TextView) view.findViewById(i.text_title);
        this.f12628i = (TextView) view.findViewById(i.text_timestamp);
        View viewFindViewById = view.findViewById(i.more_options_icon);
        this.f12631p = viewFindViewById;
        viewFindViewById.setOnClickListener(new a());
        View viewFindViewById2 = view.findViewById(i.button_prev);
        this.f12629k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        View viewFindViewById3 = view.findViewById(i.button_next);
        this.f12630o = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        this.f12630o.setEnabled(false);
        this.f12629k.setEnabled(false);
        Wd();
    }

    protected void pe(CameraMediaData cameraMediaData) {
        TextView textView;
        if (cameraMediaData == null || TextUtils.isEmpty(cameraMediaData.c()) || (textView = this.f12627g) == null) {
            return;
        }
        textView.setText(cameraMediaData.c());
        if (getResources().getConfiguration().orientation == 2) {
            this.f12627g.setVisibility(8);
        } else {
            this.f12627g.setVisibility(0);
        }
    }

    public void v0(CameraMediaData cameraMediaData) {
        if (cameraMediaData == null) {
            return;
        }
        this.f12626f = cameraMediaData;
        if (this.f21519c) {
            ne(cameraMediaData);
            pe(cameraMediaData);
            je(cameraMediaData);
        }
    }

    public void x(DialogFragment dialogFragment, String str) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        try {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
                r.g(f12624s, "Fragment already visible");
            } else if (!dialogFragment.isVisible() && this.f21519c) {
                dialogFragment.show(supportFragmentManager, str);
            }
        } catch (IllegalStateException e11) {
            r.g(f12624s, Log.getStackTraceString(e11));
        }
    }

    protected abstract void xe();
}
