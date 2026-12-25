package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j84 {
    public final ha6 a;
    public final l84 b;
    public final hy4 c;

    public j84(ha6 ha6Var, l84 l84Var) {
        this.a = ha6Var;
        this.b = l84Var;
        long[] jArr = rb6.a;
        this.c = new hy4();
    }

    public final n93 a(int i, Object obj, Object obj2) {
        hy4 hy4Var = this.c;
        i84 i84Var = (i84) hy4Var.g(obj);
        int i2 = 21;
        if (i84Var != null && i84Var.c == i && oz3.d(i84Var.b, obj2)) {
            ij1 ij1Var = i84Var.d;
            if (ij1Var != null) {
                return ij1Var;
            }
            ij1 ij1Var2 = new ij1(818252804, true, new yn2(i2, i84Var.e, i84Var));
            i84Var.d = ij1Var2;
            return ij1Var2;
        }
        i84 i84Var2 = new i84(this, i, obj, obj2);
        hy4Var.m(obj, i84Var2);
        ij1 ij1Var3 = i84Var2.d;
        if (ij1Var3 != null) {
            return ij1Var3;
        }
        ij1 ij1Var4 = new ij1(818252804, true, new yn2(i2, this, i84Var2));
        i84Var2.d = ij1Var4;
        return ij1Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        i84 i84Var = (i84) this.c.g(obj);
        if (i84Var != null) {
            return i84Var.b;
        }
        k84 k84Var = (k84) this.b.c();
        int iE = k84Var.e(obj);
        if (iE != -1) {
            return k84Var.c(iE);
        }
        return null;
    }
}
