package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class os2 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ ys2 W;
    public final /* synthetic */ zw2 X;
    public final /* synthetic */ fq6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os2(ys2 ys2Var, zw2 zw2Var, fq6 fq6Var, int i) {
        super(1);
        this.V = i;
        this.W = ys2Var;
        this.X = zw2Var;
        this.Y = fq6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        ys2 ys2Var = this.W;
        fq6 fq6Var = this.Y;
        zw2 zw2Var = this.X;
        float f = 1.0f;
        switch (i) {
            case 0:
                int iOrdinal = ((js2) obj).ordinal();
                if (iOrdinal == 0) {
                    by2 by2Var = ys2Var.a.a;
                    if (by2Var != null) {
                        f = by2Var.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    by2 by2Var2 = zw2Var.a.a;
                    f = by2Var2 != null ? by2Var2.a : fq6Var.f;
                }
                return Float.valueOf(f);
            default:
                int iOrdinal2 = ((js2) obj).ordinal();
                if (iOrdinal2 == 0) {
                    lb6 lb6Var = ys2Var.a.d;
                    if (lb6Var != null) {
                        f = lb6Var.a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        ev2.m();
                        return null;
                    }
                    lb6 lb6Var2 = zw2Var.a.d;
                    f = lb6Var2 != null ? lb6Var2.a : fq6Var.g;
                }
                return Float.valueOf(f);
        }
    }
}
