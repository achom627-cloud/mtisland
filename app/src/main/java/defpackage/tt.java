package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tt {
    public final w06 a;
    public final ct3 b;
    public final st c;

    public tt(w06 w06Var, ct3 ct3Var, st stVar) {
        this.a = w06Var;
        this.b = ct3Var;
        this.c = stVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt)) {
            return false;
        }
        tt ttVar = (tt) obj;
        if (this.a != ttVar.a) {
            return false;
        }
        st stVar = ttVar.c;
        st stVar2 = this.c;
        return oz3.d(stVar2, stVar) && stVar2.a(this.b, ttVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        st stVar = this.c;
        return stVar.b(this.b) + ((stVar.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "Input(imageLoader=" + this.a + ", request=" + this.b + ", modelEqualityDelegate=" + this.c + ")";
    }
}
