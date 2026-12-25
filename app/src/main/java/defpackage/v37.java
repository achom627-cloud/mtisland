package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v37 implements gt3 {
    public final lr3 a;
    public final ct3 b;
    public final nv1 c;
    public final rp4 d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public v37(lr3 lr3Var, ct3 ct3Var, nv1 nv1Var, rp4 rp4Var, String str, boolean z, boolean z2) {
        this.a = lr3Var;
        this.b = ct3Var;
        this.c = nv1Var;
        this.d = rp4Var;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v37)) {
            return false;
        }
        v37 v37Var = (v37) obj;
        return oz3.d(this.a, v37Var.a) && oz3.d(this.b, v37Var.b) && this.c == v37Var.c && oz3.d(this.d, v37Var.d) && oz3.d(this.e, v37Var.e) && this.f == v37Var.f && this.g == v37Var.g;
    }

    @Override // defpackage.gt3
    public final ct3 g() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        rp4 rp4Var = this.d;
        int iHashCode2 = (iHashCode + (rp4Var == null ? 0 : rp4Var.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + kq5.g((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SuccessResult(image=" + this.a + ", request=" + this.b + ", dataSource=" + this.c + ", memoryCacheKey=" + this.d + ", diskCacheKey=" + this.e + ", isSampled=" + this.f + ", isPlaceholderCached=" + this.g + ")";
    }
}
