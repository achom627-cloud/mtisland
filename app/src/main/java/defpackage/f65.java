package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f65 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ q65 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ qz6 a0;
    public final /* synthetic */ qz6 b0;
    public final /* synthetic */ q05 c0;
    public final /* synthetic */ ih1 d0;
    public final /* synthetic */ Context e0;
    public final /* synthetic */ Resources f0;

    public f65(List list, boolean z, q65 q65Var, boolean z2, qz6 qz6Var, oy4 oy4Var, qz6 qz6Var2, qz6 qz6Var3, q05 q05Var, ih1 ih1Var, Context context, Resources resources) {
        this.U = list;
        this.V = z;
        this.W = q65Var;
        this.X = z2;
        this.Y = qz6Var;
        this.Z = oy4Var;
        this.a0 = qz6Var2;
        this.b0 = qz6Var3;
        this.c0 = q05Var;
        this.d0 = ih1Var;
        this.e0 = context;
        this.f0 = resources;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ga4 ga4Var = (ga4) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(ga4Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            r45 r45Var = (r45) this.U.get(iIntValue);
            ra3Var.a0(1790830020);
            rc9.m(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, ze9.m(ga4.a(ga4Var), 0.0f, 16.0f, 0.0f, 0.0f, 13), r45Var, ra3Var);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
