package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class no5 {
    public final boolean a;
    public final List b;
    public final n93 c;
    public final n93 d;
    public final n93 e;
    public final n93 f;

    public no5(List list, boolean z) {
        r05 r05Var = new r05(5);
        r05 r05Var2 = new r05(6);
        r05 r05Var3 = new r05(7);
        r05 r05Var4 = new r05(8);
        this.a = z;
        this.b = list;
        this.c = r05Var;
        this.d = r05Var2;
        this.e = r05Var3;
        this.f = r05Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no5)) {
            return false;
        }
        no5 no5Var = (no5) obj;
        return this.a == no5Var.a && this.b.equals(no5Var.b) && this.c.equals(no5Var.c) && this.d.equals(no5Var.d) && this.e.equals(no5Var.e) && this.f.equals(no5Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + uq1.d(this.b, kq5.g(Boolean.hashCode(true) * 31, 31, this.a), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(isPro=true, shadersSupported=" + this.a + ", colorIds=" + this.b + ", isBackgroundAvailable=" + this.c + ", isButtonStyleAvailable=" + this.d + ", isButtonIconAvailable=" + this.e + ", isSliderAvailable=" + this.f + ")";
    }
}
