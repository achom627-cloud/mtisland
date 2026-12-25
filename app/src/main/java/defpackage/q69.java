package defpackage;

import android.os.Parcel;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q69 {
    public static final e53 a = new e53(20);
    public static final /* synthetic */ int b = 0;

    public static final void a(String str, z83 z83Var, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        boolean z;
        long j;
        x83 x83Var3 = x83Var2;
        ra3 ra3Var2 = ra3Var;
        str.getClass();
        z83Var.getClass();
        x83Var.getClass();
        x83Var3.getClass();
        ra3Var2.c0(280878780);
        int i2 = i | (ra3Var2.d(R.string.intent_action) ? 4 : 2) | (ra3Var2.d(R.drawable.ic_edit) ? 32 : 16) | (ra3Var2.d(R.string.intent_action_name) ? 256 : 128) | (ra3Var2.f(str) ? 16384 : 8192) | (ra3Var2.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var2.h(x83Var) ? 1048576 : 524288) | (ra3Var2.h(x83Var3) ? 8388608 : 4194304);
        if (ra3Var2.R(i2 & 1, (i2 & 4793491) != 4793490)) {
            long j2 = ef1.i;
            ma7 ma7VarN = cn2.n(p58.f(ra3Var).q, p58.f(ra3Var).q, j2, j2, j2, j2, j2, ra3Var, 2147469260);
            j26 j26Var = new j26();
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(str);
                ra3Var.k0(objO);
            }
            j26Var.U = (oy4) objO;
            f79.c(new b71(j26Var, str, z83Var, null, 1), ra3Var, str);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.intent_action, kr2.U, null, null, ra3Var, ((i2 << 3) & 112) | 384, 24);
            lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 14.0f, 0.0f, 0.0f, 12);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            lu4 lu4VarD3 = r48.d(nt6.e(g96.b(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), 1.0f), st6.B), p58.f(ra3Var).D, t86.b(st6.d));
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarD3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            n9a.b((String) ((oy4) j26Var.U).getValue(), new hc(5, j26Var), x79.d(ze9.m(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 14)), false, hd7.a(p58.g(ra3Var).k, p58.f(ra3Var).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214), i29.c(-168200925, new xj1(11, (byte) 0), ra3Var), null, k6a.e0, j44.d, null, true, 0, 0, null, ma7VarN, ra3Var, 12583296, 12607488, 4013912);
            ra3Var2 = ra3Var;
            h5a.b(ra3Var2, g96.b(iu4Var, 1.0f));
            kt3 kt3VarE = no8.e(R.drawable.ic_edit, ra3Var2, (i2 & 112) | 6);
            lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            CharSequence charSequence = (CharSequence) ((oy4) j26Var.U).getValue();
            if (charSequence == null || charSequence.length() == 0) {
                z = false;
                ra3Var2.a0(-1848872027);
                j = p58.f(ra3Var2).A;
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1848870137);
                j = p58.f(ra3Var2).q;
                z = false;
                ra3Var2.p(false);
            }
            uq3.a(kt3VarE, null, lu4VarK, j, ra3Var2, 48, 0);
            ra3Var2.p(true);
            lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
            boolean z3 = (i2 & 3670016) == 1048576 ? true : z;
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new s1(22, x83Var);
                ra3Var2.k0(objO2);
            }
            boolean z4 = z;
            s2a.a(lu4VarM2, R.drawable.ic_help, R.string.accessibility_help, (x83) objO2, ra3Var2, 0);
            h5a.b(ra3Var2, nt6.i(iu4Var, 8.0f));
            lu4 lu4VarM3 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
            boolean z5 = (i2 & 29360128) == 8388608 ? true : z4;
            Object objO3 = ra3Var2.O();
            if (z5 || objO3 == lo8Var) {
                x83Var3 = x83Var2;
                objO3 = new s1(23, x83Var3);
                ra3Var2.k0(objO3);
            } else {
                x83Var3 = x83Var2;
            }
            s2a.a(lu4VarM3, R.drawable.ic_macro_round, R.string.accessibility_help, (x83) objO3, ra3Var2, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(str, z83Var, x83Var, x83Var3, i, 9);
        }
    }

    public static od8 b(Parcel parcel, fa8 fa8Var) throws qe8 {
        int i = parcel.readInt();
        if (i == 0) {
            return new od8();
        }
        Object[] objArr = new Object[i + i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = parcel.readInt();
            int i5 = i2 + 4;
            byte[] bArrC = c(parcel, i4, i5);
            int i6 = i5 + i4;
            int i7 = i3 + i3;
            objArr[i7] = bArrC;
            int i8 = parcel.readInt();
            if (i8 == -1) {
                throw new qe8(pe8.i.e("Parcelable metadata values not allowed"));
            }
            if (i8 < 0) {
                throw new qe8(pe8.m.e("Unrecognized metadata sentinel"));
            }
            int i9 = i6 + 4;
            byte[] bArrC2 = c(parcel, i8, i9);
            i2 = i9 + i8;
            objArr[i7 + 1] = bArrC2;
        }
        int i10 = jc8.a;
        od8 od8Var = new od8();
        od8Var.b = i;
        od8Var.a = objArr;
        return od8Var;
    }

    public static byte[] c(Parcel parcel, int i, int i2) throws qe8 {
        if (i2 + i > 8192) {
            throw new qe8(pe8.j.e("Metadata too large"));
        }
        byte[] bArr = new byte[i];
        if (i > 0) {
            parcel.readByteArray(bArr);
        }
        return bArr;
    }
}
