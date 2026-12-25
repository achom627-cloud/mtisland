package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uaa {
    public static final /* synthetic */ int a = 0;

    public static final Object a(le4 le4Var, e67 e67Var) {
        try {
            if (le4Var.isDone()) {
                return c1.g(le4Var);
            }
            wl0 wl0Var = new wl0(1, o6a.c(e67Var));
            le4Var.a(new ca3(5, le4Var, wl0Var), je2.U);
            wl0Var.z(new tk(3, le4Var));
            return wl0Var.v();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                throw cause;
            }
            v44 v44Var = new v44();
            oz3.h(v44Var, oz3.class.getName());
            throw v44Var;
        }
    }

    public static final lu4 b(lu4 lu4Var, x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        lj ljVar;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        boolean z2 = (i2 & 8) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        oy4 oy4VarN = a5a.n(new ef1(j), ra3Var);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = a5a.k(new ef1(j));
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = pk4.a(0.0f);
            ra3Var.k0(objO2);
        }
        lj ljVar2 = (lj) objO2;
        Object objO3 = ra3Var.O();
        if (objO3 == obj) {
            objO3 = pk4.a(0.0f);
            ra3Var.k0(objO3);
        }
        lj ljVar3 = (lj) objO3;
        Object objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = pk4.a(0.0f);
            ra3Var.k0(objO4);
        }
        lj ljVar4 = (lj) objO4;
        Object objO5 = ra3Var.O();
        if (objO5 == obj) {
            objO5 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO5);
        }
        oy4 oy4Var2 = (oy4) objO5;
        Object objO6 = ra3Var.O();
        if (objO6 == obj) {
            objO6 = new ye3();
            ra3Var.k0(objO6);
        }
        Object obj2 = (ye3) objO6;
        Boolean boolValueOf = Boolean.valueOf(z2);
        boolean z3 = true;
        boolean zH = ((((57344 & i) ^ 24576) > 16384 && ra3Var.g(z2)) || (i & 24576) == 16384) | ra3Var.h(ljVar4) | ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar3) | ra3Var.f(oy4VarN) | ((((458752 & i) ^ 196608) > 131072 && ra3Var.e(700L)) || (i & 196608) == 131072) | ra3Var.h(ljVar2);
        Object objO7 = ra3Var.O();
        if (zH || objO7 == obj) {
            ljVar = ljVar3;
            Object ms0Var = new ms0(t13Var, ljVar, ljVar4, ljVar2, z2, oy4Var2, oy4VarN, oy4Var, null);
            ra3Var.k0(ms0Var);
            objO7 = ms0Var;
        } else {
            ljVar = ljVar3;
        }
        f79.d(t13Var, boolValueOf, (n93) objO7, ra3Var);
        if ((((i & 112) ^ 48) <= 32 || !ra3Var.f(x83Var)) && (i & 48) != 32) {
            z3 = false;
        }
        boolean zH2 = z3 | ra3Var.h(obj2) | ra3Var.h(ljVar2) | ra3Var.h(ljVar) | ra3Var.h(ljVar4);
        Object objO8 = ra3Var.O();
        if (zH2 || objO8 == obj) {
            Object is0Var = new is0((Object) x83Var, obj2, (Object) ljVar2, (Object) ljVar, (Object) ljVar4, oy4Var2, oy4Var, 0);
            ra3Var.k0(is0Var);
            objO8 = is0Var;
        }
        return d79.b(lu4Var, (z83) objO8);
    }
}
