package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.AppActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jn implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    public /* synthetic */ jn(oy4 oy4Var, oy4 oy4Var2, AppActivity appActivity, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, oy4 oy4Var6, Context context, boolean z) {
        this.W = oy4Var;
        this.X = oy4Var2;
        this.a0 = appActivity;
        this.b0 = oy4Var3;
        this.c0 = oy4Var4;
        this.Y = oy4Var5;
        this.Z = oy4Var6;
        this.d0 = context;
        this.V = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.d0;
        Object obj4 = this.c0;
        Object obj5 = this.b0;
        Object obj6 = this.a0;
        Object obj7 = this.Z;
        Object obj8 = this.Y;
        Object obj9 = this.X;
        Object obj10 = this.W;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj10;
                qz6 qz6Var2 = (qz6) obj9;
                AppActivity appActivity = (AppActivity) obj6;
                oy4 oy4Var = (oy4) obj5;
                oy4 oy4Var2 = (oy4) obj4;
                qz6 qz6Var3 = (qz6) obj8;
                qz6 qz6Var4 = (qz6) obj7;
                Context context = (Context) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = AppActivity.z0;
                if (!ra3Var.R(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    qd7.a(((Number) qz6Var.getValue()).intValue(), ((Number) qz6Var2.getValue()).intValue(), appActivity.getWindow(), false, false, i29.c(-796883035, new kn(oy4Var, oy4Var2, qz6Var3, qz6Var4, appActivity, context, this.V), ra3Var), ra3Var, 196608, 24);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                o9a.a((bz6) obj10, (lu4) obj9, (va4) obj8, (wf5) obj7, (ks) obj6, (v03) obj5, this.V, (ie) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ jn(bz6 bz6Var, lu4 lu4Var, va4 va4Var, wf5 wf5Var, ks ksVar, v03 v03Var, boolean z, ie ieVar, z83 z83Var, int i) {
        this.W = bz6Var;
        this.X = lu4Var;
        this.Y = va4Var;
        this.Z = wf5Var;
        this.a0 = ksVar;
        this.b0 = v03Var;
        this.V = z;
        this.c0 = ieVar;
        this.d0 = z83Var;
    }
}
