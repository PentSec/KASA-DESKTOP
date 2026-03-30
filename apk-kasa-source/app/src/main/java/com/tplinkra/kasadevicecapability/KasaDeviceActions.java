package com.tplinkra.kasadevicecapability;

import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicecapability.actions.ActionConstants;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDeviceActions {
    public static Action A;
    public static Action B;
    public static Action C;
    public static Action D;
    public static Action E;
    public static Action F;
    public static Action G;
    public static Action H;
    public static Action I;
    public static Action J;
    public static Action K;
    public static Action L;
    public static Action M;
    public static Action N;
    public static Action O;
    public static Action P;
    public static Action Q;
    public static Action R;
    public static Action S;
    public static Action T;
    public static Action U;
    public static Action V;
    public static Action W;
    public static Action X;
    public static Action Y;
    public static Action Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Action f73120a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static Action f73121a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Action f73122b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static Action f73123b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Action f73124c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static Action f73125c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Action f73126d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static Action f73127d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Action f73128e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static Action f73129e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Action f73130f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static Action f73131f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Action f73132g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static Action f73133g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Action f73134h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static Action f73135h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Action f73136i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static Action f73137i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Action f73138j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static Action f73139j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Action f73140k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static Action f73141k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Action f73142l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static Action f73143l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Action f73144m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static Action f73145m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Action f73146n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static Action f73147n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Action f73148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Action f73149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Action f73150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Action f73151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Action f73152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Action f73153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Action f73154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static Action f73155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Action f73156w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Action f73157x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Action f73158y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static Action f73159z;

    static {
        a();
    }

    private static void a() {
        f73120a = Action.builder().id(ActionConstants.ON).title("On").description("Turns on a smart plug").state(KasaDeviceState.f73165a).requestSupplier(KasaDeviceRequestSupplier.c0()).build();
        f73122b = Action.builder().id(ActionConstants.OFF).title("Off").description("Turns off a smart plug").state(KasaDeviceState.f73165a).requestSupplier(KasaDeviceRequestSupplier.b0()).build();
        f73124c = Action.builder().id(ActionConstants.GET_DAILY_ENERGY_STATS).title("Get daily energy stats").description("Get daily energy stats").requestSupplier(KasaDeviceRequestSupplier.S()).build();
        f73146n = Action.builder().id(ActionConstants.GET_MONTHLY_ENERGY_STATS).title("Get monthly energy stats").description("Get monthly energy stats").requestSupplier(KasaDeviceRequestSupplier.T()).build();
        f73142l = Action.builder().id(ActionConstants.ERASE_ENERGY_STATS).title("Erase energy stats").description("Erase energy stats").requestSupplier(KasaDeviceRequestSupplier.R()).build();
        f73144m = Action.builder().id(ActionConstants.GET_REALTIME_ENERGY_STATS).title("Get real time energy stats").description("Get real time energy stats").requestSupplier(KasaDeviceRequestSupplier.Z()).build();
        f73148o = Action.builder().id(ActionConstants.GET_DAILY_RUNTIME_STATS).title("Get daily runtime stats").description("Get daily runtime stats").requestSupplier(KasaDeviceRequestSupplier.U()).build();
        f73149p = Action.builder().id(ActionConstants.GET_MONTHLY_RUNTIME_STATS).title("Get monthly runtime stats").description("Get monthly runtime stats").requestSupplier(KasaDeviceRequestSupplier.V()).build();
        f73126d = Action.builder().id(ActionConstants.CREATE_SCHEDULE).title("Creates schedule").description("Creates a new schedule").requestSupplier(KasaDeviceRequestSupplier.O()).build();
        f73128e = Action.builder().id(ActionConstants.GET_SCHEDULE).title("Get schedule").description("Get schedule by id").requestSupplier(KasaDeviceRequestSupplier.W()).build();
        f73130f = Action.builder().id(ActionConstants.UPDATE_SCHEDULE).title("Update schedule").description("Updates a schedule").requestSupplier(KasaDeviceRequestSupplier.d0()).build();
        f73132g = Action.builder().id(ActionConstants.DELETE_SCHEDULE).title("Deletes schedule").description("Deletes a schedule").requestSupplier(KasaDeviceRequestSupplier.Q()).build();
        f73134h = Action.builder().id(ActionConstants.LIST_SCHEDULES).title("Get schedule").description("Get all schedules of a device").requestSupplier(KasaDeviceRequestSupplier.X()).build();
        f73136i = Action.builder().id(ActionConstants.NEXT_SCHEDULE).title("Next schedule").description("Gets the next upcoming schedule").requestSupplier(KasaDeviceRequestSupplier.Y()).build();
        f73138j = Action.builder().id(ActionConstants.SET_SCHEDULE).title("Set schedule").description("Enables a schedule").requestSupplier(KasaDeviceRequestSupplier.a0()).build();
        f73140k = Action.builder().id(ActionConstants.DELETE_ALL_SCHEDULE).title("Delete all schedules").description("Delete all schedules").requestSupplier(KasaDeviceRequestSupplier.P()).build();
        f73150q = Action.builder().id(ActionConstants.ON).title("On").description("Turns on a smart switch").state(KasaDeviceState.f73165a).requestSupplier(KasaDeviceRequestSupplier.o0()).build();
        f73151r = Action.builder().id(ActionConstants.OFF).title("Off").description("Turns off a smart switch").state(KasaDeviceState.f73165a).requestSupplier(KasaDeviceRequestSupplier.n0()).build();
        f73152s = Action.builder().id(ActionConstants.CREATE_SCHEDULE).title("Creates schedule").description("Creates a new schedule").requestSupplier(KasaDeviceRequestSupplier.e0()).build();
        f73153t = Action.builder().id(ActionConstants.GET_SCHEDULE).title("Get schedule").description("Get schedule by id").requestSupplier(KasaDeviceRequestSupplier.j0()).build();
        f73154u = Action.builder().id(ActionConstants.UPDATE_SCHEDULE).title("Update schedule").description("Updates a schedule").requestSupplier(KasaDeviceRequestSupplier.p0()).build();
        f73155v = Action.builder().id(ActionConstants.DELETE_SCHEDULE).title("Deletes schedule").description("Deletes a schedule").requestSupplier(KasaDeviceRequestSupplier.g0()).build();
        f73156w = Action.builder().id(ActionConstants.LIST_SCHEDULES).title("Get schedule").description("Get all schedules of a device").requestSupplier(KasaDeviceRequestSupplier.k0()).build();
        f73157x = Action.builder().id(ActionConstants.NEXT_SCHEDULE).title("Next schedule").description("Gets the next upcoming schedule").requestSupplier(KasaDeviceRequestSupplier.l0()).build();
        f73158y = Action.builder().id(ActionConstants.SET_SCHEDULE).title("Set schedule").description("Enables a schedule").requestSupplier(KasaDeviceRequestSupplier.m0()).build();
        f73159z = Action.builder().id(ActionConstants.DELETE_ALL_SCHEDULE).title("Delete all schedules").description("Delete all schedules").requestSupplier(KasaDeviceRequestSupplier.f0()).build();
        A = Action.builder().id(ActionConstants.GET_DAILY_RUNTIME_STATS).title("Get daily runtime stats").description("Get daily runtime stats").requestSupplier(KasaDeviceRequestSupplier.h0()).build();
        B = Action.builder().id(ActionConstants.GET_MONTHLY_RUNTIME_STATS).title("Get monthly runtime stats").description("Get monthly runtime stats").requestSupplier(KasaDeviceRequestSupplier.i0()).build();
        C = Action.builder().id(ActionConstants.ON).title("On").description("Turns on a smart switch").state(KasaDeviceState.f73165a).requestSupplier(KasaDeviceRequestSupplier.j()).build();
        D = Action.builder().id(ActionConstants.OFF).title("Off").description("Turns off a smart switch").state(KasaDeviceState.f73165a).requestSupplier(KasaDeviceRequestSupplier.i()).build();
        E = Action.builder().id(ActionConstants.BRIGHTNESS_ABSOLUTE).title("Brightness Absolute").description("Changes the brightness of a smart switch").state(KasaDeviceState.f73168d).requestSupplier(KasaDeviceRequestSupplier.g()).build();
        F = Action.builder().id(ActionConstants.CREATE_SCHEDULE).title("Creates schedule").description("Creates a new schedule").requestSupplier(KasaDeviceRequestSupplier.a()).build();
        G = Action.builder().id(ActionConstants.GET_SCHEDULE).title("Get schedule").description("Get schedule by id").requestSupplier(KasaDeviceRequestSupplier.d()).build();
        H = Action.builder().id(ActionConstants.UPDATE_SCHEDULE).title("Update schedule").description("Updates a schedule").requestSupplier(KasaDeviceRequestSupplier.k()).build();
        I = Action.builder().id(ActionConstants.DELETE_SCHEDULE).title("Deletes schedule").description("Deletes a schedule").requestSupplier(KasaDeviceRequestSupplier.c()).build();
        J = Action.builder().id(ActionConstants.LIST_SCHEDULES).title("Get schedule").description("Get all schedules of a device").requestSupplier(KasaDeviceRequestSupplier.e()).build();
        K = Action.builder().id(ActionConstants.NEXT_SCHEDULE).title("Next schedule").description("Gets the next upcoming schedule").requestSupplier(KasaDeviceRequestSupplier.f()).build();
        L = Action.builder().id(ActionConstants.SET_SCHEDULE).title("Set schedule").description("Enables a schedule").requestSupplier(KasaDeviceRequestSupplier.h()).build();
        M = Action.builder().id(ActionConstants.DELETE_ALL_SCHEDULE).title("Delete all schedules").description("Delete all schedules").requestSupplier(KasaDeviceRequestSupplier.b()).build();
        N = Action.builder().id(ActionConstants.ON).title("On").description("Turns on a smart bulb").requestSupplier(KasaDeviceRequestSupplier.M()).state(KasaDeviceState.f73165a).build();
        O = Action.builder().id(ActionConstants.OFF).title("Off").description("Turns off a smart bulb").requestSupplier(KasaDeviceRequestSupplier.L()).state(KasaDeviceState.f73165a).build();
        P = Action.builder().id(ActionConstants.BRIGHTNESS_ABSOLUTE).title("Brightness Absolute").description("Changes the brightness of a smart bulb").requestSupplier(KasaDeviceRequestSupplier.H()).state(KasaDeviceState.f73168d).build();
        Q = Action.builder().id(ActionConstants.COLOR_TEMPERATURE_ABSOLUTE).title("Color Temperature Absolute").description("Changes the color temperature of a smart bulb").requestSupplier(KasaDeviceRequestSupplier.J()).state(KasaDeviceState.f73166b).build();
        R = Action.builder().id(ActionConstants.COLOR_ABSOLUTE).title("Color Absolute").description("Changes the color of a smart bulb").requestSupplier(KasaDeviceRequestSupplier.I()).state(KasaDeviceState.f73167c).build();
        S = Action.builder().id(ActionConstants.GET_DAILY_ENERGY_STATS).title("Get daily energy stats").description("Get daily energy stats").requestSupplier(KasaDeviceRequestSupplier.z()).build();
        f73127d0 = Action.builder().id(ActionConstants.GET_MONTHLY_ENERGY_STATS).title("Get monthly energy stats").description("Get monthly energy stats").requestSupplier(KasaDeviceRequestSupplier.A()).build();
        f73123b0 = Action.builder().id(ActionConstants.ERASE_ENERGY_STATS).title("Erase energy stats").description("Erase energy stats").requestSupplier(KasaDeviceRequestSupplier.y()).build();
        f73125c0 = Action.builder().id(ActionConstants.GET_REALTIME_ENERGY_STATS).title("Get real time energy stats").description("Get real time energy stats").requestSupplier(KasaDeviceRequestSupplier.G()).build();
        f73129e0 = Action.builder().id(ActionConstants.GET_DAILY_RUNTIME_STATS).title("Get daily runtime stats").description("Get daily runtime stats").requestSupplier(KasaDeviceRequestSupplier.B()).build();
        f73131f0 = Action.builder().id(ActionConstants.GET_MONTHLY_RUNTIME_STATS).title("Get monthly runtime stats").description("Get monthly runtime stats").requestSupplier(KasaDeviceRequestSupplier.C()).build();
        T = Action.builder().id(ActionConstants.CREATE_SCHEDULE).title("Creates schedule").description("Creates a new schedule").requestSupplier(KasaDeviceRequestSupplier.v()).build();
        U = Action.builder().id(ActionConstants.GET_SCHEDULE).title("Get schedule").description("Get schedule by id").requestSupplier(KasaDeviceRequestSupplier.D()).build();
        V = Action.builder().id(ActionConstants.UPDATE_SCHEDULE).title("Update schedule").description("Updates a schedule").requestSupplier(KasaDeviceRequestSupplier.N()).build();
        W = Action.builder().id(ActionConstants.DELETE_SCHEDULE).title("Deletes schedule").description("Deletes a schedule").requestSupplier(KasaDeviceRequestSupplier.x()).build();
        X = Action.builder().id(ActionConstants.LIST_SCHEDULES).title("Get schedule").description("Get all schedules of a device").requestSupplier(KasaDeviceRequestSupplier.E()).build();
        Y = Action.builder().id(ActionConstants.NEXT_SCHEDULE).title("Next schedule").description("Gets the next upcoming schedule").requestSupplier(KasaDeviceRequestSupplier.F()).build();
        Z = Action.builder().id(ActionConstants.SET_SCHEDULE).title("Set schedule").description("Enables a schedule").requestSupplier(KasaDeviceRequestSupplier.K()).build();
        f73121a0 = Action.builder().id(ActionConstants.DELETE_ALL_SCHEDULE).title("Delete all schedules").description("Delete all schedules").requestSupplier(KasaDeviceRequestSupplier.w()).build();
        f73133g0 = Action.builder().id(ActionConstants.ACTIVATE_LIGHTING_EFFECT).title("Activate Lighting Effect").description("Activates a lighting effect").requestSupplier(KasaDeviceRequestSupplier.t()).build();
        f73135h0 = Action.builder().id(ActionConstants.ON).title("On").description("Turns on a camera").requestSupplier(KasaDeviceRequestSupplier.s()).state(KasaDeviceState.f73165a).build();
        f73137i0 = Action.builder().id(ActionConstants.OFF).title("Off").description("Turns off a camera").requestSupplier(KasaDeviceRequestSupplier.r()).state(KasaDeviceState.f73165a).build();
        f73139j0 = Action.builder().id(ActionConstants.GET_CAMERA_STREAM).title("Get Camera Stream").description("Get the camera stream").requestSupplier(KasaDeviceRequestSupplier.p()).build();
        f73141k0 = Action.builder().id(ActionConstants.INITIATE_RTC_SESSION).title("Initiate Camera RTC Session").description("Initiate the camera RTC session").requestSupplier(KasaDeviceRequestSupplier.q()).build();
        f73143l0 = Action.builder().id(ActionConstants.CONNECTED_RTC_SESSION).title("Camera RTC Session Connected").description("Camera RTC session is connected").requestSupplier(KasaDeviceRequestSupplier.n()).build();
        f73145m0 = Action.builder().id(ActionConstants.DISCONNECTED_RTC_SESSION).title("Camera RTC Session Disconnected").description("Camera RTC session is disconnected").requestSupplier(KasaDeviceRequestSupplier.o()).build();
        f73147n0 = Action.builder().id(ActionConstants.ACTIVATE_SCENE).title("Activate Scene").description("Activates a scene").requestSupplier(KasaDeviceRequestSupplier.u()).build();
    }
}
