package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v76 implements ru3 {
    public final boolean a;
    public final float b;
    public final long c;
    public final mo6 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public v76(boolean z, float f, long j, mo6 mo6Var, boolean z2) {
        if (mo6Var == null) {
            ch2 ch2Var = ch2.b(f, Float.NaN) ? null : new ch2(f);
            mo6Var = ch2Var != null ? t86.b(ch2Var.U) : null;
            if (mo6Var == null) {
                mo6Var = ej9.a;
            }
        }
        this.a = z;
        this.b = f;
        this.c = j;
        this.d = mo6Var;
        this.e = true;
        this.f = z2;
        this.g = true;
        this.h = true;
    }

    @Override // defpackage.ru3
    public final ob2 a(nx4 nx4Var) {
        return new vb2(nx4Var, this.a, this.b, new ub2(3, this), this.d, this.e, this.f, this.g, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v76)) {
            return false;
        }
        v76 v76Var = (v76) obj;
        return this.a == v76Var.a && ch2.b(this.b, v76Var.b) && ef1.d(this.c, v76Var.c) && oz3.d(this.d, v76Var.d) && this.e == v76Var.e && this.f == v76Var.f && this.g == v76Var.g && this.h == v76Var.h;
    }

    @Override // defpackage.ru3
    public final int hashCode() {
        int iD = kq5.d(this.b, Boolean.hashCode(this.a) * 31, 961);
        int i = ef1.k;
        return Boolean.hashCode(this.h) + kq5.g(kq5.g(kq5.g((this.d.hashCode() + uq1.c(iD, 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g);
    }
}
