package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import com.pryshedko.mtisland.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lg9 {
    public static final void a(long j, ra3 ra3Var, int i) {
        ra3Var.c0(601722539);
        int i2 = (ra3Var.e(j) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            lv3 lv3VarD = q5a.d("wavy", ra3Var, 0);
            lv3 lv3VarD2 = q5a.d("rotate", ra3Var, 0);
            lm2 lm2Var = nm2.d;
            jv3 jv3VarA = q5a.a(lv3VarD2, 0.0f, 360.0f, u2a.b(u2a.f(2000, 0, lm2Var, 2), c46.U, 0L, 4), null, ra3Var, 4536, 8);
            jv3 jv3VarA2 = q5a.a(lv3VarD, 0.1f, 1.0f, u2a.b(u2a.f(900, 0, lm2Var, 2), c46.V, 0L, 4), null, ra3Var, 4536, 8);
            boolean zF = ra3Var.f(dc2Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = Float.valueOf(dc2Var.C(2.0f));
                ra3Var.k0(objO);
            }
            float fFloatValue = ((Number) objO).floatValue();
            lu4 lu4VarD = ny9.d(nt6.i(iu4.b, 18.0f), ((Number) jv3VarA.W.getValue()).floatValue());
            a37 a37Var = new a37(fFloatValue, 0.0f, 0, 0, 30);
            a37 a37Var2 = new a37(fFloatValue, 0.0f, 0, 0, 30);
            boolean zF2 = ra3Var.f(jv3VarA2);
            Object objO2 = ra3Var.O();
            if (zF2 || objO2 == obj) {
                objO2 = new fq0(jv3VarA2, 21);
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            boolean zF3 = ra3Var.f(jv3VarA2);
            Object objO3 = ra3Var.O();
            if (zF3 || objO3 == obj) {
                objO3 = new yq(jv3VarA2, 14);
                ra3Var.k0(objO3);
            }
            pw7.a(x83Var, lu4VarD, j, j, a37Var2, a37Var, 0.0f, (z83) objO3, 0.0f, 0.0f, ra3Var, ((i2 << 9) & 7168) | ((i2 << 6) & 896) | 294912);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xb5(i, 1, j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0291  */
    /* JADX WARN: Code duplicated, block: B:104:0x0295  */
    /* JADX WARN: Code duplicated, block: B:107:0x0329  */
    /* JADX WARN: Code duplicated, block: B:108:0x032f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0412  */
    /* JADX WARN: Code duplicated, block: B:113:0x0423  */
    /* JADX WARN: Code duplicated, block: B:116:0x0484  */
    /* JADX WARN: Code duplicated, block: B:119:0x0498  */
    /* JADX WARN: Code duplicated, block: B:120:0x049a  */
    /* JADX WARN: Code duplicated, block: B:129:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:133:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:136:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:140:0x0515  */
    /* JADX WARN: Code duplicated, block: B:141:0x0517  */
    /* JADX WARN: Code duplicated, block: B:145:0x0525  */
    /* JADX WARN: Code duplicated, block: B:149:0x053b  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x0200  */
    /* JADX WARN: Code duplicated, block: B:79:0x0202  */
    /* JADX WARN: Code duplicated, block: B:83:0x020c  */
    /* JADX WARN: Code duplicated, block: B:86:0x021f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0221  */
    /* JADX WARN: Code duplicated, block: B:96:0x0235  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r12v0, types: [ra3] */
    /* JADX WARN: Type inference failed for: r12v1, types: [ra3] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v8, types: [ra3] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r56v0, types: [ra3] */
    public static final void b(lu4 lu4Var, y31 y31Var, n93 n93Var, z83 z83Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ?? r12;
        long jC;
        long jA;
        int i3;
        float f;
        Object objO;
        lo8 lo8Var;
        Object objE;
        boolean z;
        boolean z2;
        Object obj;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        Object obj2;
        boolean z6;
        e04 e04Var;
        e04 e04Var2;
        e04 e04Var3;
        ?? r13;
        long j;
        ?? r14;
        Object objO2;
        Object objE2;
        int i5;
        ?? r11;
        ?? r3;
        int i6;
        Object obj3;
        ?? r0;
        int i7;
        Object obj4;
        boolean zH;
        Object obj5;
        ?? r15 = ra3Var;
        lu4Var.getClass();
        y31Var.getClass();
        k21 k21Var = y31Var.a;
        n93Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        r15.c0(484468431);
        if ((i & 6) == 0) {
            i2 = (r15.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? r15.f(y31Var) : r15.h(y31Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= r15.h(n93Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= r15.h(z83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= r15.h(x83Var) ? 16384 : 8192;
        }
        if (r15.R(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zBooleanValue = ((Boolean) r15.j(xq7.g)).booleanValue();
            dt7 dt7Var = (dt7) r15.j(xq7.f);
            mo6 mo6Var = sq1.Y.U;
            long j2 = p58.f(r15).i;
            int i8 = i2;
            long j3 = p58.f(r15).h;
            x31 x31Var = k21Var.c;
            boolean z7 = k21Var.K;
            int iOrdinal = x31Var.ordinal();
            int i9 = R.string.main_player_control_title;
            int i10 = R.drawable.ic_player;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    dx2 dx2Var = dx2.GREY;
                    jC = dx2Var.c(zBooleanValue);
                    jA = dx2Var.a(zBooleanValue);
                    i10 = R.drawable.ic_flashlight_on;
                    i9 = R.string.main_flashlightC_control_title;
                    i3 = R.string.card_flashlightC_control_description;
                } else if (iOrdinal == 4) {
                    dx2 dx2Var2 = dx2.PURPLE;
                    jC = dx2Var2.c(zBooleanValue);
                    jA = dx2Var2.a(zBooleanValue);
                    i10 = R.drawable.ic_volume_outline;
                    i9 = R.string.main_volume_control_title;
                    i3 = R.string.card_volume_control_description;
                } else if (iOrdinal == 5) {
                    dx2 dx2Var3 = dx2.ORANGE;
                    jC = dx2Var3.c(zBooleanValue);
                    jA = dx2Var3.a(zBooleanValue);
                    i10 = R.drawable.ic_download;
                    i9 = R.string.card_progress_title;
                    i3 = R.string.card_download_upload_description;
                } else if (iOrdinal == 14) {
                    dx2 dx2Var4 = dx2.TEAL;
                    jC = dx2Var4.c(zBooleanValue);
                    jA = dx2Var4.a(zBooleanValue);
                    i10 = R.drawable.ic_net_speed;
                    i9 = R.string.card_type_net_speed;
                    i3 = R.string.card_type_net_speed_description;
                } else if (iOrdinal != 15) {
                    switch (iOrdinal) {
                        case 9:
                            dx2 dx2Var5 = dx2.GREEN;
                            jC = dx2Var5.c(zBooleanValue);
                            jA = dx2Var5.a(zBooleanValue);
                            i10 = R.drawable.ic_charging_2;
                            i9 = R.string.card_type_charging_indication;
                            i3 = R.string.card_type_charging_indication_description;
                            break;
                        case 10:
                            dx2 dx2Var6 = dx2.BLUE;
                            jC = dx2Var6.c(zBooleanValue);
                            jA = dx2Var6.a(zBooleanValue);
                            i10 = R.drawable.ic_timer;
                            i9 = R.string.card_type_timer;
                            i3 = R.string.card_type_timer_description;
                            break;
                        case 11:
                            dx2 dx2Var7 = dx2.STEEL;
                            jC = dx2Var7.c(zBooleanValue);
                            jA = dx2Var7.a(zBooleanValue);
                            i10 = R.drawable.ic_make_call;
                            i9 = R.string.card_type_call;
                            i3 = R.string.card_type_call_description;
                            break;
                        default:
                            jC = j2;
                            jA = j3;
                            break;
                    }
                } else {
                    dx2 dx2Var8 = dx2.CORAL;
                    jC = dx2Var8.c(zBooleanValue);
                    jA = dx2Var8.a(zBooleanValue);
                    i10 = R.drawable.ic_note_voice;
                    i9 = R.string.voice_note_card_title;
                    i3 = R.string.voice_note_card_description;
                }
                if (z7) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                int i11 = i3;
                int i12 = i9;
                qz6 qz6VarB = wj.b(f, null, null, r15, 0, 30);
                lu4 lu4VarC = j99.c(ln8.e(lu4Var, mo6Var));
                v76 v76VarA = k76.a(0L, null, 255);
                objO = r15.O();
                lo8Var = wk1.a;
                objE = objO;
                if (objO == lo8Var) {
                    objE = hi0.e(r15);
                }
                nx4 nx4Var = (nx4) objE;
                boolean zH2 = r15.h(dt7Var);
                if ((57344 & i8) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zH2 | z;
                Object objO3 = r15.O();
                obj = objO3;
                if (z2 || objO3 == lo8Var) {
                    b51 b51Var = new b51(dt7Var, x83Var, 2);
                    r15.k0(b51Var);
                    obj = b51Var;
                }
                x83 x83Var2 = (x83) obj;
                if ((i8 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i4 = i8 & 112;
                if (i4 != 32 || ((i8 & 64) != 0 && r15.h(y31Var))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                Object objO4 = r15.O();
                obj2 = objO4;
                if (z5 || objO4 == lo8Var) {
                    up0 up0Var = new up0(22, n93Var, y31Var);
                    r15.k0(up0Var);
                    obj2 = up0Var;
                }
                lu4 lu4VarM = ze9.m(r48.d(u58.c(lu4VarC, nx4Var, v76VarA, x83Var2, (x83) obj2, 444), p58.f(r15).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                f96 f96VarA = e96.a(i18.a, ro3.f0, r15, 48);
                int iHashCode = Long.hashCode(r15.T);
                qk5 qk5VarL = r15.l();
                lu4 lu4VarD = x29.d(r15, lu4VarM);
                qk1.h.getClass();
                r15.e0();
                z6 = r15.S;
                e04Var = u64.M0;
                if (z6) {
                    r15.k(e04Var);
                } else {
                    r15.n0();
                }
                xj1 xj1Var = m7a.a0;
                t58.e(xj1Var, r15, f96VarA);
                xj1 xj1Var2 = m7a.Z;
                t58.e(xj1Var2, r15, qk5VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                xj1 xj1Var3 = m7a.b0;
                t58.e(xj1Var3, r15, numValueOf);
                t58.d(r15);
                xj1 xj1Var4 = m7a.Y;
                t58.e(xj1Var4, r15, lu4VarD);
                float fFloatValue = ((Number) qz6VarB.getValue()).floatValue();
                iu4 iu4Var = iu4.b;
                s4a.b(s1a.a(iu4Var, fFloatValue), jC, jA, i10, r15, 0);
                lu4 lu4VarC2 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB.getValue()).floatValue()), true);
                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, r15, 0);
                int iHashCode2 = Long.hashCode(r15.T);
                qk5 qk5VarL2 = r15.l();
                lu4 lu4VarD2 = x29.d(r15, lu4VarC2);
                r15.e0();
                if (r15.S) {
                    e04Var2 = e04Var;
                    r15.k(e04Var2);
                } else {
                    e04Var2 = e04Var;
                    r15.n0();
                }
                t58.e(xj1Var, r15, hh1VarA);
                t58.e(xj1Var2, r15, qk5VarL2);
                hi0.r(iHashCode2, r15, xj1Var3, r15);
                t58.e(xj1Var4, r15, lu4VarD2);
                e04Var3 = e04Var2;
                nc7.b(p6a.c(i12, r15), nt6.p(iu4Var, 2), p58.f(r15).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(r15).k, ra3Var, 48, 0, 131064);
                nc7.b(p6a.c(i11, ra3Var), nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                ra3Var.p(true);
                if (z7) {
                    ra3Var.a0(-1778798823);
                    j = p58.f(ra3Var).B;
                    r13 = 0;
                } else {
                    r13 = 0;
                    ra3Var.a0(-1778797358);
                    j = p58.f(ra3Var).A;
                }
                ra3Var.p(r13);
                qz6 qz6VarB2 = at6.b(j, null, null, ra3Var, 0, 14);
                m7a m7aVar = m7a.h0;
                long j4 = ((ef1) qz6VarB2.getValue()).a;
                int i13 = st6.a;
                m7aVar.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j4, ra3Var, 3072);
                r14 = ra3Var;
                lu4 lu4VarB = nt6.b(iu4Var, 1.0f);
                objO2 = r14.O();
                objE2 = objO2;
                if (objO2 == lo8Var) {
                    objE2 = hi0.e(r14);
                }
                nx4 nx4Var2 = (nx4) objE2;
                boolean zH3 = r14.h(dt7Var);
                i5 = i8 & 7168;
                if (i5 == 2048) {
                    r11 = 1;
                } else {
                    r11 = r13;
                }
                int i14 = (zH3 ? 1 : 0) | r11;
                if (i4 != 32 || ((i8 & 64) != 0 && r14.h(y31Var))) {
                    r3 = 1;
                } else {
                    r3 = r13;
                }
                i6 = r3 | i14;
                Object objO5 = r14.O();
                obj3 = objO5;
                if (i6 == 0 || objO5 == lo8Var) {
                    e5 e5Var = new e5(17, dt7Var, z83Var, y31Var);
                    r14.k0(e5Var);
                    obj3 = e5Var;
                }
                lu4 lu4VarK = ze9.k(u58.a(lu4VarB, nx4Var2, null, false, null, (x83) obj3, 28), 16.0f, 0.0f, 2);
                sn4 sn4VarD = o70.d(ro3.Z, r13);
                int iHashCode3 = Long.hashCode(r14.T);
                qk5 qk5VarL3 = r14.l();
                lu4 lu4VarD3 = x29.d(r14, lu4VarK);
                r14.e0();
                if (r14.S) {
                    r14.k(e04Var3);
                } else {
                    r14.n0();
                }
                t58.e(xj1Var, r14, sn4VarD);
                t58.e(xj1Var2, r14, qk5VarL3);
                hi0.r(iHashCode3, r14, xj1Var3, r14);
                t58.e(xj1Var4, r14, lu4VarD3);
                boolean z8 = k21Var.K;
                if (i5 == 2048) {
                    r0 = 1;
                } else {
                    r0 = r13;
                }
                i7 = r0 | (r14.h(dt7Var) ? 1 : 0);
                Object objO6 = r14.O();
                obj4 = objO6;
                if (i7 == 0 || objO6 == lo8Var) {
                    gl2 gl2Var = new gl2(z83Var, dt7Var, (int) r13);
                    r14.k0(gl2Var);
                    obj4 = gl2Var;
                }
                z83 z83Var2 = (z83) obj4;
                zH = r14.h(dt7Var);
                Object objO7 = r14.O();
                obj5 = objO7;
                if (zH || objO7 == lo8Var) {
                    a51 a51Var = new a51(dt7Var, 5);
                    r14.k0(a51Var);
                    obj5 = a51Var;
                }
                et9.a(z8, z83Var2, x79.k(iu4Var, (x83) obj5), i29.c(1384856801, new a0(21, y31Var), r14), false, null, r14, 3072);
                r14.p(true);
                r14.p(true);
                r12 = r14;
            } else {
                dx2 dx2Var9 = dx2.BURGUNDY;
                jC = dx2Var9.c(zBooleanValue);
                jA = dx2Var9.a(zBooleanValue);
            }
            i3 = R.string.card_player_control_description;
            if (z7) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            int i15 = i3;
            int i16 = i9;
            qz6 qz6VarB3 = wj.b(f, null, null, r15, 0, 30);
            lu4 lu4VarC3 = j99.c(ln8.e(lu4Var, mo6Var));
            v76 v76VarA2 = k76.a(0L, null, 255);
            objO = r15.O();
            lo8Var = wk1.a;
            objE = objO;
            if (objO == lo8Var) {
                objE = hi0.e(r15);
            }
            nx4 nx4Var3 = (nx4) objE;
            boolean zH4 = r15.h(dt7Var);
            if ((57344 & i8) == 16384) {
                z = true;
            } else {
                z = false;
            }
            z2 = zH4 | z;
            Object objO8 = r15.O();
            obj = objO8;
            if (z2) {
                b51 b51Var2 = new b51(dt7Var, x83Var, 2);
                r15.k0(b51Var2);
                obj = b51Var2;
            } else {
                b51 b51Var3 = new b51(dt7Var, x83Var, 2);
                r15.k0(b51Var3);
                obj = b51Var3;
            }
            x83 x83Var3 = (x83) obj;
            if ((i8 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            i4 = i8 & 112;
            if (i4 != 32) {
                z4 = true;
            } else {
                z4 = true;
            }
            z5 = z3 | z4;
            Object objO9 = r15.O();
            obj2 = objO9;
            if (z5) {
                up0 up0Var2 = new up0(22, n93Var, y31Var);
                r15.k0(up0Var2);
                obj2 = up0Var2;
            } else {
                up0 up0Var3 = new up0(22, n93Var, y31Var);
                r15.k0(up0Var3);
                obj2 = up0Var3;
            }
            lu4 lu4VarM2 = ze9.m(r48.d(u58.c(lu4VarC3, nx4Var3, v76VarA2, x83Var3, (x83) obj2, 444), p58.f(r15).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
            f96 f96VarA2 = e96.a(i18.a, ro3.f0, r15, 48);
            int iHashCode4 = Long.hashCode(r15.T);
            qk5 qk5VarL4 = r15.l();
            lu4 lu4VarD4 = x29.d(r15, lu4VarM2);
            qk1.h.getClass();
            r15.e0();
            z6 = r15.S;
            e04Var = u64.M0;
            if (z6) {
                r15.k(e04Var);
            } else {
                r15.n0();
            }
            xj1 xj1Var5 = m7a.a0;
            t58.e(xj1Var5, r15, f96VarA2);
            xj1 xj1Var6 = m7a.Z;
            t58.e(xj1Var6, r15, qk5VarL4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            xj1 xj1Var7 = m7a.b0;
            t58.e(xj1Var7, r15, numValueOf2);
            t58.d(r15);
            xj1 xj1Var8 = m7a.Y;
            t58.e(xj1Var8, r15, lu4VarD4);
            float fFloatValue2 = ((Number) qz6VarB3.getValue()).floatValue();
            iu4 iu4Var2 = iu4.b;
            s4a.b(s1a.a(iu4Var2, fFloatValue2), jC, jA, i10, r15, 0);
            lu4 lu4VarC4 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var2, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB3.getValue()).floatValue()), true);
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, r15, 0);
            int iHashCode5 = Long.hashCode(r15.T);
            qk5 qk5VarL5 = r15.l();
            lu4 lu4VarD5 = x29.d(r15, lu4VarC4);
            r15.e0();
            if (r15.S) {
                e04Var2 = e04Var;
                r15.k(e04Var2);
            } else {
                e04Var2 = e04Var;
                r15.n0();
            }
            t58.e(xj1Var5, r15, hh1VarA2);
            t58.e(xj1Var6, r15, qk5VarL5);
            hi0.r(iHashCode5, r15, xj1Var7, r15);
            t58.e(xj1Var8, r15, lu4VarD5);
            e04Var3 = e04Var2;
            nc7.b(p6a.c(i16, r15), nt6.p(iu4Var2, 2), p58.f(r15).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(r15).k, ra3Var, 48, 0, 131064);
            nc7.b(p6a.c(i15, ra3Var), nt6.p(ze9.m(iu4Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            ra3Var.p(true);
            if (z7) {
                ra3Var.a0(-1778798823);
                j = p58.f(ra3Var).B;
                r13 = 0;
            } else {
                r13 = 0;
                ra3Var.a0(-1778797358);
                j = p58.f(ra3Var).A;
            }
            ra3Var.p(r13);
            qz6 qz6VarB4 = at6.b(j, null, null, ra3Var, 0, 14);
            m7a m7aVar2 = m7a.h0;
            long j5 = ((ef1) qz6VarB4.getValue()).a;
            int i17 = st6.a;
            m7aVar2.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var2, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j5, ra3Var, 3072);
            r14 = ra3Var;
            lu4 lu4VarB2 = nt6.b(iu4Var2, 1.0f);
            objO2 = r14.O();
            objE2 = objO2;
            if (objO2 == lo8Var) {
                objE2 = hi0.e(r14);
            }
            nx4 nx4Var4 = (nx4) objE2;
            boolean zH5 = r14.h(dt7Var);
            i5 = i8 & 7168;
            if (i5 == 2048) {
                r11 = 1;
            } else {
                r11 = r13;
            }
            int i18 = (zH5 ? 1 : 0) | r11;
            if (i4 != 32) {
                r3 = 1;
            } else {
                r3 = 1;
            }
            i6 = r3 | i18;
            Object objO10 = r14.O();
            obj3 = objO10;
            if (i6 == 0) {
                e5 e5Var2 = new e5(17, dt7Var, z83Var, y31Var);
                r14.k0(e5Var2);
                obj3 = e5Var2;
            } else {
                e5 e5Var3 = new e5(17, dt7Var, z83Var, y31Var);
                r14.k0(e5Var3);
                obj3 = e5Var3;
            }
            lu4 lu4VarK2 = ze9.k(u58.a(lu4VarB2, nx4Var4, null, false, null, (x83) obj3, 28), 16.0f, 0.0f, 2);
            sn4 sn4VarD2 = o70.d(ro3.Z, r13);
            int iHashCode6 = Long.hashCode(r14.T);
            qk5 qk5VarL6 = r14.l();
            lu4 lu4VarD6 = x29.d(r14, lu4VarK2);
            r14.e0();
            if (r14.S) {
                r14.k(e04Var3);
            } else {
                r14.n0();
            }
            t58.e(xj1Var5, r14, sn4VarD2);
            t58.e(xj1Var6, r14, qk5VarL6);
            hi0.r(iHashCode6, r14, xj1Var7, r14);
            t58.e(xj1Var8, r14, lu4VarD6);
            boolean z9 = k21Var.K;
            if (i5 == 2048) {
                r0 = 1;
            } else {
                r0 = r13;
            }
            i7 = r0 | (r14.h(dt7Var) ? 1 : 0);
            Object objO11 = r14.O();
            obj4 = objO11;
            if (i7 == 0) {
                gl2 gl2Var2 = new gl2(z83Var, dt7Var, (int) r13);
                r14.k0(gl2Var2);
                obj4 = gl2Var2;
            } else {
                gl2 gl2Var3 = new gl2(z83Var, dt7Var, (int) r13);
                r14.k0(gl2Var3);
                obj4 = gl2Var3;
            }
            z83 z83Var3 = (z83) obj4;
            zH = r14.h(dt7Var);
            Object objO12 = r14.O();
            obj5 = objO12;
            if (zH) {
                a51 a51Var2 = new a51(dt7Var, 5);
                r14.k0(a51Var2);
                obj5 = a51Var2;
            } else {
                a51 a51Var3 = new a51(dt7Var, 5);
                r14.k0(a51Var3);
                obj5 = a51Var3;
            }
            et9.a(z9, z83Var3, x79.k(iu4Var2, (x83) obj5), i29.c(1384856801, new a0(21, y31Var), r14), false, null, r14, 3072);
            r14.p(true);
            r14.p(true);
            r12 = r14;
        } else {
            r15.U();
            r12 = r15;
        }
        m16 m16VarT = r12.t();
        if (m16VarT != null) {
            m16VarT.d = new j20(lu4Var, y31Var, n93Var, z83Var, x83Var, i);
        }
    }

    public static final void c(sl2 sl2Var, q05 q05Var, ra3 ra3Var, int i) {
        sl2 sl2Var2;
        int i2;
        boolean z;
        q05 q05Var2 = q05Var;
        ra3Var.c0(-1904263953);
        int i3 = i | 2 | (ra3Var.h(q05Var2) ? 32 : 16);
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    sl2Var2 = (sl2) fz8.c(m26.a(sl2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                sl2Var2 = sl2Var;
            }
            ra3Var.q();
            Context context = (Context) ra3Var.j(id.b);
            sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            oy4 oy4VarC = a5a.c(sl2Var2.d, ra3Var);
            oy4 oy4VarC2 = a5a.c(sl2Var2.h, ra3Var);
            oy4 oy4VarC3 = a5a.c(sl2Var2.j, ra3Var);
            oy4 oy4VarC4 = a5a.c(sl2Var2.k, ra3Var);
            oy4 oy4VarC5 = a5a.c(sl2Var2.l, ra3Var);
            oy4 oy4VarC6 = a5a.c(sl2Var2.g, ra3Var);
            xl4.b(sl2Var2.f, q05Var2, ra3Var, i2 & 112);
            boolean zBooleanValue = ((Boolean) oy4VarC4.getValue()).booleanValue();
            lo8 lo8Var = wk1.a;
            if (zBooleanValue) {
                ra3Var.a0(-341565882);
                Boolean bool = (Boolean) oy4VarC.getValue();
                boolean zH = ra3Var.h(sl2Var2);
                Object objO = ra3Var.O();
                if (zH || objO == lo8Var) {
                    objO = new ip1(9, sl2Var2);
                    ra3Var.k0(objO);
                }
                n04 n04VarD = lb9.d(bool, (z83) objO);
                boolean zH2 = ra3Var.h(sl2Var2);
                Object objO2 = ra3Var.O();
                if (zH2 || objO2 == lo8Var) {
                    objO2 = new dl2(sl2Var2, i4);
                    ra3Var.k0(objO2);
                }
                z = false;
                s6a.b(n04VarD, (x83) objO2, ra3Var, 0);
                ra3Var.p(false);
            } else {
                z = false;
                ra3Var.a0(-1998462637);
                ra3Var.p(false);
            }
            Long l = (Long) oy4VarC5.getValue();
            if (l == null) {
                ra3Var.a0(-1998412945);
                ra3Var.p(z);
            } else {
                ra3Var.a0(-1998412944);
                long jLongValue = l.longValue();
                Iterator it = ((List) oy4VarC2.getValue()).iterator();
                int i5 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i5 = -1;
                        break;
                    }
                    Iterator it2 = it;
                    if (((y31) it.next()).a.a == jLongValue) {
                        break;
                    }
                    i5++;
                    it = it2;
                }
                boolean z2 = i5 > 0;
                boolean z3 = i5 >= 0 && i5 < qz8.i((List) oy4VarC2.getValue());
                boolean zH3 = ra3Var.h(sl2Var2) | ra3Var.e(jLongValue);
                Object objO3 = ra3Var.O();
                if (zH3 || objO3 == lo8Var) {
                    objO3 = new hl2(sl2Var2, jLongValue, 0);
                    ra3Var.k0(objO3);
                }
                x83 x83Var = (x83) objO3;
                boolean zH4 = ra3Var.h(sl2Var2) | ra3Var.e(jLongValue);
                Object objO4 = ra3Var.O();
                if (zH4 || objO4 == lo8Var) {
                    objO4 = new hl2(sl2Var2, jLongValue, 3);
                    ra3Var.k0(objO4);
                }
                x83 x83Var2 = (x83) objO4;
                x83Var.getClass();
                x83Var2.getClass();
                pd4 pd4VarG = qz8.g();
                if (z2) {
                    pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_move_up), null, R.string.card_control_dialog_move_up, null, null, null, false, false, null, null, x83Var, 4085));
                }
                if (z3) {
                    pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_move_down), null, R.string.card_control_dialog_move_down, null, null, null, false, false, null, null, x83Var2, 4085));
                }
                n04 n04Var = new n04(R.string.card_control_dialog_title, qz8.f(pd4VarG), kr2.U);
                boolean zH5 = ra3Var.h(sl2Var2);
                Object objO5 = ra3Var.O();
                if (zH5 || objO5 == lo8Var) {
                    objO5 = new dl2(sl2Var2, 7);
                    ra3Var.k0(objO5);
                }
                s6a.b(n04Var, (x83) objO5, ra3Var, 0);
                ra3Var.p(false);
            }
            q05Var2 = q05Var;
            g69.b(i29.c(1937601847, new kl2(q05Var2, sl2Var2, sd6Var, oy4VarC2, context, oy4VarC6, oy4VarC, oy4VarC3), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            sl2Var2 = sl2Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, sl2Var2, q05Var2, 25);
        }
    }

    public static final void d(q05 q05Var, x31 x31Var, long j) {
        String strE;
        int iOrdinal = x31Var.ordinal();
        j21 j21Var = j21.X;
        switch (iOrdinal) {
            case 0:
                strE = lc6.b.e(j, j21Var);
                break;
            case 1:
                strE = mc6.b.e(j, j21Var);
                break;
            case 2:
                List list = jc6.b;
                strE = j33.n(j, "add_player/");
                break;
            case 3:
                List list2 = gc6.b;
                strE = j33.n(j, "add_dynamic_slider/");
                break;
            case 4:
                List list3 = gc6.b;
                strE = j33.n(j, "add_dynamic_slider/");
                break;
            case 5:
                List list4 = kc6.b;
                strE = j33.n(j, "add_loading/");
                break;
            case 6:
                strE = dc6.b.e(j, j21Var);
                break;
            case 7:
            case 8:
            case 12:
            case 13:
                strE = "";
                break;
            case 9:
                List list5 = ec6.b;
                strE = j33.n(j, "add_battery/");
                break;
            case 10:
                List list6 = nc6.b;
                strE = j33.n(j, "timer_stopwatch/");
                break;
            case 11:
                List list7 = fc6.b;
                strE = j33.n(j, "call/");
                break;
            case 14:
                List list8 = ic6.b;
                strE = j33.n(j, "add_net_speed/");
                break;
            case 15:
                List list9 = oc6.b;
                strE = j33.n(j, "add_voice_note/");
                break;
            default:
                ev2.m();
                return;
        }
        xq7.S(q05Var, strE);
    }

    public static final void e(Context context, q05 q05Var, sl2 sl2Var, y31 y31Var, boolean z) {
        k21 k21Var;
        x31 x31Var;
        String strN;
        if (!z || (!((x31Var = (k21Var = y31Var.a).c) == x31.Y || x31Var == x31.b0 || x31Var == x31.g0 || x31Var == x31.h0) || aa9.d(context))) {
            k21 k21Var2 = y31Var.a;
            xq7.I(sl2Var, new ol2(k21Var2.a, null, sl2Var, k21Var2.c == x31.l0, z));
            return;
        }
        x31 x31Var2 = k21Var.c;
        long j = k21Var.a;
        int iOrdinal = x31Var2.ordinal();
        if (iOrdinal == 2) {
            List list = jc6.b;
            strN = j33.n(j, "add_player/");
        } else if (iOrdinal == 4) {
            strN = mc6.b.e(j, j21.X);
        } else if (iOrdinal == 5) {
            List list2 = kc6.b;
            strN = j33.n(j, "add_loading/");
        } else if (iOrdinal == 10) {
            List list3 = nc6.b;
            strN = j33.n(j, "timer_stopwatch/");
        } else if (iOrdinal != 11) {
            strN = "";
        } else {
            List list4 = fc6.b;
            strN = j33.n(j, "call/");
        }
        if (strN.length() > 0) {
            xq7.S(q05Var, strN);
        }
    }

    public static final void f(lu4 lu4Var, int i, String str, x83 x83Var, ra3 ra3Var, int i2) {
        ra3Var.c0(-1158677745);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.f(str) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            i07 i07Var = jn4.a;
            lq3 lq3Var = new lq3(((hn4) ra3Var.j(i07Var)).a.f, ((hn4) ra3Var.j(i07Var)).a.g, ((hn4) ra3Var.j(i07Var)).a.f, ((hn4) ra3Var.j(i07Var)).a.g);
            s86 s86VarB = t86.b(20.0f);
            int i4 = st6.a;
            lu4 lu4VarC = z2a.c(x79.n(nt6.i(lu4Var, 56.0f)), 1.0f, t86.b(20.0f), 0L, 28);
            boolean z = (i3 & 896) == 256;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new m5(str, 11);
                ra3Var.k0(objO);
            }
            r4a.b(x83Var, pk6.b(lu4VarC, false, (z83) objO), false, lq3Var, null, s86VarB, i29.c(817348401, new z61(i, 4), ra3Var), ra3Var, ((i3 >> 9) & 14) | 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(lu4Var, i, str, x83Var, i2);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17411. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void g(defpackage.lu4 r63, int r64, defpackage.k21 r65, defpackage.yp5 r66, defpackage.tm5 r67, long r68, long r70, defpackage.z83 r72, defpackage.ra3 r73, int r74) {
        /*
            Method dump skipped, instruction units count: 1741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg9.g(lu4, int, k21, yp5, tm5, long, long, z83, ra3, int):void");
    }

    public static final ma0 h(er3 er3Var, dn5 dn5Var, long j, long j2) {
        if (er3Var == er3.U) {
            return new ma0(ef1.i, j, null);
        }
        int iOrdinal = dn5Var.U.ordinal();
        if (iOrdinal == 0) {
            return new ma0(ef1.i, j, null);
        }
        if (iOrdinal == 1) {
            return new ma0(j, j2, null);
        }
        if (iOrdinal == 2) {
            return new ma0(ef1.i, j, new ef1(j));
        }
        if (iOrdinal == 3) {
            float f = gn1.a;
            return new ma0(ef1.b(0.44f, j), j, null);
        }
        if (iOrdinal != 4) {
            ev2.m();
            return null;
        }
        long j3 = ef1.i;
        float f2 = gn1.a;
        return new ma0(j3, j, new ef1(ef1.b(0.44f, j)));
    }

    public static final void i(dq5 dq5Var, long j, z83 z83Var, boolean z) {
        MotionEvent motionEventA = dq5Var.a();
        if (motionEventA == null) {
            ev2.o("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        z83Var.n(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEventA.setAction(action);
    }
}
