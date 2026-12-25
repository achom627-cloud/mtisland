package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.MotionEvent;
import com.pryshedko.mtisland.R;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s61 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ s61(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026c  */
    /* JADX WARN: Code duplicated, block: B:103:0x027b  */
    /* JADX WARN: Code duplicated, block: B:126:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:129:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:131:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:137:0x0302  */
    /* JADX WARN: Code duplicated, block: B:142:0x0317  */
    /* JADX WARN: Code duplicated, block: B:144:0x031f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0321  */
    /* JADX WARN: Code duplicated, block: B:147:0x0329  */
    /* JADX WARN: Code duplicated, block: B:148:0x032b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0331  */
    /* JADX WARN: Code duplicated, block: B:151:0x0333  */
    /* JADX WARN: Code duplicated, block: B:153:0x033b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0344  */
    /* JADX WARN: Code duplicated, block: B:161:0x0355  */
    /* JADX WARN: Code duplicated, block: B:163:0x0364  */
    /* JADX WARN: Code duplicated, block: B:216:0x0463  */
    /* JADX WARN: Code duplicated, block: B:217:0x0465  */
    /* JADX WARN: Code duplicated, block: B:342:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x0200  */
    /* JADX WARN: Code duplicated, block: B:76:0x020f  */
    /* JADX WARN: Code duplicated, block: B:98:0x025b  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object value;
        ch5 ch5Var;
        Object zj7Var;
        Object objN;
        Object objN2;
        int size;
        int i;
        n63 n63Var;
        int size2;
        int i2;
        n63 n63Var2;
        n63 n63Var3;
        int size3;
        int i3;
        Object obj2;
        n63 n63Var4;
        int i4;
        Object obj3;
        int size4;
        int i5;
        Object obj4;
        int size5;
        int i6;
        Object obj5;
        Typeface typefaceP;
        ak7 ak7Var;
        final int i7 = 2;
        int i8 = 11;
        int i9 = 3;
        byte b = 0;
        switch (this.U) {
            case 0:
                cl4 cl4Var = (cl4) this.V;
                Context context = (Context) this.W;
                if (!((Boolean) obj).booleanValue()) {
                    context.getClass();
                    vn vnVar = (vn) context;
                    try {
                        jz9.p(vnVar, new String[]{"android.permission.READ_CONTACTS"}, 1);
                    } catch (Exception unused) {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", vnVar.getPackageName(), null));
                        intent.addFlags(268435456);
                        vnVar.startActivity(intent);
                    }
                    break;
                } else {
                    cl4Var.d(null, null);
                }
                return mm7.a;
            case 1:
                final qz6 qz6Var = (qz6) this.V;
                final c71 c71Var = (c71) this.W;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                final int i10 = 0;
                final int i11 = 1;
                j94.g(j94Var, null, new ij1(-1355846911, true, new o93() { // from class: q61
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.o93
                    public final Object h(Object obj6, Object obj7, Object obj8) {
                        int i12 = i10;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        final c71 c71Var2 = c71Var;
                        qz6 qz6Var2 = qz6Var;
                        Object[] objArr = 0;
                        final int i13 = 1;
                        switch (i12) {
                            case 0:
                                ra3 ra3Var = (ra3) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    String str = ((mr6) qz6Var2.getValue()).l;
                                    String str2 = str == null ? "" : str;
                                    boolean zH = ra3Var.h(c71Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        final Object[] objArr2 = objArr == true ? 1 : 0;
                                        objO = new z83() { // from class: r61
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                Object value2;
                                                Object value3;
                                                int i14 = objArr2;
                                                mm7 mm7Var2 = mm7.a;
                                                c71 c71Var3 = c71Var2;
                                                switch (i14) {
                                                    case 0:
                                                        String str3 = (String) obj9;
                                                        str3.getClass();
                                                        tz6 tz6Var = c71Var3.f;
                                                        do {
                                                            value2 = tz6Var.getValue();
                                                        } while (!tz6Var.j(value2, mr6.a((mr6) value2, 0L, str3, null, null, null, null, null, 0, 67106815)));
                                                        break;
                                                    default:
                                                        String str4 = (String) obj9;
                                                        str4.getClass();
                                                        tz6 tz6Var2 = c71Var3.f;
                                                        do {
                                                            value3 = tz6Var2.getValue();
                                                        } while (!tz6Var2.j(value3, mr6.a((mr6) value3, 0L, null, str4, null, null, null, null, 0, 67104767)));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var.k0(objO);
                                    }
                                    s48.a(R.string.add_contact_shortcut_icon_text, R.drawable.ic_label, R.string.add_contact_shortcut_label, false, str2, (z83) objO, ra3Var, 3072);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    String str3 = ((mr6) qz6Var2.getValue()).m;
                                    String str4 = str3 == null ? "" : str3;
                                    boolean zH2 = ra3Var2.h(c71Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new z83() { // from class: r61
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                Object value2;
                                                Object value3;
                                                int i14 = i13;
                                                mm7 mm7Var2 = mm7.a;
                                                c71 c71Var3 = c71Var2;
                                                switch (i14) {
                                                    case 0:
                                                        String str5 = (String) obj9;
                                                        str5.getClass();
                                                        tz6 tz6Var = c71Var3.f;
                                                        do {
                                                            value2 = tz6Var.getValue();
                                                        } while (!tz6Var.j(value2, mr6.a((mr6) value2, 0L, str5, null, null, null, null, null, 0, 67106815)));
                                                        break;
                                                    default:
                                                        String str6 = (String) obj9;
                                                        str6.getClass();
                                                        tz6 tz6Var2 = c71Var3.f;
                                                        do {
                                                            value3 = tz6Var2.getValue();
                                                        } while (!tz6Var2.j(value3, mr6.a((mr6) value3, 0L, null, str6, null, null, null, null, 0, 67104767)));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var2.k0(objO2);
                                    }
                                    s48.a(R.string.add_contact_shortcut_contact_information, R.drawable.ic_phone, R.string.add_contact_shortcut_phone_number, true, str4, (z83) objO2, ra3Var2, 3072);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var, null, new ij1(1640180920, true, new o93() { // from class: q61
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.o93
                    public final Object h(Object obj6, Object obj7, Object obj8) {
                        int i12 = i11;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        final c71 c71Var2 = c71Var;
                        qz6 qz6Var2 = qz6Var;
                        Object[] objArr = 0;
                        final int i13 = 1;
                        switch (i12) {
                            case 0:
                                ra3 ra3Var = (ra3) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    String str = ((mr6) qz6Var2.getValue()).l;
                                    String str2 = str == null ? "" : str;
                                    boolean zH = ra3Var.h(c71Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        final int objArr2 = objArr == true ? 1 : 0;
                                        objO = new z83() { // from class: r61
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                Object value2;
                                                Object value3;
                                                int i14 = objArr2;
                                                mm7 mm7Var2 = mm7.a;
                                                c71 c71Var3 = c71Var2;
                                                switch (i14) {
                                                    case 0:
                                                        String str5 = (String) obj9;
                                                        str5.getClass();
                                                        tz6 tz6Var = c71Var3.f;
                                                        do {
                                                            value2 = tz6Var.getValue();
                                                        } while (!tz6Var.j(value2, mr6.a((mr6) value2, 0L, str5, null, null, null, null, null, 0, 67106815)));
                                                        break;
                                                    default:
                                                        String str6 = (String) obj9;
                                                        str6.getClass();
                                                        tz6 tz6Var2 = c71Var3.f;
                                                        do {
                                                            value3 = tz6Var2.getValue();
                                                        } while (!tz6Var2.j(value3, mr6.a((mr6) value3, 0L, null, str6, null, null, null, null, 0, 67104767)));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var.k0(objO);
                                    }
                                    s48.a(R.string.add_contact_shortcut_icon_text, R.drawable.ic_label, R.string.add_contact_shortcut_label, false, str2, (z83) objO, ra3Var, 3072);
                                }
                                break;
                            default:
                                ra3 ra3Var2 = (ra3) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    String str3 = ((mr6) qz6Var2.getValue()).m;
                                    String str4 = str3 == null ? "" : str3;
                                    boolean zH2 = ra3Var2.h(c71Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new z83() { // from class: r61
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                Object value2;
                                                Object value3;
                                                int i14 = i13;
                                                mm7 mm7Var2 = mm7.a;
                                                c71 c71Var3 = c71Var2;
                                                switch (i14) {
                                                    case 0:
                                                        String str5 = (String) obj9;
                                                        str5.getClass();
                                                        tz6 tz6Var = c71Var3.f;
                                                        do {
                                                            value2 = tz6Var.getValue();
                                                        } while (!tz6Var.j(value2, mr6.a((mr6) value2, 0L, str5, null, null, null, null, null, 0, 67106815)));
                                                        break;
                                                    default:
                                                        String str6 = (String) obj9;
                                                        str6.getClass();
                                                        tz6 tz6Var2 = c71Var3.f;
                                                        do {
                                                            value3 = tz6Var2.getValue();
                                                        } while (!tz6Var2.j(value3, mr6.a((mr6) value3, 0L, null, str6, null, null, null, null, 0, 67104767)));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var2.k0(objO2);
                                    }
                                    s48.a(R.string.add_contact_shortcut_contact_information, R.drawable.ic_phone, R.string.add_contact_shortcut_phone_number, true, str4, (z83) objO2, ra3Var2, 3072);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                return mm7.a;
            case 2:
                z83 z83Var = (z83) this.V;
                ij1 ij1Var = (ij1) this.W;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                z83Var.n(j94Var2);
                j94.g(j94Var2, null, new ij1(-631231194, true, new kn6(ij1Var, 1)), 3);
                return mm7.a;
            case 3:
                ((k81) this.V).i(new q60((lp0) this.W, new BigDecimal(((Float) obj).floatValue()).setScale(1, RoundingMode.HALF_UP).floatValue(), 1));
                return mm7.a;
            case 4:
                k81 k81Var = (k81) this.V;
                qz6 qz6Var2 = (qz6) this.W;
                ((Integer) obj).getClass();
                boolean z = !((Boolean) qz6Var2.getValue()).booleanValue();
                tz6 tz6Var = k81Var.h;
                do {
                    value = tz6Var.getValue();
                    ((Boolean) value).getClass();
                } while (!tz6Var.j(value, Boolean.valueOf(z)));
                return mm7.a;
            case 5:
                hb4 hb4Var = (hb4) this.V;
                x80 x80Var = (x80) this.W;
                w64 w64Var = (w64) obj;
                w64Var.a();
                if (((Boolean) hb4Var.s.getValue()).booleanValue() || ((Boolean) hb4Var.t.getValue()).booleanValue()) {
                    lj2.h0(w64Var, x80Var, 0L, 0L, 0.0f, null, 0, 126);
                }
                return mm7.a;
            case 6:
                eb2 eb2Var = (eb2) this.V;
                ei1 ei1Var = (ei1) this.W;
                Throwable th = (Throwable) obj;
                eb2Var.getClass();
                ei1Var.getClass();
                if (th == null) {
                    ei1Var.e0(eb2Var.r());
                } else if (th instanceof CancellationException) {
                    ei1Var.w((CancellationException) th);
                } else {
                    ei1Var.y0(th);
                }
                return mm7.a;
            case 7:
                ie0 ie0Var = (ie0) this.V;
                ei1 ei1Var2 = (ei1) this.W;
                Throwable th2 = (Throwable) obj;
                if (th2 == null) {
                    ie0Var.a(ei1Var2.K());
                } else if (th2 instanceof CancellationException) {
                    ie0Var.b();
                } else {
                    ie0Var.c(th2);
                }
                return mm7.a;
            case 8:
                final qz6 qz6Var3 = (qz6) this.V;
                final xr1 xr1Var = (xr1) this.W;
                j94 j94Var3 = (j94) obj;
                j94Var3.getClass();
                final int i12 = 0;
                final int i13 = 1;
                j94.g(j94Var3, null, new ij1(53388684, true, new o93() { // from class: qr1
                    @Override // defpackage.o93
                    public final Object h(Object obj6, Object obj7, Object obj8) {
                        int i14 = i12;
                        final int i15 = 2;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        final xr1 xr1Var2 = xr1Var;
                        qz6 qz6Var4 = qz6Var3;
                        final int i16 = 1;
                        final int i17 = 0;
                        switch (i14) {
                            case 0:
                                ra3 ra3Var = (ra3) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    String str = ((mr6) qz6Var4.getValue()).s;
                                    int i18 = ((mr6) qz6Var4.getValue()).t;
                                    boolean zH = ra3Var.h(xr1Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new rr1(xr1Var2, i17);
                                        ra3Var.k0(objO);
                                    }
                                    o69.b(i18, 384, (x83) objO, ra3Var, str);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    String str2 = ((mr6) qz6Var4.getValue()).r;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    String str3 = str2;
                                    boolean zH2 = ra3Var2.h(xr1Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i17;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str4 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str4.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str4));
                                                        break;
                                                    case 1:
                                                        str4.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str4));
                                                        break;
                                                    default:
                                                        str4.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str4));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var2.k0(objO2);
                                    }
                                    z83 z83Var2 = (z83) objO2;
                                    boolean zH3 = ra3Var2.h(xr1Var2);
                                    Object objO3 = ra3Var2.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new rr1(xr1Var2, i16);
                                        ra3Var2.k0(objO3);
                                    }
                                    x83 x83Var = (x83) objO3;
                                    boolean zH4 = ra3Var2.h(xr1Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new rr1(xr1Var2, i15);
                                        ra3Var2.k0(objO4);
                                    }
                                    q69.a(str3, z83Var2, x83Var, (x83) objO4, ra3Var2, 3072);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                                    int iHashCode = Long.hashCode(ra3Var3.T);
                                    qk5 qk5VarL = ra3Var3.l();
                                    iu4 iu4Var = iu4.b;
                                    lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
                                    qk1.h.getClass();
                                    ra3Var3.e0();
                                    if (ra3Var3.S) {
                                        ra3Var3.k(u64.M0);
                                    } else {
                                        ra3Var3.n0();
                                    }
                                    t58.e(m7a.a0, ra3Var3, hh1VarA);
                                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                    t58.d(ra3Var3);
                                    t58.e(m7a.Y, ra3Var3, lu4VarD);
                                    wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.intent_extras, kr2.U, null, null, ra3Var3, 384, 24);
                                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                                    mo6 mo6Var = sq1.V.U;
                                    String str4 = ((mr6) qz6Var4.getValue()).p;
                                    boolean zH5 = ra3Var3.h(xr1Var2);
                                    Object objO5 = ra3Var3.O();
                                    if (zH5 || objO5 == lo8Var) {
                                        objO5 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i16;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str5 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str5.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str5));
                                                        break;
                                                    case 1:
                                                        str5.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str5));
                                                        break;
                                                    default:
                                                        str5.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str5));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var3.k0(objO5);
                                    }
                                    u69.a(lu4VarM, false, mo6Var, R.string.intent_extras_type, R.drawable.ic_key, str4, (z83) objO5, ra3Var3, 48);
                                    lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 2.0f, 0.0f, 0.0f, 13);
                                    mo6 mo6Var2 = sq1.X.U;
                                    String str5 = ((mr6) qz6Var4.getValue()).q;
                                    boolean zH6 = ra3Var3.h(xr1Var2);
                                    Object objO6 = ra3Var3.O();
                                    if (zH6 || objO6 == lo8Var) {
                                        objO6 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i15;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var3.k0(objO6);
                                    }
                                    u69.a(lu4VarM2, true, mo6Var2, R.string.intent_extras_value, R.drawable.ic_edit, str5, (z83) objO6, ra3Var3, 48);
                                    ra3Var3.p(true);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var3, null, new ij1(-2066722571, true, new o93() { // from class: qr1
                    @Override // defpackage.o93
                    public final Object h(Object obj6, Object obj7, Object obj8) {
                        int i14 = i13;
                        final int i15 = 2;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        final xr1 xr1Var2 = xr1Var;
                        qz6 qz6Var4 = qz6Var3;
                        final int i16 = 1;
                        final int i17 = 0;
                        switch (i14) {
                            case 0:
                                ra3 ra3Var = (ra3) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    String str = ((mr6) qz6Var4.getValue()).s;
                                    int i18 = ((mr6) qz6Var4.getValue()).t;
                                    boolean zH = ra3Var.h(xr1Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new rr1(xr1Var2, i17);
                                        ra3Var.k0(objO);
                                    }
                                    o69.b(i18, 384, (x83) objO, ra3Var, str);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    String str2 = ((mr6) qz6Var4.getValue()).r;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    String str3 = str2;
                                    boolean zH2 = ra3Var2.h(xr1Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i17;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var2.k0(objO2);
                                    }
                                    z83 z83Var2 = (z83) objO2;
                                    boolean zH3 = ra3Var2.h(xr1Var2);
                                    Object objO3 = ra3Var2.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new rr1(xr1Var2, i16);
                                        ra3Var2.k0(objO3);
                                    }
                                    x83 x83Var = (x83) objO3;
                                    boolean zH4 = ra3Var2.h(xr1Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new rr1(xr1Var2, i15);
                                        ra3Var2.k0(objO4);
                                    }
                                    q69.a(str3, z83Var2, x83Var, (x83) objO4, ra3Var2, 3072);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                                    int iHashCode = Long.hashCode(ra3Var3.T);
                                    qk5 qk5VarL = ra3Var3.l();
                                    iu4 iu4Var = iu4.b;
                                    lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
                                    qk1.h.getClass();
                                    ra3Var3.e0();
                                    if (ra3Var3.S) {
                                        ra3Var3.k(u64.M0);
                                    } else {
                                        ra3Var3.n0();
                                    }
                                    t58.e(m7a.a0, ra3Var3, hh1VarA);
                                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                    t58.d(ra3Var3);
                                    t58.e(m7a.Y, ra3Var3, lu4VarD);
                                    wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.intent_extras, kr2.U, null, null, ra3Var3, 384, 24);
                                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                                    mo6 mo6Var = sq1.V.U;
                                    String str4 = ((mr6) qz6Var4.getValue()).p;
                                    boolean zH5 = ra3Var3.h(xr1Var2);
                                    Object objO5 = ra3Var3.O();
                                    if (zH5 || objO5 == lo8Var) {
                                        objO5 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i16;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var3.k0(objO5);
                                    }
                                    u69.a(lu4VarM, false, mo6Var, R.string.intent_extras_type, R.drawable.ic_key, str4, (z83) objO5, ra3Var3, 48);
                                    lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 2.0f, 0.0f, 0.0f, 13);
                                    mo6 mo6Var2 = sq1.X.U;
                                    String str5 = ((mr6) qz6Var4.getValue()).q;
                                    boolean zH6 = ra3Var3.h(xr1Var2);
                                    Object objO6 = ra3Var3.O();
                                    if (zH6 || objO6 == lo8Var) {
                                        objO6 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i15;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var3.k0(objO6);
                                    }
                                    u69.a(lu4VarM2, true, mo6Var2, R.string.intent_extras_value, R.drawable.ic_edit, str5, (z83) objO6, ra3Var3, 48);
                                    ra3Var3.p(true);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                j94.g(j94Var3, null, new ij1(1808125780, true, new o93() { // from class: qr1
                    @Override // defpackage.o93
                    public final Object h(Object obj6, Object obj7, Object obj8) {
                        int i14 = i7;
                        final int i15 = 2;
                        mm7 mm7Var = mm7.a;
                        lo8 lo8Var = wk1.a;
                        final xr1 xr1Var2 = xr1Var;
                        qz6 qz6Var4 = qz6Var3;
                        final int i16 = 1;
                        final int i17 = 0;
                        switch (i14) {
                            case 0:
                                ra3 ra3Var = (ra3) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    ra3Var.U();
                                } else {
                                    String str = ((mr6) qz6Var4.getValue()).s;
                                    int i18 = ((mr6) qz6Var4.getValue()).t;
                                    boolean zH = ra3Var.h(xr1Var2);
                                    Object objO = ra3Var.O();
                                    if (zH || objO == lo8Var) {
                                        objO = new rr1(xr1Var2, i17);
                                        ra3Var.k0(objO);
                                    }
                                    o69.b(i18, 384, (x83) objO, ra3Var, str);
                                }
                                break;
                            case 1:
                                ra3 ra3Var2 = (ra3) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    ra3Var2.U();
                                } else {
                                    String str2 = ((mr6) qz6Var4.getValue()).r;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    String str3 = str2;
                                    boolean zH2 = ra3Var2.h(xr1Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i17;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var2.k0(objO2);
                                    }
                                    z83 z83Var2 = (z83) objO2;
                                    boolean zH3 = ra3Var2.h(xr1Var2);
                                    Object objO3 = ra3Var2.O();
                                    if (zH3 || objO3 == lo8Var) {
                                        objO3 = new rr1(xr1Var2, i16);
                                        ra3Var2.k0(objO3);
                                    }
                                    x83 x83Var = (x83) objO3;
                                    boolean zH4 = ra3Var2.h(xr1Var2);
                                    Object objO4 = ra3Var2.O();
                                    if (zH4 || objO4 == lo8Var) {
                                        objO4 = new rr1(xr1Var2, i15);
                                        ra3Var2.k0(objO4);
                                    }
                                    q69.a(str3, z83Var2, x83Var, (x83) objO4, ra3Var2, 3072);
                                }
                                break;
                            default:
                                ra3 ra3Var3 = (ra3) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                ((q74) obj6).getClass();
                                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                    ra3Var3.U();
                                } else {
                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                                    int iHashCode = Long.hashCode(ra3Var3.T);
                                    qk5 qk5VarL = ra3Var3.l();
                                    iu4 iu4Var = iu4.b;
                                    lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
                                    qk1.h.getClass();
                                    ra3Var3.e0();
                                    if (ra3Var3.S) {
                                        ra3Var3.k(u64.M0);
                                    } else {
                                        ra3Var3.n0();
                                    }
                                    t58.e(m7a.a0, ra3Var3, hh1VarA);
                                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                    t58.d(ra3Var3);
                                    t58.e(m7a.Y, ra3Var3, lu4VarD);
                                    wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.intent_extras, kr2.U, null, null, ra3Var3, 384, 24);
                                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                                    mo6 mo6Var = sq1.V.U;
                                    String str4 = ((mr6) qz6Var4.getValue()).p;
                                    boolean zH5 = ra3Var3.h(xr1Var2);
                                    Object objO5 = ra3Var3.O();
                                    if (zH5 || objO5 == lo8Var) {
                                        objO5 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i16;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var3.k0(objO5);
                                    }
                                    u69.a(lu4VarM, false, mo6Var, R.string.intent_extras_type, R.drawable.ic_key, str4, (z83) objO5, ra3Var3, 48);
                                    lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 2.0f, 0.0f, 0.0f, 13);
                                    mo6 mo6Var2 = sq1.X.U;
                                    String str5 = ((mr6) qz6Var4.getValue()).q;
                                    boolean zH6 = ra3Var3.h(xr1Var2);
                                    Object objO6 = ra3Var3.O();
                                    if (zH6 || objO6 == lo8Var) {
                                        objO6 = new z83() { // from class: sr1
                                            @Override // defpackage.z83
                                            public final Object n(Object obj9) {
                                                int i19 = i15;
                                                mm7 mm7Var2 = mm7.a;
                                                xr1 xr1Var3 = xr1Var2;
                                                String str6 = (String) obj9;
                                                switch (i19) {
                                                    case 0:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(0, null, xr1Var3, str6));
                                                        break;
                                                    case 1:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(1, null, xr1Var3, str6));
                                                        break;
                                                    default:
                                                        str6.getClass();
                                                        xq7.I(xr1Var3, new wr1(2, null, xr1Var3, str6));
                                                        break;
                                                }
                                                return mm7Var2;
                                            }
                                        };
                                        ra3Var3.k0(objO6);
                                    }
                                    u69.a(lu4VarM2, true, mo6Var2, R.string.intent_extras_value, R.drawable.ic_edit, str5, (z83) objO6, ra3Var3, 48);
                                    ra3Var3.p(true);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }), 3);
                return mm7.a;
            case 9:
                j26 j26Var = (j26) this.V;
                j26 j26Var2 = (j26) this.W;
                x43 x43Var = (x43) obj;
                x43Var.getClass();
                if (((Boolean) ((oy4) j26Var.U).getValue()).booleanValue() != x43Var.b()) {
                    ((oy4) j26Var.U).setValue(Boolean.valueOf(x43Var.b()));
                    if (((Boolean) ((oy4) j26Var.U).getValue()).booleanValue()) {
                        ((oy4) j26Var2.U).setValue(Boolean.FALSE);
                    }
                }
                return mm7.a;
            case 10:
                x83 x83Var = (x83) this.V;
                oy4 oy4Var = (oy4) this.W;
                MotionEvent motionEvent = (MotionEvent) obj;
                motionEvent.getClass();
                int action = motionEvent.getAction();
                if (action == 0) {
                    oy4Var.setValue(Boolean.TRUE);
                } else if (action == 1) {
                    oy4Var.setValue(Boolean.FALSE);
                    if (x83Var != null) {
                        x83Var.c();
                    }
                } else if (action == 3) {
                    oy4Var.setValue(Boolean.FALSE);
                }
                return Boolean.TRUE;
            case 11:
                fi5 fi5Var = (fi5) this.V;
                fi5 fi5Var2 = (fi5) this.W;
                ((dc2) obj).getClass();
                return new lx3((((long) ln4.i(fi5Var.i())) << 32) | (((long) ln4.i(fi5Var2.i())) & 4294967295L));
            case 12:
                w41 w41Var = (w41) this.V;
                String str = (String) this.W;
                ((kf2) obj).getClass();
                return new my(i7, w41Var, str);
            case 13:
                mo6 mo6Var = (mo6) this.V;
                qz6 qz6Var4 = (qz6) this.W;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float fFloatValue = (((Number) qz6Var4.getValue()).floatValue() * 0.02f) + 1.0f;
                v66Var.r(fFloatValue);
                v66Var.s(fFloatValue);
                v66Var.t(((Number) qz6Var4.getValue()).floatValue() * v66Var.n0.b() * 4.0f);
                v66Var.u(mo6Var);
                long j = bl2.a;
                v66Var.e(j);
                v66Var.z(j);
                return mm7.a;
            case 14:
                List list = (List) this.V;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.W;
                sl5 sl5Var = (sl5) obj;
                sl5Var.getClass();
                Iterator it = list.iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    tl5 tl5Var = (tl5) linkedHashMap.get(Long.valueOf(((Number) it.next()).longValue()));
                    if (tl5Var != null) {
                        sl5Var.i(tl5Var, 0, i14, 0.0f);
                        i14 += tl5Var.V;
                    }
                }
                return mm7.a;
            case 15:
                jo2 jo2Var = (jo2) this.V;
                dt7 dt7Var = (dt7) this.W;
                xq7.I(jo2Var, new c6(jo2Var, ((Boolean) obj).booleanValue(), null, 8));
                dt7Var.e();
                return mm7.a;
            case 16:
                List list2 = (List) this.V;
                qz6 qz6Var5 = (qz6) this.W;
                k21 k21Var = (k21) obj;
                k21Var.getClass();
                return Boolean.valueOf((((Boolean) qz6Var5.getValue()).booleanValue() || list2.contains(k21Var)) ? false : true);
            case 17:
                zo2 zo2Var = (zo2) this.V;
                oy4 oy4Var2 = (oy4) this.W;
                Set set = (Set) obj;
                set.getClass();
                tz6 tz6Var2 = zo2Var.q;
                tz6Var2.getClass();
                tz6Var2.l(null, set);
                oy4Var2.setValue(Boolean.FALSE);
                return mm7.a;
            case 18:
                ln2 ln2Var = (ln2) this.V;
                oy4 oy4Var3 = (oy4) this.W;
                List list3 = (List) obj;
                list3.getClass();
                xq7.I(ln2Var, new bb1(ln2Var, list3, null, i8));
                oy4Var3.setValue(Boolean.FALSE);
                return mm7.a;
            case 19:
                ((xt2) this.V).b.b((wt2) this.W);
                return mm7.a;
            case 20:
                ((nx4) this.V).b((e43) this.W);
                return mm7.a;
            case 21:
                o53 o53Var = (o53) this.V;
                xj7 xj7Var = (xj7) this.W;
                z83 z83Var2 = (z83) obj;
                s53 s53Var = o53Var.d;
                qe qeVar = o53Var.a;
                ip1 ip1Var = o53Var.f;
                s53Var.getClass();
                n53 n53Var = xj7Var.a;
                if (n53Var instanceof r53) {
                    List list4 = ((r53) n53Var).W;
                    n63 n63Var5 = xj7Var.b;
                    int i15 = xj7Var.c;
                    ArrayList arrayList = new ArrayList(list4.size());
                    int size6 = list4.size();
                    for (int i16 = 0; i16 < size6; i16++) {
                        Object obj6 = list4.get(i16);
                        m56 m56Var = (m56) obj6;
                        if (oz3.d(m56Var.b, n63Var5) && m56Var.c == i15) {
                            arrayList.add(obj6);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(list4.size());
                        int size7 = list4.size();
                        for (int i17 = 0; i17 < size7; i17++) {
                            Object obj7 = list4.get(i17);
                            if (((m56) obj7).c == i15) {
                                arrayList2.add(obj7);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            list4 = arrayList2;
                        }
                        int iCompareTo = n63Var5.compareTo(n63.V);
                        int i18 = n63Var5.U;
                        if (iCompareTo < 0) {
                            int size8 = list4.size();
                            n63 n63Var6 = null;
                            n63 n63Var7 = null;
                            for (int i19 = 0; i19 < size8; i19++) {
                                n63 n63Var8 = ((m56) list4.get(i19)).b;
                                int i20 = n63Var8.U;
                                if (oz3.e(i20, i18) < 0) {
                                    if (n63Var6 == null || oz3.e(i20, n63Var6.U) > 0) {
                                        n63Var6 = n63Var8;
                                    }
                                } else if (oz3.e(i20, i18) <= 0) {
                                    n63Var6 = n63Var8;
                                    n63Var7 = n63Var6;
                                    if (n63Var6 == null) {
                                        n63Var6 = n63Var7;
                                    }
                                    arrayList = new ArrayList(list4.size());
                                    size5 = list4.size();
                                    for (i6 = 0; i6 < size5; i6++) {
                                        obj5 = list4.get(i6);
                                        if (oz3.d(((m56) obj5).b, n63Var6)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                } else if (n63Var7 == null || oz3.e(i20, n63Var7.U) < 0) {
                                    n63Var7 = n63Var8;
                                }
                            }
                            if (n63Var6 == null) {
                                n63Var6 = n63Var7;
                            }
                            arrayList = new ArrayList(list4.size());
                            size5 = list4.size();
                            while (i6 < size5) {
                                obj5 = list4.get(i6);
                                if (oz3.d(((m56) obj5).b, n63Var6)) {
                                    arrayList.add(obj5);
                                }
                            }
                        } else {
                            n63 n63Var9 = n63.W;
                            if (n63Var5.compareTo(n63Var9) > 0) {
                                int size9 = list4.size();
                                n63 n63Var10 = null;
                                n63 n63Var11 = null;
                                for (int i21 = 0; i21 < size9; i21++) {
                                    n63 n63Var12 = ((m56) list4.get(i21)).b;
                                    int i22 = n63Var12.U;
                                    if (oz3.e(i22, i18) < 0) {
                                        if (n63Var10 == null || oz3.e(i22, n63Var10.U) > 0) {
                                            n63Var10 = n63Var12;
                                        }
                                    } else if (oz3.e(i22, i18) <= 0) {
                                        n63Var10 = n63Var12;
                                        n63Var11 = n63Var10;
                                        if (n63Var11 != null) {
                                            n63Var10 = n63Var11;
                                        }
                                        arrayList = new ArrayList(list4.size());
                                        size4 = list4.size();
                                        for (i5 = 0; i5 < size4; i5++) {
                                            obj4 = list4.get(i5);
                                            if (oz3.d(((m56) obj4).b, n63Var10)) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                    } else if (n63Var11 == null || oz3.e(i22, n63Var11.U) < 0) {
                                        n63Var11 = n63Var12;
                                    }
                                }
                                if (n63Var11 != null) {
                                    n63Var10 = n63Var11;
                                }
                                arrayList = new ArrayList(list4.size());
                                size4 = list4.size();
                                while (i5 < size4) {
                                    obj4 = list4.get(i5);
                                    if (oz3.d(((m56) obj4).b, n63Var10)) {
                                        arrayList.add(obj4);
                                    }
                                }
                            } else {
                                int size10 = list4.size();
                                n63 n63Var13 = null;
                                n63 n63Var14 = null;
                                for (int i23 = 0; i23 < size10; i23++) {
                                    n63 n63Var15 = ((m56) list4.get(i23)).b;
                                    if (oz3.e(n63Var15.U, n63Var9.U) <= 0) {
                                        int i24 = n63Var15.U;
                                        if (oz3.e(i24, i18) < 0) {
                                            if (n63Var13 == null || oz3.e(i24, n63Var13.U) > 0) {
                                                n63Var13 = n63Var15;
                                            }
                                        } else if (oz3.e(i24, i18) <= 0) {
                                            n63Var13 = n63Var15;
                                            n63Var14 = n63Var13;
                                            if (n63Var14 != null) {
                                                n63Var13 = n63Var14;
                                            }
                                            arrayList = new ArrayList(list4.size());
                                            size = list4.size();
                                            for (i = 0; i < size; i++) {
                                                obj3 = list4.get(i);
                                                if (oz3.d(((m56) obj3).b, n63Var13)) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                n63Var = n63.W;
                                                size2 = list4.size();
                                                n63Var2 = null;
                                                n63Var3 = null;
                                                for (i2 = 0; i2 < size2; i2++) {
                                                    n63Var4 = ((m56) list4.get(i2)).b;
                                                    if (n63Var != null || oz3.e(n63Var4.U, n63Var.U) >= 0) {
                                                        i4 = n63Var4.U;
                                                        if (oz3.e(i4, i18) < 0) {
                                                            if (n63Var2 != null || oz3.e(i4, n63Var2.U) > 0) {
                                                                n63Var2 = n63Var4;
                                                            }
                                                        } else if (oz3.e(i4, i18) <= 0) {
                                                            n63Var2 = n63Var4;
                                                            n63Var3 = n63Var2;
                                                            if (n63Var3 != null) {
                                                                n63Var2 = n63Var3;
                                                            }
                                                            arrayList = new ArrayList(list4.size());
                                                            size3 = list4.size();
                                                            for (i3 = 0; i3 < size3; i3++) {
                                                                obj2 = list4.get(i3);
                                                                if (oz3.d(((m56) obj2).b, n63Var2)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                        } else if (n63Var3 != null || oz3.e(i4, n63Var3.U) < 0) {
                                                            n63Var3 = n63Var4;
                                                        }
                                                    }
                                                }
                                                if (n63Var3 != null) {
                                                    n63Var2 = n63Var3;
                                                }
                                                arrayList = new ArrayList(list4.size());
                                                size3 = list4.size();
                                                while (i3 < size3) {
                                                    obj2 = list4.get(i3);
                                                    if (oz3.d(((m56) obj2).b, n63Var2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            }
                                        } else if (n63Var14 == null || oz3.e(i24, n63Var14.U) < 0) {
                                            n63Var14 = n63Var15;
                                        }
                                    }
                                }
                                if (n63Var14 != null) {
                                    n63Var13 = n63Var14;
                                }
                                arrayList = new ArrayList(list4.size());
                                size = list4.size();
                                while (i < size) {
                                    obj3 = list4.get(i);
                                    if (oz3.d(((m56) obj3).b, n63Var13)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    n63Var = n63.W;
                                    size2 = list4.size();
                                    n63Var2 = null;
                                    n63Var3 = null;
                                    while (i2 < size2) {
                                        n63Var4 = ((m56) list4.get(i2)).b;
                                        if (n63Var != null) {
                                            i4 = n63Var4.U;
                                            if (oz3.e(i4, i18) < 0) {
                                                if (n63Var2 != null) {
                                                    n63Var2 = n63Var4;
                                                } else {
                                                    n63Var2 = n63Var4;
                                                }
                                            } else if (oz3.e(i4, i18) <= 0) {
                                                n63Var2 = n63Var4;
                                                n63Var3 = n63Var2;
                                                if (n63Var3 != null) {
                                                    n63Var2 = n63Var3;
                                                }
                                                arrayList = new ArrayList(list4.size());
                                                size3 = list4.size();
                                                while (i3 < size3) {
                                                    obj2 = list4.get(i3);
                                                    if (oz3.d(((m56) obj2).b, n63Var2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (n63Var3 != null) {
                                                n63Var3 = n63Var4;
                                            } else {
                                                n63Var3 = n63Var4;
                                            }
                                        } else {
                                            i4 = n63Var4.U;
                                            if (oz3.e(i4, i18) < 0) {
                                                if (n63Var2 != null) {
                                                    n63Var2 = n63Var4;
                                                } else {
                                                    n63Var2 = n63Var4;
                                                }
                                            } else if (oz3.e(i4, i18) <= 0) {
                                                n63Var2 = n63Var4;
                                                n63Var3 = n63Var2;
                                                if (n63Var3 != null) {
                                                    n63Var2 = n63Var3;
                                                }
                                                arrayList = new ArrayList(list4.size());
                                                size3 = list4.size();
                                                while (i3 < size3) {
                                                    obj2 = list4.get(i3);
                                                    if (oz3.d(((m56) obj2).b, n63Var2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (n63Var3 != null) {
                                                n63Var3 = n63Var4;
                                            } else {
                                                n63Var3 = n63Var4;
                                            }
                                        }
                                    }
                                    if (n63Var3 != null) {
                                        n63Var2 = n63Var3;
                                    }
                                    arrayList = new ArrayList(list4.size());
                                    size3 = list4.size();
                                    while (i3 < size3) {
                                        obj2 = list4.get(i3);
                                        if (oz3.d(((m56) obj2).b, n63Var2)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ic1 ic1Var = s53Var.a;
                    if (arrayList.size() > 0) {
                        m56 m56Var2 = (m56) arrayList.get(0);
                        m56Var2.getClass();
                        synchronized (((lo8) ic1Var.X)) {
                            try {
                                qeVar.getClass();
                                gu guVar = new gu(m56Var2);
                                fu fuVar = (fu) ((ij4) ic1Var.V).c(guVar);
                                if (fuVar == null) {
                                    fuVar = (fu) ((hy4) ic1Var.W).g(guVar);
                                }
                                if (fuVar != null) {
                                    objN2 = fuVar.a;
                                } else {
                                    try {
                                        objN = qeVar.a(m56Var2);
                                    } catch (Exception unused2) {
                                        objN = ip1Var.n(xj7Var);
                                    }
                                    ic1Var.getClass();
                                    qeVar.getClass();
                                    gu guVar2 = new gu(m56Var2);
                                    synchronized (((lo8) ic1Var.X)) {
                                        try {
                                            if (objN == null) {
                                                ((hy4) ic1Var.W).m(guVar2, new fu(null));
                                            } else {
                                                ((ij4) ic1Var.V).d(guVar2, new fu(objN));
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                        break;
                                    }
                                    objN2 = objN;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                            break;
                        }
                        if (objN2 == null) {
                            objN2 = ip1Var.n(xj7Var);
                        }
                        ch5Var = new ch5(null, v0a.b(xj7Var.d, objN2, m56Var2, xj7Var.b, xj7Var.c));
                    } else {
                        ch5Var = new ch5(null, ip1Var.n(xj7Var));
                    }
                    List list5 = (List) ch5Var.U;
                    Object obj8 = ch5Var.V;
                    if (list5 == null) {
                        zj7Var = new ak7(obj8, true);
                    } else {
                        pt ptVar = new pt(list5, obj8, xj7Var, s53Var.a, z83Var2, qeVar);
                        t7a.e(s53Var.b, null, jr1.X, new r3(ptVar, null, 22), 1);
                        zj7Var = new zj7(ptVar);
                    }
                } else {
                    zj7Var = null;
                }
                if (zj7Var != null) {
                    return zj7Var;
                }
                Object obj9 = o53Var.e.U;
                n53 n53Var2 = xj7Var.a;
                int i25 = xj7Var.c;
                n63 n63Var16 = xj7Var.b;
                if (n53Var2 != null && !(n53Var2 instanceof h92)) {
                    if (n53Var2 instanceof lb3) {
                        typefaceP = k6a.p("sans-serif", n63Var16, i25);
                    } else {
                        ak7Var = null;
                    }
                    if (ak7Var != null) {
                        return ak7Var;
                    }
                    ev2.r("Could not load font");
                    return null;
                }
                typefaceP = k6a.p(null, n63Var16, i25);
                ak7Var = new ak7(typefaceP, true);
                if (ak7Var != null) {
                    return ak7Var;
                }
                ev2.r("Could not load font");
                return null;
            case 22:
                wd3 wd3Var = (wd3) this.V;
                tl5 tl5Var2 = (tl5) this.W;
                sl5 sl5Var2 = (sl5) obj;
                sl5Var2.getClass();
                if (wd3Var.i0 != null) {
                    sl5.s(sl5Var2, tl5Var2, 0, 0, wd3Var.l0, 4);
                } else {
                    sl5Var2.i(tl5Var2, 0, 0, 0.0f);
                }
                return mm7.a;
            case 23:
                List list6 = (List) this.V;
                vw6 vw6Var = (vw6) this.W;
                j94 j94Var4 = (j94) obj;
                j94Var4.getClass();
                j94Var4.h(list6.size(), new i5(18, new xj1(20, b), list6), new j5(11, list6), new ij1(2039820996, true, new gh3(list6, list6, vw6Var)));
                return mm7.a;
            case 24:
                ((ei3) this.V).W.removeCallbacks((kd) this.W);
                return mm7.a;
            case 25:
                tl5 tl5Var3 = (tl5) this.V;
                zk3 zk3Var = (zk3) this.W;
                sl5 sl5Var3 = (sl5) obj;
                sl5Var3.getClass();
                sl5.s(sl5Var3, tl5Var3, 0, 0, zk3Var.m0, 4);
                return mm7.a;
            case 26:
                z83 z83Var3 = (z83) this.V;
                i35 i35Var = (i35) this.W;
                aa5 aa5Var = (aa5) obj;
                aa5Var.getClass();
                z83Var3.n(aa5Var);
                i35Var.n(aa5Var);
                return mm7.a;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                zf zfVar = (zf) this.V;
                uu3 uu3Var = (uu3) this.W;
                w64 w64Var2 = (w64) obj;
                w64Var2.a();
                lj ljVar = uu3Var.s0;
                ljVar.getClass();
                lj2.w(w64Var2, zfVar, new ex6(((ef1) ljVar.e()).a), 0.0f, null, 60);
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                lv3 lv3Var = (lv3) this.V;
                jv3 jv3Var = (jv3) this.W;
                lv3Var.a.c(jv3Var);
                lv3Var.b.setValue(Boolean.TRUE);
                return new my(i9, lv3Var, jv3Var);
            default:
                gi5 gi5Var = (gi5) this.V;
                z83 z83Var4 = (z83) this.W;
                float fFloatValue2 = ((Float) obj).floatValue();
                float fA = gi5Var.a();
                if (fA > 0.0f) {
                    z83Var4.n(Float.valueOf(xu9.b(fFloatValue2 / fA, 0.0f, 1.0f)));
                }
                return mm7.a;
        }
    }
}
