package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fm7 {
    public e26 a;
    public e26 b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    public final void a(ac7 ac7Var) {
        e26 e26Var;
        ac7 ac7Var2;
        this.e = false;
        e26 e26Var2 = this.a;
        if (oz3.d(ac7Var, e26Var2 != null ? (ac7) e26Var2.W : null)) {
            return;
        }
        String str = ac7Var.a.V;
        e26 e26Var3 = this.a;
        boolean zD = oz3.d(str, (e26Var3 == null || (ac7Var2 = (ac7) e26Var3.W) == null) ? null : ac7Var2.a.V);
        e26 e26Var4 = this.a;
        if (zD) {
            if (e26Var4 != null) {
                e26Var4.W = ac7Var;
                return;
            }
            return;
        }
        this.a = new e26(17, e26Var4, ac7Var);
        this.b = null;
        int length = ac7Var.a.V.length() + this.c;
        this.c = length;
        if (length > 100000) {
            e26 e26Var5 = this.a;
            if ((e26Var5 != null ? (e26) e26Var5.V : null) == null) {
                return;
            }
            while (true) {
                if (e26Var5 == null) {
                    e26Var = null;
                } else {
                    e26 e26Var6 = (e26) e26Var5.V;
                    if (e26Var6 != null) {
                        e26Var = (e26) e26Var6.V;
                    } else {
                        e26Var = null;
                    }
                }
                if (e26Var == null) {
                    break;
                } else {
                    e26Var5 = (e26) e26Var5.V;
                }
            }
            if (e26Var5 != null) {
                e26Var5.V = null;
            }
        }
    }
}
