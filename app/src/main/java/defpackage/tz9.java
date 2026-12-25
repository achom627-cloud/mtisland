package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tz9 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(te7 te7Var, o93 o93Var, Throwable th, sp1 sp1Var) {
        c23 c23Var;
        if (sp1Var instanceof c23) {
            c23Var = (c23) sp1Var;
            int i = c23Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23Var.Z = i - Integer.MIN_VALUE;
            } else {
                c23Var = new c23(sp1Var);
            }
        } else {
            c23Var = new c23(sp1Var);
        }
        Object obj = c23Var.Y;
        int i2 = c23Var.Z;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                c23Var.X = th;
                c23Var.Z = 1;
                Object objH = o93Var.h(te7Var, th, c23Var);
                Object obj2 = hr1.U;
                if (objH == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = c23Var.X;
                fy9.e(obj);
            }
            return mm7.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                fv9.a(th2, th);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(en3 en3Var, sp1 sp1Var) {
        oa6 oa6Var;
        if (sp1Var instanceof oa6) {
            oa6Var = (oa6) sp1Var;
            int i = oa6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oa6Var.Z = i - Integer.MIN_VALUE;
            } else {
                oa6Var = new oa6(sp1Var);
            }
        } else {
            oa6Var = new oa6(sp1Var);
        }
        Object objJ = oa6Var.Y;
        int i2 = oa6Var.Z;
        if (i2 == 0) {
            fy9.e(objJ);
            if (en3Var instanceof pa6) {
                return en3Var;
            }
            ob0 ob0VarB = en3Var.d().b();
            oa6Var.X = en3Var;
            oa6Var.Z = 1;
            objJ = z7a.j(ob0VarB, oa6Var);
            hr1 hr1Var = hr1.U;
            if (objJ == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            en3Var = oa6Var.X;
            fy9.e(objJ);
        }
        jx6 jx6Var = (jx6) objJ;
        jx6Var.getClass();
        return new pa6(en3Var.U, en3Var.c(), en3Var.d(), g5a.d(jx6Var, -1));
    }
}
