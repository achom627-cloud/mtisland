package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sd5 {
    public final Context a;
    public final gt6 b;
    public final kb6 c;
    public final rr5 d;
    public final String e;
    public final tz2 f;
    public final qc0 g;
    public final qc0 h;
    public final qc0 i;
    public final zx2 j;

    public sd5(Context context, gt6 gt6Var, kb6 kb6Var, rr5 rr5Var, String str, tz2 tz2Var, qc0 qc0Var, qc0 qc0Var2, qc0 qc0Var3, zx2 zx2Var) {
        this.a = context;
        this.b = gt6Var;
        this.c = kb6Var;
        this.d = rr5Var;
        this.e = str;
        this.f = tz2Var;
        this.g = qc0Var;
        this.h = qc0Var2;
        this.i = qc0Var3;
        this.j = zx2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd5)) {
            return false;
        }
        sd5 sd5Var = (sd5) obj;
        return oz3.d(this.a, sd5Var.a) && oz3.d(this.b, sd5Var.b) && this.c == sd5Var.c && this.d == sd5Var.d && oz3.d(this.e, sd5Var.e) && oz3.d(this.f, sd5Var.f) && this.g == sd5Var.g && this.h == sd5Var.h && this.i == sd5Var.i && oz3.d(this.j, sd5Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.e;
        return this.j.a.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.a + ", size=" + this.b + ", scale=" + this.c + ", precision=" + this.d + ", diskCacheKey=" + this.e + ", fileSystem=" + this.f + ", memoryCachePolicy=" + this.g + ", diskCachePolicy=" + this.h + ", networkCachePolicy=" + this.i + ", extras=" + this.j + ")";
    }
}
