package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yy2 implements o93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ yy2(long j, List list, gi giVar, long j2) {
        this.V = j;
        this.X = list;
        this.Y = giVar;
        this.W = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        long j;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = true;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object[] objArr = 0;
        switch (i) {
            case 0:
                List list = (List) obj5;
                gi giVar = (gi) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((p33) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    String strK = uq1.k(p6a.c(R.string.featured_on, ra3Var), " ");
                    hd7 hd7Var = ((hn4) ra3Var.j(jn4.a)).b.l;
                    z87 z87Var = new z87(3);
                    long j2 = this.V;
                    nc7.b(strK, null, j2, null, 0L, null, null, 0L, z87Var, 0L, 0, false, 0, 0, hd7Var, ra3Var, 0, 0, 130042);
                    long j3 = j2;
                    ra3 ra3Var2 = ra3Var;
                    int i2 = 0;
                    for (Object obj6 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            qz8.q();
                            throw null;
                        }
                        ch5 ch5Var = (ch5) obj6;
                        String str = (String) ch5Var.U;
                        String str2 = (String) ch5Var.V;
                        i07 i07Var = jn4.a;
                        hd7 hd7Var2 = ((hn4) ra3Var2.j(i07Var)).b.l;
                        boolean zH = ra3Var2.h(giVar) | ra3Var2.f(str2);
                        Object objO = ra3Var2.O();
                        if (zH || objO == wk1.a) {
                            objO = new zy2((int) (objArr == true ? 1 : 0), (Object) giVar, (Object) str2);
                            ra3Var2.k0(objO);
                        }
                        int i4 = i2;
                        ra3 ra3Var3 = ra3Var2;
                        boolean z2 = z;
                        nc7.b(str, u58.b(iu4.b, false, null, null, (x83) objO, 15), this.W, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, hd7Var2, ra3Var3, 0, 0, 131064);
                        if (i4 != list.size() - 1) {
                            ra3Var3.a0(-2094175374);
                            j = j3;
                            nc7.b(" & ", null, j, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(i07Var)).b.l, ra3Var3, 6, 0, 131066);
                            ra3Var2 = ra3Var3;
                            ra3Var2.p(false);
                        } else {
                            ra3Var2 = ra3Var3;
                            j = j3;
                            ra3Var2.a0(-2094008687);
                            ra3Var2.p(false);
                        }
                        j3 = j;
                        i2 = i3;
                        z = z2;
                    }
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            default:
                gp5 gp5Var = (gp5) obj5;
                qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((bv6) obj).getClass();
                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    t59.b(i29.c(-1554212719, new i61(gp5Var, this.V, this.W, qz6Var), ra3Var4), ra3Var4, 6);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ yy2(gp5 gp5Var, long j, long j2, qz6 qz6Var) {
        this.X = gp5Var;
        this.V = j;
        this.W = j2;
        this.Y = qz6Var;
    }
}
