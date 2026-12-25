package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pv2 {
    public static final List a = qz8.l(0, 1, 2);

    /* JADX WARN: Code duplicated, block: B:101:0x0260  */
    /* JADX WARN: Code duplicated, block: B:112:0x027a  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0316  */
    /* JADX WARN: Code duplicated, block: B:139:0x0360 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x0362  */
    /* JADX WARN: Code duplicated, block: B:143:0x0378  */
    /* JADX WARN: Code duplicated, block: B:146:0x037e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0380  */
    /* JADX WARN: Code duplicated, block: B:150:0x038a  */
    /* JADX WARN: Code duplicated, block: B:151:0x038c  */
    /* JADX WARN: Code duplicated, block: B:153:0x038f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0391  */
    /* JADX WARN: Code duplicated, block: B:157:0x0399 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x039b  */
    /* JADX WARN: Code duplicated, block: B:161:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x020a  */
    /* JADX WARN: Code duplicated, block: B:92:0x024e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0253  */
    /* JADX WARN: Code duplicated, block: B:96:0x0255  */
    /* JADX WARN: Code duplicated, block: B:99:0x025c  */
    public static final void a(final int i, final Integer num, final List list, final z83 z83Var, final z83 z83Var2, List list2, ra3 ra3Var, final int i2, final int i3) {
        List list3;
        int i4;
        int i5;
        boolean z;
        final List list4;
        m16 m16VarT;
        List list5;
        int i6;
        boolean zBooleanValue;
        ra4 ra4Var;
        float f;
        iu4 iu4Var;
        boolean z2;
        r67 r67Var;
        Object obj;
        ArrayList arrayList;
        Iterator it;
        boolean z3;
        int iIntValue;
        p67 p67Var;
        Object obj2;
        int iIndexOf;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO;
        int i7;
        boolean z7;
        Object objO2;
        Object obj3;
        ArrayList arrayList2;
        Iterator it2;
        p67 p67Var2;
        Object obj4;
        String strC;
        boolean zF;
        Object objO3;
        int iIndexOf2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objO4;
        boolean z12;
        list.getClass();
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var.c0(-444604648);
        int i8 = (ra3Var.d(i) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i8 |= ra3Var.f(num) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i8 |= ra3Var.f(list) ? 256 : 128;
        }
        int i9 = i8 | (ra3Var.h(z83Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i9 |= ra3Var.h(z83Var2) ? 16384 : 8192;
        }
        if ((i3 & 32) == 0) {
            list3 = list2;
            if (ra3Var.f(list3)) {
                i4 = 131072;
            }
            i5 = i9 | i4;
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i5 & 1, z)) {
                ra3Var.W();
                if ((i2 & 1) == 0 && !ra3Var.A()) {
                    ra3Var.U();
                    if ((i3 & 32) != 0) {
                        i5 &= -458753;
                    }
                } else if ((i3 & 32) != 0) {
                    i5 &= -458753;
                    list3 = a;
                }
                list5 = list3;
                i6 = i5;
                ra3Var.q();
                ra4 ra4Var2 = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
                zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
                long j = ((hn4) ra3Var.j(jn4.a)).a.D;
                if (zBooleanValue) {
                    f = 0.45f;
                } else {
                    f = 0.7f;
                }
                ra4Var = new ra4(null, null, null, new ef1(ef1.b(f, j)), null, new ch2(8.0f), null, false, 439);
                iu4Var = iu4.b;
                lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                int i10 = st6.a;
                lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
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
                ra3Var.a0(1484984524);
                int i11 = (458752 & i6) ^ 196608;
                z2 = (i11 <= 131072 && ra3Var.f(list5)) || (i6 & 196608) == 131072;
                Object objO5 = ra3Var.O();
                r67Var = r67.V;
                obj = wk1.a;
                if (!z2 || objO5 == obj) {
                    arrayList = new ArrayList(ye1.r(list5, 10));
                    it = list5.iterator();
                    while (it.hasNext()) {
                        iIntValue = ((Number) it.next()).intValue();
                        if (iIntValue == 0) {
                            p67Var = new p67(Integer.valueOf(R.drawable.ic_player_main_settings_2), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_main_settings_selected), null, 470);
                        } else if (iIntValue != 1) {
                            p67Var = new p67(Integer.valueOf(R.drawable.ic_player_color_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_color_settings_selected), null, 470);
                        } else {
                            p67Var = new p67(Integer.valueOf(R.drawable.ic_event_style_fx), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_event_style_fx_selected), null, 470);
                        }
                        arrayList.add(p67Var);
                    }
                    z3 = true;
                    ra3Var.k0(arrayList);
                    obj2 = arrayList;
                } else {
                    z3 = true;
                    obj2 = objO5;
                }
                List list6 = (List) obj2;
                lu4 lu4VarB = nt6.b(g96.b(iu4Var, list5.size()), 1.0f);
                iIndexOf = list5.indexOf(Integer.valueOf(i));
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                if (num == null) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | ((i11 <= 131072 && ra3Var.h(list5)) || (i6 & 196608) == 131072);
                objO = ra3Var.O();
                if (z6 || objO == obj) {
                    objO = new or0(z83Var, list5, 3);
                    ra3Var.k0(objO);
                }
                gt9.b(lu4VarB, list6, iIndexOf, ra4Var2, false, z4, false, (z83) objO, ra3Var, 0, 80);
                if (list.isEmpty()) {
                    ra3Var.p(false);
                    z12 = true;
                } else {
                    h5a.b(ra3Var, nt6.n(iu4Var, 14.0f));
                    i7 = i6 & 896;
                    if (i7 != 256) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    objO2 = ra3Var.O();
                    if (z7) {
                        obj3 = obj;
                    } else {
                        obj3 = obj;
                        if (objO2 == obj3) {
                            obj4 = objO2;
                        }
                        List list7 = (List) obj4;
                        strC = p6a.c(R.string.capsule_entry_animation, ra3Var);
                        lu4 lu4VarB2 = nt6.b(g96.b(iu4Var, list7.size()), 1.0f);
                        zF = ra3Var.f(strC);
                        objO3 = ra3Var.O();
                        if (zF || objO3 == obj3) {
                            objO3 = new m5(strC, 15);
                            ra3Var.k0(objO3);
                        }
                        lu4 lu4VarB3 = pk6.b(lu4VarB2, false, (z83) objO3);
                        iIndexOf2 = list.indexOf(num);
                        if (iIndexOf2 < 0) {
                            iIndexOf2 = 0;
                        }
                        if (num != null) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if ((i6 & 57344) == 16384) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (i7 != 256) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        z11 = z10 | z9;
                        objO4 = ra3Var.O();
                        if (z11 || objO4 == obj3) {
                            objO4 = new or0(z83Var2, list, 4);
                            ra3Var.k0(objO4);
                        }
                        z12 = true;
                        gt9.b(lu4VarB3, list7, iIndexOf2, ra4Var, false, z8, false, (z83) objO4, ra3Var, 0, 80);
                        ra3Var.p(false);
                    }
                    arrayList2 = new ArrayList(ye1.r(list, 10));
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        Iterator it3 = it2;
                        if (((Number) it2.next()).intValue() == 1) {
                            p67Var2 = new p67(Integer.valueOf(R.drawable.ic_event_other_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_event_other_settings_selected), null, 470);
                        } else {
                            p67Var2 = new p67(Integer.valueOf(R.drawable.ic_capsule_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_capsule_settings_selected), null, 470);
                        }
                        arrayList2.add(p67Var2);
                        it2 = it3;
                    }
                    ra3Var.k0(arrayList2);
                    obj4 = arrayList2;
                    List list8 = (List) obj4;
                    strC = p6a.c(R.string.capsule_entry_animation, ra3Var);
                    lu4 lu4VarB4 = nt6.b(g96.b(iu4Var, list8.size()), 1.0f);
                    zF = ra3Var.f(strC);
                    objO3 = ra3Var.O();
                    if (zF) {
                        objO3 = new m5(strC, 15);
                        ra3Var.k0(objO3);
                    } else {
                        objO3 = new m5(strC, 15);
                        ra3Var.k0(objO3);
                    }
                    lu4 lu4VarB5 = pk6.b(lu4VarB4, false, (z83) objO3);
                    iIndexOf2 = list.indexOf(num);
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = 0;
                    }
                    if (num != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if ((i6 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (i7 != 256) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    z11 = z10 | z9;
                    objO4 = ra3Var.O();
                    if (z11) {
                        objO4 = new or0(z83Var2, list, 4);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new or0(z83Var2, list, 4);
                        ra3Var.k0(objO4);
                    }
                    z12 = true;
                    gt9.b(lu4VarB5, list8, iIndexOf2, ra4Var, false, z8, false, (z83) objO4, ra3Var, 0, 80);
                    ra3Var.p(false);
                }
                ra3Var.p(z12);
                list4 = list5;
            } else {
                ra3Var.U();
                list4 = list3;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ov2
                    @Override // defpackage.n93
                    public final Object k(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        pv2.a(i, num, list, z83Var, z83Var2, list4, (ra3) obj5, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        list3 = list2;
        i4 = ShadeBlockUserService.DISABLE_EXPAND;
        i5 = i9 | i4;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i5 & 1, z)) {
            ra3Var.W();
            if ((i2 & 1) == 0) {
                if ((i3 & 32) != 0) {
                    i5 &= -458753;
                    list3 = a;
                }
            } else if ((i3 & 32) != 0) {
                i5 &= -458753;
                list3 = a;
            }
            list5 = list3;
            i6 = i5;
            ra3Var.q();
            ra4 ra4Var3 = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            long j2 = ((hn4) ra3Var.j(jn4.a)).a.D;
            if (zBooleanValue) {
                f = 0.45f;
            } else {
                f = 0.7f;
            }
            ra4Var = new ra4(null, null, null, new ef1(ef1.b(f, j2)), null, new ch2(8.0f), null, false, 439);
            iu4Var = iu4.b;
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i12 = st6.a;
            lu4 lu4VarE2 = nt6.e(lu4VarC2, 56.0f);
            f96 f96VarA2 = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarE2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA2);
            t58.e(m7a.Z, ra3Var, qk5VarL2);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            ra3Var.a0(1484984524);
            int i13 = (458752 & i6) ^ 196608;
            if (i13 <= 131072) {
            }
            Object objO6 = ra3Var.O();
            r67Var = r67.V;
            obj = wk1.a;
            if (z2) {
                arrayList = new ArrayList(ye1.r(list5, 10));
                it = list5.iterator();
                while (it.hasNext()) {
                    iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue == 0) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_player_main_settings_2), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_main_settings_selected), null, 470);
                    } else if (iIntValue != 1) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_player_color_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_color_settings_selected), null, 470);
                    } else {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_event_style_fx), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_event_style_fx_selected), null, 470);
                    }
                    arrayList.add(p67Var);
                }
                z3 = true;
                ra3Var.k0(arrayList);
                obj2 = arrayList;
            } else {
                arrayList = new ArrayList(ye1.r(list5, 10));
                it = list5.iterator();
                while (it.hasNext()) {
                    iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue == 0) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_player_main_settings_2), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_main_settings_selected), null, 470);
                    } else if (iIntValue != 1) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_player_color_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_color_settings_selected), null, 470);
                    } else {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_event_style_fx), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_event_style_fx_selected), null, 470);
                    }
                    arrayList.add(p67Var);
                }
                z3 = true;
                ra3Var.k0(arrayList);
                obj2 = arrayList;
            }
            List list9 = (List) obj2;
            lu4 lu4VarB6 = nt6.b(g96.b(iu4Var, list5.size()), 1.0f);
            iIndexOf = list5.indexOf(Integer.valueOf(i));
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            if (num == null) {
                z4 = z3;
            } else {
                z4 = false;
            }
            if ((i6 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z5 | ((i13 <= 131072 && ra3Var.h(list5)) || (i6 & 196608) == 131072);
            objO = ra3Var.O();
            if (z6) {
                objO = new or0(z83Var, list5, 3);
                ra3Var.k0(objO);
            } else {
                objO = new or0(z83Var, list5, 3);
                ra3Var.k0(objO);
            }
            gt9.b(lu4VarB6, list9, iIndexOf, ra4Var3, false, z4, false, (z83) objO, ra3Var, 0, 80);
            if (list.isEmpty()) {
                ra3Var.p(false);
                z12 = true;
            } else {
                h5a.b(ra3Var, nt6.n(iu4Var, 14.0f));
                i7 = i6 & 896;
                if (i7 != 256) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                objO2 = ra3Var.O();
                if (z7) {
                    obj3 = obj;
                    if (objO2 == obj3) {
                        obj4 = objO2;
                    }
                    List list10 = (List) obj4;
                    strC = p6a.c(R.string.capsule_entry_animation, ra3Var);
                    lu4 lu4VarB7 = nt6.b(g96.b(iu4Var, list10.size()), 1.0f);
                    zF = ra3Var.f(strC);
                    objO3 = ra3Var.O();
                    if (zF) {
                        objO3 = new m5(strC, 15);
                        ra3Var.k0(objO3);
                    } else {
                        objO3 = new m5(strC, 15);
                        ra3Var.k0(objO3);
                    }
                    lu4 lu4VarB8 = pk6.b(lu4VarB7, false, (z83) objO3);
                    iIndexOf2 = list.indexOf(num);
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = 0;
                    }
                    if (num != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if ((i6 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (i7 != 256) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    z11 = z10 | z9;
                    objO4 = ra3Var.O();
                    if (z11) {
                        objO4 = new or0(z83Var2, list, 4);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new or0(z83Var2, list, 4);
                        ra3Var.k0(objO4);
                    }
                    z12 = true;
                    gt9.b(lu4VarB8, list10, iIndexOf2, ra4Var, false, z8, false, (z83) objO4, ra3Var, 0, 80);
                    ra3Var.p(false);
                } else {
                    obj3 = obj;
                }
                arrayList2 = new ArrayList(ye1.r(list, 10));
                it2 = list.iterator();
                while (it2.hasNext()) {
                    Iterator it4 = it2;
                    if (((Number) it2.next()).intValue() == 1) {
                        p67Var2 = new p67(Integer.valueOf(R.drawable.ic_event_other_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_event_other_settings_selected), null, 470);
                    } else {
                        p67Var2 = new p67(Integer.valueOf(R.drawable.ic_capsule_settings), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_capsule_settings_selected), null, 470);
                    }
                    arrayList2.add(p67Var2);
                    it2 = it4;
                }
                ra3Var.k0(arrayList2);
                obj4 = arrayList2;
                List list11 = (List) obj4;
                strC = p6a.c(R.string.capsule_entry_animation, ra3Var);
                lu4 lu4VarB9 = nt6.b(g96.b(iu4Var, list11.size()), 1.0f);
                zF = ra3Var.f(strC);
                objO3 = ra3Var.O();
                if (zF) {
                    objO3 = new m5(strC, 15);
                    ra3Var.k0(objO3);
                } else {
                    objO3 = new m5(strC, 15);
                    ra3Var.k0(objO3);
                }
                lu4 lu4VarB10 = pk6.b(lu4VarB9, false, (z83) objO3);
                iIndexOf2 = list.indexOf(num);
                if (iIndexOf2 < 0) {
                    iIndexOf2 = 0;
                }
                if (num != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if ((i6 & 57344) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (i7 != 256) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                z11 = z10 | z9;
                objO4 = ra3Var.O();
                if (z11) {
                    objO4 = new or0(z83Var2, list, 4);
                    ra3Var.k0(objO4);
                } else {
                    objO4 = new or0(z83Var2, list, 4);
                    ra3Var.k0(objO4);
                }
                z12 = true;
                gt9.b(lu4VarB10, list11, iIndexOf2, ra4Var, false, z8, false, (z83) objO4, ra3Var, 0, 80);
                ra3Var.p(false);
            }
            ra3Var.p(z12);
            list4 = list5;
        } else {
            ra3Var.U();
            list4 = list3;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ov2
                @Override // defpackage.n93
                public final Object k(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    pv2.a(i, num, list, z83Var, z83Var2, list4, (ra3) obj5, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final pd4 b(boolean z, boolean z2) {
        pd4 pd4VarG = qz8.g();
        if (z) {
            pd4VarG.add(0);
        }
        if (z2) {
            pd4VarG.add(1);
        }
        return qz8.f(pd4VarG);
    }

    public static /* synthetic */ pd4 c(int i, boolean z) {
        if ((i & 2) != 0) {
            z = false;
        }
        return b(true, z);
    }
}
