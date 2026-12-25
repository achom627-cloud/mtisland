package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface jn3 extends gr1, Closeable {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Object x(ea5 ea5Var, uw uwVar, sp1 sp1Var) {
        gn3 gn3Var;
        if (sp1Var instanceof gn3) {
            gn3Var = (gn3) sp1Var;
            int i = gn3Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gn3Var.a0 = i - Integer.MIN_VALUE;
            } else {
                gn3Var = new gn3(ea5Var, sp1Var);
            }
        } else {
            gn3Var = new gn3(ea5Var, sp1Var);
        }
        Object objF = gn3Var.Y;
        int i2 = gn3Var.a0;
        rp1 rp1Var = null;
        Object obj = hr1.U;
        if (i2 == 0) {
            fy9.e(objF);
            t04 t04Var = (t04) uwVar.f;
            gn3Var.X = uwVar;
            gn3Var.a0 = 1;
            cr1 cr1Var = on3.a;
            v04 v04Var = new v04(t04Var);
            objF = ea5Var.b0.F(v04Var).F(on3.a);
            xq1 xq1Var = gn3Var.V;
            xq1Var.getClass();
            t04 t04Var2 = (t04) xq1Var.Q(m7a.d0);
            if (t04Var2 != null) {
                v04Var.b0(new ng(6, t04Var2.v(true, true, new ng(7, v04Var))));
            }
            if (objF != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(objF);
                return objF;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        uwVar = gn3Var.X;
        fy9.e(objF);
        xq1 xq1Var2 = (xq1) objF;
        fb2 fb2VarB = t7a.b(ea5Var, xq1Var2.F(new j54(xq1Var2)), new hn3(ea5Var, uwVar, rp1Var, 0), 2);
        gn3Var.X = null;
        gn3Var.a0 = 2;
        Object objK = fb2VarB.k(gn3Var);
        return objK == obj ? obj : objK;
    }
}
