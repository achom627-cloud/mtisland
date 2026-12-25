package defpackage;

import android.util.LruCache;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e65 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public bv5 Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ String c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e65(String str, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        bv5 bv5Var = (bv5) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((e65) v(rp1Var, bv5Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                e65 e65Var = new e65(this.c0, rp1Var, 0);
                e65Var.b0 = obj;
                return e65Var;
            default:
                e65 e65Var2 = new e65(this.c0, rp1Var, 1);
                e65Var2.b0 = obj;
                return e65Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0085 A[PHI: r0
      0x0085: PHI (r0v4 bv5) = (r0v2 bv5), (r0v5 bv5) binds: [B:23:0x0061, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        String str = this.c0;
        hr1 hr1Var = hr1.U;
        float[] fArr = null;
        switch (i) {
            case 0:
                bv5 bv5Var = (bv5) this.b0;
                int i2 = this.a0;
                if (i2 == 0) {
                    fy9.e(obj);
                    if (str != null) {
                        da2 da2Var = af2.a;
                        o92 o92Var = o92.W;
                        i7 i7Var = new i7(str, (rp1) null, 12);
                        this.b0 = null;
                        this.Z = bv5Var;
                        this.a0 = 1;
                        obj = t7a.g(o92Var, i7Var, this);
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                    }
                    bv5Var.setValue(Boolean.valueOf(z));
                    return mm7Var;
                }
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bv5Var = this.Z;
                fy9.e(obj);
                boolean z = ((Boolean) obj).booleanValue();
                bv5Var.setValue(Boolean.valueOf(z));
                return mm7Var;
            default:
                bv5 bv5Var2 = (bv5) this.b0;
                int i3 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    if (str != null) {
                        LruCache lruCache = sv7.a;
                        this.b0 = null;
                        this.Z = bv5Var2;
                        this.a0 = 1;
                        da2 da2Var2 = af2.a;
                        obj = t7a.g(o92.W, new j72(str, null, 1), this);
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                    }
                    bv5Var2.setValue(fArr);
                    return mm7Var;
                }
                if (i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bv5Var2 = this.Z;
                fy9.e(obj);
                fArr = (float[]) obj;
                bv5Var2.setValue(fArr);
                return mm7Var;
        }
    }
}
