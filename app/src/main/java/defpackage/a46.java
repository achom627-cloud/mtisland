package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a46 {
    public final /* synthetic */ p94 a;
    public final /* synthetic */ vd5 b;

    public a46(p94 p94Var, vd5 vd5Var) {
        this.a = p94Var;
        this.b = vd5Var;
    }

    public final long a() {
        int i = this.a.o;
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return h6a.a(0, i);
        }
        if (iOrdinal == 1) {
            return h6a.a(i, 0);
        }
        ev2.m();
        return 0L;
    }

    public final long b() {
        int i = this.a.p;
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return m6a.a(0, i);
        }
        if (iOrdinal == 1) {
            return m6a.a(i, 0);
        }
        ev2.m();
        return 0L;
    }
}
