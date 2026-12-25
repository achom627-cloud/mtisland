package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pi implements sn4 {
    public final /* synthetic */ zt7 a;
    public final /* synthetic */ u64 b;

    public pi(zt7 zt7Var, u64 u64Var) {
        this.a = zt7Var;
        this.b = u64Var;
    }

    @Override // defpackage.sn4
    public final int a(fz3 fz3Var, List list, int i) {
        zt7 zt7Var = this.a;
        ViewGroup.LayoutParams layoutParams = zt7Var.getLayoutParams();
        layoutParams.getClass();
        zt7Var.measure(ri.k(zt7Var, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return zt7Var.getMeasuredHeight();
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        zt7 zt7Var = this.a;
        ViewGroup.LayoutParams layoutParams = zt7Var.getLayoutParams();
        layoutParams.getClass();
        zt7Var.measure(iMakeMeasureSpec, ri.k(zt7Var, 0, i, layoutParams.height));
        return zt7Var.getMeasuredWidth();
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        zt7 zt7Var = this.a;
        int childCount = zt7Var.getChildCount();
        lr2 lr2Var = lr2.U;
        if (childCount == 0) {
            return vn4Var.p0(in1.j(j), in1.i(j), lr2Var, new an3(14));
        }
        if (in1.j(j) != 0) {
            zt7Var.getChildAt(0).setMinimumWidth(in1.j(j));
        }
        if (in1.i(j) != 0) {
            zt7Var.getChildAt(0).setMinimumHeight(in1.i(j));
        }
        int iJ = in1.j(j);
        int iH = in1.h(j);
        ViewGroup.LayoutParams layoutParams = zt7Var.getLayoutParams();
        layoutParams.getClass();
        int iK = ri.k(zt7Var, iJ, iH, layoutParams.width);
        int i = in1.i(j);
        int iG = in1.g(j);
        ViewGroup.LayoutParams layoutParams2 = zt7Var.getLayoutParams();
        layoutParams2.getClass();
        zt7Var.measure(iK, ri.k(zt7Var, i, iG, layoutParams2.height));
        return vn4Var.p0(zt7Var.getMeasuredWidth(), zt7Var.getMeasuredHeight(), lr2Var, new li(zt7Var, this.b, 2));
    }

    @Override // defpackage.sn4
    public final int g(fz3 fz3Var, List list, int i) {
        zt7 zt7Var = this.a;
        ViewGroup.LayoutParams layoutParams = zt7Var.getLayoutParams();
        layoutParams.getClass();
        zt7Var.measure(ri.k(zt7Var, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return zt7Var.getMeasuredHeight();
    }

    @Override // defpackage.sn4
    public final int i(fz3 fz3Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        zt7 zt7Var = this.a;
        ViewGroup.LayoutParams layoutParams = zt7Var.getLayoutParams();
        layoutParams.getClass();
        zt7Var.measure(iMakeMeasureSpec, ri.k(zt7Var, 0, i, layoutParams.height));
        return zt7Var.getMeasuredWidth();
    }
}
