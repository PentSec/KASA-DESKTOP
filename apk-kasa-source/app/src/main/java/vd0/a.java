package vd0;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.DeviceCommand;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.response.ResponseHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MultiCommandExecutor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f91378b = tk.d.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f91379a;

    /* JADX INFO: compiled from: MultiCommandExecutor.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f91380a;

        /* JADX INFO: renamed from: vd0.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MultiCommandExecutor.java */
        public static final class C0768a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f91381a;

            public b b() {
                return new b(this);
            }

            public C0768a c(boolean z11) {
                this.f91381a = z11;
                return this;
            }

            private C0768a() {
            }
        }

        public static C0768a a() {
            return new C0768a();
        }

        public boolean b() {
            return this.f91380a;
        }

        private b(C0768a c0768a) {
            this.f91380a = c0768a.f91381a;
        }
    }

    /* JADX INFO: compiled from: MultiCommandExecutor.java */
    private class c implements Callable<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeviceCommand f91382a;

        c(DeviceCommand deviceCommand) {
            this.f91382a = deviceCommand;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IOTResponse call() throws Exception {
            IOTRequest command = this.f91382a.getCommand();
            IOTResponse iOTResponseInvoke = this.f91382a.getDevice().invoke(command);
            iOTResponseInvoke.setRequest(command);
            iOTResponseInvoke.setRequestId(command.getRequestId());
            return iOTResponseInvoke;
        }
    }

    /* JADX INFO: compiled from: MultiCommandExecutor.java */
    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IOTRequest<vd0.b> f91384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f91385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ResponseHandler f91386c;

        d(IOTRequest<vd0.b> iOTRequest, @NonNull b bVar, ResponseHandler responseHandler) {
            this.f91384a = iOTRequest;
            this.f91385b = bVar;
            this.f91386c = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            IOTResponse iOTResponseC = a.this.c(this.f91384a, this.f91385b);
            if (!IOTResponseStatus.SUCCESS.equals(iOTResponseC.getStatus())) {
                this.f91386c.handle(iOTResponseC);
                return;
            }
            List<IOTResponse> listB = ((vd0.c) iOTResponseC.getData()).b();
            if (listB == null || listB.isEmpty()) {
                this.f91386c.handle(iOTResponseC);
                return;
            }
            iOTResponseC.setErrorCode(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION));
            iOTResponseC.setStatus(IOTResponseStatus.FAILED);
            iOTResponseC.setMsg("Request failed");
            this.f91386c.handle(iOTResponseC);
        }
    }

    public a(Executor executor) {
        this.f91379a = executor;
    }

    @Nullable
    private List<DeviceCommand> b(IOTRequest<vd0.b> iOTRequest) {
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequest, iOTRequest.getIotContext().getDeviceContext());
            vd0.b bVar = (vd0.b) iOTRequest.getData();
            if (bVar == null || bVar.a() == null) {
                return null;
            }
            List<Request> listA = bVar.a();
            ArrayList arrayList = new ArrayList();
            Iterator<Request> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(new DeviceCommand(smartDeviceResolve, IOTRequest.builder().withIotContext(iOTRequest.getIotContext()).withRequest(it.next()).build()));
            }
            return arrayList;
        } catch (UnknownDeviceException e11) {
            r.b(f91378b, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    @WorkerThread
    public IOTResponse<vd0.c> c(IOTRequest<vd0.b> iOTRequest, b bVar) {
        try {
            List<DeviceCommand> listB = b(iOTRequest);
            if (listB == null) {
                return iOTRequest.clone(ErrorConstants.IOT_UNKNOWN_DEVICE_TYPE, "Unknown Device type");
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<DeviceCommand> it = listB.iterator();
            while (it.hasNext()) {
                IOTResponse iOTResponseCall = new c(it.next()).call();
                if (iOTResponseCall == null || iOTResponseCall.getStatus() != IOTResponseStatus.SUCCESS) {
                    arrayList2.add(iOTResponseCall);
                    if (bVar.b()) {
                        break;
                    }
                } else {
                    arrayList.add(iOTResponseCall);
                }
            }
            vd0.c cVar = new vd0.c();
            cVar.c(arrayList);
            cVar.d(arrayList2);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, cVar);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public void d(IOTRequest<vd0.b> iOTRequest, ResponseHandler responseHandler) {
        e(iOTRequest, null, responseHandler);
    }

    public void e(IOTRequest<vd0.b> iOTRequest, @Nullable b bVar, ResponseHandler responseHandler) {
        if (bVar == null) {
            bVar = b.a().b();
        }
        this.f91379a.execute(new d(iOTRequest, bVar, responseHandler));
    }
}
