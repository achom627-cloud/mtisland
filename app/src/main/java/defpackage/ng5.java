package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ng5 implements v00 {
    public final /* synthetic */ int U;
    public boolean V;
    public final Object W;
    public final Object X;
    public Object Y;
    public Object Z;
    public final Object a0;

    public /* synthetic */ ng5(qd8 qd8Var, String str, ho8 ho8Var, ho8 ho8Var2, boolean z) {
        this.U = 2;
        new AtomicReferenceArray(2);
        c89.n(qd8Var, "type");
        this.W = qd8Var;
        c89.n(str, "fullMethodName");
        this.X = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.Y = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        c89.n(ho8Var, "requestMarshaller");
        this.Z = ho8Var;
        c89.n(ho8Var2, "responseMarshaller");
        this.a0 = ho8Var2;
        this.V = z;
    }

    public static String d(String str, String str2) {
        c89.n(str, "fullServiceName");
        c89.n(str2, "methodName");
        StringBuilder sb = new StringBuilder(str.length() + 1 + str2.length());
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        return sb.toString();
    }

    public void a(nm1 nm1Var) {
        w28 w28Var = (w28) ((ff3) this.a0).j.get((dn) this.X);
        if (w28Var != null) {
            w28Var.p(nm1Var);
        }
    }

    public h68 b(InputStream inputStream) {
        byte[] bArr;
        ho8 ho8Var = (ho8) this.a0;
        ho8Var.getClass();
        s68 r68Var = null;
        try {
            int iAvailable = inputStream.available();
            if (iAvailable > 0 && iAvailable <= 4194304) {
                ThreadLocal threadLocal = ho8.c;
                Reference reference = (Reference) threadLocal.get();
                if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                    bArr = new byte[iAvailable];
                    threadLocal.set(new WeakReference(bArr));
                }
                int i = iAvailable;
                while (i > 0) {
                    int i2 = inputStream.read(bArr, iAvailable - i, i);
                    if (i2 == -1) {
                        break;
                    }
                    i -= i2;
                }
                if (i != 0) {
                    int i3 = iAvailable - i;
                    StringBuilder sb = new StringBuilder(String.valueOf(iAvailable).length() + 21 + String.valueOf(i3).length());
                    sb.append("size inaccurate: ");
                    sb.append(iAvailable);
                    sb.append(" != ");
                    sb.append(i3);
                    throw new RuntimeException(sb.toString());
                }
                r68Var = s68.d(iAvailable, bArr);
            } else if (iAvailable == 0) {
                return ho8Var.b;
            }
            if (r68Var == null) {
                r68Var = new r68(inputStream);
            }
            try {
                f78 f78VarA = ho8Var.a.a(r68Var, io8.a);
                try {
                    r68Var.h(0);
                    return f78VarA;
                } catch (l78 e) {
                    throw e;
                }
            } catch (l78 e2) {
                throw new te8(pe8.m.e("Invalid protobuf byte sequence").d(e2));
            }
        } catch (IOException e3) {
            e83.r(e3);
            return null;
        }
    }

    @Override // defpackage.v00
    public void c(nm1 nm1Var) {
        ((ff3) this.a0).m.post(new ju8(this, nm1Var, false, 5));
    }

    public String toString() {
        switch (this.U) {
            case 2:
                j30 j30VarC = wd5.c(this);
                j30VarC.i((String) this.X, "fullMethodName");
                j30VarC.i((qd8) this.W, "type");
                j30VarC.k("idempotent", false);
                j30VarC.k("safe", false);
                j30VarC.k("sampledToLocalTracing", this.V);
                j30VarC.i((ho8) this.Z, "requestMarshaller");
                j30VarC.i((ho8) this.a0, "responseMarshaller");
                j30VarC.i(null, "schemaDescriptor");
                j30VarC.b = true;
                return j30VarC.toString();
            default:
                return super.toString();
        }
    }

    public ng5(ff3 ff3Var, sm smVar, dn dnVar) {
        this.U = 1;
        this.a0 = ff3Var;
        this.Y = null;
        this.Z = null;
        this.V = false;
        this.W = smVar;
        this.X = dnVar;
    }

    public ng5(int i, float f, ug5 ug5Var) {
        this.U = 0;
        this.W = ug5Var;
        this.X = new gi5(i);
        this.Y = new fi5(f);
        this.a0 = new p84(i, 30, 100);
    }
}
