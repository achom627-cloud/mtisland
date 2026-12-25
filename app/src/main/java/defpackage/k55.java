package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k55 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ q65 W;
    public final /* synthetic */ q05 X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ boolean f0;
    public final /* synthetic */ qz6 g0;
    public final /* synthetic */ qz6 h0;
    public final /* synthetic */ qz6 i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ Resources l0;
    public final /* synthetic */ oy4 m0;
    public final /* synthetic */ qz6 n0;
    public final /* synthetic */ qz6 o0;
    public final /* synthetic */ qz6 p0;
    public final /* synthetic */ oy4 q0;
    public final /* synthetic */ oy4 r0;

    public /* synthetic */ k55(float f, q65 q65Var, q05 q05Var, qz6 qz6Var, qz6 qz6Var2, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, boolean z, boolean z2, boolean z3, qz6 qz6Var3, qz6 qz6Var4, qz6 qz6Var5, boolean z4, Context context, Resources resources, oy4 oy4Var4, qz6 qz6Var6, qz6 qz6Var7, qz6 qz6Var8, oy4 oy4Var5, oy4 oy4Var6, int i) {
        this.U = i;
        this.V = f;
        this.W = q65Var;
        this.X = q05Var;
        this.Y = qz6Var;
        this.Z = qz6Var2;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.c0 = oy4Var3;
        this.d0 = z;
        this.e0 = z2;
        this.f0 = z3;
        this.g0 = qz6Var3;
        this.h0 = qz6Var4;
        this.i0 = qz6Var5;
        this.j0 = z4;
        this.k0 = context;
        this.l0 = resources;
        this.m0 = oy4Var4;
        this.n0 = qz6Var6;
        this.o0 = qz6Var7;
        this.p0 = qz6Var8;
        this.q0 = oy4Var5;
        this.r0 = oy4Var6;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        String displayLanguage;
        Locale locale;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    rk3.b(nt6.c, i29.c(-801270105, new k55(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, 1), ra3Var), ra3Var, 54);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, xz2Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    final q05 q05Var = this.X;
                    final q65 q65Var = this.W;
                    final qz6 qz6Var = this.Y;
                    final qz6 qz6Var2 = this.Z;
                    final oy4 oy4Var = this.a0;
                    final oy4 oy4Var2 = this.b0;
                    final oy4 oy4Var3 = this.c0;
                    final boolean z = this.d0;
                    final boolean z2 = this.e0;
                    final boolean z3 = this.f0;
                    final qz6 qz6Var3 = this.g0;
                    final qz6 qz6Var4 = this.h0;
                    final qz6 qz6Var5 = this.i0;
                    final boolean z4 = this.j0;
                    final Context context = this.k0;
                    final Resources resources = this.l0;
                    final oy4 oy4Var4 = this.m0;
                    g69.b(i29.c(1378382617, new o93() { // from class: o55
                        @Override // defpackage.o93
                        public final Object h(Object obj3, Object obj4, Object obj5) {
                            final ih1 ih1Var = (ih1) obj3;
                            ra3 ra3Var3 = (ra3) obj4;
                            int iIntValue3 = ((Integer) obj5).intValue();
                            ih1Var.getClass();
                            if ((iIntValue3 & 6) == 0) {
                                iIntValue3 |= ra3Var3.f(ih1Var) ? 4 : 2;
                            }
                            boolean zR = ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18);
                            mm7 mm7Var2 = mm7.a;
                            if (!zR) {
                                ra3Var3.U();
                                return mm7Var2;
                            }
                            final q05 q05Var2 = q05Var;
                            boolean zH = ra3Var3.h(q05Var2);
                            Object objO = ra3Var3.O();
                            lo8 lo8Var = wk1.a;
                            if (zH || objO == lo8Var) {
                                objO = new ak4(q05Var2, 8);
                                ra3Var3.k0(objO);
                            }
                            x83 x83Var = (x83) objO;
                            boolean zH2 = ra3Var3.h(q05Var2);
                            Object objO2 = ra3Var3.O();
                            if (zH2 || objO2 == lo8Var) {
                                objO2 = new ak4(q05Var2, 9);
                                ra3Var3.k0(objO2);
                            }
                            final q65 q65Var2 = q65Var;
                            k49.a(R.string.gesture_action_capsule_notes, true, x83Var, (x83) objO2, i29.c(-2033841492, new z65(q65Var2, qz6Var, qz6Var2, oy4Var, oy4Var2), ra3Var3), ra3Var3, 196656, 0);
                            final int i2 = (ie6.e(ra3Var3) ? 2 : 1) * 2;
                            final List list = (List) oy4Var3.getValue();
                            if (list == null) {
                                return mm7Var2;
                            }
                            Boolean boolValueOf = Boolean.valueOf(list.isEmpty());
                            final oy4 oy4Var5 = oy4Var4;
                            final qz6 qz6Var6 = qz6Var3;
                            final qz6 qz6Var7 = qz6Var4;
                            final qz6 qz6Var8 = qz6Var5;
                            final Context context2 = context;
                            final Resources resources2 = resources;
                            final boolean z5 = z;
                            final boolean z6 = z2;
                            final boolean z7 = z3;
                            final boolean z8 = z4;
                            ln4.b(boolValueOf, null, null, null, "notesEmpty", null, i29.c(375621788, new p93() { // from class: t55
                                @Override // defpackage.p93
                                public final Object s(Object obj6, Object obj7, Object obj8, Object obj9) {
                                    boolean zBooleanValue = ((Boolean) obj7).booleanValue();
                                    ra3 ra3Var4 = (ra3) obj8;
                                    int iIntValue4 = ((Integer) obj9).intValue();
                                    ((lk) obj6).getClass();
                                    if ((iIntValue4 & 48) == 0) {
                                        iIntValue4 |= ra3Var4.g(zBooleanValue) ? 32 : 16;
                                    }
                                    if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                        ra3Var4.U();
                                    } else if (zBooleanValue) {
                                        ra3Var4.a0(1758918794);
                                        rc9.i(0, ra3Var4);
                                        ra3Var4.p(false);
                                    } else {
                                        ra3Var4.a0(195296817);
                                        final boolean z9 = z5;
                                        bz6 bz6Var = new bz6((z9 ? 2 : 1) * (ie6.e(ra3Var4) ? 2 : 1));
                                        lu4 lu4VarO = x79.o(nt6.c, st6.d / 2.0f);
                                        wf5 wf5VarD = ze9.d(16.0f, 0.0f, 16.0f, x79.h(ra3Var4) + 170.0f, 2);
                                        ls lsVar = new ls(16.0f, true, new ev2(2));
                                        final boolean z10 = z6;
                                        boolean zG = ra3Var4.g(z10);
                                        final boolean z11 = z7;
                                        boolean zG2 = zG | ra3Var4.g(z11) | ra3Var4.g(z9);
                                        final qz6 qz6Var9 = qz6Var6;
                                        boolean zF = zG2 | ra3Var4.f(qz6Var9);
                                        final q65 q65Var3 = q65Var2;
                                        boolean zH3 = zF | ra3Var4.h(q65Var3);
                                        final qz6 qz6Var10 = qz6Var7;
                                        boolean zF2 = zH3 | ra3Var4.f(qz6Var10);
                                        final qz6 qz6Var11 = qz6Var8;
                                        boolean zF3 = zF2 | ra3Var4.f(qz6Var11);
                                        final boolean z12 = z8;
                                        boolean zG3 = zF3 | ra3Var4.g(z12);
                                        final q05 q05Var3 = q05Var2;
                                        boolean zH4 = zG3 | ra3Var4.h(q05Var3);
                                        final ih1 ih1Var2 = ih1Var;
                                        boolean zF4 = zH4 | ra3Var4.f(ih1Var2);
                                        final Context context3 = context2;
                                        boolean zH5 = zF4 | ra3Var4.h(context3);
                                        final Resources resources3 = resources2;
                                        boolean zH6 = zH5 | ra3Var4.h(resources3);
                                        final int i3 = i2;
                                        boolean zD = zH6 | ra3Var4.d(i3);
                                        final List list2 = list;
                                        boolean zH7 = zD | ra3Var4.h(list2);
                                        Object objO3 = ra3Var4.O();
                                        if (zH7 || objO3 == wk1.a) {
                                            final oy4 oy4Var6 = oy4Var5;
                                            z83 z83Var = new z83() { // from class: w55
                                                @Override // defpackage.z83
                                                public final Object n(Object obj10) {
                                                    boolean z13;
                                                    ea4 ea4Var = (ea4) obj10;
                                                    ea4Var.getClass();
                                                    ea4.g(ea4Var, "notes_gestures_hint", t29.a);
                                                    boolean z14 = z10;
                                                    boolean z15 = z11;
                                                    if (z14 && !z15) {
                                                        ea4.g(ea4Var, "notes_title", t29.b);
                                                    }
                                                    List list3 = list2;
                                                    boolean z16 = z9;
                                                    int i4 = i3;
                                                    q65 q65Var4 = q65Var3;
                                                    boolean z17 = z12;
                                                    qz6 qz6Var12 = qz6Var9;
                                                    oy4 oy4Var7 = oy4Var6;
                                                    qz6 qz6Var13 = qz6Var10;
                                                    qz6 qz6Var14 = qz6Var11;
                                                    q05 q05Var4 = q05Var3;
                                                    ih1 ih1Var3 = ih1Var2;
                                                    Context context4 = context3;
                                                    Resources resources4 = resources3;
                                                    if (z15) {
                                                        ArrayList arrayList = new ArrayList();
                                                        ArrayList arrayList2 = new ArrayList();
                                                        for (Object obj11 : list3) {
                                                            boolean z18 = z16;
                                                            if (((r45) obj11).a()) {
                                                                arrayList.add(obj11);
                                                            } else {
                                                                arrayList2.add(obj11);
                                                            }
                                                            z16 = z18;
                                                        }
                                                        boolean z19 = z16;
                                                        if (arrayList.isEmpty()) {
                                                            z13 = z19;
                                                        } else {
                                                            ea4.g(ea4Var, "notes_section_voice", t29.c);
                                                            z13 = z19;
                                                            rc9.l(ea4Var, z13, i4, q65Var4, z17, qz6Var12, oy4Var7, qz6Var13, qz6Var14, q05Var4, ih1Var3, context4, resources4, arrayList);
                                                        }
                                                        if (!arrayList2.isEmpty()) {
                                                            ea4.g(ea4Var, "notes_section_text", t29.d);
                                                            rc9.l(ea4Var, z13, i4, q65Var4, z17, qz6Var12, oy4Var7, qz6Var13, qz6Var14, q05Var4, ih1Var3, context4, resources4, arrayList2);
                                                        }
                                                    } else {
                                                        rc9.l(ea4Var, z16, i4, q65Var4, z17, qz6Var12, oy4Var7, qz6Var13, qz6Var14, q05Var4, ih1Var3, context4, resources4, list3);
                                                    }
                                                    return mm7.a;
                                                }
                                            };
                                            ra3Var4.k0(z83Var);
                                            objO3 = z83Var;
                                        }
                                        o9a.a(bz6Var, lu4VarO, null, wf5VarD, lsVar, null, false, null, (z83) objO3, ra3Var4, 0);
                                        ra3Var4.p(false);
                                    }
                                    return mm7.a;
                                }
                            }, ra3Var3), ra3Var3, 1597440, 46);
                            return mm7Var2;
                        }
                    }, ra3Var2), ra3Var2, 6);
                    qz6 qz6Var6 = this.n0;
                    r45 r45Var = (r45) qz6Var6.getValue();
                    qz6 qz6Var7 = this.o0;
                    qz6 qz6Var8 = this.p0;
                    boolean z5 = (r45Var != null || ((Boolean) qz6Var7.getValue()).booleanValue() || ((List) qz6Var8.getValue()) == null) ? false : true;
                    b30 b30Var = ro3.c0;
                    t70 t70Var = t70.a;
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarA = t70Var.a(iu4Var, b30Var);
                    float f = this.V + 20.0f;
                    do4.d(z5, ze9.m(lu4VarA, 16.0f, 0.0f, 16.0f, f, 2), ts2.e(null, 3).a(ts2.h(null, 0.9f, 5)), ts2.g(null, 3).a(ts2.i(null, 0.9f, 5)), null, i29.c(-975055735, new p55(qz6Var8, this.q0, 0), ra3Var2), ra3Var2, 200064, 16);
                    boolean z6 = ((List) qz6Var8.getValue()) != null;
                    lu4 lu4VarA2 = t70Var.a(iu4Var, ro3.d0);
                    int i2 = st6.a;
                    do4.d(z6, ze9.m(lu4VarA2, 0.0f, 0.0f, 16.0f, f + 56.0f + 12.0f, 3), ts2.e(null, 3).a(ts2.h(null, 0.9f, 5)), ts2.g(null, 3).a(ts2.i(null, 0.9f, 5)), null, i29.c(1108048370, new q55(this.r0, 0), ra3Var2), ra3Var2, 200064, 16);
                    mv7 mv7Var = (mv7) qz6Var.getValue();
                    if (mv7Var == null || (locale = mv7Var.a) == null || (displayLanguage = locale.getDisplayLanguage()) == null) {
                        displayLanguage = null;
                    } else if (displayLanguage.length() > 0) {
                        displayLanguage = ((Object) n58.f(displayLanguage.charAt(0))) + displayLanguage.substring(1);
                    }
                    if (displayLanguage == null) {
                        displayLanguage = "";
                    }
                    boolean z7 = ((Boolean) qz6Var7.getValue()).booleanValue() && ((r45) qz6Var6.getValue()) == null;
                    lu4 lu4VarM = ze9.m(t70Var.a(iu4Var, b30Var), 16.0f, 0.0f, 16.0f, f, 2);
                    String strD = p6a.d(R.string.notes_transcribe_failed_hint, new Object[]{displayLanguage}, ra3Var2);
                    boolean zH = ra3Var2.h(q65Var);
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new r55(q65Var, oy4Var, 0);
                        ra3Var2.k0(objO);
                    }
                    em7.b(z7, R.string.notes_transcribe_failed_hint, lu4VarM, R.drawable.ic_note_transcribe, strD, (x83) objO, ra3Var2, 0, 0);
                    boolean z8 = ((r45) qz6Var6.getValue()) != null;
                    lu4 lu4VarM2 = ze9.m(t70Var.a(iu4Var, b30Var), 0.0f, 0.0f, 0.0f, f, 7);
                    boolean zH2 = ra3Var2.h(q65Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new s55(q65Var, 0);
                        ra3Var2.k0(objO2);
                    }
                    em7.b(z8, R.string.note_undo_delete, lu4VarM2, 0, null, (x83) objO2, ra3Var2, 0, 24);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }
}
