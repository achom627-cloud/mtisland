package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jy implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;

    public /* synthetic */ jy(Object obj, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.V = z;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x01e9  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object value;
        yb5 yb5Var;
        gf1 gf1VarA;
        Object value2;
        me7 me7Var;
        hf1 hf1VarA;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = false;
        z = false;
        Object obj2 = this.W;
        boolean z2 = this.V;
        switch (i) {
            case 0:
                zj1 zj1Var = (zj1) obj2;
                ((gy) zj1Var.a).f(z2);
                ((fy) zj1Var.b).f(z2);
                return new ly((nc4) obj, zj1Var, 0);
            case 1:
                List list = (List) obj2;
                nv2 nv2Var = (nv2) obj;
                nv2Var.getClass();
                if (!z2 && !list.contains(nv2Var)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                zb5 zb5Var = (zb5) obj2;
                ((Boolean) obj).getClass();
                boolean z3 = !z2;
                tz6 tz6Var = zb5Var.h;
                do {
                    value = tz6Var.getValue();
                    yb5Var = (yb5) value;
                    if (z2) {
                        gf1VarA = yb5Var.a;
                    } else {
                        gf1 gf1Var = yb5Var.a;
                        if (gf1Var.c == null) {
                            gf1VarA = gf1.a(gf1Var, 0L, 0, Integer.valueOf(gf1Var.b), 3);
                        } else {
                            gf1VarA = yb5Var.a;
                        }
                    }
                } while (!tz6Var.j(value, yb5.a(yb5Var, gf1VarA, z3, false, 12)));
                zb5Var.e();
                return mm7Var;
            case 3:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                cm0 cm0Var = w64Var.U;
                w64Var.a();
                float fFloatValue = ((Number) ((lj) obj2).e()).floatValue();
                float fAbs = (float) Math.abs(Math.sin(Math.toRadians(fFloatValue)));
                if (fAbs >= 0.01f) {
                    lj2.x0(w64Var, ef1.b(0.35f * fAbs, ef1.b), 0L, 0L, 0.0f, null, 0, 126);
                    float f = (((fFloatValue % 180.0f) + 180.0f) % 180.0f) / 180.0f;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
                    if (!z2) {
                        f = 1.0f - f;
                    }
                    float f2 = fIntBitsToFloat * f;
                    Float fValueOf = Float.valueOf(0.0f);
                    long j = ef1.i;
                    ch5[] ch5VarArr = {new ch5(fValueOf, new ef1(j)), new ch5(Float.valueOf(0.5f), new ef1(ef1.b(fAbs * 0.28f, ef1.e))), new ch5(Float.valueOf(1.0f), new ef1(j))};
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2 - (Float.intBitsToFloat((int) (cm0Var.d() >> 32)) * 0.8f))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (cm0Var.d() >> 32)) * 0.8f) + f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)))) & 4294967295L);
                    ArrayList arrayList = new ArrayList(3);
                    for (int i2 = 0; i2 < 3; i2++) {
                        arrayList.add(new ef1(((ef1) ch5VarArr[i2].V).a));
                    }
                    ArrayList arrayList2 = new ArrayList(3);
                    for (int i3 = 0; i3 < 3; i3++) {
                        arrayList2.add(Float.valueOf(((Number) ch5VarArr[i3].U).floatValue()));
                    }
                    lj2.h0(w64Var, new ed4(arrayList, arrayList2, jFloatToRawIntBits, jFloatToRawIntBits2), 0L, 0L, 0.0f, null, 0, 126);
                }
                return mm7Var;
            case 4:
                ik1 ik1Var = (ik1) obj2;
                ik1Var.s(z2);
                return new ly((nc4) obj, ik1Var, 1);
            case 5:
                ne7 ne7Var = (ne7) obj2;
                ((Boolean) obj).getClass();
                boolean z4 = !z2;
                tz6 tz6Var2 = ne7Var.h;
                do {
                    value2 = tz6Var2.getValue();
                    me7Var = (me7) value2;
                    if (z2) {
                        hf1VarA = me7Var.a;
                    } else {
                        hf1 hf1Var = me7Var.a;
                        if (hf1Var.e == null) {
                            hf1VarA = hf1.a(hf1Var, 0L, 0, 0, 0, Integer.valueOf(hf1Var.b), Integer.valueOf(hf1Var.c), Integer.valueOf(hf1Var.d), 15);
                        } else {
                            hf1VarA = me7Var.a;
                        }
                    }
                } while (!tz6Var2.j(value2, me7.a(me7Var, hf1VarA, z4, false, 12)));
                ne7Var.e();
                return mm7Var;
            default:
                q05 q05Var = (q05) obj2;
                z05 z05Var = (z05) obj;
                z05Var.getClass();
                z05Var.b = true;
                if (z2) {
                    z05Var.d = q05Var.b.i().V.a;
                    z05Var.e = true;
                    z05Var.f = false;
                }
                return mm7Var;
        }
    }

    public /* synthetic */ jy(boolean z, Object obj, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
    }
}
