package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class po8 {
    public static final ij1 a = new ij1(-1048014630, false, new lj1(10));

    public static final void a(final float f, final lu4 lu4Var, final d dVar, final int i, final long j, ra3 ra3Var, final int i2) {
        int i3;
        bp1 bp1Var;
        dVar.getClass();
        ra3Var.c0(1428798549);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.c(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.d(dVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.d(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.e(j) ? 16384 : 8192;
        }
        boolean z = true;
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = ((i3 >> 6) & 14) | 48;
            if ((((i4 & 14) ^ 6) <= 4 || !ra3Var.d(dVar.ordinal())) && (i4 & 6) != 4) {
                z = false;
            }
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                lj7 lj7VarF = u2a.f(600, 0, null, 6);
                lj7 lj7VarF2 = u2a.f(600, 0, null, 6);
                int i5 = 24;
                if (dVar == d.U) {
                    bp1Var = new bp1(ts2.h(lj7VarF2, 0.95f, 4).a(ts2.m(lj7VarF, new g1(i5))), new zw2(new ei7((by2) null, new tt6(lj7VarF, new ss2(3, new g1(25))), (o81) null, (lb6) null, (LinkedHashMap) null, 125)).a(ts2.i(lj7VarF2, 0.95f, 4)));
                } else {
                    bp1Var = new bp1(ts2.m(lj7VarF, new g1(26)).a(ts2.h(lj7VarF2, 0.95f, 4)), new zw2(new ei7((by2) null, new tt6(lj7VarF, new ss2(3, new g1(24))), (o81) null, (lb6) null, (LinkedHashMap) null, 125)).a(ts2.i(lj7VarF2, 0.95f, 4)));
                }
                objO = bp1Var;
                ra3Var.k0(objO);
            }
            bp1 bp1Var2 = (bp1) objO;
            Integer numValueOf = Integer.valueOf(i);
            lu4 lu4VarF = x79.f(iu4.b, f, f, 0.0f, 12);
            boolean zH = ra3Var.h(bp1Var2);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new x(27, bp1Var2);
                ra3Var.k0(objO2);
            }
            ln4.b(numValueOf, lu4VarF, (z83) objO2, null, "digit", null, i29.c(-1619551585, new p93() { // from class: vc1
                @Override // defpackage.p93
                public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj2).intValue();
                    ra3 ra3Var2 = (ra3) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((lk) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ra3Var2.d(iIntValue) ? 32 : 16;
                    }
                    if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        uq3.a(no8.e(iIntValue, ra3Var2, (iIntValue2 & 112) | 6), null, lu4Var, j, ra3Var2, 48, 0);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, ((i3 >> 9) & 14) | 1597440, 40);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: wc1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    po8.a(f, lu4Var, dVar, i, j, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final boolean z, final float f, final float f2, final float f3, final k21 k21Var, tc1 tc1Var, final x83 x83Var, final z83 z83Var, final x83 x83Var2, ra3 ra3Var, final int i) {
        int i2;
        tc1 tc1Var2;
        x83 x83Var3;
        int i3;
        ra3 ra3Var2 = ra3Var;
        k21Var.getClass();
        long j = k21Var.Y;
        boolean z2 = k21Var.c0;
        boolean z3 = k21Var.a0;
        td1 td1Var = tc1Var.a;
        x83Var.getClass();
        z83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(1206216634);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.c(f2) ? 256 : 128;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var2.f(k21Var) : ra3Var2.h(k21Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? ra3Var2.f(tc1Var) : ra3Var2.h(tc1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var2.h(z83Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= ra3Var2.h(x83Var2) ? 67108864 : 33554432;
        }
        int i4 = i2;
        if (ra3Var2.R(i4 & 1, (i4 & 38346899) != 38346898)) {
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            boolean zE = ra3Var2.e(k21Var.J0) | ra3Var2.d(td1Var.ordinal());
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zE || objO == lo8Var) {
                objO = Integer.valueOf(xo8.d(ym1.h(k21Var).c, td1Var));
                ra3Var2.k0(objO);
            }
            int iIntValue = ((Number) objO).intValue();
            boolean zE2 = ra3Var2.e(k21Var.Z) | ra3Var2.g(z3);
            Object objO2 = ra3Var2.O();
            if (zE2 || objO2 == lo8Var) {
                objO2 = pg1Var.b(Boolean.valueOf(z3), Long.valueOf(k21Var.Z));
                ra3Var2.k0(objO2);
            }
            if1 if1Var = (if1) objO2;
            boolean zG = ra3Var2.g(z2) | ra3Var2.e(k21Var.b0);
            Object objO3 = ra3Var2.O();
            if (zG || objO3 == lo8Var) {
                objO3 = pg1Var.b(Boolean.valueOf(z2), Long.valueOf(k21Var.b0));
                ra3Var2.k0(objO3);
            }
            if1 if1Var2 = (if1) objO3;
            int i5 = i4 & 14;
            boolean zE3 = (i5 == 4) | ra3Var2.e(j);
            Object objO4 = ra3Var2.O();
            if (zE3 || objO4 == lo8Var) {
                objO4 = j33.b(pg1Var.f(Long.valueOf(j)).b(z), ra3Var2);
            }
            long j2 = ((ef1) objO4).a;
            boolean zF = ra3Var2.f(if1Var) | (i5 == 4);
            Object objO5 = ra3Var2.O();
            if (zF || objO5 == lo8Var) {
                objO5 = j33.b(if1Var.b(z), ra3Var2);
            }
            long j3 = ((ef1) objO5).a;
            boolean zF2 = ra3Var2.f(if1Var) | (i5 == 4);
            Object objO6 = ra3Var2.O();
            if (zF2 || objO6 == lo8Var) {
                objO6 = j33.b(if1Var.c(z), ra3Var2);
            }
            long j4 = ((ef1) objO6).a;
            boolean zF3 = ra3Var2.f(if1Var2) | (i5 == 4);
            Object objO7 = ra3Var2.O();
            if (zF3 || objO7 == lo8Var) {
                objO7 = j33.b(if1Var2.b(z), ra3Var2);
            }
            long j5 = ((ef1) objO7).a;
            boolean zF4 = (i5 == 4) | ra3Var2.f(if1Var2);
            Object objO8 = ra3Var2.O();
            if (zF4 || objO8 == lo8Var) {
                objO8 = j33.b(if1Var2.c(z), ra3Var2);
            }
            long j6 = ((ef1) objO8).a;
            qz6 qz6VarB = at6.b(j2, null, null, ra3Var2, 0, 14);
            qz6 qz6VarB2 = at6.b(j3, null, null, ra3Var, 0, 14);
            qz6 qz6VarB3 = at6.b(j4, null, null, ra3Var, 0, 14);
            qz6 qz6VarB4 = at6.b(j5, null, null, ra3Var, 0, 14);
            qz6 qz6VarB5 = at6.b(j6, null, null, ra3Var, 0, 14);
            lu4 lu4VarC = nt6.c(nt6.p(ze9.m(iu4.b, 0.0f, f, 0.0f, 0.0f, 13), 3), 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ui4 ui4VarF = r48.f(((ef1) qz6VarB.getValue()).a, ra3Var);
            oy4 oy4VarF = kw9.f(iIntValue, ra3Var, 0);
            x83 x83VarF = ro8.f((ji4) oy4VarF.getValue(), tc1Var.a, tc1Var.b, tc1Var.f, 0.0f, ra3Var, 0, 16);
            long j7 = ((ef1) qz6VarB.getValue()).a;
            int i6 = k21Var.j0;
            boolean z4 = ((i4 & 3670016) == 1048576) | ((i4 & 234881024) == 67108864);
            Object objO9 = ra3Var.O();
            if (z4 || objO9 == lo8Var) {
                x83Var3 = x83Var2;
                i3 = 1;
                objO9 = new ld0(x83Var, x83Var3, 1);
                ra3Var.k0(objO9);
            } else {
                x83Var3 = x83Var2;
                i3 = 1;
            }
            int i7 = 57344 & (i4 << 6);
            iw9.a(tc1Var, j7, null, i6, f2, (x83) objO9, null, i29.c(-1000385617, new md0(x83VarF, ui4VarF, oy4VarF, i3), ra3Var), ra3Var, ((i4 >> 15) & 14) | 12583304 | i7, 64);
            tc1Var2 = tc1Var;
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            long j8 = ((ef1) qz6VarB2.getValue()).a;
            long j9 = ((ef1) qz6VarB3.getValue()).a;
            long j10 = ((ef1) qz6VarB4.getValue()).a;
            long j11 = ((ef1) qz6VarB5.getValue()).a;
            long j12 = fg1Var.a;
            b75 b75Var = new b75(j8, j9, j10, j11, j12, ef1.b(0.5f, j12), ef1.b(0.5f, fg1Var.a), k21Var.W0, k21Var.j0);
            int i8 = i4 >> 3;
            r59.a(false, null, tc1Var2.e, b75Var, f2, z83Var, x83Var3, ra3Var, 54 | i7 | (i8 & 3670016) | (i8 & 29360128));
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            tc1Var2 = tc1Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final tc1 tc1Var3 = tc1Var2;
            m16VarT.d = new n93() { // from class: xc1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    po8.b(z, f, f2, f3, k21Var, tc1Var3, x83Var, z83Var, x83Var2, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(tc1 tc1Var, long j, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        Object if7Var;
        int i2;
        lu4 lu4Var;
        long j2 = j;
        ra3 ra3Var3 = ra3Var;
        tc1Var.getClass();
        td1 td1Var = tc1Var.a;
        long j3 = tc1Var.b;
        ra3Var3.c0(-297963040);
        int i3 = (ra3Var3.h(tc1Var) ? 32 : 16) | i | (ra3Var3.e(j2) ? 256 : 128);
        if (ra3Var3.R(i3 & 1, (i3 & 147) != 146)) {
            boolean zE = ra3Var3.e(j3);
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (zE || objO == lo8Var) {
                objO = f(j3);
                ra3Var3.k0(objO);
            }
            String str = (String) objO;
            boolean zF = ra3Var3.f(str);
            Object objO2 = ra3Var3.O();
            Object obj = hf7.a;
            Object obj2 = objO2;
            if (zF || objO2 == lo8Var) {
                ArrayList arrayList = new ArrayList(str.length());
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char cCharAt = str.charAt(i4);
                    if (Character.isDigit(cCharAt)) {
                        i07 i07Var = xq7.a;
                        switch (cCharAt) {
                            case '1':
                                i2 = R.drawable.ic_big_num_1;
                                break;
                            case '2':
                                i2 = R.drawable.ic_big_num_2;
                                break;
                            case '3':
                                i2 = R.drawable.ic_big_num_3;
                                break;
                            case '4':
                                i2 = R.drawable.ic_big_num_4;
                                break;
                            case '5':
                                i2 = R.drawable.ic_big_num_5;
                                break;
                            case '6':
                                i2 = R.drawable.ic_big_num_6;
                                break;
                            case '7':
                                i2 = R.drawable.ic_big_num_7;
                                break;
                            case '8':
                                i2 = R.drawable.ic_big_num_8;
                                break;
                            case '9':
                                i2 = R.drawable.ic_big_num_9;
                                break;
                            default:
                                i2 = R.drawable.ic_big_num_0;
                                break;
                        }
                        if7Var = new if7(i2);
                    } else {
                        if7Var = obj;
                    }
                    arrayList.add(if7Var);
                }
                ra3Var3.k0(arrayList);
                obj2 = arrayList;
            }
            List<jf7> list = (List) obj2;
            boolean zD = ra3Var3.d(td1Var.ordinal());
            Object objO3 = ra3Var3.O();
            if (zD || objO3 == lo8Var) {
                objO3 = a5a.k(td1Var == td1.V ? d.U : d.V);
                ra3Var3.k0(objO3);
            }
            oy4 oy4Var = (oy4) objO3;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarQ = nt6.q(iu4Var, 3);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var3, 48);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarQ);
            qk1.h.getClass();
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(u64.M0);
            } else {
                ra3Var3.n0();
            }
            t58.e(m7a.a0, ra3Var3, f96VarA);
            t58.e(m7a.Z, ra3Var3, qk5VarL);
            t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
            t58.d(ra3Var3);
            t58.e(m7a.Y, ra3Var3, lu4VarD);
            lu4 lu4VarE = nt6.e(nt6.n(iu4Var, 24.0f), 48.0f);
            lu4 lu4VarE2 = nt6.e(nt6.n(iu4Var, 16.0f), 48.0f);
            ra3Var3.a0(-935263397);
            ra3 ra3Var4 = ra3Var3;
            for (jf7 jf7Var : list) {
                if (jf7Var instanceof if7) {
                    ra3Var4.a0(-57323589);
                    ra3 ra3Var5 = ra3Var4;
                    a(6.0f, lu4VarE, (d) oy4Var.getValue(), ((if7) jf7Var).a, j, ra3Var5, ((i3 << 6) & 57344) | 54);
                    ra3Var4 = ra3Var5;
                    ra3Var4.p(false);
                    j2 = j;
                    lu4Var = lu4VarE2;
                } else {
                    if (!oz3.d(jf7Var, obj)) {
                        throw j33.c(-971681845, ra3Var4, false);
                    }
                    ra3Var4.a0(-57104202);
                    j2 = j;
                    lu4Var = lu4VarE2;
                    uq3.a(no8.e(R.drawable.ic_dots, ra3Var4, 6), null, lu4Var, j2, ra3Var4, ((i3 << 3) & 7168) | 432, 0);
                    ra3Var4.p(false);
                }
                lu4VarE2 = lu4Var;
                lu4VarE = lu4VarE;
                ra3Var4 = ra3Var4;
            }
            ra3Var4.p(false);
            ra3Var4.p(true);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new uc1(tc1Var, j2, i);
        }
    }

    public static final long d(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final Boolean e(Context context) {
        Object g66Var;
        Integer num;
        Object g66Var2;
        context.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
        if (defaultDataSubscriptionId != -1) {
            try {
                g66Var = Integer.valueOf(Settings.Global.getInt(contentResolver, "mobile_data" + defaultDataSubscriptionId));
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            if (g66Var instanceof g66) {
                g66Var = null;
            }
            num = (Integer) g66Var;
        } else {
            num = null;
        }
        if (num == null) {
            try {
                g66Var2 = Integer.valueOf(Settings.Global.getInt(contentResolver, "mobile_data"));
            } catch (Throwable th2) {
                g66Var2 = new g66(th2);
            }
            if (g66Var2 instanceof g66) {
                g66Var2 = null;
            }
            num = (Integer) g66Var2;
        }
        if (num != null) {
            return Boolean.valueOf(num.intValue() != 0);
        }
        return null;
    }

    public static final String f(long j) {
        int i = (int) (j / 1000);
        if (i < 0) {
            i = 0;
        }
        int i2 = i % 60;
        int i3 = i / 60;
        int i4 = i3 % 60;
        int i5 = i3 / 60;
        return i5 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i4), Integer.valueOf(i2)}, 3)) : String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i2)}, 2));
    }
}
