package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j64 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;

    public /* synthetic */ j64(int i, List list) {
        this.U = i;
        this.V = list;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[LOOP:0: B:19:0x0053->B:30:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd A[LOOP:2: B:36:0x008e->B:47:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        Object next;
        String str;
        ch5 ch5Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        n93 n93Var = (n93) list.get(i2);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk1.h.getClass();
                        gg1 gg1Var = m7a.X;
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(gg1Var);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        n93Var.k(ra3Var, 0);
                        ra3Var.p(true);
                    }
                } else {
                    ra3Var.U();
                }
                return mm7.a;
            default:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                if (list.size() == 1) {
                    String str5 = (String) df1.d0(list);
                    int iE = r27.E(charSequence, str5, iIntValue2, false, 4);
                    if (iE < 0) {
                        ch5Var = null;
                    } else {
                        ch5Var = new ch5(Integer.valueOf(iE), str5);
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    ox3 ox3Var = new ox3(iIntValue2, charSequence.length(), 1);
                    boolean z = charSequence instanceof String;
                    int i3 = ox3Var.W;
                    int i4 = ox3Var.V;
                    if (z) {
                        if ((i3 <= 0 || iIntValue2 > i4) && (i3 >= 0 || i4 > iIntValue2)) {
                            ch5Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        ch5Var = new ch5(Integer.valueOf(iIntValue2), str3);
                                    } else if (iIntValue2 != i4) {
                                        iIntValue2 += i3;
                                    } else {
                                        ch5Var = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence, iIntValue2, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    ch5Var = new ch5(Integer.valueOf(iIntValue2), str3);
                                } else if (iIntValue2 != i4) {
                                    iIntValue2 += i3;
                                } else {
                                    ch5Var = null;
                                }
                            }
                        }
                    } else if ((i3 <= 0 || iIntValue2 > i4) && (i3 >= 0 || i4 > iIntValue2)) {
                        ch5Var = null;
                    } else {
                        int i5 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    ch5Var = new ch5(Integer.valueOf(i5), str);
                                } else if (i5 != i4) {
                                    i5 += i3;
                                } else {
                                    ch5Var = null;
                                }
                            } while (!r27.N(str2, 0, charSequence, i5, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                ch5Var = new ch5(Integer.valueOf(i5), str);
                            } else if (i5 != i4) {
                                i5 += i3;
                            } else {
                                ch5Var = null;
                            }
                        }
                    }
                }
                if (ch5Var != null) {
                    return new ch5(ch5Var.U, Integer.valueOf(((String) ch5Var.V).length()));
                }
                return null;
        }
    }
}
