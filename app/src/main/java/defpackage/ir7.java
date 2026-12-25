package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ir7 implements fy7 {
    public final String a;
    public final ji5 b;

    public ir7(vw3 vw3Var, String str) {
        this.a = str;
        this.b = a5a.k(vw3Var);
    }

    @Override // defpackage.fy7
    public final int a(dc2 dc2Var) {
        return e().d;
    }

    @Override // defpackage.fy7
    public final int b(dc2 dc2Var) {
        return e().b;
    }

    @Override // defpackage.fy7
    public final int c(dc2 dc2Var, d64 d64Var) {
        return e().c;
    }

    @Override // defpackage.fy7
    public final int d(dc2 dc2Var, d64 d64Var) {
        return e().a;
    }

    public final vw3 e() {
        return (vw3) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ir7) {
            return oz3.d(e(), ((ir7) obj).e());
        }
        return false;
    }

    public final void f(vw3 vw3Var) {
        this.b.setValue(vw3Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a + "(left=" + e().a + ", top=" + e().b + ", right=" + e().c + ", bottom=" + e().d + ")";
    }
}
