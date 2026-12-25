package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g44 {
    public final bx6 a;
    public h44 b;
    public l43 c;

    public g44(bx6 bx6Var) {
        this.a = bx6Var;
    }

    public final h44 a() {
        h44 h44Var = this.b;
        if (h44Var != null) {
            return h44Var;
        }
        oz3.i("keyboardActions");
        throw null;
    }

    public final boolean b(int i) {
        z83 z83Var;
        bx6 bx6Var;
        if (i == 7) {
            z83Var = a().a;
        } else {
            if (i == 2 || i == 6 || i == 5 || i == 3 || i == 4) {
                a();
            } else if (i != 1 && i != 0) {
                ev2.r("invalid ImeAction");
                return false;
            }
            z83Var = null;
        }
        if (z83Var != null) {
            z83Var.n(this);
            return true;
        }
        if (i == 6) {
            l43 l43Var = this.c;
            if (l43Var != null) {
                ((n43) l43Var).g(1, true);
                return true;
            }
            oz3.i("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (bx6Var = this.a) == null) {
                return false;
            }
            ((sb2) bx6Var).a();
            return true;
        }
        l43 l43Var2 = this.c;
        if (l43Var2 != null) {
            ((n43) l43Var2).g(2, true);
            return true;
        }
        oz3.i("focusManager");
        throw null;
    }
}
