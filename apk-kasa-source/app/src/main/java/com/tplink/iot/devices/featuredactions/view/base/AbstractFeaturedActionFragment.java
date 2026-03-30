package com.tplink.iot.devices.featuredactions.view.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.databinding.FragmentAbstractFeaturedActionBinding;
import com.tplink.iot.devices.featuredactions.adapter.FeaturedActionDeviceSelectAdapter;
import com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.view.smart.utils.i;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import pf0.f;
import uo.w;
import yf0.l;
import yq.DevicePlaceholder;
import yq.FeaturedActionDeviceInfo;

/* JADX INFO: compiled from: AbstractFeaturedActionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0017\b&\u0018\u0000 t*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001uB\u0007¢\u0006\u0004\br\u0010sJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001d\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0016\u0010\u0013\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u0018\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0002J$\u0010\u001c\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010H\u0002J\u000f\u0010\u001d\u001a\u00028\u0000H&¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b \u0010!J\u0010\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0011H&J\b\u0010&\u001a\u00020%H\u0016J\u0012\u0010)\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0005H\u0017J\u0018\u00100\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016J\u0010\u00103\u001a\u00020#2\u0006\u00102\u001a\u000201H\u0016J\"\u00108\u001a\u00020\u00052\u0006\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020%2\b\u00107\u001a\u0004\u0018\u000106H\u0016J\b\u00109\u001a\u00020\u0005H\u0016J\u0016\u0010<\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020%0:H\u0004J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020#H\u0004J\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0004J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0010H&J*\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\f\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u0010H\u0004J\u0010\u0010F\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020AH\u0004J\u0015\u0010J\u001a\u00020#*\u00020G2\u0006\u0010I\u001a\u00020HH\u0084\u0004J\u0015\u0010L\u001a\u00020#*\u00020G2\u0006\u0010K\u001a\u00020HH\u0084\u0004J\u0015\u0010N\u001a\u00020#*\u00020G2\u0006\u0010M\u001a\u00020HH\u0084\u0004R\u001c\u0010S\u001a\u0004\u0018\u00010H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001b\u0010W\u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010\u001eR$\u0010^\u001a\u0004\u0018\u0001018\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010f\u001a\u0004\u0018\u00010_8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010j\u001a\u0004\u0018\u00010_8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010a\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR\u0014\u0010l\u001a\u00020H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010RR\u0014\u0010n\u001a\u00020H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010RR\u0014\u0010q\u001a\u00020%8gX¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006v"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionFragment;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "VM", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAbstractFeaturedActionBinding;", "Lpf0/j;", "ne", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "re", "", "smarts", "ve", "([Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;)V", "ce", "Wd", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevices", "de", "filteredDevices", "Lyq/c;", "le", "featuredActionDevices", "je", "devices", "Lyq/a;", "placeholders", "Ye", "Sd", "()Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "selectedDevices", "me", "(Ljava/util/List;)[Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "device", "", "td", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Zc", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lc", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "fe", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "pe", "deviceList", "ud", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "Gd", "supportCategories", "Ad", "category", "yd", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "", "eventId", "Ke", "propertyId", "Le", "serviceId", "Ve", "i", "Ljava/lang/String;", "Ld", "()Ljava/lang/String;", "tipText", "k", "Lpf0/f;", "Dd", "mViewModel", "o", "Landroid/view/MenuItem;", "getMApplyMenuItem", "()Landroid/view/MenuItem;", "setMApplyMenuItem", "(Landroid/view/MenuItem;)V", "mApplyMenuItem", "Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter;", "p", "Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter;", "getMAdapter", "()Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter;", "setMAdapter", "(Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter;)V", "mAdapter", "q", "getMHolderAdapter", "setMHolderAdapter", "mHolderAdapter", "Od", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Cd", "description", "Ed", "()I", "sceneImgId", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractFeaturedActionFragment<VM extends AbstractFeaturedActionViewModel> extends IoTMVVMBaseFragment<FragmentAbstractFeaturedActionBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String tipText;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private MenuItem mApplyMenuItem;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private FeaturedActionDeviceSelectAdapter mAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private FeaturedActionDeviceSelectAdapter mHolderAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f39994r = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$mViewModel$2
        final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TVM; */
        @Override // yf0.a
        public final AbstractFeaturedActionViewModel invoke() {
            return this.this$0.Sd();
        }
    });

    /* JADX INFO: compiled from: AbstractFeaturedActionFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39995a;

        static {
            int[] iArr = new int[EnumIoTCategory.values().length];
            try {
                iArr[EnumIoTCategory.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumIoTCategory.LIGHT_STRIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumIoTCategory.PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumIoTCategory.HUB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumIoTCategory.HUB_PLUG.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumIoTCategory.CAMERA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumIoTCategory.TAPODOORBELL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_PLUG.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumIoTCategory.SWITCH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_BUTTON.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_MOTION_SENSOR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_CONTACT_SENSOR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_WATER_LEAK_SENSOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_TEMP_HMDT_SENSOR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRV.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumIoTCategory.ROBOT_VAC.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            f39995a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void Ye(List<FeaturedActionDeviceInfo> list, List<DevicePlaceholder> list2) {
        if (this.mAdapter == null) {
            Context contextRequireContext = requireContext();
            j.g(contextRequireContext, "requireContext()");
            FeaturedActionDeviceSelectAdapter featuredActionDeviceSelectAdapter = new FeaturedActionDeviceSelectAdapter(contextRequireContext);
            featuredActionDeviceSelectAdapter.W(new l<Boolean, pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$updateAdapter$1$1
                final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return pf0.j.f86523a;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public final void invoke(boolean z11) {
                    this.this$0.pe(!z11);
                }
            });
            this.mAdapter = featuredActionDeviceSelectAdapter;
            getMBinding().f31053e.setAdapter(this.mAdapter);
        }
        FeaturedActionDeviceSelectAdapter featuredActionDeviceSelectAdapter2 = this.mAdapter;
        if (featuredActionDeviceSelectAdapter2 != null) {
            featuredActionDeviceSelectAdapter2.T(list, r.i());
        }
        if (this.mHolderAdapter == null) {
            Context contextRequireContext2 = requireContext();
            j.g(contextRequireContext2, "requireContext()");
            FeaturedActionDeviceSelectAdapter featuredActionDeviceSelectAdapter3 = new FeaturedActionDeviceSelectAdapter(contextRequireContext2);
            getMBinding().f31054f.setAdapter(featuredActionDeviceSelectAdapter3);
            this.mHolderAdapter = featuredActionDeviceSelectAdapter3;
        }
        FeaturedActionDeviceSelectAdapter featuredActionDeviceSelectAdapter4 = this.mHolderAdapter;
        if (featuredActionDeviceSelectAdapter4 != null) {
            featuredActionDeviceSelectAdapter4.T(r.i(), list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ce(SmartInfo smartInfo) {
        SmartActionDetailActivity.INSTANCE.d(this, smartInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void de(List<? extends BaseALIoTDevice> list) {
        List<FeaturedActionDeviceInfo> listLe = le(ud(list));
        List<DevicePlaceholder> listAd = Ad(listLe, Gd());
        boolean z11 = listLe.isEmpty() && listAd.isEmpty();
        TextView textView = getMBinding().f31057k;
        j.g(textView, "mBinding.tvEmpty");
        textView.setVisibility(z11 ? 0 : 8);
        Group group = getMBinding().f31051c;
        j.g(group, "mBinding.groupDeviceHolder");
        group.setVisibility(true ^ listAd.isEmpty() ? 0 : 8);
        Ye(listLe, listAd);
        Dd().b0(listLe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void je(List<FeaturedActionDeviceInfo> list) {
        Ye(list, Ad(list, Gd()));
    }

    private final List<FeaturedActionDeviceInfo> le(List<? extends BaseALIoTDevice> filteredDevices) {
        List<? extends BaseALIoTDevice> list = filteredDevices;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (BaseALIoTDevice baseALIoTDevice : list) {
            arrayList.add(new FeaturedActionDeviceInfo(baseALIoTDevice, td(baseALIoTDevice), null, 4, null));
        }
        return arrayList;
    }

    private final void ne() {
        List<BaseALIoTDevice> listI;
        w.f(getMDeviceIdMD5());
        FeaturedActionDeviceSelectAdapter featuredActionDeviceSelectAdapter = this.mAdapter;
        if (featuredActionDeviceSelectAdapter == null || (listI = featuredActionDeviceSelectAdapter.L()) == null) {
            listI = r.i();
        }
        SmartInfo[] smartInfoArrMe = me(listI);
        if (smartInfoArrMe.length == 1) {
            re(smartInfoArrMe[0]);
        } else if (smartInfoArrMe.length == 2) {
            ve(smartInfoArrMe);
        }
    }

    private final void re(final SmartInfo smartInfo) {
        Context context = getContext();
        if (context != null) {
            com.tplink.iot.Utils.extension.l.I(context, new l<u, pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$showConfirmDialogForOneSmart$1
                final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.l(R.string.scene_apply_dialog_hint);
                    u.g(showTPMaterialDialogV3, R.string.common_cancel, showTPMaterialDialogV3.getBtnColorBlack(), null, 4, null);
                    int btnColorBlue = showTPMaterialDialogV3.getBtnColorBlue();
                    final AbstractFeaturedActionFragment<VM> abstractFeaturedActionFragment = this.this$0;
                    final SmartInfo smartInfo2 = smartInfo;
                    showTPMaterialDialogV3.i(R.string.common_create, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$showConfirmDialogForOneSmart$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            w.i(abstractFeaturedActionFragment.getMDeviceIdMD5());
                            abstractFeaturedActionFragment.ce(smartInfo2);
                        }
                    });
                }
            });
        }
    }

    private final void ve(final SmartInfo[] smarts) {
        Context context = getContext();
        if (context != null) {
            com.tplink.iot.Utils.extension.l.I(context, new l<u, pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$showConfirmDialogForTwoSmarts$1
                final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.l(R.string.scene_apply_dialog_multi_smarts_hint);
                    u.g(showTPMaterialDialogV3, R.string.common_cancel, showTPMaterialDialogV3.getBtnColorBlack(), null, 4, null);
                    int btnColorBlue = showTPMaterialDialogV3.getBtnColorBlue();
                    final AbstractFeaturedActionFragment<VM> abstractFeaturedActionFragment = this.this$0;
                    final SmartInfo[] smartInfoArr = smarts;
                    showTPMaterialDialogV3.i(R.string.create_now, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$showConfirmDialogForTwoSmarts$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            w.i(abstractFeaturedActionFragment.getMDeviceIdMD5());
                            abstractFeaturedActionFragment.Dd().v(smartInfoArr);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    protected final List<DevicePlaceholder> Ad(List<FeaturedActionDeviceInfo> devices, List<? extends EnumIoTCategory> supportCategories) {
        j.h(devices, "devices");
        j.h(supportCategories, "supportCategories");
        List<? extends EnumIoTCategory> list = supportCategories;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(h.l((EnumIoTCategory) it.next()));
        }
        ArrayList<EnumIoTCategory> arrayList2 = new ArrayList(CollectionsKt___CollectionsKt.J(arrayList));
        for (FeaturedActionDeviceInfo featuredActionDeviceInfo : devices) {
            if (arrayList2.isEmpty()) {
                break;
            }
            EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(featuredActionDeviceInfo.getDevice().getCategory());
            EnumIoTCategory enumIoTCategoryL = enumIoTCategoryFromString != null ? h.l(enumIoTCategoryFromString) : null;
            if (enumIoTCategoryL != null) {
                arrayList2.remove(enumIoTCategoryL);
            }
        }
        ArrayList arrayList3 = new ArrayList(s.s(arrayList2, 10));
        for (EnumIoTCategory it2 : arrayList2) {
            j.g(it2, "it");
            arrayList3.add(yd(it2));
        }
        return arrayList3;
    }

    public abstract String Cd();

    protected final VM Dd() {
        return (VM) this.mViewModel.getValue();
    }

    @DrawableRes
    public abstract int Ed();

    public abstract List<EnumIoTCategory> Gd();

    protected final boolean Ke(ThingModel thingModel, String eventId) {
        j.h(thingModel, "<this>");
        j.h(eventId, "eventId");
        return thingModel.getThingEvent(eventId) != null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment
    public void Lc() {
        FragmentKt.findNavController(this).popBackStack();
    }

    /* JADX INFO: renamed from: Ld, reason: from getter */
    public String getTipText() {
        return this.tipText;
    }

    protected final boolean Le(ThingModel thingModel, String propertyId) {
        j.h(thingModel, "<this>");
        j.h(propertyId, "propertyId");
        return thingModel.getThingProperty(propertyId) != null;
    }

    public abstract String Od();

    public abstract VM Sd();

    protected final boolean Ve(ThingModel thingModel, String serviceId) {
        j.h(thingModel, "<this>");
        j.h(serviceId, "serviceId");
        return thingModel.getThingService(serviceId) != null;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    @CallSuper
    public void Zc() {
        LiveData<List<BaseALIoTDevice>> liveDataC = Dd().C();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new l<List<? extends BaseALIoTDevice>, pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$subscribeToViewModel$1
            final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                if (list != null) {
                    this.this$0.de(list);
                }
            }
        };
        liveDataC.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devices.featuredactions.view.base.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractFeaturedActionFragment.xe(lVar, obj);
            }
        });
        LiveData<List<FeaturedActionDeviceInfo>> liveDataL = Dd().L();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final l<List<? extends FeaturedActionDeviceInfo>, pf0.j> lVar2 = new l<List<? extends FeaturedActionDeviceInfo>, pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$subscribeToViewModel$2
            final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends FeaturedActionDeviceInfo> list) {
                invoke2((List<FeaturedActionDeviceInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<FeaturedActionDeviceInfo> list) {
                if (list != null) {
                    this.this$0.je(list);
                }
            }
        };
        liveDataL.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.devices.featuredactions.view.base.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractFeaturedActionFragment.De(lVar2, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataI = Dd().I();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final l<p20.a<Integer>, pf0.j> lVar3 = new l<p20.a<Integer>, pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$subscribeToViewModel$3
            final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                if (aVar != null) {
                    this.this$0.fe(aVar);
                }
            }
        };
        liveDataI.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.devices.featuredactions.view.base.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractFeaturedActionFragment.Fe(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39994r.clear();
    }

    protected final void fe(p20.a<Integer> event) {
        j.h(event, "event");
        Integer numA = event.a();
        if (numA == null) {
            return;
        }
        int iIntValue = numA.intValue();
        if (iIntValue == -300) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
                return;
            }
            return;
        }
        if (iIntValue == -200) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                com.tplink.iot.Utils.extension.l.n(activity2, new yf0.a<pf0.j>(this) { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment$handleApplyEvent$1
                    final /* synthetic */ AbstractFeaturedActionFragment<VM> this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.this$0 = this;
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.this$0.Wd();
                    }
                });
                return;
            }
            return;
        }
        if (iIntValue == -100) {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                com.tplink.iot.Utils.extension.l.x(activity3, null, 1, null);
                return;
            }
            return;
        }
        com.tplink.iot.Utils.extension.l.j();
        if (iIntValue == 15015) {
            h.D(getActivity());
            return;
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            i.g(activity4, iIntValue, null, 2, null);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_abstract_featured_action;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        String str;
        getMBinding().f31059p.setText(Od());
        getMBinding().f31056i.setText(Cd());
        getMBinding().f31052d.setImageResource(Ed());
        TextView initView$lambda$0 = getMBinding().f31058o;
        j.g(initView$lambda$0, "initView$lambda$0");
        initView$lambda$0.setVisibility(getTipText() != null ? 0 : 8);
        if (getTipText() == null) {
            str = "";
        } else {
            str = "* " + getTipText();
        }
        initView$lambda$0.setText(str);
        RecyclerView.ItemAnimator itemAnimator = getMBinding().f31053e.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator == null) {
            return;
        }
        simpleItemAnimator.setSupportsChangeAnimations(false);
    }

    public abstract SmartInfo[] me(List<? extends BaseALIoTDevice> selectedDevices);

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 == -1 && i11 == 1180) {
            Wd();
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        j.h(menu, "menu");
        j.h(inflater, "inflater");
        inflater.inflate(R.menu.menu_apply, menu);
        this.mApplyMenuItem = menu.findItem(R.id.action_apply);
        pe(false);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        j.h(item, "item");
        if (item.getItemId() != R.id.action_apply) {
            return super.onOptionsItemSelected(item);
        }
        ne();
        return true;
    }

    protected final void pe(boolean z11) {
        MenuItem menuItem = this.mApplyMenuItem;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(z11);
    }

    public abstract boolean td(BaseALIoTDevice device);

    protected final List<BaseALIoTDevice> ud(List<? extends BaseALIoTDevice> deviceList) {
        j.h(deviceList, "deviceList");
        List<EnumIoTCategory> listGd = Gd();
        ArrayList arrayList = new ArrayList();
        for (Object obj : deviceList) {
            if (CollectionsKt___CollectionsKt.I(listGd, EnumIoTCategory.fromString(((BaseALIoTDevice) obj).getCategory()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    protected final DevicePlaceholder yd(EnumIoTCategory category) {
        j.h(category, "category");
        switch (b.f39995a[category.ordinal()]) {
            case 1:
            case 2:
                String string = getString(R.string.smart_bulb);
                j.g(string, "getString(R.string.smart_bulb)");
                return new DevicePlaceholder(R.drawable.ic_tapo_bulb_kasa_style, string, category, "https://www.kasasmart.com/us/products/smart-lighting");
            case 3:
                String string2 = getString(R.string.smart_light_strip);
                j.g(string2, "getString(R.string.smart_light_strip)");
                return new DevicePlaceholder(R.drawable.ic_kasa_light_strips, string2, category, "https://www.kasasmart.com/us/products/smart-lighting");
            case 4:
            case 5:
            case 6:
                int iO = y.o(EnumIoTAvatarType.PLUG, null, null);
                String string3 = getString(R.string.plug);
                j.g(string3, "getString(R.string.plug)");
                return new DevicePlaceholder(iO, string3, category, "https://www.kasasmart.com/us/products/smart-plugs");
            case 7:
            case 8:
                String string4 = getString(R.string.smart_hub);
                j.g(string4, "getString(R.string.smart_hub)");
                return new DevicePlaceholder(R.drawable.ic_kasa_hub, string4, category, "https://www.kasasmart.com/us/");
            case 9:
                String string5 = getString(R.string.smart_camera);
                j.g(string5, "getString(R.string.smart_camera)");
                return new DevicePlaceholder(2131233347, string5, category, "https://www.tapo.com/en/product/smart-camera/");
            case 10:
                String string6 = getString(R.string.smart_doorbell);
                j.g(string6, "getString(R.string.smart_doorbell)");
                return new DevicePlaceholder(R.mipmap.iot_doorbell_48, string6, category, null, 8, null);
            case 11:
                String string7 = getString(R.string.plug);
                j.g(string7, "getString(R.string.plug)");
                return new DevicePlaceholder(R.drawable.ic_kasa_plug, string7, category, null, 8, null);
            case 12:
            case 13:
            case 14:
            case 15:
                String string8 = getString(R.string.smart_switch);
                j.g(string8, "getString(R.string.smart_switch)");
                return new DevicePlaceholder(R.drawable.ic_kasa_switch_no_background, string8, category, "https://www.kasasmart.com/us/products/smart-switches");
            case 16:
                String string9 = getString(R.string.smart_button);
                j.g(string9, "getString(R.string.smart_button)");
                return new DevicePlaceholder(R.drawable.ic_s200b, string9, category, "https://www.kasasmart.com/us/products/smart-switches");
            case 17:
                String string10 = getString(R.string.iot_motion_sensor);
                j.g(string10, "getString(R.string.iot_motion_sensor)");
                return new DevicePlaceholder(R.drawable.ic_kasa_sensor, string10, category, "https://www.tapo.com/en/product/smart-sensor/");
            case 18:
                String string11 = getString(R.string.iot_contact_sensor);
                j.g(string11, "getString(R.string.iot_contact_sensor)");
                return new DevicePlaceholder(R.drawable.ic_t110, string11, category, "https://www.tapo.com/en/product/smart-sensor/");
            case 19:
                String string12 = getString(R.string.iot_water_leak_sensor);
                j.g(string12, "getString(R.string.iot_water_leak_sensor)");
                return new DevicePlaceholder(R.drawable.ic_kasa_sensor, string12, category, "https://www.tapo.com/en/product/smart-sensor/");
            case 20:
                String string13 = getString(R.string.iot_temperature_humidity_sensor);
                j.g(string13, "getString(R.string.iot_t…perature_humidity_sensor)");
                return new DevicePlaceholder(R.drawable.ic_kasa_sensor, string13, category, "https://www.tapo.com/en/product/smart-sensor/");
            case 21:
                String string14 = getString(R.string.smart_thermostat);
                j.g(string14, "getString(R.string.smart_thermostat)");
                return new DevicePlaceholder(R.drawable.ic_kasa_ke100, string14, category, null, 8, null);
            case 22:
                String string15 = getString(R.string.robot_vacuum);
                j.g(string15, "getString(R.string.robot_vacuum)");
                return new DevicePlaceholder(R.mipmap.iot_vac_48, string15, category, "https://www.tapo.com/en/product/robot-vacuum/");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
