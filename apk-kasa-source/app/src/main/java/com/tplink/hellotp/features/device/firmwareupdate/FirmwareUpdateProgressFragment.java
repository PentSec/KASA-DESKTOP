package com.tplink.hellotp.features.device.firmwareupdate;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.PeriodicWorkRequest;
import cn.k;
import com.github.lzyzsd.circleprogress.DonutProgress;
import com.tplink.hellotp.dialogfragment.FirmwareUpdateDoneDialogue;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class FirmwareUpdateProgressFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f15319f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, Integer> f15322k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Timer f15325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TimerTask f15326r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Map<String, String> f15330x;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15320g = 20;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15321i = 33;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f15323o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DonutProgress f15324p = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15327s = 300;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f15328v = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15329w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f15331y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Runnable f15332z = new a();

    class a implements Runnable {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.firmwareupdate.FirmwareUpdateProgressFragment$a$a, reason: collision with other inner class name */
        class RunnableC0280a implements Runnable {
            RunnableC0280a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FirmwareUpdateProgressFragment.this.le();
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FirmwareUpdateProgressFragment.this.f15319f.post(new RunnableC0280a());
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InfoDialogFragment f15335a;

        b(InfoDialogFragment infoDialogFragment) {
            this.f15335a = infoDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f15335a.dismiss();
            ((FirmwareUpdateActivity) FirmwareUpdateProgressFragment.this.getActivity()).rh("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT", null);
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InfoDialogFragment f15337a;

        c(InfoDialogFragment infoDialogFragment) {
            this.f15337a = infoDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f15337a.dismiss();
            ((FirmwareUpdateActivity) FirmwareUpdateProgressFragment.this.getActivity()).rh("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT", null);
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InfoDialogFragment f15339a;

        d(InfoDialogFragment infoDialogFragment) {
            this.f15339a = infoDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f15339a.dismiss();
            ((FirmwareUpdateActivity) FirmwareUpdateProgressFragment.this.getActivity()).rh("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT", null);
        }
    }

    private class e extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f15341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f15342b;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f15344a;

            a(long j11) {
                this.f15344a = j11;
            }

            @Override // java.lang.Runnable
            public void run() {
                FirmwareUpdateProgressFragment.this.f15324p.setProgress(e.this.a(this.f15344a) + 50);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ((TPFragment) FirmwareUpdateProgressFragment.this).f21517a.c().getDiscoveryManager().o();
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public e(long j11, long j12) {
            long j13 = j11 * 1000;
            super(j13, j12);
            this.f15341a = j13;
            this.f15342b = j12;
        }

        public int a(long j11) {
            long j12 = this.f15341a;
            return Math.round(((j12 - j11) * 50) / j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (((TPFragment) FirmwareUpdateProgressFragment.this).f21519c) {
                FirmwareUpdateProgressFragment.this.f15324p.setProgress(FirmwareUpdateProgressFragment.this.f15324p.getMax());
                new Thread(new b()).start();
                FirmwareUpdateProgressFragment.this.Wd();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            FirmwareUpdateProgressFragment.this.f15319f.post(new a(j11));
        }
    }

    private class f extends TimerTask {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FirmwareUpdateProgressFragment.this.f15324p.setProgress(FirmwareUpdateProgressFragment.this.f15324p.getProgress() + 1.0f);
            }
        }

        private f() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            float progress = FirmwareUpdateProgressFragment.this.f15324p.getProgress();
            FirmwareUpdateProgressFragment firmwareUpdateProgressFragment = FirmwareUpdateProgressFragment.this;
            if (progress < firmwareUpdateProgressFragment.f15331y) {
                firmwareUpdateProgressFragment.f15319f.post(new a());
                return;
            }
            float progress2 = firmwareUpdateProgressFragment.f15324p.getProgress();
            FirmwareUpdateProgressFragment firmwareUpdateProgressFragment2 = FirmwareUpdateProgressFragment.this;
            if (progress2 == firmwareUpdateProgressFragment2.f15331y) {
                firmwareUpdateProgressFragment2.me(false);
            }
        }

        /* synthetic */ f(FirmwareUpdateProgressFragment firmwareUpdateProgressFragment, a aVar) {
            this();
        }
    }

    private void Gd(String str, String str2) {
        Map<String, String> map = this.f15330x;
        if (map == null || map.containsKey(str)) {
            return;
        }
        this.f15330x.put(str, str2);
    }

    private void Ld(k kVar) {
        if (this.f15322k.containsKey(kVar.a())) {
            this.f15322k.remove(kVar.a());
            Gd(kVar.a(), kVar.e());
        }
    }

    private void Od() {
        if (!this.f15322k.isEmpty()) {
            new e(this.f15320g + this.f15321i + 8, 1000L).start();
        } else if (this.f15330x.isEmpty()) {
            je();
        } else {
            ce(new ArrayList(this.f15330x.values()));
        }
        this.f15319f.removeCallbacks(this.f15332z);
    }

    private void Sd(k kVar) {
        if (this.f15322k.containsKey(kVar.a())) {
            this.f15322k.remove(kVar.a());
            Gd(kVar.a(), kVar.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        if (this.f15330x.isEmpty()) {
            de();
        } else {
            ce(new ArrayList(this.f15330x.values()));
        }
    }

    private void ce(List<String> list) {
        DeviceFirmwareUpdateFailDialog.Lc(list).Rc((AppCompatActivity) getActivity());
    }

    private void de() {
        new FirmwareUpdateDoneDialogue().show(getChildFragmentManager(), "FirmwareUpdateProgressFragment.TAG_FIRMWARE_UPDATE_DONE_DIALOG");
    }

    private void fe() {
        if (((InfoDialogFragment) getChildFragmentManager().findFragmentByTag("FirmwareUpdateProgressFragment.TAG_FIRMWARE_UPDATE_INTERRUPTED_DIALOG")) == null) {
            InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.firmware_update_interrupted_title));
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.firmware_update_interrupted_message));
            infoDialogFragment.setArguments(bundle);
            infoDialogFragment.Jc(new d(infoDialogFragment));
            infoDialogFragment.show(getChildFragmentManager(), "FirmwareUpdateProgressFragment.TAG_FIRMWARE_UPDATE_INTERRUPTED_DIALOG");
        }
    }

    private void je() {
        if (((InfoDialogFragment) getChildFragmentManager().findFragmentByTag("FirmwareUpdateProgressFragment.TAG_FIRMWARE_UPDATE_NOT_COMPLETE_DIALOG")) == null) {
            InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.firmware_update_not_complete_title));
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.firmware_update_not_complete_message));
            infoDialogFragment.setArguments(bundle);
            infoDialogFragment.Jc(new b(infoDialogFragment));
            infoDialogFragment.show(getChildFragmentManager(), "FirmwareUpdateProgressFragment.TAG_FIRMWARE_UPDATE_NOT_COMPLETE_DIALOG");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le() {
        if (((InfoDialogFragment) getChildFragmentManager().findFragmentByTag("FirmwareUpdateProgressFragment.FirmwareUpdateProgressFragment")) == null) {
            InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.firmware_update_lost_connection_title));
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.firmware_update_lost_connection_message));
            infoDialogFragment.setArguments(bundle);
            infoDialogFragment.Jc(new c(infoDialogFragment));
            infoDialogFragment.show(getChildFragmentManager(), "FirmwareUpdateProgressFragment.FirmwareUpdateProgressFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(boolean z11) {
        a aVar = null;
        if (z11) {
            this.f15325q = new Timer();
            f fVar = new f(this, aVar);
            this.f15326r = fVar;
            this.f15325q.schedule(fVar, 0L, this.f15327s);
            return;
        }
        Timer timer = this.f15325q;
        if (timer != null) {
            timer.cancel();
            this.f15325q.purge();
            this.f15325q = null;
        }
        TimerTask timerTask = this.f15326r;
        if (timerTask != null) {
            timerTask.cancel();
            this.f15326r = null;
        }
    }

    private void ne(k kVar) {
        this.f15320g = kVar.d();
        this.f15321i = kVar.c();
        this.f15322k.put(kVar.a(), Integer.valueOf(kVar.b()));
        Set<String> setKeySet = this.f15322k.keySet();
        Iterator<String> it = setKeySet.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += (this.f15322k.get(it.next()).intValue() / setKeySet.size()) / 2;
        }
        this.f15331y = iIntValue;
        this.f15324p.setMax(100);
        if (this.f15325q == null) {
            me(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15319f = new Handler();
        this.f15322k = new HashMap();
        this.f15330x = new HashMap();
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_firmware_update_progress, viewGroup, false);
        this.f15323o = viewInflate;
        this.f15324p = (DonutProgress) viewInflate.findViewById(i.connecting_progress);
        return this.f15323o;
    }

    public void onEventMainThread(k kVar) {
        r.e("FirmwareUpdateActivity.FirmwareUpdateProgressFragment", "onEventMainThread(FirmwareUpdateEvent event) - on event");
        r.e("FirmwareUpdateActivity.FirmwareUpdateProgressFragment", "finished " + kVar.h());
        r.e("FirmwareUpdateActivity.FirmwareUpdateProgressFragment", "failed " + kVar.g());
        if (kVar.h() && this.f21519c) {
            Od();
            return;
        }
        if (kVar.g() && this.f21519c) {
            Ld(kVar);
            return;
        }
        if (kVar.i() && this.f21519c) {
            Sd(kVar);
        } else if (kVar.f() && this.f21519c) {
            ne(kVar);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        r.e("FirmwareUpdateActivity.FirmwareUpdateProgressFragment", "on Start");
        ve0.c.b().n(this);
        this.f15319f.postDelayed(this.f15332z, this.f15328v);
        if (this.f15329w) {
            fe();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        r.e("FirmwareUpdateActivity.FirmwareUpdateProgressFragment", "on stop");
        ve0.c.b().s(this);
        me(false);
        this.f15329w = true;
        this.f15319f.removeCallbacks(this.f15332z);
        super.onStop();
    }
}
