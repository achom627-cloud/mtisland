package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ct3 {
    public final Context a;
    public final Object b;
    public final j87 c;
    public final Map d;
    public final tz2 e;
    public final xq1 f;
    public final xq1 g;
    public final xq1 h;
    public final qc0 i;
    public final qc0 j;
    public final qc0 k;
    public final z83 l;
    public final z83 m;
    public final z83 n;
    public final pt6 o;
    public final kb6 p;
    public final rr5 q;
    public final zx2 r;
    public final bt3 s;
    public final at3 t;

    public ct3(Context context, Object obj, j87 j87Var, Map map, tz2 tz2Var, xq1 xq1Var, xq1 xq1Var2, xq1 xq1Var3, qc0 qc0Var, qc0 qc0Var2, qc0 qc0Var3, z83 z83Var, z83 z83Var2, z83 z83Var3, pt6 pt6Var, kb6 kb6Var, rr5 rr5Var, zx2 zx2Var, bt3 bt3Var, at3 at3Var) {
        this.a = context;
        this.b = obj;
        this.c = j87Var;
        this.d = map;
        this.e = tz2Var;
        this.f = xq1Var;
        this.g = xq1Var2;
        this.h = xq1Var3;
        this.i = qc0Var;
        this.j = qc0Var2;
        this.k = qc0Var3;
        this.l = z83Var;
        this.m = z83Var2;
        this.n = z83Var3;
        this.o = pt6Var;
        this.p = kb6Var;
        this.q = rr5Var;
        this.r = zx2Var;
        this.s = bt3Var;
        this.t = at3Var;
    }

    public static zs3 a(ct3 ct3Var) {
        Context context = ct3Var.a;
        ct3Var.getClass();
        return new zs3(ct3Var, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct3)) {
            return false;
        }
        ct3 ct3Var = (ct3) obj;
        return oz3.d(this.a, ct3Var.a) && this.b.equals(ct3Var.b) && oz3.d(this.c, ct3Var.c) && this.d.equals(ct3Var.d) && oz3.d(this.e, ct3Var.e) && oz3.d(this.f, ct3Var.f) && oz3.d(this.g, ct3Var.g) && oz3.d(this.h, ct3Var.h) && this.i == ct3Var.i && this.j == ct3Var.j && this.k == ct3Var.k && oz3.d(this.l, ct3Var.l) && oz3.d(this.m, ct3Var.m) && oz3.d(this.n, ct3Var.n) && oz3.d(this.o, ct3Var.o) && this.p == ct3Var.p && this.q == ct3Var.q && this.r.equals(ct3Var.r) && this.s.equals(ct3Var.s) && oz3.d(this.t, ct3Var.t);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        j87 j87Var = this.c;
        return this.t.hashCode() + ((this.s.hashCode() + ((this.r.a.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (j87Var == null ? 0 : j87Var.hashCode())) * 29791)) * 961)) * 29791)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", fetcherFactory=null, decoderFactory=null, interceptorCoroutineContext=" + this.f + ", fetcherCoroutineContext=" + this.g + ", decoderCoroutineContext=" + this.h + ", memoryCachePolicy=" + this.i + ", diskCachePolicy=" + this.j + ", networkCachePolicy=" + this.k + ", placeholderMemoryCacheKey=null, placeholderFactory=" + this.l + ", errorFactory=" + this.m + ", fallbackFactory=" + this.n + ", sizeResolver=" + this.o + ", scale=" + this.p + ", precision=" + this.q + ", extras=" + this.r + ", defined=" + this.s + ", defaults=" + this.t + ")";
    }
}
