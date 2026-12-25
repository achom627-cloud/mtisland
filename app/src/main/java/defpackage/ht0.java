package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ht0 {
    public final lu4 a;
    public final lu4 b;
    public final o9 c;
    public final o9 d;
    public final lu4 e;
    public final lu4 f;
    public final lu4 g;
    public final lu4 h;
    public final long i;
    public final float j;
    public final float k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    public ht0(lu4 lu4Var, lu4 lu4Var2, o9 o9Var, o9 o9Var2, lu4 lu4Var3, lu4 lu4Var4, lu4 lu4Var5, lu4 lu4Var6, long j, float f, float f2, boolean z, boolean z2, boolean z3) {
        lu4Var.getClass();
        lu4Var2.getClass();
        o9Var.getClass();
        o9Var2.getClass();
        lu4Var3.getClass();
        lu4Var4.getClass();
        lu4Var5.getClass();
        lu4Var6.getClass();
        this.a = lu4Var;
        this.b = lu4Var2;
        this.c = o9Var;
        this.d = o9Var2;
        this.e = lu4Var3;
        this.f = lu4Var4;
        this.g = lu4Var5;
        this.h = lu4Var6;
        this.i = j;
        this.j = f;
        this.k = f2;
        this.l = z;
        this.m = z2;
        this.n = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht0)) {
            return false;
        }
        ht0 ht0Var = (ht0) obj;
        return oz3.d(this.a, ht0Var.a) && oz3.d(this.b, ht0Var.b) && oz3.d(this.c, ht0Var.c) && oz3.d(this.d, ht0Var.d) && oz3.d(this.e, ht0Var.e) && oz3.d(this.f, ht0Var.f) && oz3.d(this.g, ht0Var.g) && oz3.d(this.h, ht0Var.h) && kd7.a(this.i, ht0Var.i) && ch2.b(this.j, ht0Var.j) && ch2.b(this.k, ht0Var.k) && this.l == ht0Var.l && this.m == ht0Var.m && this.n == ht0Var.n;
    }

    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        ld7[] ld7VarArr = kd7.b;
        return Boolean.hashCode(this.n) + kq5.g(kq5.g(kq5.d(this.k, kq5.d(this.j, uq1.c(iHashCode, 31, this.i), 31), 31), 31, this.l), 31, this.m);
    }

    public final String toString() {
        String strF = kd7.f(this.i);
        String strC = ch2.c(this.j);
        String strC2 = ch2.c(this.k);
        StringBuilder sb = new StringBuilder("CapsuleLayout(leftBoxModifier=");
        sb.append(this.a);
        sb.append(", rightBoxModifier=");
        sb.append(this.b);
        sb.append(", leftBoxAlignment=");
        sb.append(this.c);
        sb.append(", rightBoxAlignment=");
        sb.append(this.d);
        sb.append(", leftContentModifier=");
        sb.append(this.e);
        sb.append(", rightContentModifier=");
        sb.append(this.f);
        sb.append(", leftTextModifier=");
        sb.append(this.g);
        sb.append(", rightTextModifier=");
        sb.append(this.h);
        sb.append(", textSize=");
        hi0.w(sb, strF, ", textPadding=", strC, ", textBackgroundInset=");
        sb.append(strC2);
        sb.append(", showLeft=");
        sb.append(this.l);
        sb.append(", showRight=");
        sb.append(this.m);
        sb.append(", wideContent=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public ht0(lu4 lu4Var, lu4 lu4Var2, o9 o9Var, o9 o9Var2, lu4 lu4Var3, lu4 lu4Var4, lu4 lu4Var5, lu4 lu4Var6, long j, float f, float f2, boolean z, int i) {
        this(lu4Var, lu4Var2, o9Var, o9Var2, lu4Var3, lu4Var4, lu4Var5, lu4Var6, j, f, f2, true, true, (i & 8192) != 0 ? true : z);
    }
}
