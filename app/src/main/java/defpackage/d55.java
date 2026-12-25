package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d55 {
    public static final List a = qz8.l(j21.U, j21.V, j21.W, j21.Y, j21.Z);
    public static final float b;
    public static final float c;

    static {
        int i = st6.a;
        b = 56.0f;
        c = 40.0f;
    }

    public static final void a(lu4 lu4Var, int i, ArrayList arrayList, long j, long j2, s86 s86Var, x83 x83Var, ra3 ra3Var, int i2) {
        String strC;
        ra3Var.c0(1604726429);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.f(arrayList) ? 256 : 128) | (ra3Var.e(j) ? 2048 : 1024) | (ra3Var.e(j2) ? 16384 : 8192) | (ra3Var.f(s86Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(x83Var) ? 1048576 : 524288);
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            if (arrayList.isEmpty()) {
                ra3Var.a0(248850150);
                strC = p6a.c(R.string.notes_no_gesture, ra3Var);
                ra3Var.p(false);
            } else if (arrayList.size() == 1) {
                ra3Var.a0(248852456);
                strC = p6a.c(i70.f((j21) df1.F(arrayList)), ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(248857456);
                strC = p6a.c(i70.f((j21) df1.F(arrayList)), ra3Var) + "...";
                ra3Var.p(false);
            }
            int i4 = ((i3 >> 18) & 14) | ((i3 >> 6) & 7168);
            int i5 = i3 << 3;
            l57.b(x83Var, nt6.e(x79.n(lu4Var), b), false, s86Var, j, j2, 0.0f, 0.0f, null, null, i29.c(2136845746, new k61(j2, arrayList, i, strC), ra3Var), ra3Var, i4 | (57344 & i5) | (i5 & 458752), 964);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e30(lu4Var, i, arrayList, j, j2, s86Var, x83Var, i2);
        }
    }

    public static final void b(List list, z83 z83Var, ra3 ra3Var, int i) {
        z83Var.getClass();
        ra3Var.c0(-659732223);
        int i2 = (ra3Var.f(list) ? 32 : 16) | i;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            f96 f96VarA = e96.a(new ls(2.0f, true, new ev2(2)), ro3.e0, ra3Var, 6);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, iu4.b);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            if (1.0f <= 0.0d) {
                tv3.a("invalid weight; must be greater than zero");
            }
            k74 k74Var = new k74(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((xc3) obj).y == a55.WRITE) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                arrayList2.add(((xc3) obj2).b);
            }
            i07 i07Var = jn4.a;
            long j = ((hn4) ra3Var.j(i07Var)).a.j;
            long j2 = ((hn4) ra3Var.j(i07Var)).a.k;
            s86 s86VarC = t86.c(30.0f, 8.0f, 8.0f, 30.0f);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new wd2(27, z83Var);
                ra3Var.k0(objO);
            }
            a(k74Var, R.string.notes_button_text, arrayList2, j, j2, s86VarC, (x83) objO, ra3Var, 0);
            if (1.0f <= 0.0d) {
                tv3.a("invalid weight; must be greater than zero");
            }
            k74 k74Var2 = new k74(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (((xc3) obj3).y == a55.VOICE) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(ye1.r(arrayList3, 10));
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                arrayList4.add(((xc3) obj4).b);
            }
            i07 i07Var2 = jn4.a;
            long j3 = ((hn4) ra3Var.j(i07Var2)).a.a;
            long j4 = ((hn4) ra3Var.j(i07Var2)).a.b;
            s86 s86VarC2 = t86.c(8.0f, 30.0f, 30.0f, 8.0f);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new wd2(28, z83Var);
                ra3Var.k0(objO2);
            }
            a(k74Var2, R.string.notes_button_voice, arrayList4, j3, j4, s86VarC2, (x83) objO2, ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new b55(list, z83Var, i);
        }
    }

    public static final void c(a55 a55Var, List list, j21 j21Var, z83 z83Var, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        x83 x83Var3;
        int i2;
        ArrayList arrayListV;
        String strR;
        boolean z;
        Object obj;
        Object hgVar;
        Object obj2;
        int i3;
        a55 a55Var2 = a55Var;
        list.getClass();
        z83Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(1102941682);
        int i4 = i | (ra3Var.d(a55Var2.ordinal()) ? 4 : 2) | (ra3Var.f(list) ? 32 : 16) | (ra3Var.d(j21Var == null ? -1 : j21Var.ordinal()) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024) | (ra3Var.h(x83Var) ? 16384 : 8192);
        if (ra3Var.R(i4 & 1, (74899 & i4) != 74898)) {
            Object obj3 = (Context) ra3Var.j(id.b);
            boolean zBooleanValue = ((Boolean) ra3Var.j(dj6.b)).booleanValue();
            Object objO = ra3Var.O();
            Object obj4 = wk1.a;
            if (objO == obj4) {
                List<dh6> list2 = ro3.h(true).c;
                int iD = xl4.d(ye1.r(list2, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                for (dh6 dh6Var : list2) {
                    linkedHashMap.put(Integer.valueOf(dh6Var.a), dh6Var.c);
                }
                ra3Var.k0(linkedHashMap);
                objO = linkedHashMap;
            }
            Map map = (Map) objO;
            b4 b4Var = new b4(2);
            Object objO2 = ra3Var.O();
            if (objO2 == obj4) {
                objO2 = new i35(16);
                ra3Var.k0(objO2);
            }
            Object objQ = pz9.q(b4Var, (z83) objO2, ra3Var, 48);
            String strC = p6a.c(R.string.haptic_level_off, ra3Var);
            ra3Var.a0(-929931197);
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : a) {
                j21 j21Var2 = (j21) obj5;
                if (j21Var2 != j21Var && (zBooleanValue || !i70.c(j21Var2))) {
                    arrayList.add(obj5);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                Object obj6 = null;
                if (i5 >= size) {
                    break;
                }
                Object obj7 = arrayList.get(i5);
                i5++;
                j21 j21Var3 = (j21) obj7;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i3 = size;
                        break;
                    }
                    Object next = it.next();
                    i3 = size;
                    if (((xc3) next).b == j21Var3) {
                        obj6 = next;
                        break;
                    }
                    size = i3;
                }
                xc3 xc3Var = (xc3) obj6;
                if (xc3Var != null) {
                    arrayList2.add(xc3Var);
                }
                size = i3;
            }
            ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                int i7 = i6 + 1;
                xc3 xc3Var2 = (xc3) arrayList2.get(i6);
                boolean z2 = xc3Var2.a;
                ArrayList arrayList4 = arrayList3;
                j21 j21Var4 = xc3Var2.b;
                int i8 = xc3Var2.c;
                int i9 = size2;
                a55 a55Var3 = xc3Var2.y;
                boolean z3 = z2 && i8 == 24;
                if (z3) {
                    ra3Var.a0(1099560774);
                    String strC2 = p6a.c(a55Var3.W, ra3Var);
                    ra3Var.p(false);
                    z3 = z3;
                    strR = strC2;
                } else if (z2) {
                    ra3Var.a0(-273274671);
                    Integer num = (Integer) map.get(Integer.valueOf(i8));
                    if (num == null) {
                        ra3Var.a0(-273244137);
                        ra3Var.p(false);
                        z = false;
                        strR = null;
                    } else {
                        ra3Var.a0(-273244136);
                        strR = y27.r(p6a.c(num.intValue(), ra3Var), "\n", " ");
                        z = false;
                        ra3Var.p(false);
                    }
                    if (strR == null) {
                        strR = strC;
                    }
                    ra3Var.p(z);
                } else {
                    z3 = z3;
                    ra3Var.a0(1099566752);
                    ra3Var.p(false);
                    strR = strC;
                }
                boolean z4 = xc3Var2.a;
                boolean z5 = z4 && !(z3 && a55Var3 == a55Var2);
                if (z3 && a55Var3 == a55Var2) {
                    ra3Var.a0(1099578020);
                    ra3Var.p(false);
                } else if (z4) {
                    ra3Var.a0(1099579513);
                    strR = p6a.d(R.string.notes_gesture_will_replace, new Object[]{strR}, ra3Var);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1099582180);
                    ra3Var.p(false);
                }
                String str = strR;
                Integer numValueOf = Integer.valueOf(i70.b(j21Var4));
                int iF = i70.f(j21Var4);
                boolean z6 = z3 && a55Var3 == a55Var2;
                boolean zH = ((i4 & 7168) == 2048) | ra3Var.h(xc3Var2) | ((i4 & 14) == 4) | ra3Var.h(obj3) | ra3Var.h(objQ);
                Object objO3 = ra3Var.O();
                if (zH || objO3 == obj4) {
                    obj = obj3;
                    obj2 = objQ;
                    a55 a55Var4 = a55Var2;
                    hgVar = new hg(z83Var, xc3Var2, a55Var4, obj, obj2, 6);
                    a55Var2 = a55Var4;
                    ra3Var.k0(hgVar);
                } else {
                    obj = obj3;
                    hgVar = objO3;
                    obj2 = objQ;
                }
                arrayList4.add(new k04(numValueOf, null, iF, null, null, str, z5, z6, null, null, (x83) hgVar, 3189));
                obj3 = obj;
                objQ = obj2;
                arrayList3 = arrayList4;
                i6 = i7;
                size2 = i9;
            }
            ArrayList arrayList5 = arrayList3;
            boolean z7 = false;
            ra3Var.p(false);
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    xc3 xc3Var3 = (xc3) it2.next();
                    if (xc3Var3.a && xc3Var3.c == 24 && xc3Var3.y == a55Var2) {
                        z7 = true;
                        break;
                    }
                }
            }
            if (z7) {
                i2 = 48;
                arrayListV = df1.V(arrayList5, new k04(Integer.valueOf(R.drawable.ic_close_2), null, R.string.haptic_level_off, null, null, null, false, false, null, null, x83Var, 4085));
            } else {
                i2 = 48;
                arrayListV = arrayList5;
            }
            x83Var3 = x83Var2;
            s6a.b(new n04(a55Var2 == a55.VOICE ? R.string.capsule_notes_action_voice : R.string.notes_text_note, arrayListV, z7 ? qz8.k(Integer.valueOf(arrayList5.size())) : kr2.U), x83Var3, ra3Var, i2);
        } else {
            x83Var3 = x83Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new l21(a55Var2, list, j21Var, z83Var, x83Var, x83Var3, i, 1);
        }
    }
}
