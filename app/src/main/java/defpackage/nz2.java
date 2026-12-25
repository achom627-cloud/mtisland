package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.pryshedko.mtisland.model.room.MIRepository_Impl;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nz2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ nz2(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.x83
    public final Object c() {
        int largeMemoryClass;
        il1 il1Var;
        int i = this.U;
        boolean z = true;
        rp1 rp1Var = null;
        Object obj = this.V;
        switch (i) {
            case 0:
                File file = (File) obj;
                synchronized (oz2.d) {
                    oz2.c.remove(file.getAbsolutePath());
                }
                return mm7.a;
            case 1:
                ((b53) obj).Z0();
                return mm7.a;
            case 2:
                t83 t83Var = (t83) obj;
                Context context = t83Var.U;
                String str = t83Var.V;
                o83 o83Var = new o83();
                o83Var.U = null;
                s83 s83Var = new s83(context, str, o83Var, t83Var.W);
                s83Var.setWriteAheadLoggingEnabled(t83Var.Y);
                return s83Var;
            case 3:
                qd3 qd3Var = (qd3) obj;
                List list = td2.b;
                xq7.I(qd3Var, new jn2(qd3Var, new jl7(td2.c(rh3.Y)), rp1Var, 22));
                return mm7.a;
            case 4:
                vi3 vi3Var = (vi3) obj;
                xq7.I(vi3Var, new r3(vi3Var, rp1Var, 28));
                return mm7.a;
            case 5:
                ((uk3) obj).a();
                return mm7.a;
            case 6:
                ((lk3) obj).e.c();
                return Boolean.TRUE;
            case 7:
                km3 km3Var = (km3) obj;
                km3Var.getClass();
                try {
                    km3Var.q0.y(2, 0, false);
                    break;
                } catch (IOException e) {
                    pt2 pt2Var = pt2.X;
                    km3Var.g(pt2Var, pt2Var, e);
                }
                return mm7.a;
            case 8:
                Context context2 = (Context) ((gh5) obj).V;
                double d = 0.2d;
                try {
                    Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d = 0.15d;
                    }
                } catch (Exception unused) {
                }
                if (0.0d > d || d > 1.0d) {
                    ev2.o("percent must be in the range [0.0, 1.0].");
                    return null;
                }
                ts8 ts8Var = new ts8(10, (byte) 0);
                try {
                    Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService2.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService2;
                    largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    break;
                } catch (Exception unused2) {
                    largeMemoryClass = 256;
                }
                return new b16(new jj4((long) (d * ((long) largeMemoryClass) * 1048576), ts8Var), ts8Var);
            case 9:
                return Float.valueOf(p7a.i(((gr1) obj).g()));
            case 10:
                Object systemService3 = ((View) ((ic1) obj).V).getContext().getSystemService("input_method");
                systemService3.getClass();
                return (InputMethodManager) systemService3;
            case 11:
                Object systemService4 = ((View) ((fw3) obj).V).getContext().getSystemService("input_method");
                systemService4.getClass();
                return (InputMethodManager) systemService4;
            case 12:
                MIRepository_Impl mIRepository_Impl = ((f04) obj).a;
                if (mIRepository_Impl.h() && !mIRepository_Impl.j()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 13:
                return ((rj7) obj).U.a();
            case 14:
                y64 y64Var = ((u64) obj).A0;
                y64Var.p.u0 = true;
                gh4 gh4Var = y64Var.q;
                if (gh4Var != null) {
                    gh4Var.o0 = true;
                }
                return mm7.a;
            case 15:
                a74 a74Var = (a74) obj;
                if (!((Boolean) a74Var.g.getValue()).booleanValue() && (il1Var = a74Var.c) != null) {
                    il1Var.l();
                }
                return mm7.a;
            case 16:
                gf2 gf2Var = (gf2) ((g84) obj).k;
                if (gf2Var != null) {
                    df9.h(gf2Var);
                }
                return mm7.a;
            case 17:
                return new BaseInputConnection(((jb4) obj).a, false);
            case 18:
                dl4 dl4Var = (dl4) ((lc4) obj).a.U;
                if (!dl4Var.V) {
                    if (dl4Var.W) {
                        xr5.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    dl4Var.a();
                    dl4Var.W = true;
                }
                return mm7.a;
            case 19:
                cm4 cm4Var = (cm4) obj;
                gi5 gi5Var = cm4Var.k0;
                if (gi5Var.a() <= cm4Var.l0.a()) {
                    return null;
                }
                ((zl4) cm4Var.q0.getValue()).getClass();
                return Float.valueOf(cm4Var.X0() + gi5Var.a());
            case 20:
                return Float.valueOf(((Number) ((zh4) obj).getValue()).floatValue());
            case 21:
                return Boolean.valueOf(((tq6) ((mc2) ((sq6) obj).e.h).getValue()) != tq6.U);
            case 22:
                mu4 mu4Var = (mu4) obj;
                mu4Var.f = false;
                HashSet hashSet = new HashSet();
                yx4 yx4Var = mu4Var.d;
                if (yx4Var != null) {
                    Object[] objArr = yx4Var.a;
                    int i2 = yx4Var.b;
                    for (int i3 = 0; i3 < i2; i3++) {
                        u64 u64Var = (u64) objArr[i3];
                        yx4 yx4Var2 = mu4Var.e;
                        if (yx4Var2 == null) {
                            yx4Var2 = new yx4();
                            mu4Var.e = yx4Var2;
                        }
                        ex5 ex5Var = (ex5) yx4Var2.g(i3);
                        ku4 ku4Var = (ku4) u64Var.z0.g;
                        if (ku4Var.h0) {
                            mu4.b(ku4Var, ex5Var);
                        }
                    }
                    yx4Var.d();
                    yx4 yx4Var3 = mu4Var.e;
                    if (yx4Var3 != null) {
                        yx4Var3.d();
                    }
                }
                yx4 yx4Var4 = mu4Var.b;
                if (yx4Var4 != null) {
                    Object[] objArr2 = yx4Var4.a;
                    int i4 = yx4Var4.b;
                    for (int i5 = 0; i5 < i4; i5++) {
                        gz gzVar = (gz) objArr2[i5];
                        yx4 yx4Var5 = mu4Var.c;
                        if (yx4Var5 == null) {
                            yx4Var5 = new yx4();
                            mu4Var.c = yx4Var5;
                        }
                        ex5 ex5Var2 = (ex5) yx4Var5.g(i5);
                        if (gzVar.h0) {
                            mu4.b(gzVar, ex5Var2);
                        }
                    }
                    yx4Var4.d();
                    yx4 yx4Var6 = mu4Var.c;
                    if (yx4Var6 != null) {
                        yx4Var6.d();
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((gz) it.next()).Z0();
                }
                return mm7.a;
            case 23:
                bx4 bx4Var = (bx4) obj;
                xq7.I(bx4Var, new yk3(bx4Var, rp1Var, 8));
                return mm7.a;
            case 24:
                wz4 wz4Var = ((uz4) obj).b0;
                if (!wz4Var.i) {
                    ev2.r("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                    return null;
                }
                if (wz4Var.j.h == sb4.U) {
                    ev2.r("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                    return null;
                }
                uz4 uz4Var = wz4Var.a;
                gu7 gu7Var = (gu7) wz4Var.m.getValue();
                cs1 cs1VarC = iz8.c(uz4Var);
                gu7Var.getClass();
                cs1VarC.getClass();
                gh5 gh5Var = new gh5(uz4Var.h(), gu7Var, cs1VarC);
                pb1 pb1VarA = m26.a(vz4.class);
                String strC = pb1VarA.c();
                if (strC != null) {
                    return ((vz4) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC))).b;
                }
                ev2.o("Local and anonymous classes can not be ViewModels");
                return null;
            case 25:
                return ((b25) obj).d;
            case 26:
                return ((f25) obj).X0();
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return (s06) ((w06) obj).a.e.getValue();
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                Window window = (Window) obj;
                if (window != null) {
                    window.setSoftInputMode(16);
                }
                return mm7.a;
            default:
                return Boolean.valueOf(((ab4) ((dy7) obj)).b());
        }
    }
}
