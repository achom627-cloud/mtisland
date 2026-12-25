package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kj1 {
    public final ji5 a = a5a.k(null);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, ij1 ij1Var, sp1 sp1Var) {
        jj1 jj1Var;
        if (sp1Var instanceof jj1) {
            jj1Var = (jj1) sp1Var;
            int i2 = jj1Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jj1Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                jj1Var = new jj1(this, sp1Var);
            }
        } else {
            jj1Var = new jj1(this, sp1Var);
        }
        Object objK = jj1Var.X;
        int i3 = jj1Var.Z;
        ji5 ji5Var = this.a;
        try {
            if (i3 == 0) {
                fy9.e(objK);
                ei1 ei1Var = new ei1();
                ji5Var.setValue(new tn4(i, ij1Var, ei1Var));
                jj1Var.Z = 1;
                objK = ei1Var.k(jj1Var);
                hr1 hr1Var = hr1.U;
                if (objK == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(objK);
            }
            long j = ((tx3) objK).a;
            ji5Var.setValue(null);
            return new tx3(j);
        } catch (Throwable th) {
            ji5Var.setValue(null);
            throw th;
        }
    }
}
