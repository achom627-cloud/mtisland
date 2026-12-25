package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rc7 {
    public final nm a;
    public final hd7 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final dc2 g;
    public final d64 h;
    public final m53 i;
    public final long j;

    public rc7(nm nmVar, hd7 hd7Var, List list, int i, boolean z, int i2, dc2 dc2Var, d64 d64Var, m53 m53Var, long j) {
        this.a = nmVar;
        this.b = hd7Var;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = dc2Var;
        this.h = d64Var;
        this.i = m53Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc7)) {
            return false;
        }
        rc7 rc7Var = (rc7) obj;
        return oz3.d(this.a, rc7Var.a) && oz3.d(this.b, rc7Var.b) && oz3.d(this.c, rc7Var.c) && this.d == rc7Var.d && this.e == rc7Var.e && this.f == rc7Var.f && oz3.d(this.g, rc7Var.g) && this.h == rc7Var.h && oz3.d(this.i, rc7Var.i) && in1.b(this.j, rc7Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + hi0.x(this.f, kq5.g((uq1.d(this.c, kq5.h(this.b, this.a.hashCode() * 31, 31), 31) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + daa.c(this.f) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + in1.l(this.j) + ")";
    }
}
