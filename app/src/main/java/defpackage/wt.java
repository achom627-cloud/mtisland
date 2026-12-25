package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt implements yt {
    public final zg5 a;

    public wt(zg5 zg5Var) {
        this.a = zg5Var;
    }

    @Override // defpackage.yt
    public final zg5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wt) && oz3.d(this.a, ((wt) obj).a);
    }

    public final int hashCode() {
        zg5 zg5Var = this.a;
        if (zg5Var == null) {
            return 0;
        }
        return zg5Var.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + ")";
    }
}
