package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jl2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ y31 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ q05 X;
    public final /* synthetic */ sl2 Y;

    public /* synthetic */ jl2(y31 y31Var, Context context, q05 q05Var, sl2 sl2Var, int i) {
        this.U = i;
        this.V = y31Var;
        this.W = context;
        this.X = q05Var;
        this.Y = sl2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        sl2 sl2Var = this.Y;
        q05 q05Var = this.X;
        Context context = this.W;
        y31 y31Var = this.V;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                lg9.e(context, q05Var, sl2Var, y31Var, zBooleanValue);
                break;
            default:
                lg9.e(context, q05Var, sl2Var, y31Var, zBooleanValue);
                break;
        }
        return mm7Var;
    }
}
