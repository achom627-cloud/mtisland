package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t06 {
    public final Context a;
    public final at3 b;
    public final g77 c;
    public final g77 d;
    public final g77 e;
    public final cj1 f;

    public t06(Context context, at3 at3Var, g77 g77Var, g77 g77Var2, g77 g77Var3, cj1 cj1Var) {
        this.a = context;
        this.b = at3Var;
        this.c = g77Var;
        this.d = g77Var2;
        this.e = g77Var3;
        this.f = cj1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t06) {
            t06 t06Var = (t06) obj;
            return oz3.d(this.a, t06Var.a) && this.b.equals(t06Var.b) && this.c == t06Var.c && this.d == t06Var.d && this.e == t06Var.e && this.f == t06Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() + ((ev2.V.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.a + ", defaults=" + this.b + ", mainCoroutineContextLazy=" + this.c + ", memoryCacheLazy=" + this.d + ", diskCacheLazy=" + this.e + ", eventListenerFactory=" + ev2.V + ", componentRegistry=" + this.f + ", logger=null)";
    }
}
