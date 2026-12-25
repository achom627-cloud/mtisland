package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ga5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ga5(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x03a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x03a4 A[LOOP:2: B:151:0x036f->B:161:0x03a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01fd  */
    @Override // defpackage.x83
    public final Object c() {
        om7 om7Var;
        long j;
        tc7 tc7VarD;
        hb4 hb4Var;
        nm nmVar;
        int iD;
        int i = this.U;
        int i2 = 3;
        int i3 = 2;
        rp1 rp1Var = null;
        boolean z = true;
        boolean z2 = true;
        int i4 = 0;
        mm7 mm7Var = mm7.a;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return (eb0) a58.f(me3.U, (xq1) obj2, new hn3((be5) obj, rp1Var, 28), 2).V;
            case 1:
                mk5 mk5Var = (mk5) obj2;
                Context context = (Context) obj;
                if ((mk5Var == mk5.U || mk5Var == mk5.Y || mk5Var == mk5.Z) && aa9.d(context)) {
                    float f = gn1.a;
                    context.sendBroadcast(new Intent("START_MEDIA_LISTENING"));
                }
                return mm7Var;
            case 2:
                return Integer.valueOf(((tw6) obj).size() + ((List) obj2).size());
            case 3:
                ((ik1) obj2).d = (n93) obj;
                return mm7Var;
            case 4:
                qc3 qc3Var = (qc3) obj;
                ((dt7) obj2).d();
                xq7.I(qc3Var, new gc3(qc3Var, i3, rp1Var, i2));
                return mm7Var;
            case 5:
                iy4 iy4Var = (iy4) obj2;
                il1 il1Var = (il1) obj;
                Object[] objArr = iy4Var.b;
                long[] jArr = iy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j2 = jArr[i5];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j2) < 128) {
                                    il1Var.z(objArr[(i5 << 3) + i7]);
                                }
                                j2 >>= 8;
                            }
                            if (i6 == 8) {
                                if (i5 != length) {
                                    i5++;
                                }
                            }
                        } else if (i5 != length) {
                            i5++;
                        }
                    }
                }
                return mm7Var;
            case 6:
                String str = (String) obj;
                Matcher matcher = ((p26) obj2).U.matcher(str);
                matcher.getClass();
                return hw9.a(matcher, 0, str);
            case 7:
                ((z83) obj2).n((Set) obj);
                return mm7Var;
            case 8:
                ((j26) obj2).U = ((vg) obj).j0.c();
                return mm7Var;
            case 9:
                ((z83) obj2).n((ff1) obj);
                return mm7Var;
            case 10:
                u10 u10Var = (u10) obj;
                Integer numA = xq7.A((q05) obj2);
                if (numA != null) {
                    int iIntValue = numA.intValue();
                    u10Var.getClass();
                    xq7.I(u10Var, new e10(u10Var, iIntValue, rp1Var, z ? 1 : 0));
                }
                return mm7Var;
            case 11:
                oy4 oy4Var = (oy4) obj2;
                u10 u10Var2 = (u10) obj;
                k21 k21Var = (k21) oy4Var.getValue();
                if (k21Var != null) {
                    u10Var2.getClass();
                    xq7.I(u10Var2, new p5(u10Var2, k21Var, rp1Var, 23));
                }
                oy4Var.setValue(null);
                u10Var2.getClass();
                xq7.I(u10Var2, new j10(u10Var2, i3, rp1Var, i4));
                return mm7Var;
            case 12:
                da2 da2Var = af2.a;
                t7a.e(l69.a(yj4.a), null, null, new un6((wn6) obj2, (Context) obj, rp1Var, i4), 3);
                return mm7Var;
            case 13:
                Context context2 = (Context) obj2;
                boolean zBooleanValue = ((Boolean) ((qz6) obj).getValue()).booleanValue();
                i07 i07Var = xq7.a;
                context2.getClass();
                String string = context2.getString(R.string.email_title_report_about_bug);
                string.getClass();
                if (zBooleanValue) {
                    string = ".".concat(string);
                }
                xq7.Z(context2, string, xq7.n(context2));
                return mm7Var;
            case 14:
                ((z83) obj2).n((er3) obj);
                return mm7Var;
            case 15:
                return Boolean.valueOf(((Number) ((lj) obj2).e()).floatValue() <= 0.0f && ((Number) ((lj) obj).e()).floatValue() <= 0.0f);
            case 16:
                return Float.valueOf(((Number) ((z83) obj2).n((rs1) ((qz6) obj).getValue())).floatValue());
            case 17:
                return Boolean.valueOf(((Number) ((lj) obj2).e()).floatValue() > 0.8f && !((Boolean) ((oy4) obj).getValue()).booleanValue());
            case 18:
                os6 os6Var = (os6) obj2;
                oy4 oy4Var2 = (oy4) obj;
                if (os6Var != null) {
                    oy4Var2.setValue(os6Var);
                }
                return mm7Var;
            case 19:
                oy4 oy4Var3 = (oy4) obj;
                ((dt7) obj2).e();
                oy4Var3.setValue(Boolean.valueOf(!((Boolean) oy4Var3.getValue()).booleanValue()));
                return mm7Var;
            case 20:
                Activity activity = (Activity) obj2;
                b47 b47Var = (b47) obj;
                if (activity != null && (om7Var = (om7) b47Var.e.getValue()) != null) {
                    b47Var.b.l(activity, om7Var);
                }
                return mm7Var;
            case 21:
                List list = (List) obj;
                fw fwVar = c27.a;
                vi0 vi0Var = ((u47) obj2).a;
                vi0Var.getClass();
                if (Build.VERSION.SDK_INT < 33) {
                    z2 = false;
                } else {
                    CameraCharacteristics.Key key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                    key.getClass();
                    long[] jArr2 = (long[]) ((if0) vi0Var).c(key);
                    if (jArr2 == null || jArr2.length == 0) {
                        z2 = false;
                    } else {
                        HashSet hashSet = new HashSet();
                        for (long j3 : jArr2) {
                            hashSet.add(Long.valueOf(j3));
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!hashSet.contains(Long.valueOf(((z47) it.next()).c.U))) {
                                z2 = false;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 22:
                return Boolean.valueOf(gt9.c((qz6) obj) == ((Number) ((oy4) ((j26) obj2).U).getValue()).floatValue());
            case 23:
                Context context3 = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                g9a.c(PendingIntent.getActivity(context3, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                return mm7Var;
            case 24:
                t7a.e((gr1) obj2, null, jr1.X, new wb7((z83) obj, null, 0), 1);
                return mm7Var;
            case 25:
                rb7 rb7Var = (rb7) obj2;
                long j4 = ((tx3) ((oy4) obj).getValue()).a;
                p95 p95VarI = rb7Var.i();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (p95VarI != null) {
                    long j5 = p95VarI.a;
                    nm nmVarM = rb7Var.m();
                    if (nmVarM != null && nmVarM.V.length() != 0) {
                        ai3 ai3Var = (ai3) rb7Var.q.getValue();
                        int i8 = ai3Var == null ? -1 : tb7.a[ai3Var.ordinal()];
                        if (i8 != -1) {
                            if (i8 == 1 || i8 == 2) {
                                long j6 = rb7Var.n().b;
                                int i9 = ad7.c;
                                j = j6 >> 32;
                            } else {
                                if (i8 != 3) {
                                    ev2.m();
                                    return null;
                                }
                                long j7 = rb7Var.n().b;
                                int i10 = ad7.c;
                                j = j7 & 4294967295L;
                            }
                            int i11 = (int) j;
                            hb4 hb4Var2 = rb7Var.d;
                            if (hb4Var2 != null && (tc7VarD = hb4Var2.d()) != null && (hb4Var = rb7Var.d) != null && (nmVar = hb4Var.a.a) != null) {
                                int iC = xu9.c(rb7Var.b.l(i11), 0, nmVar.V.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (tc7VarD.d(j5) >> 32));
                                sc7 sc7Var = tc7VarD.a;
                                vv4 vv4Var = sc7Var.b;
                                int iD2 = vv4Var.d(iC);
                                float fE = sc7Var.e(iD2);
                                float f2 = sc7Var.f(iD2);
                                float fB = xu9.b(fIntBitsToFloat, Math.min(fE, f2), Math.max(fE, f2));
                                if (tx3.a(j4, 0L) || Math.abs(fIntBitsToFloat - fB) <= ((int) (j4 >> 32)) / 2) {
                                    float f3 = vv4Var.f(iD2);
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(((vv4Var.b(iD2) - f3) / 2.0f) + f3)) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new p95(jFloatToRawIntBits);
            case 26:
                en7 en7Var = (en7) obj2;
                xq7.I(en7Var, new dn7(en7Var, rp1Var, z ? 1 : 0));
                ((dt7) obj).i(et7.V);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                no7 no7Var = (no7) obj;
                String str2 = no7Var.Z;
                if (((ArrayList) obj2).isEmpty() || (iD = r27.D(str2, '/', no7Var.b0.U.length() + 3, 4)) == -1) {
                    return "";
                }
                int iF = r27.F(str2, new char[]{'?', '#'}, iD, false);
                return iF == -1 ? str2.substring(iD) : str2.substring(iD, iF);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((Context) obj2).unregisterReceiver((so) obj);
                return mm7Var;
            default:
                ((c0) obj2).removeOnAttachStateChangeListener((wt7) obj);
                return mm7Var;
        }
    }
}
