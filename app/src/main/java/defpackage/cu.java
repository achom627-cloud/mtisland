package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cu {
    public final Object a;
    public final st b;
    public final w06 c;

    public cu(Object obj, st stVar, w06 w06Var) {
        this.a = obj;
        this.b = stVar;
        this.c = w06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu)) {
            return false;
        }
        cu cuVar = (cu) obj;
        st stVar = cuVar.b;
        st stVar2 = this.b;
        return oz3.d(stVar2, stVar) && stVar2.a(this.a, cuVar.a) && this.c == cuVar.c;
    }

    public final int hashCode() {
        st stVar = this.b;
        return this.c.hashCode() + ((stVar.b(this.a) + (stVar.hashCode() * 31)) * 31);
    }
}
