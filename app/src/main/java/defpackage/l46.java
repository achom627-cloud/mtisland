package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l46 {
    public final op3 a;
    public final String b;
    public final gj3 c;
    public final p46 d;
    public final cn2 e;
    public mc0 f;

    public l46(kf1 kf1Var) {
        op3 op3Var = (op3) kf1Var.V;
        if (op3Var == null) {
            ev2.r("url == null");
            throw null;
        }
        this.a = op3Var;
        this.b = (String) kf1Var.W;
        this.c = ((oj) kf1Var.X).b();
        this.d = (p46) kf1Var.Y;
        this.e = (cn2) kf1Var.Z;
    }

    public final kf1 a() {
        kf1 kf1Var = new kf1(false);
        kf1Var.V = this.a;
        kf1Var.W = this.b;
        kf1Var.Y = this.d;
        kf1Var.Z = this.e;
        kf1Var.X = this.c.e();
        return kf1Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        gj3 gj3Var = this.c;
        if (gj3Var.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : gj3Var) {
                int i2 = i + 1;
                if (i < 0) {
                    qz8.q();
                    throw null;
                }
                ch5 ch5Var = (ch5) obj;
                String str = (String) ch5Var.U;
                String str2 = (String) ch5Var.V;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (l18.k(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        cn2 cn2Var = cn2.Y;
        cn2 cn2Var2 = this.e;
        if (!oz3.d(cn2Var2, cn2Var)) {
            sb.append(", tags=");
            sb.append(cn2Var2);
        }
        sb.append('}');
        return sb.toString();
    }
}
