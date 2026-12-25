package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e96 {
    public static final f96 a = new f96(i18.a, ro3.e0);

    public static final f96 a(ks ksVar, a30 a30Var, ra3 ra3Var, int i) {
        if (ksVar.equals(i18.a) && oz3.d(a30Var, ro3.e0)) {
            ra3Var.a0(-1073830487);
            ra3Var.p(false);
            return a;
        }
        ra3Var.a0(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && ra3Var.f(ksVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !ra3Var.f(a30Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objO = ra3Var.O();
        if (z3 || objO == wk1.a) {
            objO = new f96(ksVar, a30Var);
            ra3Var.k0(objO);
        }
        f96 f96Var = (f96) objO;
        ra3Var.p(false);
        return f96Var;
    }
}
