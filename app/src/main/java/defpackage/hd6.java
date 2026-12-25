package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hd6 implements cs3 {
    public final cs3 a;
    public final Object b = new Object();
    public boolean c;

    public hd6(cs3 cs3Var) {
        this.a = cs3Var;
    }

    public final void a() {
        synchronized (this.b) {
            try {
                if (this.c) {
                    cs3 cs3Var = this.a;
                    if (cs3Var != null) {
                        cs3Var.clear();
                    } else {
                        cba.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    cba.g("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
        }
    }

    @Override // defpackage.cs3
    public final void clear() {
        a();
    }
}
