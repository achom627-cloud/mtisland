package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f21 implements e21 {
    public final j21 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;

    public f21(j21 j21Var, int i, int i2, boolean z, boolean z2, int i3, int i4) {
        j21Var.getClass();
        this.a = j21Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
        this.f = i3;
        this.g = i4;
    }

    @Override // defpackage.e21
    public final int a() {
        return this.f;
    }

    @Override // defpackage.e21
    public final int b() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f21)) {
            return false;
        }
        f21 f21Var = (f21) obj;
        return this.a == f21Var.a && this.b == f21Var.b && this.c == f21Var.c && this.d == f21Var.d && this.e == f21Var.e && this.f == f21Var.f && this.g == f21Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + hi0.x(this.f, kq5.g(kq5.g(hi0.x(this.c, hi0.x(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WIDGET(gesture=");
        sb.append(this.a);
        sb.append(", widgetId=");
        sb.append(this.b);
        sb.append(", widgetTheme=");
        sb.append(this.c);
        sb.append(", widgetAutoClose=");
        sb.append(this.d);
        sb.append(", widgetSwipeToClose=");
        sb.append(this.e);
        sb.append(", widthSize=");
        sb.append(this.f);
        sb.append(", heightSize=");
        return hi0.j(this.g, ")", sb);
    }
}
