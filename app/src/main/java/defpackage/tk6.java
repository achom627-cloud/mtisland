package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tk6 {
    public final nk6 a;
    public final mx4 b;

    public tk6(sk6 sk6Var, jx3 jx3Var) {
        this.a = sk6Var.d;
        List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
        this.b = new mx4(listI.size());
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            sk6 sk6Var2 = (sk6) listI.get(i);
            if (jx3Var.a(sk6Var2.f)) {
                this.b.a(sk6Var2.f);
            }
        }
    }
}
