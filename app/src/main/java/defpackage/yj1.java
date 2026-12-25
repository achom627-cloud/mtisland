package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yj1 implements p93 {
    public final /* synthetic */ int U;

    public /* synthetic */ yj1(int i) {
        this.U = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        long jB;
        long jH;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.U;
        int i8 = R.drawable.ic_notes_view_grid;
        iu4 iu4Var = iu4.b;
        boolean z = true;
        mm7 mm7Var = mm7.a;
        Object[] objArr = 0;
        switch (i7) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (ra3Var.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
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
                    lu4 lu4VarA = t70.a.a(iu4Var, ro3.Z);
                    String strC = p6a.c(iIntValue, ra3Var);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarA, ((hn4) ra3Var.j(i07Var)).a.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 130040);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ((Integer) obj4).getClass();
                return mm7Var;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                if ((iIntValue3 & 6) == 0) {
                    i = (ra3Var2.c(fFloatValue) ? 4 : 2) | iIntValue3;
                } else {
                    i = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i |= ra3Var2.c(fFloatValue2) ? 32 : 16;
                }
                if (ra3Var2.R(i & 1, (i & 147) != 146)) {
                    int i9 = i & 14;
                    int i10 = i & 112;
                    x1a.b(fFloatValue, fFloatValue2, ra3Var2, i & 126);
                    Integer numValueOf = Integer.valueOf(R.drawable.ic_cat_press_shadow);
                    if (xq7.H(p58.f(ra3Var2))) {
                        ra3Var2.a0(2045692227);
                        ra3Var2.p(false);
                        jB = ef1.i;
                    } else {
                        ra3Var2.a0(2045805501);
                        jB = ef1.b(0.16f, p58.f(ra3Var2).f);
                        ra3Var2.p(false);
                    }
                    ch5 ch5Var = new ch5(numValueOf, new ef1(jB));
                    Integer numValueOf2 = Integer.valueOf(R.drawable.ic_cat_press_button);
                    if (xq7.H(p58.f(ra3Var2))) {
                        ra3Var2.a0(2046311731);
                        jH = p58.f(ra3Var2).a;
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(2046448720);
                        jH = hw4.h(p58.f(ra3Var2).c, p58.f(ra3Var2).a, 0.45f);
                        ra3Var2.p(false);
                    }
                    List listL = qz8.l(ch5Var, new ch5(numValueOf2, new ef1(jH)), new ch5(Integer.valueOf(R.drawable.ic_cat_press_background), new ef1(p58.f(ra3Var2).D)), new ch5(Integer.valueOf(R.drawable.ic_cat_press_lines), new ef1(p58.f(ra3Var2).f)));
                    boolean z2 = (i9 == 4) | (i10 == 32 ? z : false);
                    Object objO = ra3Var2.O();
                    if (z2 || objO == wk1.a) {
                        objO = new tj1(fFloatValue, fFloatValue2, objArr == true ? 1 : 0);
                        ra3Var2.k0(objO);
                    }
                    x1a.e(listL, j89.b(iu4Var, (z83) objO), ra3Var2, 48);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 3:
                k21 k21Var = (k21) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ra3 ra3Var3 = (ra3) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                k21Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | ((iIntValue4 & 8) == 0 ? ra3Var3.f(k21Var) : ra3Var3.h(k21Var) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ra3Var3.g(zBooleanValue) ? 32 : 16;
                }
                if (ra3Var3.R(i2 & 1, (i2 & 147) != 146)) {
                    g77 g77Var = k21.h1;
                    no8.b(k21Var, zBooleanValue, 0, null, false, ra3Var3, (i2 & 14) | 24584 | (i2 & 112), 12);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 4:
                a55 a55Var = (a55) obj2;
                ra3 ra3Var4 = (ra3) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                a55Var.getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= ra3Var4.d(a55Var.ordinal()) ? 32 : 16;
                }
                if (ra3Var4.R(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    lu4 lu4VarM = ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, 8.0f, 16.0f, 0.0f, 8);
                    int iOrdinal = a55Var.ordinal();
                    if (iOrdinal == 0) {
                        i3 = R.string.capsule_notes_action_write_hint;
                    } else if (iOrdinal == 1) {
                        i3 = R.string.capsule_notes_action_voice_hint;
                    } else {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return null;
                        }
                        i3 = R.string.capsule_notes_action_open_hint;
                    }
                    String strC2 = p6a.c(i3, ra3Var4);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarM, ((hn4) ra3Var4.j(i07Var2)).a.f, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var2)).b.o, ra3Var4, 0, 0, 130040);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 5:
                j21 j21Var = (j21) obj2;
                ra3 ra3Var5 = (ra3) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ra3Var5.d(j21Var == null ? -1 : j21Var.ordinal()) ? 32 : 16;
                }
                if (ra3Var5.R(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    uq3.b(r89.b(j21Var != null ? i70.b(j21Var) : R.drawable.ic_gesture_none, ra3Var5, 0), null, nt6.i(iu4Var, 20.0f), 0L, ra3Var5, 440, 8);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 6:
                g65 g65Var = (g65) obj2;
                ra3 ra3Var6 = (ra3) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                g65Var.getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= ra3Var6.d(g65Var.ordinal()) ? 32 : 16;
                }
                if (ra3Var6.R(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    int iOrdinal2 = g65Var.ordinal();
                    if (iOrdinal2 == 0) {
                        i4 = R.drawable.ic_notes_view_all;
                    } else if (iOrdinal2 == 1) {
                        i4 = R.drawable.ic_notes_view_by_type;
                    } else {
                        if (iOrdinal2 != 2) {
                            ev2.m();
                            return null;
                        }
                        i4 = R.drawable.ic_notes_view_grid;
                    }
                    uq3.b(r89.b(i4, ra3Var6, 0), null, null, 0L, ra3Var6, 56, 12);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 7:
                String str = (String) obj2;
                ra3 ra3Var7 = (ra3) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                str.getClass();
                if ((iIntValue8 & 48) == 0) {
                    iIntValue8 |= ra3Var7.f(str) ? 32 : 16;
                }
                if (ra3Var7.R(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                    nc7.b(str, null, 0L, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var7.j(jn4.a)).b.m, ra3Var7, ((iIntValue8 >> 3) & 14) | 1572864, 0, 131006);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 8:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var8 = (ra3) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue9 & 48) == 0) {
                    iIntValue9 |= ra3Var8.g(zBooleanValue2) ? 32 : 16;
                }
                if (ra3Var8.R(iIntValue9 & 1, (iIntValue9 & 145) != 144)) {
                    uq3.b(r89.b(zBooleanValue2 ? R.drawable.ic_pause_default : R.drawable.ic_play_default, ra3Var8, 0), p6a.c(zBooleanValue2 ? R.string.accessibility_pause : R.string.accessibility_play, ra3Var8), nt6.i(iu4Var, 20.0f), ((hn4) ra3Var8.j(jn4.a)).a.b, ra3Var8, 392, 0);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 9:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var9 = (ra3) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue10 & 48) == 0) {
                    iIntValue10 |= ra3Var9.g(zBooleanValue3) ? 32 : 16;
                }
                if (!ra3Var9.R(iIntValue10 & 1, (iIntValue10 & 145) != 144)) {
                    ra3Var9.U();
                } else if (zBooleanValue3) {
                    ra3Var9.a0(1631319790);
                    wa9.a(nt6.i(iu4Var, 20.0f), ((hn4) ra3Var9.j(jn4.a)).a.s, null, ra3Var9, 6);
                    ra3Var9.p(false);
                } else {
                    ra3Var9.a0(1631324439);
                    uq3.b(r89.b(R.drawable.ic_note_transcribe, ra3Var9, 0), null, nt6.i(iu4Var, 20.0f), ((hn4) ra3Var9.j(jn4.a)).a.s, ra3Var9, 440, 0);
                    ra3Var9.p(false);
                }
                return mm7Var;
            case 10:
                k21 k21Var2 = (k21) obj;
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var10 = (ra3) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                k21Var2.getClass();
                if ((iIntValue11 & 6) == 0) {
                    i5 = iIntValue11 | ((iIntValue11 & 8) == 0 ? ra3Var10.f(k21Var2) : ra3Var10.h(k21Var2) ? 4 : 2);
                } else {
                    i5 = iIntValue11;
                }
                if ((iIntValue11 & 48) == 0) {
                    i5 |= ra3Var10.g(zBooleanValue4) ? 32 : 16;
                }
                if (ra3Var10.R(i5 & 1, (i5 & 147) != 146)) {
                    g77 g77Var2 = k21.h1;
                    no8.b(k21Var2, zBooleanValue4, 0, null, false, ra3Var10, (i5 & 14) | 24584 | (i5 & 112), 12);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 11:
                k21 k21Var3 = (k21) obj;
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var11 = (ra3) obj3;
                int iIntValue12 = ((Integer) obj4).intValue();
                k21Var3.getClass();
                if ((iIntValue12 & 6) == 0) {
                    i6 = ((iIntValue12 & 8) == 0 ? ra3Var11.f(k21Var3) : ra3Var11.h(k21Var3) ? 4 : 2) | iIntValue12;
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= ra3Var11.g(zBooleanValue5) ? 32 : 16;
                }
                if (ra3Var11.R(i6 & 1, (i6 & 147) != 146)) {
                    g77 g77Var3 = k21.h1;
                    ee9.c(k21Var3, zBooleanValue5, null, ra3Var11, (i6 & 14) | 8 | (i6 & 112));
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 12:
                String str2 = (String) obj2;
                ra3 ra3Var12 = (ra3) obj3;
                int iIntValue13 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                str2.getClass();
                if ((iIntValue13 & 48) == 0) {
                    iIntValue13 |= ra3Var12.f(str2) ? 32 : 16;
                }
                if (ra3Var12.R(iIntValue13 & 1, (iIntValue13 & 145) != 144)) {
                    i07 i07Var3 = jn4.a;
                    nc7.b(str2, null, ((hn4) ra3Var12.j(i07Var3)).a.a, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((hn4) ra3Var12.j(i07Var3)).b.h, ra3Var12, (iIntValue13 >> 3) & 14, 24960, 110586);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 13:
                String str3 = (String) obj2;
                ra3 ra3Var13 = (ra3) obj3;
                int iIntValue14 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                str3.getClass();
                if ((iIntValue14 & 48) == 0) {
                    iIntValue14 |= ra3Var13.f(str3) ? 32 : 16;
                }
                if (ra3Var13.R(iIntValue14 & 1, (iIntValue14 & 145) != 144)) {
                    i07 i07Var4 = jn4.a;
                    nc7.b(str3, null, ((hn4) ra3Var13.j(i07Var4)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var13.j(i07Var4)).b.h, ra3Var13, (iIntValue14 >> 3) & 14, 24576, 114682);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            case 14:
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var14 = (ra3) obj3;
                int iIntValue15 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue15 & 48) == 0) {
                    iIntValue15 |= ra3Var14.g(zBooleanValue6) ? 32 : 16;
                }
                if (ra3Var14.R(iIntValue15 & 1, (iIntValue15 & 145) != 144)) {
                    if (!zBooleanValue6) {
                        i8 = R.drawable.ic_notes_view_all;
                    }
                    uq3.b(r89.b(i8, ra3Var14, 0), null, null, 0L, ra3Var14, 56, 12);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            case 15:
                Integer num = (Integer) obj2;
                ra3 ra3Var15 = (ra3) obj3;
                int iIntValue16 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue16 & 48) == 0) {
                    iIntValue16 |= ra3Var15.f(num) ? 32 : 16;
                }
                if (!ra3Var15.R(iIntValue16 & 1, (iIntValue16 & 145) != 144)) {
                    ra3Var15.U();
                } else if (num != null) {
                    ra3Var15.a0(-740785647);
                    lu4 lu4VarM2 = ze9.m(iu4.b, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                    String strC3 = p6a.c(num.intValue(), ra3Var15);
                    i07 i07Var5 = jn4.a;
                    nc7.b(strC3, lu4VarM2, ((hn4) ra3Var15.j(i07Var5)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var15.j(i07Var5)).b.h, ra3Var15, 0, 24576, 114680);
                    ra3Var15.p(false);
                } else {
                    ra3Var15.a0(-740516567);
                    ra3Var15.p(false);
                }
                return mm7Var;
            case 16:
                String str4 = (String) obj2;
                ra3 ra3Var16 = (ra3) obj3;
                int iIntValue17 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                str4.getClass();
                if ((iIntValue17 & 48) == 0) {
                    iIntValue17 |= ra3Var16.f(str4) ? 32 : 16;
                }
                if (ra3Var16.R(iIntValue17 & 1, (iIntValue17 & 145) != 144)) {
                    lu4 lu4VarP = nt6.p(iu4Var, 3);
                    i07 i07Var6 = jn4.a;
                    hd7 hd7Var = ((hn4) ra3Var16.j(i07Var6)).b.h;
                    ra3Var16.a0(-724657504);
                    long j = ((hn4) ra3Var16.j(i07Var6)).a.a;
                    ra3Var16.p(false);
                    nc7.b(str4, lu4VarP, j, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, hd7Var, ra3Var16, ((iIntValue17 >> 3) & 14) | 48, 24960, 110584);
                } else {
                    ra3Var16.U();
                }
                return mm7Var;
            default:
                return new hm5((xq1) obj, (Context) obj2, (yj6) obj3, (kf4) obj4);
        }
    }
}
