package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0a {
    public static final /* synthetic */ int a = 0;

    public static m56 a(int i, n63 n63Var, int i2) {
        return new m56(i, n63Var, (i2 & 4) != 0 ? 0 : 1, new m63(new l63[0]));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(lf6 lf6Var, float f, d03 d03Var, sp1 sp1Var) {
        oe6 oe6Var;
        g26 g26Var;
        if (sp1Var instanceof oe6) {
            oe6Var = (oe6) sp1Var;
            int i = oe6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oe6Var.Z = i - Integer.MIN_VALUE;
            } else {
                oe6Var = new oe6(sp1Var);
            }
        } else {
            oe6Var = new oe6(sp1Var);
        }
        Object obj = oe6Var.Y;
        int i2 = oe6Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            g26 g26Var2 = new g26();
            n93 gy0Var = new gy0(f, d03Var, g26Var2, null);
            oe6Var.X = g26Var2;
            oe6Var.Z = 1;
            Object objD = lf6Var.d(vy4.U, gy0Var, oe6Var);
            Object obj2 = hr1.U;
            if (objD == obj2) {
                return obj2;
            }
            g26Var = g26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g26Var = oe6Var.X;
            fy9.e(obj);
        }
        return new Float(g26Var.U);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(lf6 lf6Var, float f, sp1 sp1Var) {
        pe6 pe6Var;
        g26 g26Var;
        if (sp1Var instanceof pe6) {
            pe6Var = (pe6) sp1Var;
            int i = pe6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                pe6Var.Z = i - Integer.MIN_VALUE;
            } else {
                pe6Var = new pe6(sp1Var);
            }
        } else {
            pe6Var = new pe6(sp1Var);
        }
        Object obj = pe6Var.Y;
        int i2 = pe6Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            g26 g26Var2 = new g26();
            n93 cjVar = new cj(g26Var2, f, rp1Var, 4);
            pe6Var.X = g26Var2;
            pe6Var.Z = 1;
            Object objD = lf6Var.d(vy4.U, cjVar, pe6Var);
            Object obj2 = hr1.U;
            if (objD == obj2) {
                return obj2;
            }
            g26Var = g26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g26Var = pe6Var.X;
            fy9.e(obj);
        }
        return new Float(g26Var.U);
    }
}
