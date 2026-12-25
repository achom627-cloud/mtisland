package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v38 {
    public static final fw3 i = new fw3("ClientTelemetry.API", new r28(2), new sv4(10));
    public static final fw3 j = new fw3("ModuleInstall.API", new r28(3), new sv4(10));
    public final Context a;
    public final String b;
    public final fw3 c;
    public final rm d;
    public final dn e;
    public final int f;
    public final fa6 g;
    public final ff3 h;

    public v38(Context context, fw3 fw3Var, rm rmVar, af3 af3Var) {
        ni9.f(context, "Null context is not permitted.");
        ni9.f(fw3Var, "Api must not be null.");
        ni9.f(af3Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        ni9.f(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = context.getAttributionTag();
        this.b = attributionTag;
        this.c = fw3Var;
        this.d = rmVar;
        this.e = new dn(fw3Var, rmVar, attributionTag);
        ff3 ff3VarE = ff3.e(applicationContext);
        this.h = ff3VarE;
        this.f = ff3VarE.h.getAndIncrement();
        this.g = af3Var.a;
        z38 z38Var = ff3VarE.m;
        z38Var.sendMessage(z38Var.obtainMessage(7, this));
    }

    public w5a a(od5... od5VarArr) {
        int i2 = 0;
        ni9.a("Please provide at least one OptionalModuleApi.", od5VarArr.length > 0);
        for (od5 od5Var : od5VarArr) {
            ni9.f(od5Var, "Requested API must not be null.");
        }
        cn cnVarA = cn.a(Arrays.asList(od5VarArr), false);
        if (cnVarA.U.isEmpty()) {
            ru4 ru4Var = new ru4(0, true);
            w5a w5aVar = new w5a();
            w5aVar.h(ru4Var);
            return w5aVar;
        }
        gv3 gv3Var = new gv3();
        gv3Var.d = new my2[]{sw9.a};
        gv3Var.b = 27301;
        gv3Var.a = false;
        gv3Var.c = new u38(this, cnVarA, i2);
        return d(0, gv3Var.a());
    }

    public final ic1 b() {
        ic1 ic1Var = new ic1(13, false);
        Set set = Collections.EMPTY_SET;
        if (((at) ic1Var.V) == null) {
            ic1Var.V = new at(0);
        }
        ((at) ic1Var.V).addAll(set);
        Context context = this.a;
        ic1Var.X = context.getClass().getName();
        ic1Var.W = context.getPackageName();
        return ic1Var;
    }

    public w5a c(w87 w87Var) {
        gv3 gv3Var = new gv3();
        gv3Var.b = 0;
        gv3Var.d = new my2[]{qw9.a};
        gv3Var.a = false;
        gv3Var.c = new zw7(4, w87Var);
        return d(2, gv3Var.a());
    }

    public final w5a d(int i2, gv3 gv3Var) {
        c38 c38Var;
        boolean z;
        p87 p87Var = new p87();
        fa6 fa6Var = this.g;
        ff3 ff3Var = this.h;
        ff3Var.getClass();
        int i3 = gv3Var.b;
        if (i3 != 0) {
            dn dnVar = this.e;
            if (ff3Var.a()) {
                j86 j86Var = (j86) i86.n().V;
                if (j86Var != null) {
                    if (j86Var.V) {
                        z = j86Var.W;
                        w28 w28Var = (w28) ff3Var.j.get(dnVar);
                        if (w28Var != null) {
                            sm smVar = w28Var.e;
                            if (smVar instanceof a) {
                                a aVar = (a) smVar;
                                if (aVar.u != null && !aVar.d()) {
                                    rm1 rm1VarA = c38.a(w28Var, aVar, i3);
                                    if (rm1VarA != null) {
                                        w28Var.o++;
                                        z = rm1VarA.W;
                                    }
                                }
                            }
                        }
                    }
                    c38Var = null;
                } else {
                    z = true;
                }
                c38Var = new c38(ff3Var, i3, dnVar, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                c38Var = null;
            }
            if (c38Var != null) {
                w5a w5aVar = p87Var.a;
                z38 z38Var = ff3Var.m;
                z38Var.getClass();
                w46 w46Var = new w46(z38Var, 1);
                w5aVar.getClass();
                w5aVar.b.w(new v39(w46Var, c38Var));
                w5aVar.l();
            }
        }
        e38 e38Var = new e38(new p38(i2, gv3Var, p87Var, fa6Var), ff3Var.i.get(), this);
        z38 z38Var2 = ff3Var.m;
        z38Var2.sendMessage(z38Var2.obtainMessage(4, e38Var));
        return p87Var.a;
    }
}
