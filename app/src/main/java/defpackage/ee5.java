package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ee5 extends c89 {
    public final p86 a;
    public final zf b;

    public ee5(p86 p86Var) {
        zf zfVarA;
        this.a = p86Var;
        if (py9.g(p86Var)) {
            zfVarA = null;
        } else {
            zfVarA = bg.a();
            zf.c(zfVarA, p86Var);
        }
        this.b = zfVarA;
    }

    @Override // defpackage.c89
    public final x16 d() {
        p86 p86Var = this.a;
        return new x16(p86Var.a, p86Var.b, p86Var.c, p86Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ee5) {
            return this.a.equals(((ee5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
