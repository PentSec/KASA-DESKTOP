package com.tplink.iot.view.lab.locationandtime;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.authentication.model.Location;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationAndTimeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\bM\u0010NJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u0003H\u0014J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Lcom/tplink/iot/view/lab/locationandtime/LocationAndTimeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "subscribeToViewModel", "Lcom/tplinkra/iot/authentication/model/Location;", FirebaseAnalytics.Param.LOCATION, "", "xh", "Gh", "Dh", "", "loading", "Ch", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "Landroid/view/View;", "v", "onClick", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rh", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "yh", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "itemLocation", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "b", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "sh", "()Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "zh", "(Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;)V", "itemTimeZone", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "wh", "()Landroid/widget/TextView;", "Bh", "(Landroid/widget/TextView;)V", "tvLocation", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "th", "()Landroid/widget/ImageView;", "Ah", "(Landroid/widget/ImageView;)V", "ivLocationRightArrow", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2;", "e", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2;", "locationAccessDialog", "Ljava/lang/Runnable;", "f", "Ljava/lang/Runnable;", "fetchingLocationTimeout", "Lcom/tplink/libbaseui/base/core/r;", "g", "Lpf0/f;", "getMHandler", "()Lcom/tplink/libbaseui/base/core/r;", "mHandler", "Landroid/view/animation/Animation;", "i", "uh", "()Landroid/view/animation/Animation;", "loadingAnimation", "Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "k", "vh", "()Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocationAndTimeActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ConstraintLayout itemLocation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public ItemSettingLayout itemTimeZone;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public TextView tvLocation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public ImageView ivLocationRightArrow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TPMaterialDialogV2 locationAccessDialog;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f55330o = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Runnable fetchingLocationTimeout = new Runnable() { // from class: com.tplink.iot.view.lab.locationandtime.d
        @Override // java.lang.Runnable
        public final void run() {
            LocationAndTimeActivity.qh(this.f55351a);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHandler = kotlin.b.b(new yf0.a<r>() { // from class: com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity$mHandler$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final r invoke() {
            return new r(this.this$0);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f loadingAnimation = kotlin.b.b(new yf0.a<Animation>() { // from class: com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity$loadingAnimation$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Animation invoke() {
            return AnimationUtils.loadAnimation(this.this$0, R.anim.anim_common_roate);
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LocationAndTimeViewModel>() { // from class: com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LocationAndTimeViewModel invoke() {
            return (LocationAndTimeViewModel) new ViewModelProvider(this.this$0).get(LocationAndTimeViewModel.class);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ch(boolean z11) {
        if (z11) {
            rh().setEnabled(false);
            th().setImageResource(R.mipmap.icon_shortcut_loading);
            th().startAnimation(uh());
        } else {
            rh().setEnabled(true);
            th().clearAnimation();
            th().setImageResource(2131231837);
        }
    }

    private final void Dh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.locationAccessDialog;
        if (tPMaterialDialogV2 != null) {
            kotlin.jvm.internal.j.e(tPMaterialDialogV2);
            if (tPMaterialDialogV2.isShowing()) {
                return;
            }
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_ble_location_access, (ViewGroup) null, false);
        viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.lab.locationandtime.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocationAndTimeActivity.Eh(this.f55354a, view);
            }
        });
        viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.lab.locationandtime.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocationAndTimeActivity.Fh(this.f55355a, view);
            }
        });
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
        builder.e(viewInflate);
        builder.c(false);
        builder.setCancelable(false);
        builder.g(8, 8);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        this.locationAccessDialog = tPMaterialDialogV2Create;
        kotlin.jvm.internal.j.e(tPMaterialDialogV2Create);
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(LocationAndTimeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TPMaterialDialogV2 tPMaterialDialogV2 = this$0.locationAccessDialog;
        if (tPMaterialDialogV2 != null) {
            kotlin.jvm.internal.j.e(tPMaterialDialogV2);
            tPMaterialDialogV2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(LocationAndTimeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TPMaterialDialogV2 tPMaterialDialogV2 = this$0.locationAccessDialog;
        if (tPMaterialDialogV2 != null) {
            kotlin.jvm.internal.j.e(tPMaterialDialogV2);
            tPMaterialDialogV2.dismiss();
        }
        this$0.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    private final void Gh() {
        new TPLongMaterialDialogV2.Builder(this).setTitle(R.string.sync_location_dialog_title).setMessage(R.string.sync_location_dialog_text).m(R.string.sync_location_button_text, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.lab.locationandtime.e
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                LocationAndTimeActivity.Hh(this.f55352a, view);
            }
        }).j(R.string.sync_location_subtext, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.lab.locationandtime.f
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                LocationAndTimeActivity.Ih(this.f55353a, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(LocationAndTimeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.c(this$0)) {
            com.tplink.iot.view.quicksetup.base.wifi.b.c(this$0);
        } else {
            if (!com.tplink.iot.view.quicksetup.base.wifi.d.e(this$0)) {
                this$0.Dh();
                return;
            }
            this$0.Ch(true);
            this$0.mHandler.postDelayed(this$0.fetchingLocationTimeout, 90000L);
            this$0.vh().G();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(LocationAndTimeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.startActivity(new Intent(this$0, (Class<?>) SetLocationManuallyActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(LocationAndTimeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.A(this$0, R.string.common_operation_failed);
        this$0.Ch(false);
    }

    private final void subscribeToViewModel() {
        MutableLiveData<Location> mutableLiveDataW = vh().w();
        final yf0.l<Location, pf0.j> lVar = new yf0.l<Location, pf0.j>() { // from class: com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Location location) {
                invoke2(location);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Location location) {
                String strXh = LocationAndTimeActivity.this.xh(location);
                if (strXh == null || strXh.length() == 0) {
                    LocationAndTimeActivity.this.wh().setVisibility(8);
                } else {
                    LocationAndTimeActivity.this.wh().setVisibility(0);
                    LocationAndTimeActivity.this.wh().setText(LocationAndTimeActivity.this.getString(R.string.location_and_time_last_sync_time, strXh));
                }
            }
        };
        mutableLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.locationandtime.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LocationAndTimeActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MutableLiveData<String> mutableLiveDataC = vh().C();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ItemSettingLayout itemSettingLayoutSh = LocationAndTimeActivity.this.sh();
                if (str == null) {
                    str = "";
                }
                itemSettingLayoutSh.setItemInfo(str);
            }
        };
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.locationandtime.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LocationAndTimeActivity.Jh(lVar2, obj);
            }
        });
        MutableLiveData<r10.b<Boolean>> mutableLiveDataB = vh().B();
        final yf0.l<r10.b<Boolean>, pf0.j> lVar3 = new yf0.l<r10.b<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.lab.locationandtime.LocationAndTimeActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(r10.b<Boolean> bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(r10.b<Boolean> bVar) {
                Boolean boolA;
                if (bVar == null || (boolA = bVar.a()) == null) {
                    return;
                }
                LocationAndTimeActivity locationAndTimeActivity = LocationAndTimeActivity.this;
                ((BaseActivity) locationAndTimeActivity).mHandler.removeCallbacks(locationAndTimeActivity.fetchingLocationTimeout);
                locationAndTimeActivity.Ch(false);
                if (boolA.booleanValue()) {
                    return;
                }
                f0.A(locationAndTimeActivity, R.string.common_operation_failed);
            }
        };
        mutableLiveDataB.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.locationandtime.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LocationAndTimeActivity.Kh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String xh(Location location) {
        if (!vm.i.c(location)) {
            return null;
        }
        Long lValueOf = (location == null || location.getUpdatedOn() == null) ? null : Long.valueOf(location.getUpdatedOn().getTime());
        if (lValueOf == null || lValueOf.longValue() == 0) {
            return null;
        }
        Date date = new Date(lValueOf.longValue());
        TpTime.f(date, x7.i.e());
        return TpTime.f(date, x7.i.e());
    }

    public final void Ah(ImageView imageView) {
        kotlin.jvm.internal.j.h(imageView, "<set-?>");
        this.ivLocationRightArrow = imageView;
    }

    public final void Bh(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvLocation = textView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.cl_location) {
            Gh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_time_zone) {
            startActivity(new Intent(this, (Class<?>) TimeZoneActivity.class));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_location_and_time);
        setToolbarTitle(R.string.lab_location_and_time);
        View viewFindViewById = findViewById(R.id.cl_location);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.cl_location)");
        yh((ConstraintLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.item_time_zone);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.item_time_zone)");
        zh((ItemSettingLayout) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.location_info);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.location_info)");
        Bh((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.right_arrow);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.right_arrow)");
        Ah((ImageView) viewFindViewById4);
        rh().setOnClickListener(this);
        sh().setOnClickListener(this);
        subscribeToViewModel();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        vh().E();
    }

    public final ConstraintLayout rh() {
        ConstraintLayout constraintLayout = this.itemLocation;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        kotlin.jvm.internal.j.y("itemLocation");
        return null;
    }

    public final ItemSettingLayout sh() {
        ItemSettingLayout itemSettingLayout = this.itemTimeZone;
        if (itemSettingLayout != null) {
            return itemSettingLayout;
        }
        kotlin.jvm.internal.j.y("itemTimeZone");
        return null;
    }

    public final ImageView th() {
        ImageView imageView = this.ivLocationRightArrow;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.j.y("ivLocationRightArrow");
        return null;
    }

    public final Animation uh() {
        Object value = this.loadingAnimation.getValue();
        kotlin.jvm.internal.j.g(value, "<get-loadingAnimation>(...)");
        return (Animation) value;
    }

    public final LocationAndTimeViewModel vh() {
        return (LocationAndTimeViewModel) this.mViewModel.getValue();
    }

    public final TextView wh() {
        TextView textView = this.tvLocation;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvLocation");
        return null;
    }

    public final void yh(ConstraintLayout constraintLayout) {
        kotlin.jvm.internal.j.h(constraintLayout, "<set-?>");
        this.itemLocation = constraintLayout;
    }

    public final void zh(ItemSettingLayout itemSettingLayout) {
        kotlin.jvm.internal.j.h(itemSettingLayout, "<set-?>");
        this.itemTimeZone = itemSettingLayout;
    }
}
