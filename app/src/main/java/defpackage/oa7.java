package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oa7 implements dg1, w93 {
    public final /* synthetic */ r84 a;

    public oa7(r84 r84Var) {
        this.a = r84Var;
    }

    @Override // defpackage.dg1
    public final long a() {
        return ((ef1) this.a.j()).a;
    }

    @Override // defpackage.w93
    public final j93 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dg1) || !(obj instanceof w93)) {
            return false;
        }
        return this.a.equals(((w93) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
