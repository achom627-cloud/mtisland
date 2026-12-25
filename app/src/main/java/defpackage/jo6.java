package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo6 extends qu4 {
    public final float b;
    public final mo6 c;
    public final boolean d;
    public final long e;
    public final long f;

    public jo6(float f, mo6 mo6Var, boolean z, long j, long j2) {
        this.b = f;
        this.c = mo6Var;
        this.d = z;
        this.e = j;
        this.f = j2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new q40(new wv5(24, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo6)) {
            return false;
        }
        jo6 jo6Var = (jo6) obj;
        return ch2.b(this.b, jo6Var.b) && oz3.d(this.c, jo6Var.c) && this.d == jo6Var.d && ef1.d(this.e, jo6Var.e) && ef1.d(this.f, jo6Var.f);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        q40 q40Var = (q40) ku4Var;
        wv5 wv5Var = new wv5(24, this);
        q40Var.i0 = wv5Var;
        k8a.d(q40Var, wv5Var);
    }

    public final int hashCode() {
        int iG = kq5.g((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31, 31, this.d);
        int i = ef1.k;
        return Long.hashCode(this.f) + uq1.c(iG, 31, this.e);
    }

    public final String toString() {
        String strC = ch2.c(this.b);
        String strJ = ef1.j(this.e);
        String strJ2 = ef1.j(this.f);
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append(strC);
        sb.append(", shape=");
        sb.append(this.c);
        sb.append(", clip=");
        sb.append(this.d);
        sb.append(", ambientColor=");
        sb.append(strJ);
        sb.append(", spotColor=");
        return kq5.q(sb, strJ2, ")");
    }
}
