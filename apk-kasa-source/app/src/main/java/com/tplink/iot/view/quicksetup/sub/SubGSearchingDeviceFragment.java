package com.tplink.iot.view.quicksetup.sub;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.thing.common.SubThingSetupInfo;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.databinding.FragmentSubGSearchingDeviceBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSearchingDeviceViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubGSearchingDeviceFragment extends SubGBaseFragment<FragmentSubGSearchingDeviceBinding, SubGSearchingDeviceViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f56569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ValueAnimator f56570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ValueAnimator f56571g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f56572i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f56573k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f56574o = new Handler();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f56575p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tplink.iot.widget.plug.g f56576q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f56577r;

    class a implements Observer<p20.a<zy.n<SubThingScanListResult>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<SubThingScanListResult>> aVar) {
            zy.n<SubThingScanListResult> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            SubThingScanListResult subThingScanListResultA = nVarA.a();
            if (nVarA.b() != 0 || subThingScanListResultA == null) {
                if (nVarA.b() == -1011) {
                    SubGSearchingDeviceFragment.this.Lf();
                    return;
                } else {
                    qb0.a.f("subg", "go to SubGNoFoundFragment 1111111111----请求失败");
                    SubGSearchingDeviceFragment.this.Ke();
                    return;
                }
            }
            List<SubThingSetupInfo> childDeviceList = subThingScanListResultA.getChildDeviceList();
            String scanStatus = subThingScanListResultA.getScanStatus();
            if (childDeviceList != null && !childDeviceList.isEmpty()) {
                qb0.a.f("subg", "list has value");
                SubGSearchingDeviceFragment.this.Ff(childDeviceList, scanStatus);
            } else if (TextUtils.equals(SubThingScanListResult.ScanStatus.STATUS_SCANNING, scanStatus)) {
                qb0.a.f("subg", "scanning, 继续扫描");
                SubGSearchingDeviceFragment.this.ve();
            } else {
                qb0.a.f("subg", "go to SubGNoFoundFragment 11111---idle");
                SubGSearchingDeviceFragment.this.Ke();
            }
        }
    }

    class b implements Observer<p20.a<zy.n<ScanChildDeviceList>>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<ScanChildDeviceList>> aVar) {
            zy.n<ScanChildDeviceList> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            ScanChildDeviceList scanChildDeviceListA = nVarA.a();
            if (nVarA.b() == 0 && scanChildDeviceListA != null) {
                SubGSearchingDeviceFragment.this.Le(scanChildDeviceListA);
            } else {
                qb0.a.f("subg", "go to SubGNoFoundFragment 1111111111----请求失败");
                SubGSearchingDeviceFragment.this.Ke();
            }
        }
    }

    class c implements Observer<p20.a<Boolean>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA == null) {
                return;
            }
            if (!boolA.booleanValue()) {
                SubGSearchingDeviceFragment.this.Ke();
            } else {
                SubGSearchingDeviceFragment.this.Bf();
                SubGSearchingDeviceFragment.this.re();
            }
        }
    }

    class d implements Observer<p20.a<zy.n<InheritInfoResult>>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<InheritInfoResult>> aVar) {
            if (aVar == null) {
                return;
            }
            zy.n<InheritInfoResult> nVarA = aVar.a();
            if (!(nVarA != null && nVarA.b() == 0)) {
                SubGSearchingDeviceFragment.this.Wc();
                return;
            }
            InheritInfoResult inheritInfoResultA = nVarA.a();
            if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                SubGSearchingDeviceFragment.this.De();
            } else {
                SubGSearchingDeviceFragment.this.Wc();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SubGViewModel subGViewModel = SubGSearchingDeviceFragment.this.f56518d;
            subGViewModel.R0(subGViewModel.v0());
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SubGSearchingDeviceFragment.this.f56518d.j0();
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f56584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f56585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f56586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f56587d;

        g(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f56584a = rectF;
            this.f56585b = i11;
            this.f56586c = canvas;
            this.f56587d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f56584a;
            int i11 = this.f56585b;
            VM vm2 = SubGSearchingDeviceFragment.this.f56516b;
            rectF.top = ((i11 - (i11 / 12)) - ((((SubGSearchingDeviceViewModel) vm2).f61965a * i11) / 8)) - 3;
            rectF.bottom = (i11 - ((((SubGSearchingDeviceViewModel) vm2).f61965a * i11) / 8)) - 3;
            this.f56586c.drawRoundRect(rectF, 8.0f, 8.0f, this.f56587d);
            SubGSearchingDeviceFragment subGSearchingDeviceFragment = SubGSearchingDeviceFragment.this;
            ((FragmentSubGSearchingDeviceBinding) subGSearchingDeviceFragment.f56515a).f35275a.setImageBitmap(subGSearchingDeviceFragment.f56573k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void De() {
        this.f56517c.Od("SubGSelectInheritInfoFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ff(List<SubThingSetupInfo> list, String str) {
        SubThingSetupInfo next;
        Iterator<SubThingSetupInfo> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (ff(this.f56518d.J0(), next)) {
                    break;
                }
            }
        }
        if (next != null) {
            this.f56518d.r2(next.getDeviceId());
            this.f56518d.q2(next);
            this.f56518d.s2(next.getDeviceModel(), false);
            xe();
            return;
        }
        if (SubThingScanListResult.ScanStatus.STATUS_SCANNING.equals(str)) {
            qb0.a.f("subg", "scanning, 发现的设备列表中无机型：" + this.f56518d.J0().value() + ", 继续扫描");
            ve();
            return;
        }
        qb0.a.f("subg", "scanning, 发现的设备列表中无机型：" + this.f56518d.J0().value() + ", ---idle 失败");
        Ke();
    }

    private void If() {
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35281g.setImageResource(this.f56518d.Y0().q());
        String strI0 = this.f56518d.I0();
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35284o.setImageResource(sx.f.d(strI0));
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35285p.setImageResource(sx.f.e(strI0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke() {
        this.f56517c.Od("SubGNoFoundFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Le(@NonNull ScanChildDeviceList scanChildDeviceList) {
        if (!"idle".equals(scanChildDeviceList.getScanStatus())) {
            ve();
            return;
        }
        if (scanChildDeviceList.getError() != 0) {
            Ke();
            return;
        }
        List<ChildBasicInfo> childDeviceList = scanChildDeviceList.getChildDeviceList();
        if (childDeviceList == null || childDeviceList.isEmpty()) {
            Ke();
            return;
        }
        ChildBasicInfo childBasicInfo = childDeviceList.get(0);
        this.f56518d.r2(childBasicInfo.getDeviceId());
        this.f56518d.p2(childBasicInfo);
        this.f56518d.s2(childBasicInfo.getModel(), true);
        Bf();
        re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lf() {
        com.tplink.iot.Utils.iot.v.n(requireContext(), new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.quicksetup.sub.f0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f56712a.qf(view);
            }
        }, false);
    }

    private void Pf() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        this.f56577r = duration;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.view.quicksetup.sub.h0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f56716a.tf(valueAnimator);
            }
        });
        this.f56577r.setRepeatCount(-1);
        this.f56577r.setRepeatMode(2);
        this.f56577r.start();
    }

    private void Sf() {
        int[] iArrE = this.f56518d.Y0().e();
        if (iArrE == null || iArrE.length == 0) {
            ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35280f.setVisibility(8);
            return;
        }
        if (iArrE.length == 1) {
            ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35280f.setVisibility(0);
            ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35280f.setImageResource(iArrE[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
            this.f56575p = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.view.quicksetup.sub.i0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f56718a.wf(valueAnimator);
                }
            });
            this.f56575p.setRepeatCount(-1);
            this.f56575p.setRepeatMode(2);
            this.f56575p.start();
            return;
        }
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35280f.setVisibility(0);
        Drawable[] drawableArr = new Drawable[iArrE.length];
        for (int i11 = 0; i11 < iArrE.length; i11++) {
            drawableArr[i11] = getResources().getDrawable(iArrE[i11]);
        }
        com.tplink.iot.widget.plug.g gVar = new com.tplink.iot.widget.plug.g(drawableArr, 500L);
        this.f56576q = gVar;
        gVar.a(((FragmentSubGSearchingDeviceBinding) this.f56515a).f35280f);
        this.f56576q.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ve() {
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35277c.setTranslationY(0.0f);
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35276b.setTranslationY(0.0f);
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35277c.setVisibility(0);
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35276b.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f56571g = duration;
        duration.setStartDelay(200L);
        this.f56571g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.view.quicksetup.sub.g0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f56714a.nf(valueAnimator);
            }
        });
        this.f56571g.setRepeatMode(1);
        this.f56571g.setRepeatCount(-1);
        this.f56571g.start();
    }

    private void Vf() {
        ne();
        Sf();
        Pf();
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35282i.e();
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35283k.e();
        SubGViewModel subGViewModel = this.f56518d;
        subGViewModel.g2(subGViewModel.v0());
    }

    private void Ye() {
        if (this.f56572i) {
            return;
        }
        this.f56572i = true;
        VDB vdb = this.f56515a;
        if (((FragmentSubGSearchingDeviceBinding) vdb).f35275a != null) {
            int height = ((FragmentSubGSearchingDeviceBinding) vdb).f35275a.getHeight();
            ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35275a.setImageResource(R.color.transparent);
            ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35275a.setVisibility(0);
            this.f56573k = Bitmap.createBitmap(((FragmentSubGSearchingDeviceBinding) this.f56515a).f35275a.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f56573k);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setColor(ContextCompat.getColor(getActivity(), R.color.common_white));
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35275a.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f56569e = duration;
            duration.setStartDelay(200L);
            this.f56569e.addUpdateListener(new g(rectF, height, canvas, paint));
            this.f56569e.addListener(new h());
            this.f56569e.setRepeatMode(1);
            this.f56569e.setRepeatCount(8);
            this.f56569e.start();
        }
    }

    private void Ze() {
        this.f56518d.W0().observe(getViewLifecycleOwner(), new a());
        this.f56518d.Q0().observe(getViewLifecycleOwner(), new b());
        this.f56518d.Y.observe(getViewLifecycleOwner(), new c());
        this.f56518d.C0().observe(getViewLifecycleOwner(), new d());
    }

    private boolean ff(@NonNull SubDeviceModel subDeviceModel, @NonNull SubThingSetupInfo subThingSetupInfo) {
        return subDeviceModel.getEnumIoTCategory().value().equalsIgnoreCase(subThingSetupInfo.getCategory()) || subDeviceModel.value().equalsIgnoreCase(subThingSetupInfo.getDeviceModel()) || jf(subDeviceModel, subThingSetupInfo);
    }

    @Deprecated
    private boolean jf(@NonNull SubDeviceModel subDeviceModel, @NonNull SubThingSetupInfo subThingSetupInfo) {
        String deviceModel = subThingSetupInfo.getDeviceModel();
        SubDeviceModel subDeviceModel2 = SubDeviceModel.SWITCH_S210;
        if (subDeviceModel == subDeviceModel2 || subDeviceModel == SubDeviceModel.SWITCH_S220) {
            return subDeviceModel2.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.SWITCH_S220.value().equalsIgnoreCase(deviceModel);
        }
        SubDeviceModel subDeviceModel3 = SubDeviceModel.BUTTON_S200B;
        if (subDeviceModel == subDeviceModel3 || subDeviceModel == SubDeviceModel.BUTTON_S200D) {
            return subDeviceModel3.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.BUTTON_S200D.value().equalsIgnoreCase(deviceModel);
        }
        SubDeviceModel subDeviceModel4 = SubDeviceModel.SENSOR_T310;
        if (subDeviceModel == subDeviceModel4 || subDeviceModel == SubDeviceModel.SENSOR_T315) {
            return subDeviceModel4.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.SENSOR_T315.value().equalsIgnoreCase(deviceModel);
        }
        SubDeviceModel subDeviceModel5 = SubDeviceModel.TRV_E100;
        return (subDeviceModel == subDeviceModel5 || subDeviceModel == SubDeviceModel.TRV_KE100) ? subDeviceModel5.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.TRV_KE100.value().equalsIgnoreCase(deviceModel) : subDeviceModel.value().equalsIgnoreCase(deviceModel);
    }

    private void me() {
        if (this.f56518d.J0().isCamera()) {
            SubGViewModel subGViewModel = this.f56518d;
            if (subGViewModel.f61973g && subGViewModel.f61972f != null) {
                ((SubGPairingDeviceListViewModel) new ViewModelProvider(requireActivity()).get(SubGPairingDeviceListViewModel.class)).s(this.f56518d.f61972f).C();
            }
        }
    }

    private void ne() {
        ValueAnimator valueAnimator = this.f56569e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f56569e.cancel();
            this.f56569e = null;
        }
        ValueAnimator valueAnimator2 = this.f56570f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f56570f.cancel();
            this.f56570f = null;
        }
        ValueAnimator valueAnimator3 = this.f56571g;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            this.f56571g.cancel();
            this.f56571g = null;
        }
        VDB vdb = this.f56515a;
        if (((FragmentSubGSearchingDeviceBinding) vdb).f35282i != null) {
            ((FragmentSubGSearchingDeviceBinding) vdb).f35282i.f();
        }
        VDB vdb2 = this.f56515a;
        if (((FragmentSubGSearchingDeviceBinding) vdb2).f35283k != null) {
            ((FragmentSubGSearchingDeviceBinding) vdb2).f35283k.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35276b.setTranslationY(((fFloatValue / 200.0f) * ((FragmentSubGSearchingDeviceBinding) r0).f35275a.getHeight()) - 8.0f);
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35277c.setTranslationY((((-fFloatValue) / 200.0f) * ((FragmentSubGSearchingDeviceBinding) r1).f35275a.getHeight()) + 8.0f);
    }

    private void pe() {
        ValueAnimator valueAnimator = this.f56575p;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f56575p.cancel();
            this.f56575p = null;
        }
        com.tplink.iot.widget.plug.g gVar = this.f56576q;
        if (gVar != null) {
            gVar.b();
            this.f56576q = null;
        }
        ValueAnimator valueAnimator2 = this.f56577r;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f56577r.cancel();
            this.f56577r = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(View view) {
        this.f56517c.Od("SubGHubListFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35286q.setText(getString(R.string.subg_qs_connected_success));
        if (this.f56518d.e1()) {
            this.f56518d.z0();
        } else {
            Wc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tf(ValueAnimator valueAnimator) {
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35285p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve() {
        this.f56574o.postDelayed(new e(), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wf(ValueAnimator valueAnimator) {
        ((FragmentSubGSearchingDeviceBinding) this.f56515a).f35280f.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void xe() {
        Ye();
        this.f56574o.postDelayed(new f(), 2000L);
    }

    public void Bf() {
        uo.s.g(this.f56518d.K0().getDeviceType(), this.f56518d.J0().value());
        this.f56518d.m0();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Fe, reason: merged with bridge method [inline-methods] */
    public SubGSearchingDeviceViewModel cd() {
        return (SubGSearchingDeviceViewModel) ViewModelProviders.of(this).get(SubGSearchingDeviceViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_searching_device;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f56518d.z2(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Handler handler = this.f56574o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ne();
        pe();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        If();
        this.f56517c.Le();
        this.f56518d.e2();
        me();
        Vf();
        Ze();
        uo.y.Q(this.f56518d.J0().value());
    }

    class h implements Animator.AnimatorListener {
        h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SubGSearchingDeviceFragment subGSearchingDeviceFragment = SubGSearchingDeviceFragment.this;
            ((SubGSearchingDeviceViewModel) subGSearchingDeviceFragment.f56516b).f61965a = 0;
            subGSearchingDeviceFragment.Ve();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            ((SubGSearchingDeviceViewModel) SubGSearchingDeviceFragment.this.f56516b).f61965a++;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
