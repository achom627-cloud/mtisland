package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ak0 {
    public final ni0 a;
    public final bw b;

    public ak0(ni0 ni0Var) {
        this.a = ni0Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak0)) {
            return false;
        }
        ak0 ak0Var = (ak0) obj;
        return this.a == ak0Var.a && oz3.d(this.b, ak0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bw bwVar = this.b;
        return iHashCode + (bwVar == null ? 0 : bwVar.hashCode());
    }

    public final String toString() {
        return "CombinedCameraState(state=" + this.a + ", error=" + this.b + ')';
    }

    public ak0(ni0 ni0Var, bw bwVar) {
        this.a = ni0Var;
        this.b = bwVar;
    }
}
