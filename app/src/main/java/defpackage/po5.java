package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class po5 {
    public final zm5 a;
    public final float b;
    public final float c;
    public final pq3 d;
    public final er3 e;
    public final pr1 f;
    public final pq3 g;
    public final er3 h;
    public final dn5 i;
    public final cn5 j;
    public final pq3 k;
    public final gp5 l;
    public final pq3 m;
    public final fp5 n;
    public final Boolean o;

    public po5(zm5 zm5Var, float f, float f2, pq3 pq3Var, er3 er3Var, pr1 pr1Var, pq3 pq3Var2, er3 er3Var2, dn5 dn5Var, cn5 cn5Var, pq3 pq3Var3, gp5 gp5Var, pq3 pq3Var4, fp5 fp5Var, int i) {
        Boolean bool = Boolean.TRUE;
        int i2 = i & 8;
        pq3 pq3Var5 = pq3.U;
        pq3Var = i2 != 0 ? pq3Var5 : pq3Var;
        pr1 pr1Var2 = (i & 32) != 0 ? pr1.W : pr1Var;
        pq3 pq3Var6 = (i & 64) != 0 ? pq3Var5 : pq3Var2;
        pq3 pq3Var7 = (i & 2048) != 0 ? pq3Var5 : pq3Var3;
        pq3Var5 = (i & 8192) == 0 ? pq3Var4 : pq3Var5;
        fp5 fp5Var2 = (32768 & i) != 0 ? null : fp5Var;
        bool = (i & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? null : bool;
        dn5Var.getClass();
        this.a = zm5Var;
        this.b = f;
        this.c = f2;
        this.d = pq3Var;
        this.e = er3Var;
        this.f = pr1Var2;
        this.g = pq3Var6;
        this.h = er3Var2;
        this.i = dn5Var;
        this.j = cn5Var;
        this.k = pq3Var7;
        this.l = gp5Var;
        this.m = pq3Var5;
        this.n = fp5Var2;
        this.o = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po5)) {
            return false;
        }
        po5 po5Var = (po5) obj;
        return this.a == po5Var.a && Float.compare(this.b, po5Var.b) == 0 && Float.compare(this.c, po5Var.c) == 0 && this.d == po5Var.d && this.e == po5Var.e && this.f == po5Var.f && this.g == po5Var.g && this.h == po5Var.h && this.i == po5Var.i && this.j == po5Var.j && this.k == po5Var.k && this.l == po5Var.l && this.m == po5Var.m && this.n == po5Var.n && oz3.d(this.o, po5Var.o);
    }

    public final int hashCode() {
        int iG = kq5.g(hi0.b(this.m, (this.l.hashCode() + hi0.b(this.k, (this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + kq5.g(hi0.b(this.g, (this.f.hashCode() + ((this.e.hashCode() + hi0.b(this.d, kq5.d(this.c, kq5.d(this.b, this.a.hashCode() * 31, 31), 31), 31)) * 31)) * 31, 31), 31, false)) * 31)) * 31)) * 31, 31)) * 31, 31), 31, false);
        fp5 fp5Var = this.n;
        int iHashCode = (iG + (fp5Var == null ? 0 : fp5Var.hashCode())) * 31;
        Boolean bool = this.o;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Template(background=" + this.a + ", backgroundAlpha=" + this.b + ", backgroundBlur=" + this.c + ", backgroundEffect=" + this.d + ", coverShape=" + this.e + ", coverStyle=" + this.f + ", coverEffect=" + this.g + ", coverAppIcon=false, buttonsShape=" + this.h + ", buttonStyle=" + this.i + ", buttonIcon=" + this.j + ", elementsEffect=" + this.k + ", slider=" + this.l + ", textEffect=" + this.m + ", showAppName=false, sliderLayout=" + this.n + ", flipCover=" + this.o + ")";
    }
}
