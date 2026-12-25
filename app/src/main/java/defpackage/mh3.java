package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mh3 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    public /* synthetic */ mh3(int i, int i2) {
        this.U = i2;
        this.V = i;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        int i2 = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarD = hi0.d(ro3.i0, nt6.c(iu4Var, 1.0f));
                    i07 i07Var = jn4.a;
                    nc7.b(p6a.c(i2, ra3Var), ze9.i(r48.d(lu4VarD, ((hn4) ra3Var.j(i07Var)).a.D, sq1.Y.U), 16.0f), ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 0, true, 0, 0, hd7.a(((hn4) ra3Var.j(i07Var)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, 66305, 10485759), ra3Var, 0, 3072, 121848);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    l89.b(i2, 5.4f, ra3Var2, 48);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    l89.b(i2, 5.4f, ra3Var3, 48);
                }
                break;
            case 3:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ra3Var4.U();
                } else {
                    l89.b(i2, 3.024f, ra3Var4, 48);
                }
                break;
            default:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ra3Var5.U();
                } else {
                    lu4 lu4VarP = nt6.p(ze9.m(nt6.c(iu4Var, 1.0f), 24.0f, 22.0f, 0.0f, 14.0f, 4), 2);
                    Integer num = (Integer) xm4.d.get(Integer.valueOf(i2));
                    String strC = p6a.c(num != null ? num.intValue() : R.string.icon_picker_cat_other, ra3Var5);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC, lu4VarP, ((hn4) ra3Var5.j(i07Var2)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var5.j(i07Var2)).b.h, ra3Var5, 0, 0, 131064);
                }
                break;
        }
        return mm7Var;
    }
}
