package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mw4 {
    public static final hc0 a;
    public static final hc0 b;

    static {
        byte[] bArrI = u6a.i("\r\n", fa1.a);
        a = new hc0(bArrI, 0, bArrI.length);
        b = new hc0(new byte[]{45, 45});
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a5, code lost:
    
        if (r5.f(r6) == r11) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.hc0 r29, defpackage.or1 r30, defpackage.eb0 r31, defpackage.un3 r32, long r33, defpackage.sp1 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw4.a(hc0, or1, eb0, un3, long, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076 A[LOOP:0: B:35:0x0074->B:36:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(or1 or1Var, sp1 sp1Var) throws Throwable {
        kw4 kw4Var;
        Throwable th;
        h91 h91Var;
        c95 c95Var;
        ArrayList arrayList;
        char[] cArr;
        int size;
        int i;
        if (sp1Var instanceof kw4) {
            kw4Var = (kw4) sp1Var;
            int i2 = kw4Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kw4Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                kw4Var = new kw4(sp1Var);
            }
        } else {
            kw4Var = new kw4(sp1Var);
        }
        Object obj = kw4Var.Y;
        int i3 = kw4Var.Z;
        if (i3 == 0) {
            fy9.e(obj);
            h91 h91Var2 = new h91();
            try {
                kw4Var.X = h91Var2;
                kw4Var.Z = 1;
                Set set = bo3.a;
                fy4 fy4Var = new fy4(0);
                fy4Var.V = 0;
                fy4Var.W = 0;
                Object objC = bo3.c(or1Var, h91Var2, fy4Var, kw4Var);
                hr1 hr1Var = hr1.U;
                if (objC == hr1Var) {
                    return hr1Var;
                }
                obj = objC;
                h91Var = h91Var2;
            } catch (Throwable th2) {
                th = th2;
                h91Var = h91Var2;
                c95Var = h91Var.U;
                arrayList = h91Var.V;
                if (arrayList != null) {
                    h91Var.W = null;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        c95Var.X(arrayList.get(i));
                    }
                } else {
                    cArr = h91Var.W;
                    if (cArr != null) {
                        c95Var.X(cArr);
                    }
                    h91Var.W = null;
                }
                h91Var.Y = true;
                h91Var.V = null;
                h91Var.X = null;
                h91Var.a0 = 0;
                h91Var.Z = 0;
                throw th;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h91Var = kw4Var.X;
            try {
                fy9.e(obj);
            } catch (Throwable th3) {
                th = th3;
                c95Var = h91Var.U;
                arrayList = h91Var.V;
                if (arrayList != null) {
                    h91Var.W = null;
                    size = arrayList.size();
                    while (i < size) {
                        c95Var.X(arrayList.get(i));
                    }
                } else {
                    cArr = h91Var.W;
                    if (cArr != null) {
                        c95Var.X(cArr);
                    }
                    h91Var.W = null;
                }
                h91Var.Y = true;
                h91Var.V = null;
                h91Var.X = null;
                h91Var.a0 = 0;
                h91Var.Z = 0;
                throw th;
            }
        }
        un3 un3Var = (un3) obj;
        if (un3Var != null) {
            return un3Var;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    public static final void c(h26 h26Var, byte[] bArr, byte b2) throws IOException {
        int i = h26Var.U;
        if (i >= bArr.length) {
            e83.i("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            h26Var.U = i + 1;
            bArr[i] = b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ob0 ob0Var, hc0 hc0Var, sp1 sp1Var) {
        lw4 lw4Var;
        if (sp1Var instanceof lw4) {
            lw4Var = (lw4) sp1Var;
            int i = lw4Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                lw4Var.Z = i - Integer.MIN_VALUE;
            } else {
                lw4Var = new lw4(sp1Var);
            }
        } else {
            lw4Var = new lw4(sp1Var);
        }
        Object objL = lw4Var.Y;
        int i2 = lw4Var.Z;
        if (i2 == 0) {
            fy9.e(objL);
            lw4Var.X = hc0Var;
            lw4Var.Z = 1;
            objL = z7a.l(ob0Var, hc0Var, lw4Var);
            hr1 hr1Var = hr1.U;
            if (objL == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hc0Var = lw4Var.X;
            fy9.e(objL);
        }
        return new Long(((Boolean) objL).booleanValue() ? hc0Var.U.length : 0L);
    }
}
