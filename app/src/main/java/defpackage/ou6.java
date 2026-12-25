package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ou6 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ bv6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou6(bv6 bv6Var, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.Z = bv6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) throws IOException {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        bv6 bv6Var = this.Z;
        ((Number) obj2).floatValue();
        rp1 rp1Var = (rp1) obj3;
        switch (i) {
            case 0:
                new ou6(bv6Var, rp1Var, 0).x(mm7Var);
                break;
            default:
                new ou6(bv6Var, rp1Var, 1).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws IOException {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        bv6 bv6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                bv6Var.k0.c();
                break;
            default:
                fy9.e(obj);
                bv6Var.k0.c();
                break;
        }
        return mm7Var;
    }
}
