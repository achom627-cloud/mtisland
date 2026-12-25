package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oe4 {
    public final k95 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ pe4 d;

    public oe4(pe4 pe4Var, k95 k95Var) {
        this.d = pe4Var;
        this.a = k95Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        pe4 pe4Var = this.d;
        int i2 = pe4Var.c;
        pe4Var.c = i + i2;
        if (!pe4Var.d) {
            pe4Var.d = true;
            while (true) {
                try {
                    int i3 = pe4Var.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } catch (Throwable th) {
                    pe4Var.d = false;
                    throw th;
                }
            }
            pe4Var.d = false;
        }
        if (this.b) {
            pe4Var.b(this);
        }
    }
}
