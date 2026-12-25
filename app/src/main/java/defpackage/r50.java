package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r50 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ r50(String str, String str2, long j, long j2) {
        this.U = 1;
        this.X = str;
        this.Y = str2;
        this.V = j;
        this.W = j2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        long j = this.W;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                w64 w64Var = (w64) obj;
                w64Var.a();
                lj2.h0(w64Var, (x80) obj3, this.V, this.W, 0.0f, (mj2) obj2, 0, 104);
                return mm7Var;
            case 1:
                String str = (String) obj3;
                String str2 = (String) obj2;
                long j2 = this.V;
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE note SET title = ?, text = ?, updated_at = ? WHERE id = ?");
                try {
                    s96VarR0.s(str, 1);
                    s96VarR0.s(str2, 2);
                    s96VarR0.k(3, j2);
                    s96VarR0.k(4, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 2:
                ef1 ef1Var = (ef1) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fC = lj2Var.C(((ch2) ((qz6) obj3).getValue()).U);
                lj2.K(lj2Var, this.V, 0L, 0L, (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L), null, 0.0f, 246);
                float fC2 = lj2Var.C(st6.t);
                float f = fC2 / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fC2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - fC2)) & 4294967295L);
                float f2 = fC - f;
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                lj2.K(lj2Var, this.W, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, new a37(fC2, 0.0f, 0, 0, 30), 0.0f, 224);
                if (ef1Var != null) {
                    lj2.K(lj2Var, ef1Var.a, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, new a37(fC2, 0.0f, 0, 0, 30), 0.0f, 224);
                }
                return mm7Var;
            default:
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                we3.c(lj2Var2, ((Number) ((x83) obj3).c()).floatValue(), this.V, ef1.b(ef1.e(j) * 0.35f, j), 1.0f, 0.0f, (List) obj2, 4.0f);
                return mm7Var;
        }
    }

    public /* synthetic */ r50(Object obj, long j, long j2, Object obj2, int i) {
        this.U = i;
        this.X = obj;
        this.V = j;
        this.W = j2;
        this.Y = obj2;
    }
}
