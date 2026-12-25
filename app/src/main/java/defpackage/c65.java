package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c65 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ q05 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ q65 Y;
    public final /* synthetic */ r45 Z;
    public final /* synthetic */ Resources a0;

    public /* synthetic */ c65(r45 r45Var, boolean z, q05 q05Var, ih1 ih1Var, Context context, q65 q65Var, Resources resources) {
        this.U = 2;
        this.Z = r45Var;
        this.V = z;
        this.W = q05Var;
        this.X = context;
        this.Y = q65Var;
        this.a0 = resources;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                rc9.n(this.V, this.W, this.X, this.Y, this.Z, this.a0, false);
                break;
            case 1:
                rc9.n(this.V, this.W, this.X, this.Y, this.Z, this.a0, true);
                break;
            default:
                r45 r45Var = this.Z;
                rc9.n(this.V, this.W, this.X, this.Y, r45Var, this.a0, !r45Var.a());
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ c65(boolean z, q05 q05Var, ih1 ih1Var, Context context, q65 q65Var, r45 r45Var, Resources resources, int i) {
        this.U = i;
        this.V = z;
        this.W = q05Var;
        this.X = context;
        this.Y = q65Var;
        this.Z = r45Var;
        this.a0 = resources;
    }
}
