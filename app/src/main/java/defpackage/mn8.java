package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mn8 extends d79 {
    private mn8() {
        throw null;
    }

    @Override // defpackage.d79
    public final boolean e(nn8 nn8Var) {
        synchronized (nn8Var) {
            try {
                if (nn8Var.W != 0) {
                    return false;
                }
                nn8Var.W = -1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.d79
    public final void f(nn8 nn8Var) {
        synchronized (nn8Var) {
            nn8Var.W = 0;
        }
    }
}
