package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jr implements x83 {
    public final /* synthetic */ int U;
    public final Object V;
    public final /* synthetic */ Object W;

    public jr(km3 km3Var, nm3 nm3Var) {
        this.U = 5;
        this.W = km3Var;
        this.V = nm3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v6, types: [km3] */
    /* JADX WARN: Type inference failed for: r7v0, types: [jr] */
    /* JADX WARN: Type inference failed for: r7v10, types: [pt2] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.x83
    public final Object c() throws Throwable {
        IOException iOException;
        int i = this.U;
        int i2 = 1;
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        mm7 mm7Var = mm7.a;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                qx0 qx0Var = (qx0) obj2;
                qx0Var.n(new tu0(qx0Var, ((oq3) obj).b, r3, i2));
                return mm7Var;
            case 1:
                List list = vc6.b;
                String str = ((vd6) obj).a;
                str.getClass();
                xq7.T((q05) obj2, "profile_settings/".concat(str), false);
                return mm7Var;
            case 2:
                ya1 ya1Var = (ya1) obj2;
                xq7.I(ya1Var, new ou0(ya1Var, ((oq3) obj).b, (rp1) r3, 10));
                return mm7Var;
            case 3:
                cb1 cb1Var = (cb1) obj2;
                xq7.I(cb1Var, new ou0(cb1Var, ((oq3) obj).b, (rp1) r3, 11));
                return mm7Var;
            case 4:
                ((z83) obj2).n(Integer.valueOf(((dh6) obj).a));
                return mm7Var;
            case 5:
                ?? r5 = (km3) obj;
                nm3 nm3Var = (nm3) obj2;
                pt2 pt2Var = pt2.Y;
                try {
                    try {
                        try {
                            if (!nm3Var.g(true, this)) {
                                throw new IOException("Required SETTINGS preface not received");
                            }
                            do {
                                try {
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } while (nm3Var.g(false, this));
                            pt2 pt2Var2 = pt2.W;
                            try {
                                pt2Var = pt2.b0;
                                r5.g(pt2Var2, pt2Var, null);
                                this = pt2Var2;
                            } catch (IOException e) {
                                iOException = e;
                                pt2 pt2Var3 = pt2.X;
                                r5.g(pt2Var3, pt2Var3, iOException);
                                r3 = iOException;
                                this = pt2Var3;
                            }
                            l18.b(nm3Var);
                            return mm7Var;
                        } catch (IOException e2) {
                            iOException = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    this = pt2Var;
                } catch (Throwable th3) {
                    th = th3;
                }
                r5.g(this, pt2Var, r3);
                l18.b(nm3Var);
                throw th;
            case 6:
                if (((tm4) obj2) != null) {
                    ((dt7) obj).d();
                }
                return mm7Var;
            default:
                ((k04) obj2).k.c();
                ((x83) obj).c();
                return mm7Var;
        }
    }

    public /* synthetic */ jr(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }
}
