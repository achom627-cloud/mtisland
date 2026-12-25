package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qh8 {
    public static final ij1 a = new ij1(210148896, false, new lj1(0));

    public static final void a(cb1 cb1Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        cb1 cb1Var2;
        int i2;
        ra3Var.c0(-1334306019);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    cb1Var2 = (cb1) fz8.c(m26.a(cb1.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                cb1Var2 = cb1Var;
            }
            ra3Var.q();
            oy4 oy4VarB = a5a.b(cb1Var2.i, kr2.U, null, ra3Var, 112, 2);
            sd6 sd6Var = cb1Var2.b;
            int i5 = ln4.i(((dc2) ra3Var.j(ol1.h)).C(st6.m));
            ((dk5) ra3Var.j(xq7.e)).getClass();
            zf zfVarA = dk5.a(er3.W, i5);
            xl4.b(cb1Var2.f, q05Var, ra3Var, i2 & 112);
            oy4 oy4VarC = a5a.c(cb1Var2.h, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new r43();
                ra3Var.k0(objO);
            }
            r43 r43Var = (r43) objO;
            bx6 bx6Var = (bx6) ra3Var.j(ol1.q);
            boolean z = ((ab1) oy4VarC.getValue()).a;
            boolean zH = ra3Var.h(cb1Var2);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new za1(cb1Var2, i4);
                ra3Var.k0(objO2);
            }
            j79.a(z, null, (x83) objO2, ra3Var, 0, 2);
            ra3Var2 = ra3Var;
            g69.b(i29.c(1714702293, new b5(cb1Var2, oy4VarC, q05Var, bx6Var, r43Var, sd6Var, oy4VarB, i5, zfVarA), ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            cb1Var2 = cb1Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, cb1Var2, q05Var, 15);
        }
    }

    public static boolean b(byte b) {
        return b > -65;
    }

    public static ir4 c(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            e83.i("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    ir4 ir4Var = new ir4();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    ir4Var.X = byteBufferDuplicate;
                    ir4Var.U = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    ir4Var.V = i6;
                    ir4Var.W = ((ByteBuffer) ir4Var.X).getShort(i6);
                    return ir4Var;
                }
            }
        }
        e83.i("Cannot read metadata.");
        return null;
    }
}
