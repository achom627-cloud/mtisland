package com.pryshedko.mtisland.service;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.PowerManager;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import defpackage.ab3;
import defpackage.aba;
import defpackage.ae3;
import defpackage.af2;
import defpackage.aq7;
import defpackage.b50;
import defpackage.b52;
import defpackage.bm6;
import defpackage.bo6;
import defpackage.c3a;
import defpackage.ce3;
import defpackage.d12;
import defpackage.d58;
import defpackage.da2;
import defpackage.de3;
import defpackage.di;
import defpackage.dt7;
import defpackage.dw0;
import defpackage.dz6;
import defpackage.e26;
import defpackage.e69;
import defpackage.e7a;
import defpackage.ed0;
import defpackage.ed6;
import defpackage.ev2;
import defpackage.fa5;
import defpackage.fe3;
import defpackage.g06;
import defpackage.g23;
import defpackage.g60;
import defpackage.g66;
import defpackage.g77;
import defpackage.gn1;
import defpackage.gr1;
import defpackage.h50;
import defpackage.he3;
import defpackage.hf5;
import defpackage.hy4;
import defpackage.i07;
import defpackage.ic4;
import defpackage.ie3;
import defpackage.ii1;
import defpackage.ij1;
import defpackage.iu7;
import defpackage.j66;
import defpackage.jc;
import defpackage.jn2;
import defpackage.l32;
import defpackage.l69;
import defpackage.lc0;
import defpackage.ln4;
import defpackage.lz4;
import defpackage.mm7;
import defpackage.mx0;
import defpackage.o90;
import defpackage.o92;
import defpackage.oz3;
import defpackage.pj3;
import defpackage.pz9;
import defpackage.qb3;
import defpackage.qx0;
import defpackage.r07;
import defpackage.r3;
import defpackage.rb4;
import defpackage.rk1;
import defpackage.rp1;
import defpackage.rq;
import defpackage.s16;
import defpackage.su0;
import defpackage.sz7;
import defpackage.t13;
import defpackage.t7a;
import defpackage.te1;
import defpackage.tm9;
import defpackage.tq7;
import defpackage.tv2;
import defpackage.tz6;
import defpackage.un6;
import defpackage.v80;
import defpackage.vd6;
import defpackage.vz1;
import defpackage.w80;
import defpackage.wu1;
import defpackage.wz0;
import defpackage.x72;
import defpackage.xc3;
import defpackage.xd3;
import defpackage.xi5;
import defpackage.xn6;
import defpackage.xq1;
import defpackage.xq7;
import defpackage.xz0;
import defpackage.y27;
import defpackage.yu1;
import defpackage.yz0;
import defpackage.za6;
import defpackage.zn6;
import defpackage.zs1;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalActionBarService extends AccessibilityService implements ab3 {
    public static final /* synthetic */ int C0 = 0;
    public dz6 A0;
    public final g77 B0;
    public volatile bm6 U;
    public final Object V = new Object();
    public boolean W = false;
    public final g77 X = new g77(new ae3(this, 3));
    public gr1 Y;
    public qx0 Z;
    public dt7 a0;
    public ed0 b0;
    public r07 c0;
    public pj3 d0;
    public bo6 e0;
    public h50 f0;
    public rk1 g0;
    public rk1 h0;
    public rk1 i0;
    public rk1 j0;
    public rk1 k0;
    public rk1 l0;
    public rk1 m0;
    public rk1 n0;
    public boolean o0;
    public final lc0 p0;
    public final o90 q0;
    public dz6 r0;
    public String s0;
    public LocaleList t0;
    public final g77 u0;
    public String v0;
    public Boolean w0;
    public zz0 x0;
    public boolean y0;
    public dz6 z0;

    public GlobalActionBarService() {
        da2 da2Var = af2.a;
        this.p0 = l69.a(e69.h(e7a.a(), o92.W.u0(1)));
        this.q0 = d58.a(-1, null, null, 6);
        this.u0 = new g77(new ae3(this, 4));
        this.B0 = new g77(new ae3(this, 5));
    }

    public final rk1 a(GlobalActionBarService globalActionBarService, ij1 ij1Var) {
        xq1 xq1Var;
        Context context = globalActionBarService;
        if (globalActionBarService == this) {
            context = (rq) globalActionBarService.u0.getValue();
        }
        rk1 rk1Var = new rk1(context);
        i07 i07Var = xq7.a;
        rk1Var.setViewCompositionStrategy(tm9.d0);
        lz4 lz4Var = new lz4();
        int i = 1;
        ic4 ic4Var = new ic4(lz4Var, true);
        lz4Var.U = ic4Var;
        e26 e26Var = new e26(new za6(lz4Var, new fa5(13, lz4Var)), 3);
        lz4Var.V = e26Var;
        rp1 rp1Var = null;
        e26Var.o(null);
        rb4 rb4Var = rb4.ON_CREATE;
        rb4Var.getClass();
        ic4Var.d(rb4Var);
        tq7 tq7Var = new tq7(new iu7());
        g77 g77Var = di.g0;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xq1Var = (xq1) di.g0.getValue();
        } else {
            xq1Var = (xq1) di.h0.get();
            if (xq1Var == null) {
                ev2.r("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        lc0 lc0VarA = l69.a(xq1Var);
        s16 s16Var = new s16(xq1Var);
        hy4 hy4Var = sz7.a;
        rk1Var.setTag(R.id.androidx_compose_ui_view_composition_context, s16Var);
        t7a.e(lc0VarA, null, null, new aq7(s16Var, rp1Var, i), 3);
        rk1Var.setTag(R.id.view_tree_lifecycle_owner, lz4Var);
        rk1Var.setTag(R.id.view_tree_view_model_store_owner, tq7Var);
        rk1Var.setTag(R.id.view_tree_saved_state_registry_owner, lz4Var);
        rk1Var.setContent(new ij1(1065030323, true, new g60(ij1Var, 12)));
        return rk1Var;
    }

    public final void b(zz0 zz0Var) {
        Display.Mode modeI;
        int i;
        Display.Mode modeI2;
        final rk1 rk1VarA = this.g0;
        if (rk1VarA == null) {
            rk1VarA = a(this, new ij1(-67915321, true, new xd3(this, 2)));
            rk1VarA.setOnTouchListener(new View.OnTouchListener() { // from class: zd3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    int i2 = GlobalActionBarService.C0;
                    if (motionEvent.getActionMasked() == 4) {
                        this.U.f().p();
                    }
                    rk1VarA.performClick();
                    return false;
                }
            });
        }
        this.g0 = rk1VarA;
        WindowManager windowManagerG = g();
        rk1 rk1Var = this.g0;
        String str = Build.MANUFACTURER;
        int modeId = 0;
        if ((y27.n(str, "Nothing", true) || y27.n(str, "nothing", true)) && (modeI = i()) != null) {
            modeId = modeI.getModeId();
        }
        ed0 ed0VarC = c();
        boolean zA = aba.a(zz0Var);
        boolean zE = aba.e(zz0Var);
        float refreshRate = 0.0f;
        if (!y27.n(str, "Nothing", true) && !y27.n(str, "nothing", true) && !((Boolean) this.B0.getValue()).booleanValue() && (modeI2 = i()) != null) {
            refreshRate = modeI2.getRefreshRate();
        }
        i07 i07Var = xq7.a;
        if (zA) {
            i = zE ? 262656 : 262664;
        } else {
            i = 56;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(ed0VarC.e, -2, 2032, i, -3);
        layoutParams.x = ed0VarC.d;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.gravity = 8388659;
        layoutParams.preferredDisplayModeId = modeId;
        layoutParams.preferredRefreshRate = refreshRate;
        xq7.e(windowManagerG, rk1Var, layoutParams);
    }

    public final ed0 c() {
        ed0 ed0Var = this.b0;
        if (ed0Var != null) {
            return ed0Var;
        }
        oz3.i("calculationUtil");
        throw null;
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.U == null) {
            synchronized (this.V) {
                try {
                    if (this.U == null) {
                        this.U = new bm6(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.U.d();
    }

    public final gr1 e() {
        gr1 gr1Var = this.Y;
        if (gr1Var != null) {
            return gr1Var;
        }
        oz3.i("serviceScope");
        throw null;
    }

    public final qx0 f() {
        qx0 qx0Var = this.Z;
        if (qx0Var != null) {
            return qx0Var;
        }
        oz3.i("viewModel");
        throw null;
    }

    public final WindowManager g() {
        return (WindowManager) this.X.getValue();
    }

    public final boolean h() {
        PowerManager powerManager;
        if (((Boolean) f().t.U.getValue()).booleanValue()) {
            SharedPreferences sharedPreferences = getSharedPreferences("supported_features", 0);
            WindowManager windowManager = (WindowManager) getSystemService(WindowManager.class);
            if (windowManager == null || !windowManager.isCrossWindowBlurEnabled()) {
                if (!sharedPreferences.getBoolean("window_blur_seen", false) && ((powerManager = (PowerManager) getSystemService(PowerManager.class)) == null || !powerManager.isPowerSaveMode())) {
                }
            } else if (!sharedPreferences.getBoolean("window_blur_seen", false)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.getClass();
                editorEdit.putBoolean("window_blur_seen", true);
                editorEdit.apply();
                return true;
            }
            return true;
        }
        return false;
    }

    public final Display.Mode i() {
        Display display = ((DisplayManager) getSystemService(DisplayManager.class)).getDisplay(0);
        Object next = null;
        if (display == null) {
            return null;
        }
        Display.Mode mode = display.getMode();
        Display.Mode[] supportedModes = display.getSupportedModes();
        supportedModes.getClass();
        ArrayList arrayList = new ArrayList();
        for (Display.Mode mode2 : supportedModes) {
            if (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()) {
                arrayList.add(mode2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float refreshRate = ((Display.Mode) next).getRefreshRate();
                do {
                    Object next2 = it.next();
                    float refreshRate2 = ((Display.Mode) next2).getRefreshRate();
                    if (Float.compare(refreshRate, refreshRate2) < 0) {
                        next = next2;
                        refreshRate = refreshRate2;
                    }
                } while (it.hasNext());
            }
        }
        return (Display.Mode) next;
    }

    public final void j() {
        xq7.X(g(), this.g0);
        xq7.X(g(), this.i0);
        xq7.X(g(), this.h0);
        xq7.X(g(), this.j0);
        xq7.X(g(), this.k0);
        xq7.X(g(), this.l0);
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        this.j0 = null;
        this.k0 = null;
        this.l0 = null;
    }

    public final void k() {
        Object g66Var;
        if (this.o0) {
            return;
        }
        this.o0 = true;
        rk1 rk1VarA = a(this, new ij1(483213170, true, new xd3(this, 7)));
        rk1VarA.setAlpha(0.01f);
        this.n0 = rk1VarA;
        WindowManager.LayoutParams layoutParamsR = xq7.r(this, c());
        layoutParamsR.alpha = 0.01f;
        try {
            g().addView(rk1VarA, layoutParamsR);
            g66Var = mm7.a;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (j66.a(g66Var) != null) {
            this.n0 = null;
        }
    }

    public final int l(int i, float f) {
        if (getResources().getConfiguration().orientation == 1) {
            float f2 = gn1.a;
            int iMin = Math.min(xq7.h(32.0f, this), ln4.i(f));
            if (iMin >= i) {
                return iMin;
            }
        }
        return i;
    }

    public final void m() {
        zz0 zz0Var = (zz0) f().I.U.getValue();
        zz0 zz0Var2 = this.x0;
        this.x0 = zz0Var;
        wz0 wz0Var = wz0.a;
        int i = 1;
        rp1 rp1Var = null;
        if (!oz3.d(zz0Var, wz0Var)) {
            this.y0 = false;
            dz6 dz6Var = this.z0;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
        } else if (zz0Var2 != null && !zz0Var2.equals(wz0Var)) {
            this.y0 = true;
            dz6 dz6Var2 = this.z0;
            if (dz6Var2 != null) {
                dz6Var2.m(null);
            }
            this.z0 = t7a.e(e(), null, null, new de3(i, rp1Var, this), 3);
        }
        if (oz3.d(zz0Var, wz0Var) && !this.y0 && !((Boolean) f().M0.U.getValue()).booleanValue() && !((Boolean) f().G0.U.getValue()).booleanValue()) {
            i = 0;
        }
        rk1 rk1Var = this.g0;
        if (rk1Var != null) {
            rk1Var.setVisibility(i == 0 ? 4 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(hf5 hf5Var, ie3 ie3Var, zz0 zz0Var) {
        GlobalActionBarService globalActionBarService;
        zz0 zz0Var2;
        h50 h50Var;
        ie3 ie3Var2;
        vd6 vd6Var;
        vd6 vd6Var2;
        int i = 5;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        try {
            if (ie3Var == null) {
                j();
                h50 h50Var2 = this.f0;
                if (h50Var2 != null) {
                    Handler handler = h50Var2.d;
                    handler.removeCallbacksAndMessages(null);
                    b50 b50Var = new b50(h50Var2, z ? 1 : 0);
                    if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                        b50Var.c();
                        return;
                    } else {
                        handler.post(new jc(5, b50Var));
                        return;
                    }
                }
                return;
            }
            vd6 vd6Var3 = ie3Var.a;
            int iOrdinal = hf5Var.ordinal();
            int i2 = 3;
            int i3 = 1;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    k();
                    if (this.j0 == null) {
                        this.j0 = a(this, new ij1(1991455948, true, new xd3(this, 4)));
                    }
                    xq7.e(g(), this.j0, xq7.s(this, vd6Var3));
                    xq7.X(g(), this.h0);
                    xq7.X(g(), this.i0);
                    xq7.X(g(), this.k0);
                    xq7.X(g(), this.g0);
                    xq7.X(g(), this.l0);
                    this.h0 = null;
                    this.k0 = null;
                    this.g0 = null;
                    this.i0 = null;
                } else if (iOrdinal == 2) {
                    if (this.k0 == null) {
                        this.k0 = a(this, new ij1(2112073924, true, new xd3(this, i)));
                    }
                    WindowManager windowManagerG = g();
                    rk1 rk1Var = this.k0;
                    WindowManager.LayoutParams layoutParamsR = xq7.r(this, c());
                    windowManagerG.getClass();
                    if (!(rk1Var != null ? rk1Var.isShown() : false)) {
                        try {
                            windowManagerG.addView(rk1Var, layoutParamsR);
                        } catch (Exception unused) {
                        }
                    }
                    xq7.X(g(), this.i0);
                    xq7.X(g(), this.j0);
                    xq7.X(g(), this.h0);
                    xq7.X(g(), this.g0);
                    xq7.X(g(), this.l0);
                    this.i0 = null;
                    this.h0 = null;
                    this.j0 = null;
                    this.g0 = null;
                } else {
                    if (iOrdinal != 3) {
                        throw new ii1();
                    }
                    rk1 rk1VarA = this.l0;
                    if (rk1VarA == null) {
                        rk1VarA = a(this, new ij1(1573487752, true, new xd3(this, 6)));
                    }
                    this.l0 = rk1VarA;
                    WindowManager.LayoutParams layoutParamsR2 = xq7.r(this, c());
                    WindowManager windowManagerG2 = g();
                    rk1 rk1Var2 = this.l0;
                    windowManagerG2.getClass();
                    if (!(rk1Var2 != null ? rk1Var2.isShown() : false)) {
                        try {
                            windowManagerG2.addView(rk1Var2, layoutParamsR2);
                        } catch (Exception unused2) {
                        }
                    }
                    xq7.X(g(), this.g0);
                    xq7.X(g(), this.i0);
                    xq7.X(g(), this.h0);
                    xq7.X(g(), this.j0);
                    xq7.X(g(), this.k0);
                    this.g0 = null;
                    this.h0 = null;
                    this.i0 = null;
                    this.j0 = null;
                    this.k0 = null;
                }
                globalActionBarService = this;
                zz0Var2 = zz0Var;
            } else {
                if ((h() || !((ie3Var2 = (ie3) f().s.U.getValue()) == null || (vd6Var = ie3Var2.a) == null || !vd6Var.t)) != false && (h50Var = this.f0) != null) {
                    b50 b50Var2 = new b50(h50Var, i3);
                    if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                        b50Var2.c();
                    } else {
                        h50Var.d.post(new jc(5, b50Var2));
                    }
                }
                if (!oz3.d(zz0Var, wz0.a)) {
                    b(zz0Var);
                    m();
                }
                te1 te1Var = vd6Var3.u;
                te1 te1Var2 = te1.Y;
                float f = 0.0f;
                if ((te1Var == te1Var2 ? 0.0f : vd6Var3.j) > 0.0f) {
                    rk1 rk1VarA2 = this.i0;
                    if (rk1VarA2 == null) {
                        rk1VarA2 = a(this, new ij1(974493459, true, new xd3(this, z ? 1 : 0)));
                    }
                    this.i0 = rk1VarA2;
                    if (vd6Var3.u != te1Var2) {
                        f = vd6Var3.j;
                    }
                    rk1VarA2.setAlpha(f);
                    xq7.e(g(), this.i0, xq7.q(this, vd6Var3));
                } else {
                    xq7.X(g(), this.i0);
                    this.i0 = null;
                }
                rk1 rk1VarA3 = this.h0;
                if (rk1VarA3 == null) {
                    rk1VarA3 = a(this, new ij1(804110126, true, new xd3(this, i2)));
                }
                this.h0 = rk1VarA3;
                Object[] objArr = ((xc3) f().T.U.getValue()).a || ((xc3) f().U.U.getValue()).a;
                float f2 = gn1.a;
                int iH = xq7.h(14.0f, this);
                globalActionBarService = this;
                zz0Var2 = zz0Var;
                xq7.e(g(), this.h0, xq7.E(globalActionBarService, c(), zz0Var2, objArr != false ? ln4.i(iH * 2.5f) : iH, iH, l(iH, oz3.d(zz0Var, yz0.a) ? c().m.f : c().g.f)));
                globalActionBarService.o(zz0Var2);
                xq7.X(globalActionBarService.g(), globalActionBarService.j0);
                xq7.X(globalActionBarService.g(), globalActionBarService.k0);
                xq7.X(globalActionBarService.g(), globalActionBarService.l0);
                globalActionBarService.j0 = null;
                globalActionBarService.k0 = null;
                globalActionBarService.l0 = null;
            }
            boolean zH = globalActionBarService.h();
            ie3 ie3Var3 = (ie3) globalActionBarService.f().s.U.getValue();
            boolean z2 = (ie3Var3 == null || (vd6Var2 = ie3Var3.a) == null || !vd6Var2.t) ? false : true;
            h50 h50Var3 = globalActionBarService.f0;
            if (h50Var3 != null) {
                if ((zH || z2) && hf5Var == hf5.U && (zz0Var2 instanceof xz0) && !((xz0) zz0Var2).b) {
                    z = true;
                }
                h50.g(h50Var3, z, zH, z2);
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r28v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v0 'this'  ??, new type: com.pryshedko.mtisland.service.GlobalActionBarService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v26 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v26 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v27 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v28 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r28v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v0 'this'  ??, new type: com.pryshedko.mtisland.service.GlobalActionBarService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v26 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void o(defpackage.zz0 r29) {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pryshedko.mtisland.service.GlobalActionBarService.o(zz0):void");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent == null) {
            return;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType != 32) {
            if (eventType != 4194304) {
                return;
            }
            int windowChanges = accessibilityEvent.getWindowChanges();
            if (windowChanges != 0 && (windowChanges & 99) == 0) {
                return;
            }
        }
        this.q0.c(mm7.a);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        LocaleList localeListD = c3a.d(this);
        LocaleList localeList = this.t0;
        if (localeList != null && !oz3.d(localeListD, localeList)) {
            this.t0 = localeListD;
            j();
            h50 h50Var = this.f0;
            if (h50Var != null) {
                Handler handler = h50Var.d;
                handler.removeCallbacksAndMessages(null);
                b50 b50Var = new b50(h50Var, 0);
                if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                    b50Var.c();
                } else {
                    handler.post(new jc(5, b50Var));
                }
            }
            n((hf5) f().N.U.getValue(), (ie3) f().s.U.getValue(), (zz0) f().I.U.getValue());
        }
        this.t0 = localeListD;
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.W) {
            this.W = true;
            wu1 wu1Var = (wu1) ((he3) d());
            this.Y = (gr1) wu1Var.i.get();
            this.Z = (qx0) wu1Var.p.get();
            this.a0 = (dt7) wu1Var.q.get();
            this.b0 = (ed0) wu1Var.r.get();
            yu1 yu1Var = wu1Var.h;
            this.c0 = (r07) yu1Var.y.get();
            this.d0 = (pj3) yu1Var.A.get();
            this.e0 = (bo6) yu1Var.Y.get();
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        xq7.X(g(), this.n0);
        rp1 rp1Var = null;
        this.n0 = null;
        xq7.X(g(), this.h0);
        xq7.X(g(), this.k0);
        xq7.X(g(), this.j0);
        xq7.X(g(), this.g0);
        h50 h50Var = this.f0;
        if (h50Var != null) {
            Handler handler = h50Var.d;
            handler.removeCallbacksAndMessages(null);
            b50 b50Var = new b50(h50Var, 0);
            if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
                b50Var.c();
            } else {
                handler.post(new jc(5, b50Var));
            }
        }
        this.f0 = null;
        this.h0 = null;
        this.k0 = null;
        this.j0 = null;
        this.g0 = null;
        r07 r07Var = this.c0;
        if (r07Var == null) {
            oz3.i("statusBarHidingController");
            throw null;
        }
        r07Var.b();
        pj3 pj3Var = this.d0;
        if (pj3Var == null) {
            oz3.i("headsUpHidingController");
            throw null;
        }
        dz6 dz6Var = pj3Var.e;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        pj3Var.e = null;
        t7a.e(pj3Var.c, null, null, new r3(pj3Var, rp1Var, 29), 3);
        bo6 bo6Var = this.e0;
        if (bo6Var == null) {
            oz3.i("shadeBlockController");
            throw null;
        }
        dz6 dz6Var2 = bo6Var.o;
        if (dz6Var2 != null) {
            dz6Var2.m(null);
        }
        bo6Var.o = null;
        bo6Var.f.post(new xn6(bo6Var, 2));
        qx0 qx0VarF = f();
        l69.c(qx0VarF.a, null);
        qx0VarF.b.d = null;
        w80 w80Var = qx0VarF.j;
        synchronized (w80Var.a0) {
            Iterator it = w80Var.Z.iterator();
            while (it.hasNext()) {
                xq7.Y(w80Var.a, (zs1) it.next());
            }
            w80Var.Z.clear();
        }
        try {
            xq7.Y(w80Var.a, (ed6) w80Var.r.getValue());
        } catch (Throwable unused) {
        }
        try {
            xq7.Y(w80Var.a, (qb3) w80Var.p.getValue());
        } catch (Throwable unused2) {
        }
        try {
            xq7.Y(w80Var.a, (tv2) w80Var.q.getValue());
        } catch (Throwable unused3) {
        }
        l69.c(e(), null);
        dz6 dz6Var3 = this.r0;
        if (dz6Var3 != null) {
            dz6Var3.m(null);
        }
        l69.c(this.p0, null);
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        super.onServiceConnected();
        this.f0 = new h50(this, c());
        AccessibilityServiceInfo serviceInfo = getServiceInfo();
        serviceInfo.eventTypes = 32;
        serviceInfo.feedbackType = 16;
        serviceInfo.flags = 64;
        serviceInfo.notificationTimeout = 200L;
        rp1 rp1Var = null;
        serviceInfo.packageNames = null;
        setServiceInfo(serviceInfo);
        float f = gn1.a;
        sendBroadcast(new Intent("ISLAND_ACTION_SERVICE_ENABLED"));
        int i = 0;
        int i2 = 4;
        int i3 = 1;
        int i4 = 2;
        int i5 = 3;
        pz9.p(new su0(7, new t13[]{f().N, f().s, f().I, f().t}, new ce3(this, rp1Var, i)), e());
        pz9.p(new g23(f().M0, new fe3(i, rp1Var, this), i5), e());
        pz9.p(new g23(f().G0, new fe3(i3, rp1Var, this), i5), e());
        pz9.p(new g23(f().L, new jn2(this, rp1Var, 25), i5), e());
        r07 r07Var = this.c0;
        if (r07Var == null) {
            oz3.i("statusBarHidingController");
            throw null;
        }
        gr1 gr1VarE = e();
        x72 x72Var = new x72(f().I, f().q, new dw0(i5, i4, rp1Var), i4);
        dz6 dz6Var = r07Var.i;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        b52 b52Var = r07Var.c;
        t13 t13VarI = pz9.i(new l32(b52Var.a.v(), b52Var, 14));
        g06 g06Var = r07Var.b.c;
        t13 t13VarD = r07Var.d.d();
        tz6 tz6Var = r07Var.j;
        mx0 mx0Var = new mx0(i3, rp1Var);
        t13[] t13VarArr = {t13VarI, x72Var, g06Var, t13VarD, tz6Var};
        int i6 = 8;
        r07Var.i = pz9.p(new g23(pz9.i(new su0(i6, t13VarArr, mx0Var)), new xi5(r07Var, rp1Var, 17), i5), gr1VarE);
        pj3 pj3Var = this.d0;
        if (pj3Var == null) {
            oz3.i("headsUpHidingController");
            throw null;
        }
        gr1 gr1VarE2 = e();
        dz6 dz6Var2 = pj3Var.e;
        if (dz6Var2 != null) {
            dz6Var2.m(null);
        }
        d12 d12Var = pj3Var.b;
        pj3Var.e = pz9.p(new g23(pz9.i(new x72(pz9.i(new vz1(d12Var.a.v(), d12Var, i)), pj3Var.a.c, new dw0(i5, i2, rp1Var), i4)), new jn2(pj3Var, rp1Var, 29), i5), gr1VarE2);
        bo6 bo6Var = this.e0;
        if (bo6Var == null) {
            oz3.i("shadeBlockController");
            throw null;
        }
        gr1 gr1VarE3 = e();
        g06 g06Var2 = f().I;
        t13 t13VarI2 = pz9.i(new x72(f().o, f().q, new v80(i5, i3, rp1Var), i4));
        ae3 ae3Var = new ae3(this, 6);
        g06Var2.getClass();
        bo6Var.n = ae3Var;
        dz6 dz6Var3 = bo6Var.o;
        if (dz6Var3 != null) {
            dz6Var3.m(null);
        }
        b52 b52Var2 = bo6Var.c;
        bo6Var.o = pz9.p(new g23(pz9.n(pz9.i(new su0(i6, new t13[]{pz9.i(new l32(b52Var2.a.v(), b52Var2, 7)), bo6Var.b.c, bo6Var.d.d(), g06Var2, t13VarI2}, new zn6(null))), af2.a), new un6(bo6Var, rp1Var, i4), i5), gr1VarE3);
        rk1 rk1VarA = this.m0;
        if (rk1VarA == null) {
            rk1VarA = a(this, new ij1(-272334293, true, new xd3(this, 1)));
        }
        this.m0 = rk1VarA;
        rk1VarA.setAlpha(0.01f);
        WindowManager windowManagerG = g();
        rk1 rk1Var = this.m0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(300, 150, 2032, 569, -3);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.gravity = 8388659;
        layoutParams.y = 0;
        layoutParams.x = 0;
        xq7.e(windowManagerG, rk1Var, layoutParams);
        dz6 dz6Var4 = this.r0;
        if (dz6Var4 != null) {
            dz6Var4.m(null);
        }
        this.r0 = t7a.e(this.p0, null, null, new jn2(this, rp1Var, 23), 3);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        r07 r07Var = this.c0;
        rp1 rp1Var = null;
        if (r07Var == null) {
            oz3.i("statusBarHidingController");
            throw null;
        }
        r07Var.b();
        pj3 pj3Var = this.d0;
        if (pj3Var == null) {
            oz3.i("headsUpHidingController");
            throw null;
        }
        dz6 dz6Var = pj3Var.e;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        pj3Var.e = null;
        t7a.e(pj3Var.c, null, null, new r3(pj3Var, rp1Var, 29), 3);
        bo6 bo6Var = this.e0;
        if (bo6Var == null) {
            oz3.i("shadeBlockController");
            throw null;
        }
        dz6 dz6Var2 = bo6Var.o;
        if (dz6Var2 != null) {
            dz6Var2.m(null);
        }
        bo6Var.o = null;
        bo6Var.f.post(new xn6(bo6Var, 2));
        return super.onUnbind(intent);
    }

    public final void p(WindowManager windowManager, View view, long j, long j2, int i, int i2, int i3) {
        windowManager.getClass();
        if (view != null) {
            try {
                if (view.isAttachedToWindow()) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.getClass();
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    layoutParams2.y = ((int) (j & 4294967295L)) - i3;
                    layoutParams2.x = ((int) (j >> 32)) - i;
                    layoutParams2.height = ln4.i(Float.intBitsToFloat((int) (j2 & 4294967295L)) + i3 + i2);
                    layoutParams2.width = ln4.i(Float.intBitsToFloat((int) (j2 >> 32)) + (i * 2));
                    g().updateViewLayout(view, layoutParams2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void q() {
        int i;
        zz0 zz0Var = (zz0) f().I.U.getValue();
        boolean zA = aba.a(zz0Var);
        boolean zE = aba.e(zz0Var);
        WindowManager windowManagerG = g();
        rk1 rk1Var = this.g0;
        i07 i07Var = xq7.a;
        windowManagerG.getClass();
        if (rk1Var != null) {
            try {
                ViewGroup.LayoutParams layoutParams = rk1Var.getLayoutParams();
                layoutParams.getClass();
                WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                if (zA) {
                    i = zE ? 262656 : 262664;
                } else {
                    i = 56;
                }
                layoutParams2.flags = i;
                windowManagerG.updateViewLayout(rk1Var, layoutParams2);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
    }
}
