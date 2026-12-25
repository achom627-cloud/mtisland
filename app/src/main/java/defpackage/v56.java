package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v56 {
    public l46 a;
    public cx5 b;
    public String d;
    public ji3 e;
    public yw6 h;
    public w56 i;
    public w56 j;
    public w56 k;
    public long l;
    public long m;
    public fw2 n;
    public int c = -1;
    public z56 g = z56.U;
    public jh7 o = jh7.B;
    public oj f = new oj(2);

    public static void b(String str, w56 w56Var) {
        if (w56Var != null) {
            if (w56Var.c0 != null) {
                ev2.g(str.concat(".networkResponse != null"));
            } else if (w56Var.d0 != null) {
                ev2.g(str.concat(".cacheResponse != null"));
            } else {
                if (w56Var.e0 == null) {
                    return;
                }
                ev2.g(str.concat(".priorResponse != null"));
            }
        }
    }

    public final w56 a() {
        int i = this.c;
        if (i < 0) {
            b66.f("code < 0: ", this.c);
            return null;
        }
        l46 l46Var = this.a;
        if (l46Var == null) {
            ev2.r("request == null");
            return null;
        }
        cx5 cx5Var = this.b;
        if (cx5Var == null) {
            ev2.r("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new w56(l46Var, cx5Var, str, i, this.e, this.f.b(), this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
        }
        ev2.r("message == null");
        return null;
    }
}
