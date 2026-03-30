package com.tplinkra.android;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AndroidResponseHandler implements ResponseHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f72117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object[] f72118b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f72119a;

        static {
            int[] iArr = new int[IOTResponseStatus.values().length];
            f72119a = iArr;
            try {
                iArr[IOTResponseStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72119a[IOTResponseStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f72119a[IOTResponseStatus.UNAUTHORIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f72119a[IOTResponseStatus.FORBIDDEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f72119a[IOTResponseStatus.CANCELLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f72119a[IOTResponseStatus.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f72119a[IOTResponseStatus.TIMEOUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f72119a[IOTResponseStatus.PROGRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AndroidResponseHandler f72120a;

        b(AndroidResponseHandler androidResponseHandler, Looper looper) {
            super(looper);
            this.f72120a = androidResponseHandler;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f72120a.b(message);
        }
    }

    public AndroidResponseHandler() {
        this.f72117a = null;
        this.f72117a = new b(this, Looper.getMainLooper());
    }

    protected final void b(Message message) {
        IOTResponse iOTResponse = (IOTResponse) message.obj;
        if (iOTResponse.getErrorCode() != null && iOTResponse.getErrorCode().intValue() == -44) {
            e(iOTResponse);
            h(iOTResponse);
            return;
        }
        switch (a.f72119a[iOTResponse.getStatus().ordinal()]) {
            case 1:
                d((IOTResponse) message.obj);
                break;
            case 2:
            case 3:
            case 4:
                g((IOTResponse) message.obj);
                break;
            case 5:
                c((IOTResponse) message.obj);
                break;
            case 6:
            case 7:
                f((IOTResponse) message.obj);
                break;
            case 8:
                i((IOTResponse) message.obj);
                break;
            default:
                g((IOTResponse) message.obj);
                break;
        }
        h(iOTResponse);
    }

    public abstract void d(IOTResponse iOTResponse);

    public abstract void f(IOTResponse iOTResponse);

    public abstract void g(IOTResponse iOTResponse);

    @Override // com.tplinkra.network.response.ResponseHandler
    public final void handle(Object... objArr) {
        IOTResponse iOTResponse = (IOTResponse) objArr[0];
        this.f72117a.sendMessage(Message.obtain(this.f72117a, iOTResponse.getStatus().getCode(), iOTResponse));
    }

    public AndroidResponseHandler(Object... objArr) {
        this();
        this.f72118b = objArr;
    }

    public void c(IOTResponse iOTResponse) {
    }

    public void e(IOTResponse iOTResponse) {
    }

    public void h(IOTResponse iOTResponse) {
    }

    public void i(IOTResponse iOTResponse) {
    }
}
