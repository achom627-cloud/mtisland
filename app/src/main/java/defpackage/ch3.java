package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ch3 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;

    public /* synthetic */ ch3(int i, boolean z) {
        this.U = i;
        this.V = z;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        boolean z = false;
        final int i2 = 1;
        boolean z2 = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    nc7.b(p6a.c(z2 ? R.string.events_disable_all : R.string.events_enable_all, ra3Var), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var, 0, 0, 262142);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    final Context context = (Context) ra3Var2.j(id.b);
                    Object objO = ra3Var2.O();
                    Object obj4 = objO;
                    if (objO == lo8Var) {
                        i35 i35Var = new i35(12);
                        ra3Var2.k0(i35Var);
                        obj4 = i35Var;
                    }
                    z83 z83Var = (z83) obj4;
                    Object objO2 = ra3Var2.O();
                    Object obj5 = objO2;
                    if (objO2 == lo8Var) {
                        i35 i35Var2 = new i35(13);
                        ra3Var2.k0(i35Var2);
                        obj5 = i35Var2;
                    }
                    final kl0 kl0VarD = s49.d("android.permission.RECORD_AUDIO", z83Var, (z83) obj5, ra3Var2, 438);
                    boolean z3 = z2 && !kl0VarD.a;
                    boolean zF = ra3Var2.f(kl0VarD) | ra3Var2.h(context);
                    Object objO3 = ra3Var2.O();
                    Object obj6 = objO3;
                    if (zF || objO3 == lo8Var) {
                        x83 x83Var = new x83() { // from class: w45
                            @Override // defpackage.x83
                            public final Object c() {
                                int i3 = i2;
                                mm7 mm7Var2 = mm7.a;
                                Context context2 = context;
                                kl0 kl0Var = kl0VarD;
                                switch (i3) {
                                    case 0:
                                        ((z83) kl0Var.b).n(context2);
                                        break;
                                    default:
                                        ((z83) kl0Var.b).n(context2);
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var2.k0(x83Var);
                        obj6 = x83Var;
                    }
                    ia9.a(z3, R.drawable.ic_note_voice, R.string.voice_note_permission_description, (x83) obj6, ra3Var2, 0);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    final Context context2 = (Context) ra3Var3.j(id.b);
                    String str = Build.VERSION.SDK_INT >= 33 ? "android.permission.POST_NOTIFICATIONS" : null;
                    Object objO4 = ra3Var3.O();
                    Object obj7 = objO4;
                    if (objO4 == lo8Var) {
                        i35 i35Var3 = new i35(10);
                        ra3Var3.k0(i35Var3);
                        obj7 = i35Var3;
                    }
                    z83 z83Var2 = (z83) obj7;
                    Object objO5 = ra3Var3.O();
                    Object obj8 = objO5;
                    if (objO5 == lo8Var) {
                        i35 i35Var4 = new i35(11);
                        ra3Var3.k0(i35Var4);
                        obj8 = i35Var4;
                    }
                    final kl0 kl0VarD2 = s49.d(str, z83Var2, (z83) obj8, ra3Var3, 432);
                    boolean z4 = z2 && !kl0VarD2.a;
                    boolean zF2 = ra3Var3.f(kl0VarD2) | ra3Var3.h(context2);
                    Object objO6 = ra3Var3.O();
                    Object obj9 = objO6;
                    if (zF2 || objO6 == lo8Var) {
                        final int i3 = z ? 1 : 0;
                        x83 x83Var2 = new x83() { // from class: w45
                            @Override // defpackage.x83
                            public final Object c() {
                                int i4 = i3;
                                mm7 mm7Var2 = mm7.a;
                                Context context3 = context2;
                                kl0 kl0Var = kl0VarD2;
                                switch (i4) {
                                    case 0:
                                        ((z83) kl0Var.b).n(context3);
                                        break;
                                    default:
                                        ((z83) kl0Var.b).n(context3);
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var3.k0(x83Var2);
                        obj9 = x83Var2;
                    }
                    ia9.a(z4, R.drawable.ic_notification, R.string.voice_note_notification_permission_description, (x83) obj9, ra3Var3, 0);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                vn4Var.getClass();
                nn4Var.getClass();
                long j = ((in1) obj3).a;
                boolean zD = in1.d(j);
                lr2 lr2Var = lr2.U;
                if (!zD || !in1.c(j)) {
                    tl5 tl5VarE = nn4Var.e(j);
                    return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2Var, new d0(tl5VarE, 14));
                }
                final int iH = in1.h(j);
                final int iG = in1.g(j);
                final int iCeil = z2 ? (int) Math.ceil((float) Math.hypot(iH, iG)) : Math.max(iH, iG);
                if (((iCeil >= 0 ? (char) 1 : (char) 0) & (iCeil >= 0 ? (char) 1 : (char) 0)) == 0) {
                    xv3.a("width and height must be >= 0");
                }
                final tl5 tl5VarE2 = nn4Var.e(jn1.h(iCeil, iCeil, iCeil, iCeil));
                return vn4Var.p0(iH, iG, lr2Var, new z83() { // from class: bo5
                    @Override // defpackage.z83
                    public final Object n(Object obj10) {
                        sl5 sl5Var = (sl5) obj10;
                        sl5Var.getClass();
                        int i4 = iH;
                        int i5 = iCeil;
                        int i6 = (iG - i5) / 2;
                        sl5Var.i(tl5VarE2, (i4 - i5) / 2, i6, 0.0f);
                        return mm7.a;
                    }
                });
            case 4:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    uq3.a(no8.e(R.drawable.ic_shuffle, ra3Var4, 6), null, null, 0L, ra3Var4, 48, 12);
                    qz6 qz6VarB = wj.b(z2 ? 0.0f : 1.0f, null, "randomLabel", ra3Var4, 3072, 22);
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL = ra3Var4.l();
                    lu4 lu4VarD = x29.d(ra3Var4, lu4VarM);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(u64.M0);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, sn4VarD);
                    t58.e(m7a.Z, ra3Var4, qk5VarL);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD);
                    boolean zF3 = ra3Var4.f(qz6VarB);
                    Object objO7 = ra3Var4.O();
                    Object obj10 = objO7;
                    if (zF3 || objO7 == lo8Var) {
                        yq yqVar = new yq(qz6VarB, 16);
                        ra3Var4.k0(yqVar);
                        obj10 = yqVar;
                    }
                    nc7.b(p6a.c(R.string.player_template_random, ra3Var4), j89.b(iu4Var, (z83) obj10), 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ra3Var4, 0, 27648, 237564);
                    boolean zF4 = ra3Var4.f(qz6VarB);
                    Object objO8 = ra3Var4.O();
                    Object obj11 = objO8;
                    if (zF4 || objO8 == lo8Var) {
                        yq yqVar2 = new yq(qz6VarB, 17);
                        ra3Var4.k0(yqVar2);
                        obj11 = yqVar2;
                    }
                    nc7.b(p6a.c(R.string.player_template_another, ra3Var4), j89.b(iu4Var, (z83) obj11), 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ra3Var4, 0, 27648, 237564);
                    ra3Var4.p(true);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 5:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    if (z2) {
                        ra3Var5.a0(-118451665);
                        zg5 zg5VarB = r89.b(R.drawable.ic_crown_2, ra3Var5, 0);
                        iu4 iu4Var2 = iu4.b;
                        uq3.b(zg5VarB, null, nt6.i(iu4Var2, 18.0f), 0L, ra3Var5, 440, 8);
                        o70.a(ze9.m(iu4Var2, 8.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var5, 6);
                        ra3Var5.p(false);
                    } else {
                        ra3Var5.a0(-118278685);
                        ra3Var5.p(false);
                    }
                    nc7.b(p6a.c(R.string.player_templates_apply, ra3Var5), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ra3Var5, 0, 27648, 237566);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            default:
                zf zfVar = (zf) obj;
                zfVar.getClass();
                ((d64) obj3).getClass();
                long j2 = ((ht6) obj2).a;
                int i4 = (int) (j2 >> 32);
                float fIntBitsToFloat = Float.intBitsToFloat(i4) / 48.0f;
                float f = 23.0f * fIntBitsToFloat;
                float f2 = 8.0f * fIntBitsToFloat;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                Float fValueOf = Float.valueOf(0.0f);
                ch5 ch5Var = new ch5(fValueOf, fValueOf);
                Float fValueOf2 = Float.valueOf(25.0f);
                for (ch5 ch5Var2 : qz8.l(ch5Var, new ch5(fValueOf2, fValueOf), new ch5(fValueOf, fValueOf2))) {
                    float fFloatValue = ((Number) ch5Var2.U).floatValue() * fIntBitsToFloat;
                    float fFloatValue2 = ((Number) ch5Var2.V).floatValue() * fIntBitsToFloat;
                    zf.c(zfVar, py9.c(fFloatValue, fFloatValue2, fFloatValue + f, fFloatValue2 + f, jFloatToRawIntBits));
                }
                if (z2) {
                    int i5 = (int) (j2 & 4294967295L);
                    x16 x16VarB = nv9.b(Float.intBitsToFloat(i5) / 3.5f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5) / 2.0f)) & 4294967295L));
                    if (zfVar.b == null) {
                        zfVar.b = new RectF();
                    }
                    RectF rectF = zfVar.b;
                    rectF.getClass();
                    rectF.set(x16VarB.a, x16VarB.b, x16VarB.c, x16VarB.d);
                    Path path = zfVar.a;
                    RectF rectF2 = zfVar.b;
                    rectF2.getClass();
                    path.addOval(rectF2, bg.b(zi5.U));
                }
                return mm7Var;
        }
    }
}
