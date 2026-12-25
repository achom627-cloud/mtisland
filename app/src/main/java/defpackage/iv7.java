package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv7 {
    public static final ns1 a = new ns1(0.2f, 0.0f, 0.0f, 1.0f);
    public static final ns1 b = new ns1(0.05f, 0.7f, 0.1f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:100:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:101:0x01be  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:110:0x021a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0220  */
    /* JADX WARN: Code duplicated, block: B:120:0x027b  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x011d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0152  */
    /* JADX WARN: Code duplicated, block: B:93:0x0172  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ae  */
    public static final void a(final int i, final String str, final long j, final long j2, final s86 s86Var, Integer num, final x83 x83Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        Integer num2;
        x83 x83Var2;
        boolean z;
        final Integer num3;
        m16 m16VarT;
        Integer num4;
        Object objO;
        lo8 lo8Var;
        nx4 nx4Var;
        Object objO2;
        gr1 gr1Var;
        Object objO3;
        lj ljVar;
        ji4 ji4Var;
        Object objO4;
        oy4 oy4Var;
        ji4 ji4Var2;
        iu4 iu4Var;
        boolean z2;
        boolean z3;
        boolean zH;
        Object objO5;
        boolean z4;
        oy4 oy4VarB;
        boolean zH2;
        Object objO6;
        int i5;
        ra3Var.c0(858664090);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.d(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.f(s86Var) ? 16384 : 8192;
        }
        int i6 = i3 & 32;
        if (i6 == 0) {
            if ((196608 & i2) == 0) {
                num2 = num;
                i4 |= ra3Var.f(num2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            if ((1572864 & i2) == 0) {
                x83Var2 = x83Var;
                if (ra3Var.h(x83Var2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i4 |= i5;
            } else {
                x83Var2 = x83Var;
            }
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i4 & 1, z)) {
                if (i6 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = hi0.e(ra3Var);
                }
                nx4Var = (nx4) objO;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = f79.j(ra3Var);
                    ra3Var.k0(objO2);
                }
                gr1Var = (gr1) objO2;
                objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = pk4.a(0.0f);
                    ra3Var.k0(objO3);
                }
                ljVar = (lj) objO3;
                if (num4 == null) {
                    ra3Var.a0(-362661792);
                    ra3Var.p(false);
                    ji4Var = null;
                } else {
                    ra3Var.a0(-362661791);
                    ji4Var = (ji4) kw9.f(num4.intValue(), ra3Var, 0).getValue();
                    ra3Var.p(false);
                }
                objO4 = ra3Var.O();
                if (objO4 == lo8Var) {
                    objO4 = a5a.k(Boolean.FALSE);
                    ra3Var.k0(objO4);
                }
                oy4Var = (oy4) objO4;
                if (num4 != null) {
                    ra3Var.a0(-362507814);
                    oy4VarB = lj9.b(nx4Var, ra3Var);
                    Boolean bool = (Boolean) oy4VarB.getValue();
                    bool.getClass();
                    zH2 = ra3Var.h(ji4Var) | ra3Var.f(oy4VarB) | ra3Var.h(ljVar);
                    ji4Var2 = ji4Var;
                    objO6 = ra3Var.O();
                    if (zH2 || objO6 == lo8Var) {
                        objO6 = new fp7(ji4Var2, ljVar, oy4Var, oy4VarB, null, 1);
                        ra3Var.k0(objO6);
                    }
                    f79.d(bool, ji4Var2, (n93) objO6, ra3Var);
                    ra3Var.p(false);
                } else {
                    ji4Var2 = ji4Var;
                    ra3Var.a0(-362033080);
                    ra3Var.p(false);
                }
                iu4Var = iu4.b;
                lu4 lu4VarD = r48.d(ln8.e(t18.b(1.6f, nt6.b(iu4Var, 1.0f), false), s86Var), j2, ej9.a);
                v76 v76VarA = k76.a(0L, null, 255);
                if ((i4 & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zH3 = z2 | ra3Var.h(ji4Var2);
                if ((i4 & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zH = zH3 | z3 | ra3Var.h(gr1Var) | ra3Var.h(ljVar);
                objO5 = ra3Var.O();
                if (zH || objO5 == lo8Var) {
                    Object in0Var = new in0(num4, ji4Var2, x83Var2, gr1Var, oy4Var, ljVar);
                    ra3Var.k0(in0Var);
                    objO5 = in0Var;
                }
                lu4 lu4VarA = u58.a(lu4VarD, nx4Var, v76VarA, false, null, (x83) objO5, 28);
                sn4 sn4VarD = o70.d(ro3.Z, false);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD2);
                if (num4 != 0 || ji4Var2 == null) {
                    ra3Var.a0(-1296158773);
                    z4 = true;
                    uq3.b(r89.b(i, ra3Var, i4 & 14), str, nt6.i(iu4Var, 28.0f), j, ra3Var, (i4 & 112) | 392 | ((i4 << 3) & 7168), 0);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-1296406432);
                    ui4 ui4VarF = r48.f(j, ra3Var);
                    lu4 lu4VarI = nt6.i(iu4Var, 28.0f);
                    boolean zH4 = ra3Var.h(ljVar);
                    Object objO7 = ra3Var.O();
                    if (zH4 || objO7 == lo8Var) {
                        objO7 = new nz0(ljVar, 8);
                        ra3Var.k0(objO7);
                    }
                    q48.b(ji4Var2, (x83) objO7, lu4VarI, ui4VarF, ra3Var, 1073742208);
                    ra3Var.p(false);
                    z4 = true;
                }
                ra3Var.p(z4);
                num3 = num4;
            } else {
                ra3Var.U();
                num3 = num2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ev7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        iv7.a(i, str, j, j2, s86Var, num3, x83Var, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 196608;
        num2 = num;
        if ((1572864 & i2) == 0) {
            x83Var2 = x83Var;
            if (ra3Var.h(x83Var2)) {
                i5 = 1048576;
            } else {
                i5 = 524288;
            }
            i4 |= i5;
        } else {
            x83Var2 = x83Var;
        }
        if ((599187 & i4) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i4 & 1, z)) {
            if (i6 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            objO = ra3Var.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var);
            }
            nx4Var = (nx4) objO;
            objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            gr1Var = (gr1) objO2;
            objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = pk4.a(0.0f);
                ra3Var.k0(objO3);
            }
            ljVar = (lj) objO3;
            if (num4 == null) {
                ra3Var.a0(-362661792);
                ra3Var.p(false);
                ji4Var = null;
            } else {
                ra3Var.a0(-362661791);
                ji4Var = (ji4) kw9.f(num4.intValue(), ra3Var, 0).getValue();
                ra3Var.p(false);
            }
            objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4Var = (oy4) objO4;
            if (num4 != null) {
                ra3Var.a0(-362507814);
                oy4VarB = lj9.b(nx4Var, ra3Var);
                Boolean bool2 = (Boolean) oy4VarB.getValue();
                bool2.getClass();
                zH2 = ra3Var.h(ji4Var) | ra3Var.f(oy4VarB) | ra3Var.h(ljVar);
                ji4Var2 = ji4Var;
                objO6 = ra3Var.O();
                if (zH2) {
                    objO6 = new fp7(ji4Var2, ljVar, oy4Var, oy4VarB, null, 1);
                    ra3Var.k0(objO6);
                } else {
                    objO6 = new fp7(ji4Var2, ljVar, oy4Var, oy4VarB, null, 1);
                    ra3Var.k0(objO6);
                }
                f79.d(bool2, ji4Var2, (n93) objO6, ra3Var);
                ra3Var.p(false);
            } else {
                ji4Var2 = ji4Var;
                ra3Var.a0(-362033080);
                ra3Var.p(false);
            }
            iu4Var = iu4.b;
            lu4 lu4VarD3 = r48.d(ln8.e(t18.b(1.6f, nt6.b(iu4Var, 1.0f), false), s86Var), j2, ej9.a);
            v76 v76VarA2 = k76.a(0L, null, 255);
            if ((i4 & 458752) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zH5 = z2 | ra3Var.h(ji4Var2);
            if ((i4 & 3670016) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            zH = zH5 | z3 | ra3Var.h(gr1Var) | ra3Var.h(ljVar);
            objO5 = ra3Var.O();
            if (zH) {
                Object in0Var2 = new in0(num4, ji4Var2, x83Var2, gr1Var, oy4Var, ljVar);
                ra3Var.k0(in0Var2);
                objO5 = in0Var2;
            } else {
                Object in0Var3 = new in0(num4, ji4Var2, x83Var2, gr1Var, oy4Var, ljVar);
                ra3Var.k0(in0Var3);
                objO5 = in0Var3;
            }
            lu4 lu4VarA2 = u58.a(lu4VarD3, nx4Var, v76VarA2, false, null, (x83) objO5, 28);
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarA2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD2);
            t58.e(m7a.Z, ra3Var, qk5VarL2);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD4);
            if (num4 != 0) {
                ra3Var.a0(-1296158773);
                z4 = true;
                uq3.b(r89.b(i, ra3Var, i4 & 14), str, nt6.i(iu4Var, 28.0f), j, ra3Var, (i4 & 112) | 392 | ((i4 << 3) & 7168), 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1296158773);
                z4 = true;
                uq3.b(r89.b(i, ra3Var, i4 & 14), str, nt6.i(iu4Var, 28.0f), j, ra3Var, (i4 & 112) | 392 | ((i4 << 3) & 7168), 0);
                ra3Var.p(false);
            }
            ra3Var.p(z4);
            num3 = num4;
        } else {
            ra3Var.U();
            num3 = num2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ev7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    iv7.a(i, str, j, j2, s86Var, num3, x83Var, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(iu0 iu0Var, long j, List list, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        iu0Var.getClass();
        lu4Var.getClass();
        ra3Var2.c0(1321513601);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.d(iu0Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var2.f(list) : ra3Var2.h(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.f(lu4Var) ? 2048 : 1024;
        }
        boolean z = false;
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            lv3 lv3VarD = q5a.d("rec_glyph", ra3Var2, 0);
            int iOrdinal = iu0Var.ordinal();
            lo8 lo8Var = wk1.a;
            Object obj = null;
            switch (iOrdinal) {
                case 52:
                    ra3Var2.a0(1541691887);
                    Object objO = ra3Var2.O();
                    if (objO == lo8Var) {
                        objO = new nr7(8);
                        ra3Var2.k0(objO);
                    }
                    q44 q44Var = new q44();
                    ((z83) objO).n(q44Var);
                    jv3 jv3VarA = q5a.a(lv3VarD, 1.0f, 1.0f, u2a.b(new r44(q44Var), null, 0L, 6), "dot", ra3Var2, 29112, 0);
                    boolean zF = ra3Var2.f(jv3VarA) | ((i2 & 112) == 32);
                    Object objO2 = ra3Var2.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new vt4(j, jv3VarA, 1);
                        ra3Var2.k0(objO2);
                    }
                    naa.a(lu4Var, (z83) objO2, ra3Var2, (i2 >> 9) & 14);
                    ra3Var2.p(false);
                    break;
                case 53:
                    ra3Var2.a0(1542450085);
                    jv3 jv3VarA2 = q5a.a(lv3VarD, 0.0f, 1.0f, u2a.b(u2a.f(2200, 0, nm2.d, 2), null, 0L, 6), "halo", ra3Var2, 29112, 0);
                    boolean zF2 = ra3Var2.f(jv3VarA2) | ((i2 & 112) == 32);
                    Object objO3 = ra3Var2.O();
                    if (zF2 || objO3 == lo8Var) {
                        objO3 = new vt4(j, jv3VarA2, 2);
                        ra3Var2.k0(objO3);
                    }
                    naa.a(lu4Var, (z83) objO3, ra3Var2, (i2 >> 9) & 14);
                    ra3Var2.p(false);
                    break;
                case 54:
                    ra3Var2.a0(1543304414);
                    ra3Var2.a0(-1335687194);
                    List listJ = list.isEmpty() ? j(ra3Var2) : list;
                    ra3Var2.p(false);
                    int i3 = 5;
                    float[] fArr = {0.62f, 0.84f, 1.0f, 0.84f, 0.62f};
                    ra3Var2.a0(-1335676048);
                    ArrayList arrayList = new ArrayList(5);
                    int i4 = 0;
                    while (i4 < i3) {
                        Float f = (Float) df1.I((listJ.size() - 1) - Math.abs(i4 - 2), listJ);
                        float fB = 0.0f;
                        if (f != null) {
                            fB = xu9.b(f.floatValue(), 0.0f, 1.0f);
                        }
                        ArrayList arrayList2 = arrayList;
                        ra3Var2 = ra3Var;
                        arrayList2.add(wj.b(fB * fArr[i4], u2a.e(0.6f, 380.0f, obj, 4), kq5.n("bar", i4), ra3Var, 48, 20));
                        i4++;
                        z = false;
                        arrayList = arrayList2;
                        fArr = fArr;
                        listJ = listJ;
                        i3 = 5;
                        obj = null;
                    }
                    boolean z2 = z;
                    ArrayList arrayList3 = arrayList;
                    ra3Var2.p(z2);
                    boolean zH = ra3Var2.h(arrayList3) | ((i2 & 112) != 32 ? z2 : true);
                    Object objO4 = ra3Var2.O();
                    if (zH || objO4 == lo8Var) {
                        objO4 = new l41(19, j, arrayList3);
                        ra3Var2.k0(objO4);
                    }
                    naa.a(lu4Var, (z83) objO4, ra3Var2, (i2 >> 9) & 14);
                    ra3Var2.p(z2);
                    break;
                default:
                    ra3Var2.a0(-1335643003);
                    ra3Var2.p(false);
                    break;
            }
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new fu4(iu0Var, j, list, lu4Var, i, 3);
        }
    }

    public static final void c(lu4 lu4Var, a01 a01Var, List list, ra3 ra3Var, int i) {
        ra3Var.c0(-115099292);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.f(a01Var) ? 32 : 16) | (ra3Var.f(list) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, null, ra3Var, i2 & 126, 2);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            b(a01Var.a, a01Var.c(null), list, nt6.c, ra3Var, (i2 & 896) | 3072);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n55(i, 14, lu4Var, a01Var, list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0333  */
    /* JADX WARN: Code duplicated, block: B:134:0x0337  */
    /* JADX WARN: Code duplicated, block: B:137:0x0365  */
    /* JADX WARN: Code duplicated, block: B:138:0x0369  */
    /* JADX WARN: Code duplicated, block: B:142:0x038a  */
    public static final void d(final lu4 lu4Var, final boolean z, final k21 k21Var, final long j, final List list, final x83 x83Var, final x83 x83Var2, final x83 x83Var3, ra3 ra3Var, final int i) {
        int i2;
        lo8 lo8Var;
        Object ma4Var;
        boolean z2;
        xj1 xj1Var;
        long j2;
        boolean zF;
        Object objO;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        k21Var.getClass();
        boolean z3 = k21Var.c0;
        boolean z4 = k21Var.a0;
        long j3 = k21Var.Y;
        x83Var.getClass();
        x83Var2.getClass();
        x83Var3.getClass();
        ra3Var2.c0(-1789519086);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var2.f(k21Var) : ra3Var2.h(k21Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.e(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? ra3Var2.f(list) : ra3Var2.h(list) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i2 |= ra3Var2.h(x83Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var2.h(x83Var3) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (ra3Var2.R(i3 & 1, (i3 & 4793491) != 4793490)) {
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            int i4 = i3 & 112;
            boolean zE = (i4 == 32) | ra3Var2.e(j3);
            Object objO2 = ra3Var2.O();
            lo8 lo8Var2 = wk1.a;
            if (zE || objO2 == lo8Var2) {
                objO2 = j33.b(pg1Var.f(Long.valueOf(j3)).b(z), ra3Var2);
            }
            long j4 = ((ef1) objO2).a;
            boolean zG = (i4 == 32) | ra3Var2.g(z4) | ra3Var2.e(k21Var.Z);
            Object objO3 = ra3Var2.O();
            if (zG || objO3 == lo8Var2) {
                if1 if1VarB = pg1Var.b(Boolean.valueOf(z4), Long.valueOf(k21Var.Z));
                objO3 = new ch5(new ef1(if1VarB.b(z)), new ef1(if1VarB.c(z)));
                ra3Var2.k0(objO3);
            }
            ch5 ch5Var = (ch5) objO3;
            boolean zG2 = (i4 == 32) | ra3Var2.g(z3) | ra3Var2.e(k21Var.b0);
            Object objO4 = ra3Var2.O();
            if (zG2 || objO4 == lo8Var2) {
                if1 if1VarB2 = pg1Var.b(Boolean.valueOf(z3), Long.valueOf(k21Var.b0));
                objO4 = new ch5(new ef1(if1VarB2.b(z)), new ef1(if1VarB2.c(z)));
                ra3Var2.k0(objO4);
            }
            ch5 ch5Var2 = (ch5) objO4;
            boolean z5 = ra3Var2.j(ol1.n) == d64.V;
            jv3 jv3VarA = q5a.a(q5a.d("rec", ra3Var2, 0), 1.0f, 0.25f, u2a.b(u2a.f(700, 0, null, 6), c46.V, 0L, 4), "rec_dot", ra3Var, 29112, 0);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z6 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z6) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var, sn4VarD);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 48.0f);
            f96 f96VarA = e96.a(new ls(4.0f, true, new ev2(2)), ro3.e0, ra3Var, 6);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarE);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var2, ra3Var, f96VarA);
            t58.e(xj1Var3, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var4, ra3Var);
            lu4 lu4VarD3 = r48.d(ln8.e(nt6.b(j33.e(ra3Var, lu4VarD2, xj1Var5, 1.0f, true), 1.0f), i(true, false, z5)), ef1.b(0.14f, j4), ej9.a);
            boolean zE2 = ((i3 & 57344) == 16384 || ((i3 & 32768) != 0 && ra3Var.h(list))) | ra3Var.e(j4) | ra3Var.g(z5) | ((i3 & 458752) == 131072);
            Object objO5 = ra3Var.O();
            if (zE2) {
                lo8Var = lo8Var2;
            } else {
                lo8Var = lo8Var2;
                if (objO5 != lo8Var) {
                    ma4Var = objO5;
                    z2 = z5;
                    xj1Var = xj1Var4;
                    j2 = j4;
                }
                lu4 lu4VarK = ze9.k(d79.b(lu4VarD3, (z83) ma4Var), 14.0f, 0.0f, 2);
                sn4 sn4VarD2 = o70.d(ro3.Y, false);
                boolean z7 = z2;
                int iHashCode3 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL3 = ra3Var.l();
                lu4 lu4VarD4 = x29.d(ra3Var, lu4VarK);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var2, ra3Var, sn4VarD2);
                t58.e(xj1Var3, ra3Var, qk5VarL3);
                hi0.r(iHashCode3, ra3Var, xj1Var, ra3Var);
                t58.e(xj1Var5, ra3Var, lu4VarD4);
                f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                int iHashCode4 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL4 = ra3Var.l();
                lu4 lu4VarD5 = x29.d(ra3Var, r26);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var2, ra3Var, f96VarA2);
                t58.e(xj1Var3, ra3Var, qk5VarL4);
                hi0.r(iHashCode4, ra3Var, xj1Var, ra3Var);
                t58.e(xj1Var5, ra3Var, lu4VarD5);
                lu4 lu4VarI = nt6.i(r26, 10.0f);
                zF = ra3Var.f(jv3VarA);
                objO = ra3Var.O();
                if (zF || objO == lo8Var) {
                    objO = new yq(jv3VarA, 21);
                    ra3Var.k0(objO);
                }
                o70.a(r48.d(j89.b(lu4VarI, (z83) objO), j2, t86.a), ra3Var, 0);
                h5a.b(ra3Var, nt6.n(iu4Var, 8.0f));
                nc7.b(po8.f(j), null, j2, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 1, 0, hd7.a(ze9.n(((hn4) ra3Var.j(jn4.a)).b.g, k21Var.j0), 0L, 0L, null, null, 0L, 0L, null, null, 0, 16777151), ra3Var, 1572864, 24576, 114618);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
                ra3Var2.p(true);
                a(R.drawable.ic_delete_outlined_note, p6a.c(R.string.voice_note_cancel, ra3Var2), ((ef1) ch5Var.U).a, ((ef1) ch5Var.V).a, i(false, false, z7), 54, x83Var3, ra3Var2, ((i3 >> 3) & 3670016) | 196608, 0);
                a(R.drawable.ic_note_stop, p6a.c(R.string.voice_note_stop, ra3Var2), ((ef1) ch5Var2.U).a, ((ef1) ch5Var2.V).a, i(false, true, z7), null, x83Var2, ra3Var2, i3 & 3670016, 32);
                ra3Var2.p(true);
                ra3Var2.p(true);
            }
            z2 = z5;
            xj1Var = xj1Var4;
            j2 = j4;
            ma4Var = new ma4(list, j2, z2, x83Var);
            ra3Var.k0(ma4Var);
            lu4 lu4VarK2 = ze9.k(d79.b(lu4VarD3, (z83) ma4Var), 14.0f, 0.0f, 2);
            sn4 sn4VarD3 = o70.d(ro3.Y, false);
            boolean z8 = z2;
            int iHashCode5 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL5 = ra3Var.l();
            lu4 lu4VarD6 = x29.d(ra3Var, lu4VarK2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var2, ra3Var, sn4VarD3);
            t58.e(xj1Var3, ra3Var, qk5VarL5);
            hi0.r(iHashCode5, ra3Var, xj1Var, ra3Var);
            t58.e(xj1Var5, ra3Var, lu4VarD6);
            f96 f96VarA3 = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode6 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL6 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, r26);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var2, ra3Var, f96VarA3);
            t58.e(xj1Var3, ra3Var, qk5VarL6);
            hi0.r(iHashCode6, ra3Var, xj1Var, ra3Var);
            t58.e(xj1Var5, ra3Var, lu4VarD7);
            lu4 lu4VarI2 = nt6.i(r26, 10.0f);
            zF = ra3Var.f(jv3VarA);
            objO = ra3Var.O();
            if (zF) {
                objO = new yq(jv3VarA, 21);
                ra3Var.k0(objO);
            } else {
                objO = new yq(jv3VarA, 21);
                ra3Var.k0(objO);
            }
            o70.a(r48.d(j89.b(lu4VarI2, (z83) objO), j2, t86.a), ra3Var, 0);
            h5a.b(ra3Var, nt6.n(iu4Var, 8.0f));
            nc7.b(po8.f(j), null, j2, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 1, 0, hd7.a(ze9.n(((hn4) ra3Var.j(jn4.a)).b.g, k21Var.j0), 0L, 0L, null, null, 0L, 0L, null, null, 0, 16777151), ra3Var, 1572864, 24576, 114618);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
            a(R.drawable.ic_delete_outlined_note, p6a.c(R.string.voice_note_cancel, ra3Var2), ((ef1) ch5Var.U).a, ((ef1) ch5Var.V).a, i(false, false, z8), 54, x83Var3, ra3Var2, ((i3 >> 3) & 3670016) | 196608, 0);
            a(R.drawable.ic_note_stop, p6a.c(R.string.voice_note_stop, ra3Var2), ((ef1) ch5Var2.U).a, ((ef1) ch5Var2.V).a, i(false, true, z8), null, x83Var2, ra3Var2, i3 & 3670016, 32);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: gv7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    iv7.d(lu4Var, z, k21Var, j, list, x83Var, x83Var2, x83Var3, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(k21 k21Var, lu4 lu4Var, ra3 ra3Var, int i) {
        k21Var.getClass();
        lu4Var.getClass();
        ra3Var.c0(1629600933);
        int i2 = (ra3Var.h(k21Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) ra3Var.j(id.b);
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            oy4 oy4VarC = a5a.c(VoiceNoteService.e0, ra3Var);
            lv7 lv7Var = (lv7) oy4VarC.getValue();
            lu4 lu4VarK = ze9.k(lu4Var, ((ed0) ra3Var.j(xq7.c)).s, 0.0f, 2);
            boolean zD = j89.d(ra3Var);
            long jK = k((lv7) oy4VarC.getValue(), ra3Var);
            List list = lv7Var != null ? lv7Var.b : null;
            if (list == null) {
                list = kr2.U;
            }
            x83 x83VarL = l(lv7Var != null ? lv7Var.c : 0, 0, lv7Var != null ? lv7Var.a : 0L, ra3Var);
            boolean zH = ra3Var.h(context) | ra3Var.h(qx0Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zH || objO == obj) {
                objO = new fv7(context, qx0Var, 0);
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean zH2 = ra3Var.h(context) | ra3Var.h(qx0Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new fv7(context, qx0Var, 1);
                ra3Var.k0(objO2);
            }
            g77 g77Var = k21.h1;
            d(lu4VarK, zD, k21Var, jK, list, x83VarL, x83Var, (x83) objO2, ra3Var, 512 | ((i2 << 6) & 896));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t91(k21Var, lu4Var, i, 3);
        }
    }

    public static final void f(a01 a01Var, a01 a01Var2, ht0 ht0Var, long j, List list, ra3 ra3Var, int i) {
        int i2;
        long j2;
        ht0Var.getClass();
        ra3Var.c0(-179934781);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            j2 = j;
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        } else {
            j2 = j;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var.f(list) : ra3Var.h(list) ? 16384 : 8192;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(-2043325516, new n55(15, a01Var, ht0Var, list), ra3Var), i29.c(1766696531, new br(a01Var2, j2, ht0Var, list), ra3Var), ra3Var, ((i3 >> 6) & 14) | 27648);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u25(a01Var, a01Var2, ht0Var, j, list, i, 1);
        }
    }

    public static final void g(fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(1102138097);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            oy4 oy4VarC = a5a.c(VoiceNoteService.e0, ra3Var);
            int i3 = i2;
            a01 a01VarB = fr0Var.b(context, zD, pg1Var);
            a01 a01VarC = fr0Var.c(context, zD, pg1Var);
            long jK = k((lv7) oy4VarC.getValue(), ra3Var);
            lv7 lv7Var = (lv7) oy4VarC.getValue();
            List list = lv7Var != null ? lv7Var.b : null;
            if (list == null) {
                list = kr2.U;
            }
            f(a01VarB, a01VarC, ht0Var, jK, list, ra3Var, (i3 << 3) & 896);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd1(fr0Var, ht0Var, i, 5);
        }
    }

    public static final ArrayList h(int i) {
        ArrayList arrayList = new ArrayList(48);
        for (int i2 = 0; i2 < 48; i2++) {
            float f = i2 + i;
            arrayList.add(Float.valueOf(xu9.b((((float) Math.sin(f * 1.9f)) * 0.2f) + (((float) Math.sin(0.7f * f)) * 0.3f) + 0.35f, 0.05f, 1.0f)));
        }
        return arrayList;
    }

    public static final s86 i(boolean z, boolean z2, boolean z3) {
        boolean z4 = z3 ? z2 : z;
        if (!z3) {
            z = z2;
        }
        float f = z4 ? 24.0f : 8.0f;
        float f2 = z ? 24.0f : 8.0f;
        return t86.c(f, f2, f2, f);
    }

    public static final ArrayList j(ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = j33.h(0, ra3Var);
        }
        gi5 gi5Var = (gi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new yr4(gi5Var, (rp1) null, 5);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, mm7.a);
        return h(gi5Var.a());
    }

    public static final long k(lv7 lv7Var, ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = new hi5(lv7Var != null ? lv7.a(lv7Var) : 0L);
            ra3Var.k0(objO);
        }
        hi5 hi5Var = (hi5) objO;
        Long lValueOf = lv7Var != null ? Long.valueOf(lv7Var.a) : null;
        boolean zH = ra3Var.h(lv7Var);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == lo8Var) {
            objO2 = new xi5(lv7Var, hi5Var, (rp1) null, 24);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, lValueOf);
        return hi5Var.i();
    }

    public static final x83 l(int i, int i2, long j, ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = new hi5(SystemClock.elapsedRealtime());
            ra3Var.k0(objO);
        }
        hi5 hi5Var = (hi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new zr4(hi5Var, null, 2);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, mm7.a);
        oy4 oy4VarN = a5a.n(Long.valueOf(j), ra3Var);
        oy4 oy4VarN2 = a5a.n(Integer.valueOf(i), ra3Var);
        Object objO3 = ra3Var.O();
        if (objO3 == lo8Var) {
            objO3 = new sm5(14, hi5Var, oy4VarN, oy4VarN2);
            ra3Var.k0(objO3);
        }
        return (x83) objO3;
    }
}
