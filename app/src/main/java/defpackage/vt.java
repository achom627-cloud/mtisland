package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vt implements yt {
    public final zg5 a;
    public final tt2 b;

    public vt(zg5 zg5Var, tt2 tt2Var) {
        this.a = zg5Var;
        this.b = tt2Var;
    }

    @Override // defpackage.yt
    public final zg5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt)) {
            return false;
        }
        vt vtVar = (vt) obj;
        return oz3.d(this.a, vtVar.a) && this.b.equals(vtVar.b);
    }

    public final int hashCode() {
        zg5 zg5Var = this.a;
        return this.b.hashCode() + ((zg5Var == null ? 0 : zg5Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ")";
    }
}
