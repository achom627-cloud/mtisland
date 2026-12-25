package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lc7 extends p00 {
    public final /* synthetic */ xi4 c;
    public final /* synthetic */ p00 d;
    public final /* synthetic */ eg2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc7(xi4 xi4Var, p00 p00Var, eg2 eg2Var) {
        super(4);
        this.c = xi4Var;
        this.d = p00Var;
        this.e = eg2Var;
    }

    @Override // defpackage.p00
    public final Object x(xi4 xi4Var) {
        float f = xi4Var.a;
        float f2 = xi4Var.b;
        String str = ((eg2) xi4Var.c).a;
        String str2 = ((eg2) xi4Var.d).a;
        float f3 = xi4Var.e;
        float f4 = xi4Var.f;
        float f5 = xi4Var.g;
        xi4 xi4Var2 = this.c;
        xi4Var2.a = f;
        xi4Var2.b = f2;
        xi4Var2.c = str;
        xi4Var2.d = str2;
        xi4Var2.e = f3;
        xi4Var2.f = f4;
        xi4Var2.g = f5;
        String str3 = (String) this.d.x(xi4Var2);
        eg2 eg2Var = (eg2) (xi4Var.f == 1.0f ? xi4Var.d : xi4Var.c);
        String str4 = eg2Var.b;
        float f6 = eg2Var.c;
        int i = eg2Var.d;
        int i2 = eg2Var.e;
        float f7 = eg2Var.f;
        float f8 = eg2Var.g;
        int i3 = eg2Var.h;
        int i4 = eg2Var.i;
        float f9 = eg2Var.j;
        boolean z = eg2Var.k;
        PointF pointF = eg2Var.l;
        PointF pointF2 = eg2Var.m;
        eg2 eg2Var2 = this.e;
        eg2Var2.a = str3;
        eg2Var2.b = str4;
        eg2Var2.c = f6;
        eg2Var2.d = i;
        eg2Var2.e = i2;
        eg2Var2.f = f7;
        eg2Var2.g = f8;
        eg2Var2.h = i3;
        eg2Var2.i = i4;
        eg2Var2.j = f9;
        eg2Var2.k = z;
        eg2Var2.l = pointF;
        eg2Var2.m = pointF2;
        return eg2Var2;
    }
}
