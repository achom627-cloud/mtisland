package defpackage;

import android.util.Log;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk0 extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Serializable a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hk0(Object obj, Serializable serializable, Object obj2, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = serializable;
        this.b0 = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                break;
        }
        return ((hk0) u(rp1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.b0;
        Serializable serializable = this.a0;
        Object obj2 = this.Z;
        switch (i) {
            case 0:
                return new hk0((j26) obj2, (j26) serializable, (xb) obj, rp1Var, 0);
            default:
                return new hk0((vi5) obj2, (String) serializable, (z83) obj, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        Serializable serializable = this.a0;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                Log.d("CXCP", "tryOpenCamera: 3000ms elapsed");
                ((j26) obj3).U = null;
                if (((j26) serializable).U == null) {
                    return null;
                }
                Log.e("CXCP", "tryOpenCamera: openCamera() timed out");
                ((xb) obj2).a();
                return new cc5(null, new ph0(13), 1);
            default:
                fy9.e(obj);
                s96 s96VarR0 = ((vi5) obj3).b.r0((String) serializable);
                try {
                    Object objN = ((z83) obj2).n(s96VarR0);
                    q4a.c(s96VarR0, null);
                    return objN;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        q4a.c(s96VarR0, th);
                        throw th2;
                    }
                }
        }
    }
}
