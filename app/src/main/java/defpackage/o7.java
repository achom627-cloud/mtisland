package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o7 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ w7 W;

    public /* synthetic */ o7(w7 w7Var, qz6 qz6Var) {
        this.U = 4;
        this.W = w7Var;
        this.V = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.V;
        w7 w7Var = this.W;
        boolean z = false;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    dv6 dv6Var = ((y31) qz6Var.getValue()).a.e;
                    boolean zH = ra3Var.h(w7Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new r7(w7Var, z ? 1 : 0);
                        ra3Var.k0(objO);
                    }
                    p58.c(dv6Var, (z83) objO, ra3Var, 0);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    ev6 ev6Var = ((y31) qz6Var.getValue()).a.h;
                    boolean zH2 = ra3Var2.h(w7Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new r7(w7Var, 5);
                        ra3Var2.k0(objO2);
                    }
                    p58.d(ev6Var, false, false, (z83) objO2, ra3Var2, 0, 6);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    Object objO3 = ra3Var3.O();
                    if (objO3 == lo8Var) {
                        objO3 = ro3.i();
                        ra3Var3.k0(objO3);
                    }
                    eh6 eh6Var = (eh6) objO3;
                    int iOrdinal = ((y31) qz6Var.getValue()).a.f.ordinal();
                    boolean zH3 = ra3Var3.h(w7Var);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new r7(w7Var, 11);
                        ra3Var3.k0(objO4);
                    }
                    g58.b(eh6Var, iOrdinal, (z83) objO4, ra3Var3, 8);
                }
                break;
            case 3:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ra3Var4.U();
                } else {
                    boolean zD = ra3Var4.d(((y31) qz6Var.getValue()).a.c.ordinal()) | ra3Var4.g(((y31) qz6Var.getValue()).a.d0) | ra3Var4.g(((y31) qz6Var.getValue()).a.T);
                    Object objO5 = ra3Var4.O();
                    if (zD || objO5 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new r7(w7Var, 6)));
                        if (((y31) qz6Var.getValue()).a.c == x31.a0) {
                            pd4VarG.add(new tm7(R.string.add_slider_hide_when_media_on_screen, -1, ((y31) qz6Var.getValue()).a.T, true, true, new r7(w7Var, 7)));
                        }
                        objO5 = qz8.f(pd4VarG);
                        ra3Var4.k0(objO5);
                    }
                    List list = (List) objO5;
                    boolean zH4 = ra3Var4.h(w7Var);
                    Object objO6 = ra3Var4.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new k7(w7Var, 10);
                        ra3Var4.k0(objO6);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO6, list, ra3Var4, 0);
                }
                break;
            default:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ra3Var5.U();
                } else {
                    boolean zD2 = ra3Var5.d(((y31) qz6Var.getValue()).a.c.ordinal()) | ra3Var5.g(((y31) qz6Var.getValue()).a.d0) | ra3Var5.g(((y31) qz6Var.getValue()).a.T);
                    Object objO7 = ra3Var5.O();
                    if (zD2 || objO7 == lo8Var) {
                        pd4 pd4VarG2 = qz8.g();
                        pd4VarG2.add(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new r7(w7Var, 23)));
                        if (((y31) qz6Var.getValue()).a.c == x31.a0) {
                            pd4VarG2.add(new tm7(R.string.add_slider_hide_when_media_on_screen, -1, ((y31) qz6Var.getValue()).a.T, true, true, new r7(w7Var, 24)));
                        }
                        objO7 = qz8.f(pd4VarG2);
                        ra3Var5.k0(objO7);
                    }
                    List list2 = (List) objO7;
                    wm8.a(w7Var, ra3Var5, 8);
                    boolean zH5 = ra3Var5.h(w7Var);
                    Object objO8 = ra3Var5.O();
                    if (zH5 || objO8 == lo8Var) {
                        objO8 = new k7(w7Var, 18);
                        ra3Var5.k0(objO8);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO8, list2, ra3Var5, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ o7(qz6 qz6Var, w7 w7Var, int i) {
        this.U = i;
        this.V = qz6Var;
        this.W = w7Var;
    }
}
