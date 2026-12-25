package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm5 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ long W;

    public /* synthetic */ xm5(int i, long j, Object obj) {
        this.U = i;
        this.V = obj;
        this.W = j;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        zg5 zg5VarB;
        zg5 zg5VarB2;
        int i = this.U;
        t70 t70Var = t70.a;
        mm7 mm7Var = mm7.a;
        long j = this.W;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                u70 u70Var = (u70) obj4;
                Bitmap bitmap = (Bitmap) obj;
                ra3 ra3Var = (ra3) obj2;
                ((Integer) obj3).intValue();
                if (bitmap != null) {
                    ra3Var.a0(612084987);
                    zg5VarB = xq7.Q(bitmap, ra3Var);
                } else {
                    ra3Var.a0(612086029);
                    zg5VarB = r89.b(R.drawable.ic_cover_preview, ra3Var, 0);
                }
                ra3Var.p(false);
                xz2 xz2Var = nt6.c;
                b30 b30Var = ro3.Z;
                u70Var.getClass();
                lu4 lu4VarA = t70Var.a(xz2Var, b30Var);
                Object objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = new p75(23);
                    ra3Var.k0(objO);
                }
                e5a.b(zg5VarB, null, j89.b(lu4VarA, (z83) objO), null, yo1.a, 0.0f, bitmap == null ? new o40(5, j) : null, ra3Var, 24632, 40);
                break;
            case 1:
                u70 u70Var2 = (u70) obj4;
                Bitmap bitmap2 = (Bitmap) obj;
                ra3 ra3Var2 = (ra3) obj2;
                ((Integer) obj3).intValue();
                if (bitmap2 != null) {
                    ra3Var2.a0(43210483);
                    zg5VarB2 = xq7.Q(bitmap2, ra3Var2);
                } else {
                    ra3Var2.a0(43211525);
                    zg5VarB2 = r89.b(R.drawable.ic_cover_preview, ra3Var2, 0);
                }
                ra3Var2.p(false);
                xz2 xz2Var2 = nt6.c;
                b30 b30Var2 = ro3.Z;
                u70Var2.getClass();
                lu4 lu4VarA2 = t70Var.a(xz2Var2, b30Var2);
                lu4VarA2.getClass();
                e5a.b(zg5VarB2, null, d79.d(j89.b(lu4VarA2, new p75(22)), new r60(5, 0.35f)), null, yo1.a, 0.0f, bitmap2 == null ? new o40(5, j) : null, ra3Var2, 24632, 40);
                break;
            default:
                qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((bv6) obj).getClass();
                if (!ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    t59.b(i29.c(-1272628683, new pd(qz6Var, j), ra3Var3), ra3Var3, 6);
                }
                break;
        }
        return mm7Var;
    }
}
