package defpackage;

import android.content.Context;
import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g3 extends gq4 {
    public final /* synthetic */ int l = 0;
    public final /* synthetic */ j3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(j3 j3Var, Context context, j37 j37Var, View view) {
        super(context, j37Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = j3Var;
        if ((j37Var.A.x & 32) != 32) {
            View view2 = j3Var.c0;
            this.e = view2 == null ? (View) j3Var.b0 : view2;
        }
        i36 i36Var = j3Var.q0;
        this.h = i36Var;
        eq4 eq4Var = this.i;
        if (eq4Var != null) {
            eq4Var.d(i36Var);
        }
    }

    @Override // defpackage.gq4
    public final void c() {
        int i = this.l;
        j3 j3Var = this.m;
        switch (i) {
            case 0:
                j3Var.n0 = null;
                super.c();
                break;
            default:
                wp4 wp4Var = j3Var.W;
                if (wp4Var != null) {
                    wp4Var.c(true);
                }
                j3Var.m0 = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(j3 j3Var, Context context, wp4 wp4Var, View view) {
        super(context, wp4Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = j3Var;
        this.f = 8388613;
        i36 i36Var = j3Var.q0;
        this.h = i36Var;
        eq4 eq4Var = this.i;
        if (eq4Var != null) {
            eq4Var.d(i36Var);
        }
    }
}
