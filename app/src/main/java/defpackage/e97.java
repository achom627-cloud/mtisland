package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e97 {
    public final nm a;
    public nm b;
    public boolean c = false;
    public yv4 d = null;

    public e97(nm nmVar, nm nmVar2) {
        this.a = nmVar;
        this.b = nmVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e97)) {
            return false;
        }
        e97 e97Var = (e97) obj;
        return this.a.equals(e97Var.a) && oz3.d(this.b, e97Var.b) && this.c == e97Var.c && oz3.d(this.d, e97Var.d);
    }

    public final int hashCode() {
        int iG = kq5.g((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        yv4 yv4Var = this.d;
        return iG + (yv4Var == null ? 0 : yv4Var.hashCode());
    }

    public final String toString() {
        nm nmVar = this.b;
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) nmVar) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ")";
    }
}
