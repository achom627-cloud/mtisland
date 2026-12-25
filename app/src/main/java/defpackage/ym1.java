package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ym1 {
    public static kt3 a;

    public static final void a(final List list, final int i, float f, float f2, final ij1 ij1Var, ra3 ra3Var, final int i2) {
        final float f3;
        final float f4;
        m16 m16VarT;
        n93 n93Var;
        float f5;
        float f6;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        list.getClass();
        ra3Var.c0(-966365743);
        int i3 = 2;
        int i4 = i2 | (ra3Var.f(list) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | 1152;
        boolean z = true;
        if (ra3Var.R(i4 & 1, (i4 & 9363) != 9362)) {
            ra3Var.W();
            if ((i2 & 1) == 0 || ra3Var.A()) {
                f5 = 16.0f;
                f6 = 16.0f;
            } else {
                ra3Var.U();
                f5 = f;
                f6 = f2;
            }
            ra3Var.q();
            float f7 = 1.0f;
            iu4 iu4Var = iu4.b;
            if (i <= 1) {
                ra3Var.a0(164182540);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ij1Var.s(ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), f5, f6, f5, 0.0f, 8), it.next(), ra3Var, 384);
                }
                ra3Var.p(false);
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i5 = 0;
                final float f8 = f5;
                final float f9 = f6;
                n93Var = new n93(list, i, f8, f9, ij1Var, i2, i5) { // from class: w4
                    public final /* synthetic */ int U;
                    public final /* synthetic */ List V;
                    public final /* synthetic */ int W;
                    public final /* synthetic */ float X;
                    public final /* synthetic */ float Y;
                    public final /* synthetic */ ij1 Z;

                    {
                        this.U = i5;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i6 = this.U;
                        mm7 mm7Var = mm7.a;
                        switch (i6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(24577);
                                ym1.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ2 = hv9.j(24577);
                                ym1.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                ra3Var.a0(164494865);
                ra3Var.p(false);
                ArrayList arrayListX = df1.x(list, i);
                int size = arrayListX.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayListX.get(i6);
                    i6++;
                    List list2 = (List) obj;
                    lu4 lu4VarM = ze9.m(nt6.c(iu4Var, f7), f5, f6, f5, 0.0f, 8);
                    float f10 = f6;
                    lu4 lu4VarC = j99.c(lu4VarM);
                    ArrayList arrayList = arrayListX;
                    f96 f96VarA = e96.a(new ls(f10, z, new ev2(i3)), ro3.e0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                    qk1.h.getClass();
                    ra3Var.e0();
                    boolean z2 = ra3Var.S;
                    int i7 = size;
                    e04 e04Var = u64.M0;
                    if (z2) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, f96VarA);
                    t58.e(xj1Var3, ra3Var, qk5VarL);
                    t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD);
                    ra3Var.a0(458903916);
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        lu4 lu4VarB = g96.b(iu4Var, 1.0f);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        float f11 = f5;
                        int iHashCode2 = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL2 = ra3Var.l();
                        lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB);
                        qk1.h.getClass();
                        ra3Var.e0();
                        Iterator it3 = it2;
                        if (ra3Var.S) {
                            ra3Var.k(e04Var);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(xj1Var4, ra3Var, sn4VarD);
                        t58.e(xj1Var3, ra3Var, qk5VarL2);
                        t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode2));
                        t58.d(ra3Var);
                        t58.e(xj1Var, ra3Var, lu4VarD2);
                        ij1Var.s(nt6.c, next, ra3Var, 390);
                        ra3Var.p(true);
                        f5 = f11;
                        it2 = it3;
                    }
                    float f12 = f5;
                    ra3Var.p(false);
                    ra3Var.a0(458907986);
                    int size2 = i - list2.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        h5a.b(ra3Var, g96.b(iu4Var, 1.0f));
                    }
                    ra3Var.p(false);
                    ra3Var.p(true);
                    arrayListX = arrayList;
                    f6 = f10;
                    z = true;
                    f7 = 1.0f;
                    size = i7;
                    f5 = f12;
                    i3 = 2;
                }
                f4 = f6;
                f3 = f5;
            }
            m16VarT.d = n93Var;
        }
        ra3Var.U();
        f3 = f;
        f4 = f2;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i9 = 1;
            n93Var = new n93(list, i, f3, f4, ij1Var, i2, i9) { // from class: w4
                public final /* synthetic */ int U;
                public final /* synthetic */ List V;
                public final /* synthetic */ int W;
                public final /* synthetic */ float X;
                public final /* synthetic */ float Y;
                public final /* synthetic */ ij1 Z;

                {
                    this.U = i9;
                }

                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    int i10 = this.U;
                    mm7 mm7Var = mm7.a;
                    switch (i10) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iJ = hv9.j(24577);
                            ym1.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj2, iJ);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iJ2 = hv9.j(24577);
                            ym1.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj2, iJ2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final int b(ra3 ra3Var) {
        Configuration configuration = (Configuration) ra3Var.j(id.a);
        return gf5.i((float) configuration.screenWidthDp, (float) configuration.screenHeightDp) ? 2 : 1;
    }

    public static void c(j94 j94Var, List list, int i, z83 z83Var, ij1 ij1Var) {
        j94Var.getClass();
        int i2 = 0;
        if (i <= 1) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                df1.w(arrayList, (Iterable) it.next());
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    qz8.q();
                    throw null;
                }
                j94.g(j94Var, z83Var != null ? z83Var.n(obj) : null, new ij1(-975580022, true, new d71(ij1Var, i2, obj)), 2);
                i2 = i4;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            df1.w(arrayList2, df1.x((List) it2.next(), i));
        }
        int size2 = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            int i7 = i5 + 1;
            if (i5 < 0) {
                qz8.q();
                throw null;
            }
            List list2 = (List) obj2;
            j94.g(j94Var, z83Var != null ? df1.O(list2, "|", null, null, new u4(i2, z83Var), 30) : null, new ij1(-1056694345, true, new v4(i5, list2, i, ij1Var)), 2);
            i5 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    public static final dm1 d(List list, iu0 iu0Var, boolean z) {
        List listL;
        dm1 dm1Var;
        Object next;
        iu0Var.getClass();
        boolean z2 = z && taa.i(iu0Var);
        Object obj = null;
        if (!taa.h(iu0Var) && !z2) {
            return null;
        }
        int iOrdinal = iu0Var.ordinal();
        iu0 iu0Var2 = iu0.b0;
        iu0 iu0Var3 = iu0.W;
        if (iOrdinal == 37) {
            listL = qz8.l(iu0Var2, iu0Var3);
        } else if (iOrdinal == 38) {
            listL = qz8.l(iu0.c0, iu0.e0, iu0Var3);
        } else if (iOrdinal == 40) {
            listL = qz8.k(iu0.j0);
        } else if (iOrdinal != 41) {
            iu0 iu0Var4 = iu0.h0;
            iu0 iu0Var5 = iu0.i0;
            if (iOrdinal == 46) {
                listL = qz8.l(iu0Var4, iu0Var5);
            } else if (iOrdinal == 47) {
                listL = qz8.l(iu0Var5, iu0Var4);
            } else if (iOrdinal != 49) {
                listL = iOrdinal != 50 ? qz8.l(iu0Var3, iu0.U) : qz8.l(iu0.S0, iu0Var2);
            } else {
                listL = qz8.l(iu0.P0, iu0.k0, iu0.l0);
            }
        } else {
            listL = qz8.l(iu0Var2, iu0Var3);
        }
        Iterator it = listL.iterator();
        do {
            if (!it.hasNext()) {
                dm1Var = null;
                break;
            }
            iu0 iu0Var6 = (iu0) it.next();
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((dm1) next).c != iu0Var6);
            dm1Var = (dm1) next;
        } while (dm1Var == null);
        if (dm1Var != null) {
            return dm1Var;
        }
        for (Object obj2 : list) {
            dm1 dm1Var2 = (dm1) obj2;
            if (!taa.h(dm1Var2.c) && !taa.i(dm1Var2.c)) {
                obj = obj2;
                break;
            }
        }
        return (dm1) obj;
    }

    public static final fr0 e(k21 k21Var, fs4 fs4Var) {
        String str;
        boolean z;
        k21Var.getClass();
        Set setK = bt.K(new iu0[]{h(k21Var).c, k(k21Var).c});
        boolean z2 = false;
        if (fs4Var.a && setK.contains(iu0.E0)) {
            z2 = true;
        }
        String str2 = setK.contains(iu0.H0) ? fs4Var.b : "";
        iu0 iu0Var = iu0.I0;
        String str3 = setK.contains(iu0Var) ? fs4Var.c : "";
        String str4 = setK.contains(iu0.G0) ? fs4Var.d : "";
        String str5 = setK.contains(iu0.F0) ? fs4Var.e : "";
        if (!fs4Var.f || setK.contains(iu0Var)) {
            str = str3;
            z = false;
        } else {
            String str6 = str3;
            z = true;
            str = str6;
        }
        return new fr0(k21Var, z2, str2, str, str4, str5, z);
    }

    public static final List f(k21 k21Var) {
        k21Var.getClass();
        int iOrdinal = k21Var.c.ordinal();
        if (iOrdinal == 2) {
            return m7a.s();
        }
        iu0 iu0Var = iu0.W;
        if (iOrdinal == 3) {
            return qz8.l(m7a.x(0L, R.drawable.ic_flashlight_filled, 339, iu0Var), m7a.v(R.drawable.ic_flashlight_on, 1L), m7a.x(2L, R.drawable.ic_flashlight_2, 34, iu0Var), m7a.x(3L, R.drawable.ic_flashlight_2_outline, 35, iu0Var), m7a.x(4L, R.drawable.ic_flashlight_3_filled, 36, iu0Var), m7a.x(5L, R.drawable.ic_flashlight_3_outlined, 37, iu0Var));
        }
        if (iOrdinal == 4) {
            return qz8.l(new dm1(0L, R.drawable.ic_volume_high, iu0Var, 0, 348, null, null, 4072), new dm1(1L, R.drawable.ic_volume_outline, iu0.U, R.drawable.ic_volume_outline, 0, null, null, 4080));
        }
        if (iOrdinal == 5) {
            List listK = qz8.k(m7a.v(R.drawable.ic_android_mini_24, 0L));
            List<dm1> listY = m7a.y();
            ArrayList arrayList = new ArrayList(ye1.r(listY, 10));
            for (dm1 dm1Var : listY) {
                arrayList.add(dm1.a(dm1Var, dm1Var.a + 10, null, null, null, null, null, false, 4094));
            }
            return df1.U(listK, arrayList);
        }
        if (iOrdinal == 14) {
            return qz8.l(m7a.v(R.drawable.ic_net_speed, 0L), m7a.v(R.drawable.ic_net_swap, 1L), m7a.v(R.drawable.ic_net_arrow_down, 2L), m7a.v(R.drawable.ic_download, 3L), m7a.v(R.drawable.ic_net_arrow_circle_down, 4L), m7a.v(R.drawable.ic_net_download_offline, 5L), m7a.v(R.drawable.ic_net_download_tray, 6L), m7a.v(R.drawable.ic_net_download_bar, 7L));
        }
        if (iOrdinal == 15) {
            return qz8.l(m7a.v(R.drawable.ic_note_voice, 0L), m7a.v(R.drawable.ic_rec_mic_outline, 6L), m7a.v(R.drawable.ic_capsule_notes, 1L), m7a.z(2L, R.drawable.ic_rec_dot, iu0.T0), m7a.z(3L, R.drawable.ic_rec_halo, iu0.U0), m7a.z(5L, R.drawable.ic_voice_levels, iu0.V0));
        }
        iu0 iu0Var2 = iu0.Z;
        switch (iOrdinal) {
            case 9:
                return q39.d(0L, qz8.l(m7a.x(0L, R.drawable.ic_charging_0, 137, iu0Var2), m7a.p(138, 11L), m7a.p(148, 12L), m7a.p(149, 13L), m7a.x(1L, R.drawable.ic_charging_1, 150, iu0Var2), m7a.x(2L, R.drawable.ic_charging_2, 151, iu0Var2), m7a.p(152, 14L), m7a.p(153, 15L), m7a.x(3L, R.drawable.ic_charging_3, 154, iu0Var2), m7a.p(155, 16L), m7a.x(4L, R.drawable.ic_charging_4, 139, iu0Var2), m7a.x(5L, R.drawable.ic_charging_5, 140, iu0Var2), m7a.x(6L, R.drawable.ic_charging_6, 141, iu0Var2), m7a.p(142, 17L), m7a.p(143, 18L), m7a.p(144, 19L), m7a.p(145, 20L), m7a.p(146, 21L), m7a.p(269, 7L), m7a.A(R.string.capsule_text_charging, 8L), m7a.A(R.string.capsule_text_charge, 22L), m7a.A(R.string.capsule_text_power, 10L), m7a.A(R.string.capsule_text_plugged_in, 9L)));
            case 10:
                return qz8.l(m7a.z(0L, R.drawable.ic_stopwatch, iu0.v0), m7a.z(1L, R.drawable.ic_stopwatch_filled, iu0.u0), m7a.z(2L, R.drawable.ic_stopwatch_squircle_empty, iu0.M0), m7a.z(3L, R.drawable.ic_stopwatch_squircle_full, iu0.L0));
            case 11:
                return qz8.l(m7a.x(0L, R.drawable.ic_call_0_outline, 15, iu0Var2), m7a.x(1L, R.drawable.ic_call_0_filled, 14, iu0Var2), m7a.x(2L, R.drawable.ic_call_1_outline, 17, iu0Var2), m7a.x(3L, R.drawable.ic_call_1_filled, 16, iu0Var2), m7a.x(4L, R.drawable.ic_call_2_outline, 19, iu0Var2), m7a.x(5L, R.drawable.ic_call_2_filled, 18, iu0Var2));
            default:
                return null;
        }
    }

    public static final List g(k21 k21Var) {
        k21Var.getClass();
        int iOrdinal = k21Var.c.ordinal();
        if (iOrdinal == 2) {
            return m7a.u();
        }
        if (iOrdinal == 3) {
            return df1.V(m7a.y(), new dm1(8L, R.drawable.ic_capsule_text, iu0.D0, 0, 0, Integer.valueOf(R.string.main_flashlightC_control_title), null, 4056));
        }
        if (iOrdinal == 4) {
            return m7a.y();
        }
        if (iOrdinal == 5) {
            return df1.V(m7a.y(), m7a.z(8L, R.drawable.ic_demo_chip_car, iu0.G0));
        }
        iu0 iu0Var = iu0.b0;
        if (iOrdinal == 14) {
            return qz8.l(new dm1(0L, R.drawable.ic_capsule_text, iu0.R0, 0, 0, null, null, 4088), new dm1(1L, R.drawable.ic_progress_number, iu0Var, 0, 0, null, null, 4088), new dm1(2L, R.drawable.ic_progress_number, iu0.S0, 0, 0, null, null, 4088));
        }
        iu0 iu0Var2 = iu0.E0;
        if (iOrdinal == 15) {
            return qz8.l(m7a.z(0L, R.drawable.ic_capsule_text_time, iu0Var2), m7a.z(1L, R.drawable.ic_delay_20s, iu0Var), m7a.z(2L, R.drawable.ic_rec_dot, iu0.T0), m7a.z(3L, R.drawable.ic_rec_halo, iu0.U0), m7a.z(4L, R.drawable.ic_voice_levels, iu0.V0), m7a.A(R.string.voice_note_rec_text, 5L));
        }
        switch (iOrdinal) {
            case 9:
                iu0 iu0Var3 = iu0.f0;
                dm1 dm1VarX = m7a.x(0L, R.drawable.ic_battery_50, 6, iu0Var3);
                dm1 dm1VarX2 = m7a.x(1L, R.drawable.ic_battery_outline_50, 7, iu0Var3);
                iu0 iu0Var4 = iu0.g0;
                return qz8.l(dm1VarX, dm1VarX2, m7a.x(2L, R.drawable.ic_battery_horizontal_50, 6, iu0Var4), m7a.x(3L, R.drawable.ic_battery_outline_horizontal_50, 7, iu0Var4), m7a.z(4L, R.drawable.ic_progress_with_percentage, iu0.e0), m7a.z(5L, R.drawable.ic_progress_number, iu0.d0), m7a.z(6L, R.drawable.ic_capsule_text_percent, iu0.F0));
            case 10:
                return qz8.l(new dm1(0L, R.drawable.ic_delay_20s, iu0Var, 0, 0, null, null, 4088), new dm1(1L, R.drawable.ic_capsule_text_time, iu0Var2, 0, 0, null, null, 4088));
            case 11:
                return df1.V(qz8.l(m7a.z(0L, R.drawable.ic_delay_20s, iu0Var), m7a.z(1L, R.drawable.ic_capsule_text_time, iu0Var2)), m7a.z(2L, R.drawable.ic_capsule_text_person, iu0.I0));
            default:
                return null;
        }
    }

    public static final dm1 h(k21 k21Var) {
        k21Var.getClass();
        List listF = f(k21Var);
        return listF != null ? n39.f(k21Var.J0, listF) : new dm1(0L, R.drawable.ic_android_mini_24, iu0.U, R.drawable.ic_android_mini_24, 0, null, null, 4080);
    }

    public static final long i(k21 k21Var, Context context, pg1 pg1Var, boolean z) {
        k21Var.getClass();
        context.getClass();
        pg1Var.getClass();
        if (k21Var.w0) {
            return hw4.b(pg1Var.c(Boolean.valueOf(z ? k21Var.A0 : k21Var.y0), Long.valueOf(z ? k21Var.z0 : k21Var.x0)).b);
        }
        int iOrdinal = k21Var.c.ordinal();
        if (iOrdinal == 2) {
            return pg1Var.d(Long.valueOf(k21Var.u)).c(z);
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return pg1Var.b(Boolean.valueOf(k21Var.l), Long.valueOf(k21Var.k)).c(z);
        }
        if (iOrdinal == 5) {
            return pg1Var.d(Long.valueOf(k21Var.u)).c(z);
        }
        if (iOrdinal != 14) {
            if (iOrdinal != 15) {
                switch (iOrdinal) {
                    case 9:
                        break;
                    case 10:
                    case 11:
                        break;
                    default:
                        return z ? sh9.a(context).a : sh9.b(context).a;
                }
            }
            return pg1Var.f(Long.valueOf(k21Var.Y)).b(z);
        }
        return pg1Var.f(Long.valueOf(k21Var.U)).b(z);
    }

    public static final long j(k21 k21Var, Context context, pg1 pg1Var, boolean z) {
        k21Var.getClass();
        context.getClass();
        pg1Var.getClass();
        if (k21Var.w0) {
            return hw4.b(pg1Var.c(Boolean.valueOf(z ? k21Var.E0 : k21Var.C0), Long.valueOf(z ? k21Var.D0 : k21Var.B0)).b);
        }
        int iOrdinal = k21Var.c.ordinal();
        if (iOrdinal == 2) {
            return pg1Var.d(Long.valueOf(k21Var.u)).c(z);
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return pg1Var.b(Boolean.valueOf(k21Var.l), Long.valueOf(k21Var.k)).c(z);
        }
        if (iOrdinal == 5) {
            return pg1Var.d(Long.valueOf(k21Var.u)).c(z);
        }
        if (iOrdinal != 14) {
            if (iOrdinal != 15) {
                switch (iOrdinal) {
                    case 9:
                        break;
                    case 10:
                    case 11:
                        break;
                    default:
                        return z ? sh9.a(context).f : sh9.b(context).f;
                }
            }
            return pg1Var.f(Long.valueOf(k21Var.Y)).b(z);
        }
        return pg1Var.f(Long.valueOf(k21Var.U)).b(z);
    }

    public static final dm1 k(k21 k21Var) {
        k21Var.getClass();
        List listG = g(k21Var);
        return listG != null ? n39.f(k21Var.K0, listG) : new dm1(0L, R.drawable.ic_android_mini_24, iu0.U, R.drawable.ic_android_mini_24, 0, null, null, 4080);
    }

    public static final ch4 l(ch4 ch4Var) {
        u64 u64Var = ch4Var.o0.o0;
        while (true) {
            u64 u64VarU = u64Var.u();
            u64 u64Var2 = null;
            if ((u64VarU != null ? u64VarU.b0 : null) == null) {
                ch4 ch4VarD1 = ((z35) u64Var.z0.e).d1();
                ch4VarD1.getClass();
                return ch4VarD1;
            }
            u64 u64VarU2 = u64Var.u();
            if (u64VarU2 != null) {
                u64Var2 = u64VarU2.b0;
            }
            u64Var2.getClass();
            u64 u64VarU3 = u64Var.u();
            u64VarU3.getClass();
            u64Var = u64VarU3.b0;
            u64Var.getClass();
        }
    }

    public static final kt3 m() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.0f, 1.0f);
        bj5Var.f(9.0f);
        bj5Var.o(2.0f);
        bj5Var.g(6.0f);
        bj5Var.n(1.0f);
        bj5Var.c();
        bj5Var.j(11.0f, 14.0f);
        bj5Var.g(2.0f);
        bj5Var.n(8.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(14.0f);
        bj5Var.c();
        bj5Var.j(19.03f, 7.39f);
        bj5Var.i(1.42f, -1.42f);
        bj5Var.e(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f);
        bj5Var.i(-1.42f, 1.42f);
        bj5Var.d(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        bj5Var.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5Var.m(4.02f, 9.0f, 9.0f, 9.0f);
        bj5Var.m(9.0f, -4.03f, 9.0f, -9.0f);
        bj5Var.d(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
        bj5Var.c();
        bj5Var.j(12.0f, 20.0f);
        bj5Var.e(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        bj5Var.m(3.13f, -7.0f, 7.0f, -7.0f);
        bj5Var.m(7.0f, 3.13f, 7.0f, 7.0f);
        bj5Var.l(15.87f, 20.0f, 12.0f, 20.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final Long n(k21 k21Var, boolean z, boolean z2) {
        Object next;
        List listF = z ? f(k21Var) : g(k21Var);
        if (listF != null) {
            iu0 iu0Var = (z ? h(k21Var) : k(k21Var)).c;
            if (!z2) {
                dm1 dm1VarD = d(listF, iu0Var, false);
                if (dm1VarD != null) {
                    return Long.valueOf(dm1VarD.a);
                }
            } else if (!taa.h(iu0Var)) {
                Iterator it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!taa.h(((dm1) next).c));
                dm1 dm1Var = (dm1) next;
                if (dm1Var != null) {
                    return Long.valueOf(dm1Var.a);
                }
            }
        }
        return null;
    }

    public static final k21 o(k21 k21Var) {
        dm1 dm1VarD;
        dm1 dm1VarD2;
        k21Var.getClass();
        List listF = f(k21Var);
        Long lValueOf = null;
        Long lValueOf2 = (listF == null || (dm1VarD2 = d(listF, h(k21Var).c, true)) == null) ? null : Long.valueOf(dm1VarD2.a);
        List listG = g(k21Var);
        if (listG != null && (dm1VarD = d(listG, k(k21Var).c, true)) != null) {
            lValueOf = Long.valueOf(dm1VarD.a);
        }
        if (lValueOf2 == null && lValueOf == null) {
            return k21Var;
        }
        return k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, lValueOf2 != null ? lValueOf2.longValue() : k21Var.J0, lValueOf != null ? lValueOf.longValue() : k21Var.K0, null, null, null, null, null, -1, -1, -25165825, 32767);
    }
}
