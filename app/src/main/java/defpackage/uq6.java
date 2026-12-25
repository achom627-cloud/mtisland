package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uq6 implements fy7 {
    public final sq6 a;

    public uq6(sq6 sq6Var) {
        this.a = sq6Var;
    }

    @Override // defpackage.fy7
    public final int a(dc2 dc2Var) {
        return 0;
    }

    @Override // defpackage.fy7
    public final int b(dc2 dc2Var) {
        int i;
        float fI = ((fi5) this.a.e.i).i();
        if (!Float.isNaN(fI) && (i = (int) fI) >= 0) {
            return i;
        }
        return 0;
    }

    @Override // defpackage.fy7
    public final int c(dc2 dc2Var, d64 d64Var) {
        return 0;
    }

    @Override // defpackage.fy7
    public final int d(dc2 dc2Var, d64 d64Var) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq6)) {
            return false;
        }
        return oz3.d(this.a, ((uq6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
