package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xb7 {
    public d64 a;
    public dc2 b;
    public m53 c;
    public hd7 d;
    public Object e;
    public final ji5 f = a5a.k(Boolean.TRUE);
    public long g = 0;

    public xb7(d64 d64Var, dc2 dc2Var, m53 m53Var, hd7 hd7Var, Object obj) {
        this.a = d64Var;
        this.b = dc2Var;
        this.c = m53Var;
        this.d = hd7Var;
        this.e = obj;
    }

    public static void a(xb7 xb7Var, d64 d64Var, dc2 dc2Var, hd7 hd7Var, int i) {
        if ((i & 1) != 0) {
            d64Var = xb7Var.a;
        }
        if ((i & 2) != 0) {
            dc2Var = xb7Var.b;
        }
        m53 m53Var = xb7Var.c;
        if ((i & 8) != 0) {
            hd7Var = xb7Var.d;
        }
        Object obj = xb7Var.e;
        d64 d64Var2 = xb7Var.a;
        ji5 ji5Var = xb7Var.f;
        if (d64Var == d64Var2 && oz3.d(dc2Var, xb7Var.b) && oz3.d(m53Var, xb7Var.c) && oz3.d(hd7Var, xb7Var.d)) {
            if (oz3.d(obj, xb7Var.e)) {
                return;
            }
            xb7Var.e = obj;
            ji5Var.setValue(Boolean.TRUE);
            return;
        }
        xb7Var.a = d64Var;
        xb7Var.b = dc2Var;
        xb7Var.c = m53Var;
        xb7Var.d = hd7Var;
        ji5Var.setValue(Boolean.TRUE);
    }
}
