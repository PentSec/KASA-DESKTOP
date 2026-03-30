package ng;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.SetDndEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetDndEnableResponse;
import com.tplinkra.iot.devices.common.AddDndRuleRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteDndRuleRequest;
import com.tplinkra.iot.devices.common.EditDndRuleRequest;
import com.tplinkra.iot.devices.common.GetDndRulesRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u001a\u0014B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016J(\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lng/n;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lng/m;", "Lng/l;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "O2", "q", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "u8", "e8", "z7", "", "position", ExifInterface.GPS_DIRECTION_TRUE, "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "c", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class n extends com.tplink.hellotp.ui.mvp.a<m> implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f83484d;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: ng.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lng/n$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return n.f83484d;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lng/n$b;", "Ljava/util/Comparator;", "Lcom/tplinkra/iot/devices/common/Schedule;", "sr1", "sr2", "", "a", "<init>", "(Lng/n;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class b implements Comparator<Schedule> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Schedule sr1, Schedule sr2) {
            kotlin.jvm.internal.j.h(sr1, "sr1");
            kotlin.jvm.internal.j.h(sr2, "sr2");
            int iIntValue = sr1.getMin().intValue();
            Integer min = sr2.getMin();
            kotlin.jvm.internal.j.g(min, "sr2.min");
            return kotlin.jvm.internal.j.j(iIntValue, min.intValue());
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"ng/n$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f83488d;

        c(DeviceContext deviceContext) {
            this.f83488d = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, CreateScheduledEventResponse.class)) {
                n.this.q(this.f83488d);
                return;
            }
            m mVarB8 = n.this.B8();
            if (mVarB8 != null) {
                mVarB8.T8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            m mVarB8 = n.this.B8();
            if (mVarB8 != null) {
                mVarB8.T8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            Integer errorCode;
            boolean z11 = false;
            if (iOTResponse != null && (errorCode = iOTResponse.getErrorCode()) != null && errorCode.intValue() == -41115) {
                z11 = true;
            }
            if (z11) {
                m mVarB8 = n.this.B8();
                if (mVarB8 != null) {
                    mVarB8.Ab();
                    return;
                }
                return;
            }
            m mVarB82 = n.this.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"ng/n$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n f83489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f83490e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, n nVar, DeviceContext deviceContext) {
            super(bVar);
            this.f83489d = nVar;
            this.f83490e = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(n.INSTANCE.a(), "onComplete ：deleteSchedule");
            this.f83489d.q(this.f83490e);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(n.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            m mVarB8 = this.f83489d.B8();
            if (mVarB8 != null) {
                mVarB8.T8();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(n.INSTANCE.a(), "onFailed ：deleteSchedule");
            m mVarB8 = this.f83489d.B8();
            if (mVarB8 != null) {
                mVarB8.T8();
            }
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"ng/n$e", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f83492d;

        e(DeviceContext deviceContext) {
            this.f83492d = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, UpdateScheduledEventResponse.class)) {
                n.this.q(this.f83492d);
                return;
            }
            m mVarB8 = n.this.B8();
            if (mVarB8 != null) {
                mVarB8.T8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            m mVarB8 = n.this.B8();
            if (mVarB8 != null) {
                mVarB8.T8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            Integer errorCode;
            boolean z11 = false;
            if (iOTResponse != null && (errorCode = iOTResponse.getErrorCode()) != null && errorCode.intValue() == -41115) {
                z11 = true;
            }
            if (z11) {
                m mVarB8 = n.this.B8();
                if (mVarB8 != null) {
                    mVarB8.Ab();
                    return;
                }
                return;
            }
            m mVarB82 = n.this.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"ng/n$f", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n f83493d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(com.tplink.hellotp.util.b bVar, n nVar) {
            super(bVar);
            this.f83493d = nVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(n.INSTANCE.a(), "onComplete ：getAllSchedules");
            if (td0.c.c(iotResponse, GetScheduleResponse.class)) {
                Object data = iotResponse.getData();
                kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.common.GetScheduleResponse");
                List<Schedule> scheduleList = ((GetScheduleResponse) data).getScheduleList();
                Collections.sort(scheduleList, this.f83493d.new b());
                m mVarB8 = this.f83493d.B8();
                if (mVarB8 != null) {
                    kotlin.jvm.internal.j.g(scheduleList, "scheduleList");
                    mVarB8.i4(scheduleList);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(n.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            m mVarB8 = this.f83493d.B8();
            if (mVarB8 != null) {
                mVarB8.i4(new ArrayList());
            }
            m mVarB82 = this.f83493d.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(n.INSTANCE.a(), "onFailed ：getAllSchedules");
            m mVarB8 = this.f83493d.B8();
            if (mVarB8 != null) {
                mVarB8.i4(new ArrayList());
            }
            m mVarB82 = this.f83493d.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"ng/n$g", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n f83494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f83495e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(com.tplink.hellotp.util.b bVar, n nVar, boolean z11) {
            super(bVar);
            this.f83494d = nVar;
            this.f83495e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            m mVarB8;
            super.d(iOTResponse);
            if (!td0.c.c(iOTResponse, SetDndEnableResponse.class) || (mVarB8 = this.f83494d.B8()) == null) {
                return;
            }
            mVarB8.Q7(this.f83495e);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            m mVarB8 = this.f83494d.B8();
            if (mVarB8 != null) {
                mVarB8.Q7(!this.f83495e);
            }
            m mVarB82 = this.f83494d.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            m mVarB8 = this.f83494d.B8();
            if (mVarB8 != null) {
                mVarB8.Q7(!this.f83495e);
            }
            m mVarB82 = this.f83494d.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }
    }

    /* JADX INFO: compiled from: DoNotDisturbScheduleListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"ng/n$h", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n f83496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f83497e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f83498f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.tplink.hellotp.util.b bVar, n nVar, int i11, boolean z11) {
            super(bVar);
            this.f83496d = nVar;
            this.f83497e = i11;
            this.f83498f = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(n.INSTANCE.a(), "onComplete ：enableSchedule");
            m mVarB8 = this.f83496d.B8();
            if (mVarB8 != null) {
                mVarB8.t1(this.f83497e, this.f83498f);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(n.INSTANCE.a(), Log.getStackTraceString(iotResponse.getException()));
            m mVarB8 = this.f83496d.B8();
            if (mVarB8 != null) {
                mVarB8.t1(this.f83497e, !this.f83498f);
            }
            m mVarB82 = this.f83496d.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(n.INSTANCE.a(), "onFailed ：enableSchedule");
            m mVarB8 = this.f83496d.B8();
            if (mVarB8 != null) {
                mVarB8.t1(this.f83497e, !this.f83498f);
            }
            m mVarB82 = this.f83496d.B8();
            if (mVarB82 != null) {
                mVarB82.T8();
            }
        }
    }

    static {
        String simpleName = n.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "DoNotDisturbScheduleList…er::class.java.simpleName");
        f83484d = simpleName;
    }

    public n(zd0.a appConfig) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // ng.l
    public void O2(DeviceContext deviceContext, boolean z11) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        m mVarB8 = B8();
        if (mVarB8 != null) {
            mVarB8.t();
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        SetDndEnableRequest setDndEnableRequest = new SetDndEnableRequest();
        setDndEnableRequest.setEnabled(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(setDndEnableRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new g(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, z11));
        } catch (Exception e11) {
            r.b(f83484d, r.d(e11));
        }
    }

    @Override // ng.l
    public void T(DeviceContext deviceContext, Schedule schedule, int i11, boolean z11) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(schedule, "schedule");
        m mVarB8 = B8();
        if (mVarB8 != null) {
            mVarB8.t();
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        EditDndRuleRequest editDndRuleRequest = new EditDndRuleRequest();
        editDndRuleRequest.setSchedule(schedule);
        editDndRuleRequest.getSchedule().setEnabled(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(editDndRuleRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new h(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, i11, z11));
        } catch (UnknownDeviceException e11) {
            r.b(f83484d, Log.getStackTraceString(e11));
        }
    }

    @Override // ng.l
    public void e8(DeviceContext deviceContext, Schedule schedule) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(schedule, "schedule");
        m mVarB8 = B8();
        if (mVarB8 != null) {
            mVarB8.t();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.appConfig), deviceContext);
        EditDndRuleRequest editDndRuleRequest = new EditDndRuleRequest();
        editDndRuleRequest.setSchedule(schedule);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextB).request(editDndRuleRequest).build();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new e(deviceContext));
            return;
        }
        m mVarB82 = B8();
        if (mVarB82 != null) {
            mVarB82.T8();
        }
    }

    @Override // ng.l
    public void q(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        m mVarB8 = B8();
        if (mVarB8 != null) {
            mVarB8.t();
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(new GetDndRulesRequest()).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new f(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this));
        } catch (UnknownDeviceException e11) {
            r.b(f83484d, r.d(e11));
        }
    }

    @Override // ng.l
    public void u8(DeviceContext deviceContext, Schedule schedule) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(schedule, "schedule");
        m mVarB8 = B8();
        if (mVarB8 != null) {
            mVarB8.t();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.appConfig), deviceContext);
        AddDndRuleRequest addDndRuleRequest = new AddDndRuleRequest();
        addDndRuleRequest.setSchedule(schedule);
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextB).request(addDndRuleRequest).build();
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new c(deviceContext));
            return;
        }
        m mVarB82 = B8();
        if (mVarB82 != null) {
            mVarB82.T8();
        }
    }

    @Override // ng.l
    public void z7(DeviceContext deviceContext, Schedule schedule) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(schedule, "schedule");
        m mVarB8 = B8();
        if (mVarB8 != null) {
            mVarB8.t();
        }
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        DeleteDndRuleRequest deleteDndRuleRequest = new DeleteDndRuleRequest();
        deleteDndRuleRequest.setId(schedule.getId());
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(iOTContextI).request(deleteDndRuleRequest).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new d(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), this, deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f83484d, Log.getStackTraceString(e11));
        }
    }
}
