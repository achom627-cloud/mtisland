package defpackage;

import android.os.Build;
import android.os.Bundle;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ i4(oy4 oy4Var, oy4 oy4Var2, x6 x6Var, oy4 oy4Var3, oy4 oy4Var4) {
        this.U = 9;
        this.Z = oy4Var;
        this.V = oy4Var2;
        this.W = x6Var;
        this.X = oy4Var3;
        this.Y = oy4Var4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        final int i;
        float f;
        List listSubList;
        int i2 = this.U;
        final int i3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        mm7 mm7Var = mm7.a;
        final int i4 = 1;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.W;
        Object obj6 = this.V;
        switch (i2) {
            case 0:
                c4 c4Var = (c4) obj6;
                c4Var.a = ((ti1) obj5).c((String) obj4, (lz9) obj3, new tq1(i4, (oy4) obj2));
                return new j4(0, c4Var);
            case 1:
                final qz6 qz6Var = (qz6) obj6;
                final e6 e6Var = (e6) obj5;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                final int i5 = 0;
                j94.g(j94Var, null, new ij1(-1797514063, true, new o93() { // from class: w5
                    @Override // defpackage.o93
                    public final Object h(Object obj7, Object obj8, Object obj9) {
                        int i6 = i5;
                        mm7 mm7Var2 = mm7.a;
                        lo8 lo8Var = wk1.a;
                        e6 e6Var2 = e6Var;
                        qz6 qz6Var2 = qz6Var;
                        switch (i6) {
                            case 0:
                                ra3 ra3Var = (ra3) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    k21 k21Var = ((y31) qz6Var2.getValue()).a;
                                    boolean zH = ra3Var.h(e6Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new x5(e6Var2, 1);
                                        ra3Var.k0(objO);
                                    }
                                    g77 g77Var = k21.h1;
                                    e5a.a(iu4.b, k21Var, (z83) objO, ra3Var, 70);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    int i7 = ((y31) qz6Var2.getValue()).a.j0;
                                    boolean zH2 = ra3Var2.h(e6Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new x5(e6Var2, 5);
                                        ra3Var2.k0(objO2);
                                    }
                                    zw3.a(i7, (z83) objO2, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj8;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    boolean zG = ra3Var3.g(((y31) qz6Var2.getValue()).a.F);
                                    Object objO3 = ra3Var3.O();
                                    if (zG || objO3 == lo8Var) {
                                        pd4 pd4VarG = qz8.g();
                                        pd4VarG.add(new tm7(R.string.add_barcode_flip_barcode, -1, ((y31) qz6Var2.getValue()).a.F, false, true, new x5(e6Var2, 2)));
                                        objO3 = qz8.f(pd4VarG);
                                        ra3Var3.k0(objO3);
                                    }
                                    List list = (List) objO3;
                                    boolean zH3 = ra3Var3.h(e6Var2);
                                    Object objO4 = ra3Var3.O();
                                    if (zH3 || objO4 == lo8Var) {
                                        objO4 = new t5(e6Var2, 4);
                                        ra3Var3.k0(objO4);
                                    }
                                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO4, list, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var2;
                    }
                }), 3);
                j94.g(j94Var, null, new ij1(-1560552920, true, new v21(qz6Var, (cl4) obj4, e6Var, i4)), 3);
                j94.g(j94Var, null, new ij1(-1528993303, true, new o93() { // from class: w5
                    @Override // defpackage.o93
                    public final Object h(Object obj7, Object obj8, Object obj9) {
                        int i6 = i4;
                        mm7 mm7Var2 = mm7.a;
                        lo8 lo8Var = wk1.a;
                        e6 e6Var2 = e6Var;
                        qz6 qz6Var2 = qz6Var;
                        switch (i6) {
                            case 0:
                                ra3 ra3Var = (ra3) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    k21 k21Var = ((y31) qz6Var2.getValue()).a;
                                    boolean zH = ra3Var.h(e6Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new x5(e6Var2, 1);
                                        ra3Var.k0(objO);
                                    }
                                    g77 g77Var = k21.h1;
                                    e5a.a(iu4.b, k21Var, (z83) objO, ra3Var, 70);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    int i7 = ((y31) qz6Var2.getValue()).a.j0;
                                    boolean zH2 = ra3Var2.h(e6Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new x5(e6Var2, 5);
                                        ra3Var2.k0(objO2);
                                    }
                                    zw3.a(i7, (z83) objO2, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj8;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    boolean zG = ra3Var3.g(((y31) qz6Var2.getValue()).a.F);
                                    Object objO3 = ra3Var3.O();
                                    if (zG || objO3 == lo8Var) {
                                        pd4 pd4VarG = qz8.g();
                                        pd4VarG.add(new tm7(R.string.add_barcode_flip_barcode, -1, ((y31) qz6Var2.getValue()).a.F, false, true, new x5(e6Var2, 2)));
                                        objO3 = qz8.f(pd4VarG);
                                        ra3Var3.k0(objO3);
                                    }
                                    List list = (List) objO3;
                                    boolean zH3 = ra3Var3.h(e6Var2);
                                    Object objO4 = ra3Var3.O();
                                    if (zH3 || objO4 == lo8Var) {
                                        objO4 = new t5(e6Var2, 4);
                                        ra3Var3.k0(objO4);
                                    }
                                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO4, list, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var2;
                    }
                }), 3);
                j94.g(j94Var, null, new ij1(-1497433686, true, new e01((qz6) obj3, qz6Var, (pg1) obj2, e6Var)), 3);
                j94.g(j94Var, null, new ij1(-1465874069, true, new o93() { // from class: w5
                    @Override // defpackage.o93
                    public final Object h(Object obj7, Object obj8, Object obj9) {
                        int i6 = i3;
                        mm7 mm7Var2 = mm7.a;
                        lo8 lo8Var = wk1.a;
                        e6 e6Var2 = e6Var;
                        qz6 qz6Var2 = qz6Var;
                        switch (i6) {
                            case 0:
                                ra3 ra3Var = (ra3) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    k21 k21Var = ((y31) qz6Var2.getValue()).a;
                                    boolean zH = ra3Var.h(e6Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new x5(e6Var2, 1);
                                        ra3Var.k0(objO);
                                    }
                                    g77 g77Var = k21.h1;
                                    e5a.a(iu4.b, k21Var, (z83) objO, ra3Var, 70);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    int i7 = ((y31) qz6Var2.getValue()).a.j0;
                                    boolean zH2 = ra3Var2.h(e6Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new x5(e6Var2, 5);
                                        ra3Var2.k0(objO2);
                                    }
                                    zw3.a(i7, (z83) objO2, ra3Var2, 0);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj8;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    boolean zG = ra3Var3.g(((y31) qz6Var2.getValue()).a.F);
                                    Object objO3 = ra3Var3.O();
                                    if (zG || objO3 == lo8Var) {
                                        pd4 pd4VarG = qz8.g();
                                        pd4VarG.add(new tm7(R.string.add_barcode_flip_barcode, -1, ((y31) qz6Var2.getValue()).a.F, false, true, new x5(e6Var2, 2)));
                                        objO3 = qz8.f(pd4VarG);
                                        ra3Var3.k0(objO3);
                                    }
                                    List list = (List) objO3;
                                    boolean zH3 = ra3Var3.h(e6Var2);
                                    Object objO4 = ra3Var3.O();
                                    if (zH3 || objO4 == lo8Var) {
                                        objO4 = new t5(e6Var2, 4);
                                        ra3Var3.k0(objO4);
                                    }
                                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO4, list, ra3Var3, 0);
                                }
                                break;
                        }
                        return mm7Var2;
                    }
                }), 3);
                return mm7Var;
            case 2:
                final qz6 qz6Var2 = (qz6) obj6;
                final j7 j7Var = (j7) obj5;
                qz6 qz6Var3 = (qz6) obj3;
                pg1 pg1Var = (pg1) obj2;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                final int i6 = 0;
                j94.g(j94Var2, null, new ij1(-308224201, true, new o93() { // from class: e7
                    @Override // defpackage.o93
                    public final Object h(Object obj7, Object obj8, Object obj9) {
                        int i7 = i6;
                        mm7 mm7Var2 = mm7.a;
                        lo8 lo8Var = wk1.a;
                        j7 j7Var2 = j7Var;
                        qz6 qz6Var4 = qz6Var2;
                        switch (i7) {
                            case 0:
                                ra3 ra3Var = (ra3) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    er3 er3Var = ((y31) qz6Var4.getValue()).a.q;
                                    boolean zH = ra3Var.h(j7Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new f7(j7Var2, 4);
                                        ra3Var.k0(objO);
                                    }
                                    z83 z83Var = (z83) objO;
                                    boolean zH2 = ra3Var.h(j7Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new f7(j7Var2, 5);
                                        ra3Var.k0(objO2);
                                    }
                                    a3a.a(R.string.add_shortcut_icon_shape, er3Var, er3.W, z83Var, (z83) objO2, false, ra3Var, 3078, 64);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    y31 y31Var = (y31) qz6Var4.getValue();
                                    boolean zH3 = ra3Var2.h(j7Var2);
                                    Object objO3 = ra3Var2.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new f7(j7Var2, 2);
                                        ra3Var2.k0(objO3);
                                    }
                                    z83 z83Var2 = (z83) objO3;
                                    boolean zH4 = ra3Var2.h(j7Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new b7(j7Var2, 9);
                                        ra3Var2.k0(objO4);
                                    }
                                    s3a.a(y31Var, z83Var2, (x83) objO4, ra3Var2, (y31.c << 3) | 6);
                                }
                                break;
                            case 2:
                                ra3 ra3Var3 = (ra3) obj8;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    Object objO5 = ra3Var3.O();
                                    if (objO5 == lo8Var) {
                                        objO5 = ro3.g(false);
                                        ra3Var3.k0(objO5);
                                    }
                                    eh6 eh6Var = (eh6) objO5;
                                    int iOrdinal = ((y31) qz6Var4.getValue()).a.d1.ordinal();
                                    boolean zH5 = ra3Var3.h(j7Var2);
                                    Object objO6 = ra3Var3.O();
                                    if (zH5 || objO6 == lo8Var) {
                                        objO6 = new f7(j7Var2, 3);
                                        ra3Var3.k0(objO6);
                                    }
                                    g58.b(eh6Var, iOrdinal, (z83) objO6, ra3Var3, 8);
                                }
                                break;
                            default:
                                ra3 ra3Var4 = (ra3) obj8;
                                int iIntValue4 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                    ra3Var4.U();
                                } else {
                                    boolean zG = ra3Var4.g(((y31) qz6Var4.getValue()).a.d0) | ra3Var4.g(((y31) qz6Var4.getValue()).a.t);
                                    Object objO7 = ra3Var4.O();
                                    if (zG || objO7 == lo8Var) {
                                        pd4 pd4VarG = qz8.g();
                                        pd4VarG.add(new tm7(R.string.add_shortcut_vibration, -1, ((y31) qz6Var4.getValue()).a.d0, true, true, new f7(j7Var2, 6)));
                                        pd4VarG.add(new tm7(R.string.add_shortcut_collapse_on_click, -1, ((y31) qz6Var4.getValue()).a.t, true, true, new f7(j7Var2, 7)));
                                        objO7 = qz8.f(pd4VarG);
                                        ra3Var4.k0(objO7);
                                    }
                                    List list = (List) objO7;
                                    boolean zH6 = ra3Var4.h(j7Var2);
                                    Object objO8 = ra3Var4.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new b7(j7Var2, 12);
                                        ra3Var4.k0(objO8);
                                    }
                                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO8, list, ra3Var4, 0);
                                }
                                break;
                        }
                        return mm7Var2;
                    }
                }), 3);
                j94.g(j94Var2, null, new ij1(-561826386, true, new v21(qz6Var2, (dt7) obj4, j7Var, i3)), 3);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 33) {
                    j94.g(j94Var2, null, new ij1(-1644645678, true, new o93() { // from class: e7
                        @Override // defpackage.o93
                        public final Object h(Object obj7, Object obj8, Object obj9) {
                            int i8 = i4;
                            mm7 mm7Var2 = mm7.a;
                            lo8 lo8Var = wk1.a;
                            j7 j7Var2 = j7Var;
                            qz6 qz6Var4 = qz6Var2;
                            switch (i8) {
                                case 0:
                                    ra3 ra3Var = (ra3) obj8;
                                    int iIntValue = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        ra3Var.U();
                                    } else {
                                        er3 er3Var = ((y31) qz6Var4.getValue()).a.q;
                                        boolean zH = ra3Var.h(j7Var2);
                                        Object objO = ra3Var.O();
                                        if (zH || objO == lo8Var) {
                                            objO = new f7(j7Var2, 4);
                                            ra3Var.k0(objO);
                                        }
                                        z83 z83Var = (z83) objO;
                                        boolean zH2 = ra3Var.h(j7Var2);
                                        Object objO2 = ra3Var.O();
                                        if (zH2 || objO2 == lo8Var) {
                                            objO2 = new f7(j7Var2, 5);
                                            ra3Var.k0(objO2);
                                        }
                                        a3a.a(R.string.add_shortcut_icon_shape, er3Var, er3.W, z83Var, (z83) objO2, false, ra3Var, 3078, 64);
                                    }
                                    break;
                                case 1:
                                    ra3 ra3Var2 = (ra3) obj8;
                                    int iIntValue2 = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        ra3Var2.U();
                                    } else {
                                        y31 y31Var = (y31) qz6Var4.getValue();
                                        boolean zH3 = ra3Var2.h(j7Var2);
                                        Object objO3 = ra3Var2.O();
                                        if (zH3 || objO3 == lo8Var) {
                                            objO3 = new f7(j7Var2, 2);
                                            ra3Var2.k0(objO3);
                                        }
                                        z83 z83Var2 = (z83) objO3;
                                        boolean zH4 = ra3Var2.h(j7Var2);
                                        Object objO4 = ra3Var2.O();
                                        if (zH4 || objO4 == lo8Var) {
                                            objO4 = new b7(j7Var2, 9);
                                            ra3Var2.k0(objO4);
                                        }
                                        s3a.a(y31Var, z83Var2, (x83) objO4, ra3Var2, (y31.c << 3) | 6);
                                    }
                                    break;
                                case 2:
                                    ra3 ra3Var3 = (ra3) obj8;
                                    int iIntValue3 = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        ra3Var3.U();
                                    } else {
                                        Object objO5 = ra3Var3.O();
                                        if (objO5 == lo8Var) {
                                            objO5 = ro3.g(false);
                                            ra3Var3.k0(objO5);
                                        }
                                        eh6 eh6Var = (eh6) objO5;
                                        int iOrdinal = ((y31) qz6Var4.getValue()).a.d1.ordinal();
                                        boolean zH5 = ra3Var3.h(j7Var2);
                                        Object objO6 = ra3Var3.O();
                                        if (zH5 || objO6 == lo8Var) {
                                            objO6 = new f7(j7Var2, 3);
                                            ra3Var3.k0(objO6);
                                        }
                                        g58.b(eh6Var, iOrdinal, (z83) objO6, ra3Var3, 8);
                                    }
                                    break;
                                default:
                                    ra3 ra3Var4 = (ra3) obj8;
                                    int iIntValue4 = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        ra3Var4.U();
                                    } else {
                                        boolean zG = ra3Var4.g(((y31) qz6Var4.getValue()).a.d0) | ra3Var4.g(((y31) qz6Var4.getValue()).a.t);
                                        Object objO7 = ra3Var4.O();
                                        if (zG || objO7 == lo8Var) {
                                            pd4 pd4VarG = qz8.g();
                                            pd4VarG.add(new tm7(R.string.add_shortcut_vibration, -1, ((y31) qz6Var4.getValue()).a.d0, true, true, new f7(j7Var2, 6)));
                                            pd4VarG.add(new tm7(R.string.add_shortcut_collapse_on_click, -1, ((y31) qz6Var4.getValue()).a.t, true, true, new f7(j7Var2, 7)));
                                            objO7 = qz8.f(pd4VarG);
                                            ra3Var4.k0(objO7);
                                        }
                                        List list = (List) objO7;
                                        boolean zH6 = ra3Var4.h(j7Var2);
                                        Object objO8 = ra3Var4.O();
                                        if (zH6 || objO8 == lo8Var) {
                                            objO8 = new b7(j7Var2, 12);
                                            ra3Var4.k0(objO8);
                                        }
                                        k58.e(R.string.add_slider_vibration_behaviour, (x83) objO8, list, ra3Var4, 0);
                                    }
                                    break;
                            }
                            return mm7Var2;
                        }
                    }), 3);
                }
                q6a.c(j94Var2, ((y31) qz6Var2.getValue()).a.o == jr3.V, x79.f(iu4.b, 22.0f, 0.0f, 0.0f, 14), new ij1(269184603, true, new vq3(qz6Var3, qz6Var2, pg1Var, j7Var, 2)));
                if (i7 >= 33) {
                    ij1 ij1Var = new ij1(-667644279, true, new o93() { // from class: e7
                        @Override // defpackage.o93
                        public final Object h(Object obj7, Object obj8, Object obj9) {
                            int i8 = i3;
                            mm7 mm7Var2 = mm7.a;
                            lo8 lo8Var = wk1.a;
                            j7 j7Var2 = j7Var;
                            qz6 qz6Var4 = qz6Var2;
                            switch (i8) {
                                case 0:
                                    ra3 ra3Var = (ra3) obj8;
                                    int iIntValue = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        ra3Var.U();
                                    } else {
                                        er3 er3Var = ((y31) qz6Var4.getValue()).a.q;
                                        boolean zH = ra3Var.h(j7Var2);
                                        Object objO = ra3Var.O();
                                        if (zH || objO == lo8Var) {
                                            objO = new f7(j7Var2, 4);
                                            ra3Var.k0(objO);
                                        }
                                        z83 z83Var = (z83) objO;
                                        boolean zH2 = ra3Var.h(j7Var2);
                                        Object objO2 = ra3Var.O();
                                        if (zH2 || objO2 == lo8Var) {
                                            objO2 = new f7(j7Var2, 5);
                                            ra3Var.k0(objO2);
                                        }
                                        a3a.a(R.string.add_shortcut_icon_shape, er3Var, er3.W, z83Var, (z83) objO2, false, ra3Var, 3078, 64);
                                    }
                                    break;
                                case 1:
                                    ra3 ra3Var2 = (ra3) obj8;
                                    int iIntValue2 = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        ra3Var2.U();
                                    } else {
                                        y31 y31Var = (y31) qz6Var4.getValue();
                                        boolean zH3 = ra3Var2.h(j7Var2);
                                        Object objO3 = ra3Var2.O();
                                        if (zH3 || objO3 == lo8Var) {
                                            objO3 = new f7(j7Var2, 2);
                                            ra3Var2.k0(objO3);
                                        }
                                        z83 z83Var2 = (z83) objO3;
                                        boolean zH4 = ra3Var2.h(j7Var2);
                                        Object objO4 = ra3Var2.O();
                                        if (zH4 || objO4 == lo8Var) {
                                            objO4 = new b7(j7Var2, 9);
                                            ra3Var2.k0(objO4);
                                        }
                                        s3a.a(y31Var, z83Var2, (x83) objO4, ra3Var2, (y31.c << 3) | 6);
                                    }
                                    break;
                                case 2:
                                    ra3 ra3Var3 = (ra3) obj8;
                                    int iIntValue3 = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        ra3Var3.U();
                                    } else {
                                        Object objO5 = ra3Var3.O();
                                        if (objO5 == lo8Var) {
                                            objO5 = ro3.g(false);
                                            ra3Var3.k0(objO5);
                                        }
                                        eh6 eh6Var = (eh6) objO5;
                                        int iOrdinal = ((y31) qz6Var4.getValue()).a.d1.ordinal();
                                        boolean zH5 = ra3Var3.h(j7Var2);
                                        Object objO6 = ra3Var3.O();
                                        if (zH5 || objO6 == lo8Var) {
                                            objO6 = new f7(j7Var2, 3);
                                            ra3Var3.k0(objO6);
                                        }
                                        g58.b(eh6Var, iOrdinal, (z83) objO6, ra3Var3, 8);
                                    }
                                    break;
                                default:
                                    ra3 ra3Var4 = (ra3) obj8;
                                    int iIntValue4 = ((Integer) obj9).intValue();
                                    ((q74) obj7).getClass();
                                    if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                        ra3Var4.U();
                                    } else {
                                        boolean zG = ra3Var4.g(((y31) qz6Var4.getValue()).a.d0) | ra3Var4.g(((y31) qz6Var4.getValue()).a.t);
                                        Object objO7 = ra3Var4.O();
                                        if (zG || objO7 == lo8Var) {
                                            pd4 pd4VarG = qz8.g();
                                            pd4VarG.add(new tm7(R.string.add_shortcut_vibration, -1, ((y31) qz6Var4.getValue()).a.d0, true, true, new f7(j7Var2, 6)));
                                            pd4VarG.add(new tm7(R.string.add_shortcut_collapse_on_click, -1, ((y31) qz6Var4.getValue()).a.t, true, true, new f7(j7Var2, 7)));
                                            objO7 = qz8.f(pd4VarG);
                                            ra3Var4.k0(objO7);
                                        }
                                        List list = (List) objO7;
                                        boolean zH6 = ra3Var4.h(j7Var2);
                                        Object objO8 = ra3Var4.O();
                                        if (zH6 || objO8 == lo8Var) {
                                            objO8 = new b7(j7Var2, 12);
                                            ra3Var4.k0(objO8);
                                        }
                                        k58.e(R.string.add_slider_vibration_behaviour, (x83) objO8, list, ra3Var4, 0);
                                    }
                                    break;
                            }
                            return mm7Var2;
                        }
                    });
                    i = 3;
                    j94.g(j94Var2, null, ij1Var, 3);
                } else {
                    i = 3;
                }
                j94.g(j94Var2, null, new ij1(1895658607, true, new o93() { // from class: e7
                    @Override // defpackage.o93
                    public final Object h(Object obj7, Object obj8, Object obj9) {
                        int i8 = i;
                        mm7 mm7Var2 = mm7.a;
                        lo8 lo8Var = wk1.a;
                        j7 j7Var2 = j7Var;
                        qz6 qz6Var4 = qz6Var2;
                        switch (i8) {
                            case 0:
                                ra3 ra3Var = (ra3) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    er3 er3Var = ((y31) qz6Var4.getValue()).a.q;
                                    boolean zH = ra3Var.h(j7Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new f7(j7Var2, 4);
                                        ra3Var.k0(objO);
                                    }
                                    z83 z83Var = (z83) objO;
                                    boolean zH2 = ra3Var.h(j7Var2);
                                    Object objO2 = ra3Var.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new f7(j7Var2, 5);
                                        ra3Var.k0(objO2);
                                    }
                                    a3a.a(R.string.add_shortcut_icon_shape, er3Var, er3.W, z83Var, (z83) objO2, false, ra3Var, 3078, 64);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    y31 y31Var = (y31) qz6Var4.getValue();
                                    boolean zH3 = ra3Var2.h(j7Var2);
                                    Object objO3 = ra3Var2.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new f7(j7Var2, 2);
                                        ra3Var2.k0(objO3);
                                    }
                                    z83 z83Var2 = (z83) objO3;
                                    boolean zH4 = ra3Var2.h(j7Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new b7(j7Var2, 9);
                                        ra3Var2.k0(objO4);
                                    }
                                    s3a.a(y31Var, z83Var2, (x83) objO4, ra3Var2, (y31.c << 3) | 6);
                                }
                                break;
                            case 2:
                                ra3 ra3Var3 = (ra3) obj8;
                                int iIntValue3 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    Object objO5 = ra3Var3.O();
                                    if (objO5 == lo8Var) {
                                        objO5 = ro3.g(false);
                                        ra3Var3.k0(objO5);
                                    }
                                    eh6 eh6Var = (eh6) objO5;
                                    int iOrdinal = ((y31) qz6Var4.getValue()).a.d1.ordinal();
                                    boolean zH5 = ra3Var3.h(j7Var2);
                                    Object objO6 = ra3Var3.O();
                                    if (zH5 || objO6 == lo8Var) {
                                        objO6 = new f7(j7Var2, 3);
                                        ra3Var3.k0(objO6);
                                    }
                                    g58.b(eh6Var, iOrdinal, (z83) objO6, ra3Var3, 8);
                                }
                                break;
                            default:
                                ra3 ra3Var4 = (ra3) obj8;
                                int iIntValue4 = ((Integer) obj9).intValue();
                                ((q74) obj7).getClass();
                                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                    ra3Var4.U();
                                } else {
                                    boolean zG = ra3Var4.g(((y31) qz6Var4.getValue()).a.d0) | ra3Var4.g(((y31) qz6Var4.getValue()).a.t);
                                    Object objO7 = ra3Var4.O();
                                    if (zG || objO7 == lo8Var) {
                                        pd4 pd4VarG = qz8.g();
                                        pd4VarG.add(new tm7(R.string.add_shortcut_vibration, -1, ((y31) qz6Var4.getValue()).a.d0, true, true, new f7(j7Var2, 6)));
                                        pd4VarG.add(new tm7(R.string.add_shortcut_collapse_on_click, -1, ((y31) qz6Var4.getValue()).a.t, true, true, new f7(j7Var2, 7)));
                                        objO7 = qz8.f(pd4VarG);
                                        ra3Var4.k0(objO7);
                                    }
                                    List list = (List) objO7;
                                    boolean zH6 = ra3Var4.h(j7Var2);
                                    Object objO8 = ra3Var4.O();
                                    if (zH6 || objO8 == lo8Var) {
                                        objO8 = new b7(j7Var2, 12);
                                        ra3Var4.k0(objO8);
                                    }
                                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO8, list, ra3Var4, 0);
                                }
                                break;
                        }
                        return mm7Var2;
                    }
                }), i);
                return mm7Var;
            case 3:
                jb4 jb4Var = (jb4) obj;
                cb4 cb4Var = ((jf) obj5).a;
                jb4Var.h = (ac7) obj6;
                jb4Var.i = (qt3) obj4;
                jb4Var.c = (u45) obj3;
                jb4Var.d = (z83) obj2;
                jb4Var.e = cb4Var != null ? cb4Var.j0 : null;
                jb4Var.f = cb4Var != null ? cb4Var.k0 : null;
                jb4Var.g = cb4Var != null ? (yt7) d39.b(cb4Var, ol1.t) : null;
                return mm7Var;
            case 4:
                nr5 nr5Var = (nr5) obj6;
                nr5Var.m0.addView(nr5Var, nr5Var.n0);
                nr5Var.o((x83) obj5, (pr5) obj3, (String) obj4, (d64) obj2);
                return new j4(2, nr5Var);
            case 5:
                dt7 dt7Var = (dt7) obj6;
                bp0 bp0Var = (bp0) obj5;
                oy4 oy4Var = (oy4) obj2;
                oy4 oy4Var2 = (oy4) obj3;
                Float f2 = (Float) obj;
                float fFloatValue = f2.floatValue();
                if (fFloatValue != ((cp0) ((qz6) obj4).getValue()).f && !oz3.c(fFloatValue, (Float) oy4Var.getValue())) {
                    dt7Var.d();
                }
                oy4Var.setValue(f2);
                xq7.I(bp0Var, new o(bp0Var, new ap0(bp0Var, fFloatValue, null), objArr == true ? 1 : 0, 25));
                paa.d(oy4Var2, 6);
                return mm7Var;
            case 6:
                w41 w41Var = (w41) obj6;
                String str = (String) obj4;
                fi5 fi5Var = (fi5) obj5;
                t04[] t04VarArr = (t04[]) obj3;
                gr1 gr1Var = (gr1) obj2;
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                c64 c64VarM = c64Var.m();
                float fIntBitsToFloat = Float.intBitsToFloat((int) ((c64VarM != null ? c64VarM.u(c64Var, 0L) : 0L) & 4294967295L));
                float fS = (int) (c64Var.S() & 4294967295L);
                ji5 ji5Var = w41Var.i;
                j04 j04Var = (j04) w41Var.n.put(str, new j04(fIntBitsToFloat, fS));
                if (j04Var == null) {
                    f = 0.0f;
                } else {
                    f = j04Var.a - fIntBitsToFloat;
                    if (str.equals(ji5Var.getValue()) && f != 0.0f && w41Var.q == null) {
                        w41Var.o += f;
                        w41Var.b();
                        w41Var.p = false;
                    }
                }
                if (f != 0.0f && !oz3.d(ji5Var.getValue(), str)) {
                    fi5Var.k(fi5Var.i() + f);
                    int i8 = 0;
                    t04 t04Var = t04VarArr[0];
                    if (t04Var != null) {
                        t04Var.m(null);
                    }
                    t04VarArr[0] = t7a.e(gr1Var, null, null, new al2(fi5Var, objArr2 == true ? 1 : 0, i8), 3);
                }
                return mm7Var;
            case 7:
                mv4 mv4Var = (mv4) obj6;
                j26 j26Var = (j26) obj5;
                g26 g26Var = (g26) obj4;
                wf6 wf6Var = (wf6) obj3;
                f26 f26Var = (f26) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                iv4 iv4VarG = mv4.g(mv4Var.g);
                if (iv4VarG != null) {
                    ds1 ds1Var = mv4Var.e;
                    long j = iv4VarG.b;
                    long j2 = iv4VarG.a;
                    ((qs7) ds1Var.V).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
                    ((qs7) ds1Var.W).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
                    iv4 iv4VarA = ((iv4) j26Var.U).a(iv4VarG);
                    j26Var.U = iv4VarA;
                    float fJ = wf6Var.j(wf6Var.f(iv4VarA.a));
                    g26Var.U = fJ;
                    f26Var.U = !nz8.a(fJ - fFloatValue2);
                }
                return Boolean.valueOf(iv4VarG != null);
            case 8:
                ArrayList arrayList = (ArrayList) obj5;
                h26 h26Var = (h26) obj4;
                b05 b05Var = (b05) obj3;
                Bundle bundle = (Bundle) obj2;
                uz4 uz4Var = (uz4) obj;
                uz4Var.getClass();
                ((f26) obj6).U = true;
                int iIndexOf = arrayList.indexOf(uz4Var);
                if (iIndexOf != -1) {
                    int i9 = iIndexOf + 1;
                    listSubList = arrayList.subList(h26Var.U, i9);
                    h26Var.U = i9;
                } else {
                    listSubList = kr2.U;
                }
                b05Var.a(uz4Var.V, bundle, uz4Var, listSubList);
                return mm7Var;
            case 9:
                j94 j94Var3 = (j94) obj;
                j94Var3.getClass();
                j94.g(j94Var3, null, new ij1(-1476111109, true, new z65((oy4) obj2, (oy4) obj6, (x6) obj5, (qz6) obj4, (qz6) obj3)), 3);
                return mm7Var;
            case 10:
                qz6 qz6Var4 = (qz6) obj6;
                qz6 qz6Var5 = (qz6) obj5;
                qz6 qz6Var6 = (qz6) obj4;
                dt7 dt7Var2 = (dt7) obj3;
                b47 b47Var = (b47) obj2;
                j94 j94Var4 = (j94) obj;
                j94Var4.getClass();
                j94.g(j94Var4, null, i59.a, 3);
                if (((List) qz6Var4.getValue()).isEmpty()) {
                    j94.g(j94Var4, null, new ij1(-487864691, true, new a81(qz6Var5, i4)), 3);
                } else {
                    ArrayList arrayListX = df1.x((Iterable) qz6Var4.getValue(), 3);
                    int size = arrayListX.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        Object obj7 = arrayListX.get(i10);
                        i10++;
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            qz8.q();
                            throw null;
                        }
                        j94.g(j94Var4, kq5.n("row_", i11), new ij1(-861234869, true, new ao2(i11, (List) obj7, qz6Var6, dt7Var2, b47Var)), 2);
                        i11 = i12;
                    }
                }
                return mm7Var;
            default:
                s95 s95Var = (s95) obj5;
                ac7 ac7Var = (ac7) obj4;
                hb4 hb4Var = (hb4) obj3;
                ex6 ex6Var = (ex6) obj2;
                w64 w64Var = (w64) obj;
                w64Var.a();
                float fI = ((ts1) obj6).c.i();
                if (fI != 0.0f) {
                    long j3 = ac7Var.b;
                    int i13 = ad7.c;
                    int iL = s95Var.l((int) (j3 >> 32));
                    tc7 tc7VarD = hb4Var.d();
                    x16 x16VarC = tc7VarD != null ? tc7VarD.a.c(iL) : new x16(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(w64Var.C(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f3 = fFloor / 2.0f;
                    float f4 = x16VarC.a + f3;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (w64Var.U.d() >> 32)) - f3;
                    if (f4 > fIntBitsToFloat2) {
                        f4 = fIntBitsToFloat2;
                    }
                    if (f4 >= f3) {
                        f3 = f4;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f3)) + 0.5f : (float) Math.rint(f3);
                    lj2.H0(w64Var, ex6Var, (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(x16VarC.b)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(x16VarC.d))), fFloor, fI, 432);
                }
                return mm7Var;
        }
    }

    public /* synthetic */ i4(w41 w41Var, String str, fi5 fi5Var, t04[] t04VarArr, gr1 gr1Var) {
        this.U = 6;
        this.V = w41Var;
        this.X = str;
        this.W = fi5Var;
        this.Y = t04VarArr;
        this.Z = gr1Var;
    }

    public /* synthetic */ i4(nr5 nr5Var, x83 x83Var, pr5 pr5Var, String str, d64 d64Var) {
        this.U = 4;
        this.V = nr5Var;
        this.W = x83Var;
        this.Y = pr5Var;
        this.X = str;
        this.Z = d64Var;
    }

    public /* synthetic */ i4(dt7 dt7Var, bp0 bp0Var, qz6 qz6Var, oy4 oy4Var, oy4 oy4Var2) {
        this.U = 5;
        this.V = dt7Var;
        this.W = bp0Var;
        this.X = qz6Var;
        this.Z = oy4Var;
        this.Y = oy4Var2;
    }

    public /* synthetic */ i4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
    }
}
