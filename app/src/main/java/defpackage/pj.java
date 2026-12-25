package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pj {
    public static final ds1 a = ds1.R("k", "x", "y");

    public static oj a(z24 z24Var, ji4 ji4Var) {
        ArrayList arrayList = new ArrayList();
        if (z24Var.I() == 1) {
            z24Var.g();
            while (z24Var.y()) {
                z24 z24Var2 = z24Var;
                ji4 ji4Var2 = ji4Var;
                arrayList.add(new ej5(ji4Var2, n44.b(z24Var2, ji4Var2, pq7.b(), z09.Z, z24Var.I() == 3, false)));
                z24Var = z24Var2;
                ji4Var = ji4Var2;
            }
            z24Var.m();
            o44.b(arrayList);
        } else {
            arrayList.add(new l44(a34.b(z24Var, pq7.b())));
        }
        return new oj(arrayList);
    }

    public static uj b(z24 z24Var, ji4 ji4Var) {
        z24Var.h();
        oj ojVarA = null;
        nj njVarD = null;
        boolean z = false;
        nj njVarD2 = null;
        while (z24Var.I() != 4) {
            int iR = z24Var.R(a);
            if (iR == 0) {
                ojVarA = a(z24Var, ji4Var);
            } else if (iR != 1) {
                if (iR != 2) {
                    z24Var.T();
                    z24Var.U();
                } else if (z24Var.I() == 6) {
                    z24Var.U();
                    z = true;
                } else {
                    njVarD = r2a.d(z24Var, ji4Var, true);
                }
            } else if (z24Var.I() == 6) {
                z24Var.U();
                z = true;
            } else {
                njVarD2 = r2a.d(z24Var, ji4Var, true);
            }
        }
        z24Var.r();
        if (z) {
            ji4Var.a("Lottie doesn't support expressions.");
        }
        return ojVarA != null ? ojVarA : new qj(njVarD2, njVarD);
    }
}
