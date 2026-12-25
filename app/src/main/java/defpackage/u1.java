package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ u1(Context context, x83 x83Var, int i) {
        this.U = i;
        this.V = context;
        this.W = x83Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.W;
        Context context = this.V;
        switch (i) {
            case 0:
                i07 i07Var = xq7.a;
                context.getClass();
                if (xq7.F(context)) {
                    x83Var.c();
                }
                break;
            case 1:
                i07 i07Var2 = xq7.a;
                context.getClass();
                if (xq7.F(context)) {
                    x83Var.c();
                }
                break;
            default:
                if (aa9.d(context)) {
                    x83Var.c();
                }
                break;
        }
        return mm7Var;
    }
}
