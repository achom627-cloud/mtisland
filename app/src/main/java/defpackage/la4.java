package defpackage;

import android.content.Context;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la4 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ la4(ka4 ka4Var, ArrayList arrayList, boolean z, long j, n84 n84Var) {
        this.X = ka4Var;
        this.Y = arrayList;
        this.V = z;
        this.W = j;
        this.Z = n84Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                sl5 sl5Var = (sl5) obj;
                ma4 ma4Var = new ma4((ArrayList) obj3, this.V, this.W, (n84) obj2);
                sl5Var.U = true;
                ma4Var.n(sl5Var);
                sl5Var.U = false;
                ((ka4) obj4).a.u.getValue();
                break;
            default:
                Boolean boolValueOf = Boolean.valueOf(this.V);
                ad7 ad7Var = new ad7(this.W);
                qj1 qj1Var = di9.b;
                qj1Var.o((Context) obj4, (ResolveInfo) obj3, boolValueOf, (String) obj2, ad7Var);
                ((ca7) obj).close();
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ la4(Context context, ResolveInfo resolveInfo, boolean z, String str, long j) {
        this.X = context;
        this.Y = resolveInfo;
        this.V = z;
        this.Z = str;
        this.W = j;
    }
}
