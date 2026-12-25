package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yo7 {
    public final vp7 a;
    public final cq7 b;
    public final bp7 c;
    public final ix5 d;
    public final ix5 e;
    public final ix5 f;
    public final int g;
    public final ju h;
    public final g77 i;
    public final g77 j;

    public yo7(vp7 vp7Var, cq7 cq7Var, bp7 bp7Var, ix5 ix5Var, ix5 ix5Var2, ix5 ix5Var3) {
        vp7Var.getClass();
        cq7Var.getClass();
        bp7Var.getClass();
        ix5Var.getClass();
        ix5Var2.getClass();
        ix5Var3.getClass();
        this.a = vp7Var;
        this.b = cq7Var;
        this.c = bp7Var;
        this.d = ix5Var;
        this.e = ix5Var2;
        this.f = ix5Var3;
        lu luVar = zo7.a;
        luVar.getClass();
        this.g = lu.b.incrementAndGet(luVar);
        final int i = 0;
        this.h = f4a.a(false);
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Configured " + this);
        }
        this.i = new g77(new x83(this) { // from class: xo7
            public final /* synthetic */ yo7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                yo7 yo7Var = this.V;
                switch (i2) {
                    case 0:
                        return (bq7) yo7Var.d.get();
                    case 1:
                        return (lm6) yo7Var.e.get();
                    default:
                        return (y01) yo7Var.f.get();
                }
            }
        });
        final int i2 = 1;
        this.j = new g77(new x83(this) { // from class: xo7
            public final /* synthetic */ yo7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                yo7 yo7Var = this.V;
                switch (i3) {
                    case 0:
                        return (bq7) yo7Var.d.get();
                    case 1:
                        return (lm6) yo7Var.e.get();
                    default:
                        return (y01) yo7Var.f.get();
                }
            }
        });
        final int i3 = 2;
        new g77(new x83(this) { // from class: xo7
            public final /* synthetic */ yo7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                yo7 yo7Var = this.V;
                switch (i4) {
                    case 0:
                        return (bq7) yo7Var.d.get();
                    case 1:
                        return (lm6) yo7Var.e.get();
                    default:
                        return (y01) yo7Var.f.get();
                }
            }
        });
    }

    public final String toString() {
        return "UseCaseCamera-" + this.g;
    }
}
