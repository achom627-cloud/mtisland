package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ao2 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ int V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ cu7 Z;

    public /* synthetic */ ao2(int i, List list, qz6 qz6Var, dt7 dt7Var, b47 b47Var) {
        this.V = i;
        this.X = list;
        this.W = qz6Var;
        this.Y = dt7Var;
        this.Z = b47Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        Iterator it;
        CharSequence charSequenceSubSequence;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj4 = wk1.a;
        int i2 = 0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        qz6 qz6Var = this.W;
        Object obj7 = this.X;
        int i3 = this.V;
        switch (i) {
            case 0:
                sd6 sd6Var = (sd6) obj7;
                qz6 qz6Var2 = (qz6) obj6;
                eo2 eo2Var = (eo2) obj5;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean z = ln4.i(((float) (sd6Var.e - ((Number) qz6Var.getValue()).intValue())) / 2.0f) != ((Number) qz6Var2.getValue()).intValue();
                    lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                    float fIntValue = ((Number) qz6Var2.getValue()).intValue();
                    float f = i3;
                    boolean zH = ra3Var.h(eo2Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == obj4) {
                        objO = new xn2(eo2Var, 2);
                        ra3Var.k0(objO);
                    }
                    z83 z83Var = (z83) objO;
                    boolean zH2 = ra3Var.h(eo2Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == obj4) {
                        objO2 = new wn2(eo2Var, 3);
                        ra3Var.k0(objO2);
                    }
                    q4a.b(lu4VarP, R.string.edit_screen_x_position, R.drawable.ic_move_left, R.drawable.ic_move_right, fIntValue, 0.0f, f, R.string.edit_screen_center, z, z83Var, (x83) objO2, ra3Var, 196614, 0);
                } else {
                    ra3Var.U();
                }
                break;
            default:
                List list = (List) obj7;
                dt7 dt7Var = (dt7) obj6;
                Object obj8 = (b47) obj5;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    float f2 = i3 == 0 ? 21.0f : 16.0f;
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var, 8.0f, f2, 8.0f, 0.0f, 8);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    ra3Var2.a0(-1341925185);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        om7 om7Var = (om7) it2.next();
                        String str = om7Var.a;
                        om7 om7Var2 = (om7) qz6Var.getValue();
                        boolean zEquals = str.equals(om7Var2 != null ? om7Var2.a : null);
                        ra3 ra3Var3 = ra3Var2;
                        lu4 lu4VarE = nt6.e(g96.b(iu4Var, ((Number) wj.b(zEquals ? 1.1f : 1.0f, mn1.p, null, ra3Var3, 0, 28).getValue()).floatValue()), 124.0f);
                        String string = r27.Z(om7Var.b).toString();
                        int iD = r27.D(string, ' ', i2, 6);
                        if (iD <= 0) {
                            it = it2;
                        } else {
                            String strSubstring = string.substring(i2, iD);
                            it = it2;
                            while (true) {
                                if (i2 >= strSubstring.length()) {
                                    String strSubstring2 = string.substring(iD + 1);
                                    int length = strSubstring2.length();
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= length) {
                                            charSequenceSubSequence = "";
                                        } else if (n58.d(strSubstring2.charAt(i4))) {
                                            i4++;
                                        } else {
                                            charSequenceSubSequence = strSubstring2.subSequence(i4, strSubstring2.length());
                                        }
                                    }
                                    string = hi0.l(strSubstring, "\n\n", charSequenceSubSequence.toString());
                                } else if (!Character.isLetterOrDigit(strSubstring.charAt(i2))) {
                                    i2++;
                                }
                            }
                        }
                        om7 om7VarA = om7.a(om7Var, string, 509);
                        boolean zH3 = ra3Var3.h(dt7Var) | ra3Var3.h(obj8) | ra3Var3.h(om7Var);
                        Object objO3 = ra3Var3.O();
                        if (zH3 || objO3 == obj4) {
                            objO3 = new sm5(dt7Var, obj8, om7Var, 9);
                            ra3Var3.k0(objO3);
                        }
                        cn7.d(lu4VarE, om7VarA, zEquals, 4, (x83) objO3, ra3Var3, 3072, 0);
                        it2 = it;
                        ra3Var2 = ra3Var3;
                        i2 = 0;
                    }
                    ra3 ra3Var4 = ra3Var2;
                    ra3Var4.p(i2);
                    ra3Var4.a0(-1341881815);
                    int size = 3 - list.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        h5a.b(ra3Var4, g96.b(iu4Var, 1.0f));
                    }
                    ra3Var4.p(false);
                    ra3Var4.p(true);
                } else {
                    ra3Var2.U();
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ao2(sd6 sd6Var, qz6 qz6Var, qz6 qz6Var2, int i, eo2 eo2Var) {
        this.X = sd6Var;
        this.W = qz6Var;
        this.Y = qz6Var2;
        this.V = i;
        this.Z = eo2Var;
    }
}
