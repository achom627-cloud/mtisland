package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oi extends r51 {
    public final /* synthetic */ int V;
    public final /* synthetic */ ViewGroup W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oi(ViewGroup viewGroup, int i) {
        super(1);
        this.V = i;
        this.W = viewGroup;
    }

    @Override // defpackage.r51
    public final az7 c(az7 az7Var, List list) {
        int i = this.V;
        ViewGroup viewGroup = this.W;
        switch (i) {
            case 0:
                return ((zt7) viewGroup).m(az7Var);
            default:
                md2 md2Var = (md2) viewGroup;
                if (md2Var.j0) {
                    return az7Var;
                }
                View childAt = md2Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, md2Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, md2Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? az7Var : az7Var.a.r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // defpackage.r51
    public final e26 d(hy7 hy7Var, e26 e26Var) {
        int i = this.V;
        ViewGroup viewGroup = this.W;
        switch (i) {
            case 0:
                bw3 bw3Var = (bw3) ((zt7) viewGroup).w0.z0.d;
                if (!bw3Var.W0.h0) {
                    return e26Var;
                }
                long jE = h6a.e(bw3Var.T(0L));
                int i2 = (int) (jE >> 32);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = (int) (jE & 4294967295L);
                if (i3 < 0) {
                    i3 = 0;
                }
                long jS = g8a.d(bw3Var).S();
                int i4 = (int) (jS >> 32);
                int i5 = (int) (jS & 4294967295L);
                long j = bw3Var.W;
                long jE2 = h6a.e(bw3Var.T((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i6 = i4 - ((int) (jE2 >> 32));
                if (i6 < 0) {
                    i6 = 0;
                }
                int i7 = i5 - ((int) (jE2 & 4294967295L));
                int i8 = i7 >= 0 ? i7 : 0;
                return (i2 == 0 && i3 == 0 && i6 == 0 && i8 == 0) ? e26Var : new e26(19, ri.l((ow3) e26Var.V, i2, i3, i6, i8), ri.l((ow3) e26Var.W, i2, i3, i6, i8));
            default:
                md2 md2Var = (md2) viewGroup;
                if (md2Var.j0) {
                    return e26Var;
                }
                View childAt = md2Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, md2Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, md2Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return e26Var;
                }
                ow3 ow3VarA = ow3.a(iMax, iMax2, iMax3, iMax4);
                int i9 = ow3VarA.a;
                ow3 ow3Var = (ow3) e26Var.V;
                int i10 = ow3VarA.b;
                int i11 = ow3VarA.c;
                int i12 = ow3VarA.d;
                return new e26(19, az7.a(ow3Var, i9, i10, i11, i12), az7.a((ow3) e26Var.W, i9, i10, i11, i12));
        }
    }
}
