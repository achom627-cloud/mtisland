package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rv3 extends aq5 {
    public final boolean l;

    public rv3(String str, sv3 sv3Var) {
        super(str, sv3Var, 1);
        this.l = true;
    }

    @Override // defpackage.aq5
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rv3) {
            rl6 rl6Var = (rl6) obj;
            if (this.a.equals(rl6Var.b())) {
                rv3 rv3Var = (rv3) obj;
                if (rv3Var.l && Arrays.equals((rl6[]) this.j.getValue(), (rl6[]) rv3Var.j.getValue())) {
                    int iD = rl6Var.d();
                    int i = this.c;
                    if (i == iD) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (oz3.d(j(i2).b(), rl6Var.j(i2).b()) && oz3.d(j(i2).c(), rl6Var.j(i2).c())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.rl6
    public final boolean f() {
        return this.l;
    }

    @Override // defpackage.aq5
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
