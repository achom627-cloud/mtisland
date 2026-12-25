package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lp6 implements lo1 {
    public final String a;
    public final int b;
    public final mj c;
    public final boolean d;

    public lp6(String str, int i, mj mjVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = mjVar;
        this.d = z;
    }

    @Override // defpackage.lo1
    public final wn1 a(ti4 ti4Var, ji4 ji4Var, a10 a10Var) {
        return new uo6(ti4Var, a10Var, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.a);
        sb.append(", index=");
        return kq5.p(sb, this.b, '}');
    }
}
