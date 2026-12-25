package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h7a implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iL = 0;
        String strC = null;
        String strC2 = null;
        String strC3 = null;
        String strC4 = null;
        String strC5 = null;
        String strC6 = null;
        String strC7 = null;
        rr9 rr9Var = null;
        String[] strArrD = null;
        switch (this.a) {
            case 0:
                int iR = jz9.r(parcel);
                String strC8 = null;
                String strC9 = null;
                String strC10 = null;
                String strC11 = null;
                ca9 ca9Var = null;
                ca9 ca9Var2 = null;
                while (parcel.dataPosition() < iR) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 2:
                            strC = jz9.c(parcel, i);
                            break;
                        case 3:
                            strC8 = jz9.c(parcel, i);
                            break;
                        case 4:
                            strC9 = jz9.c(parcel, i);
                            break;
                        case 5:
                            strC10 = jz9.c(parcel, i);
                            break;
                        case 6:
                            strC11 = jz9.c(parcel, i);
                            break;
                        case 7:
                            ca9Var = (ca9) jz9.b(parcel, i, ca9.CREATOR);
                            break;
                        case '\b':
                            ca9Var2 = (ca9) jz9.b(parcel, i, ca9.CREATOR);
                            break;
                        default:
                            jz9.q(parcel, i);
                            break;
                    }
                }
                jz9.g(parcel, iR);
                rd9 rd9Var = new rd9();
                rd9Var.U = strC;
                rd9Var.V = strC8;
                rd9Var.W = strC9;
                rd9Var.X = strC10;
                rd9Var.Y = strC11;
                rd9Var.Z = ca9Var;
                rd9Var.a0 = ca9Var2;
                return rd9Var;
            case 1:
                int iR2 = jz9.r(parcel);
                while (parcel.dataPosition() < iR2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        iL = jz9.l(parcel, i2);
                    } else if (c != 2) {
                        jz9.q(parcel, i2);
                    } else {
                        strArrD = jz9.d(parcel, i2);
                    }
                }
                jz9.g(parcel, iR2);
                return new b8a(iL, strArrD);
            case 2:
                int iR3 = jz9.r(parcel);
                String strC12 = null;
                String strC13 = null;
                yt9[] yt9VarArr = null;
                en9[] en9VarArr = null;
                String[] strArrD2 = null;
                w69[] w69VarArr = null;
                while (parcel.dataPosition() < iR3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 2:
                            rr9Var = (rr9) jz9.b(parcel, i3, rr9.CREATOR);
                            break;
                        case 3:
                            strC12 = jz9.c(parcel, i3);
                            break;
                        case 4:
                            strC13 = jz9.c(parcel, i3);
                            break;
                        case 5:
                            yt9VarArr = (yt9[]) jz9.e(parcel, i3, yt9.CREATOR);
                            break;
                        case 6:
                            en9VarArr = (en9[]) jz9.e(parcel, i3, en9.CREATOR);
                            break;
                        case 7:
                            strArrD2 = jz9.d(parcel, i3);
                            break;
                        case '\b':
                            w69VarArr = (w69[]) jz9.e(parcel, i3, w69.CREATOR);
                            break;
                        default:
                            jz9.q(parcel, i3);
                            break;
                    }
                }
                jz9.g(parcel, iR3);
                eh9 eh9Var = new eh9();
                eh9Var.U = rr9Var;
                eh9Var.V = strC12;
                eh9Var.W = strC13;
                eh9Var.X = yt9VarArr;
                eh9Var.Y = en9VarArr;
                eh9Var.Z = strArrD2;
                eh9Var.a0 = w69VarArr;
                return eh9Var;
            case 3:
                int iR4 = jz9.r(parcel);
                int iL2 = 0;
                int iL3 = 0;
                String strC14 = null;
                String strC15 = null;
                byte[] bArr = null;
                Point[] pointArr = null;
                l8a l8aVar = null;
                r8a r8aVar = null;
                t8a t8aVar = null;
                c9a c9aVar = null;
                v8a v8aVar = null;
                n8a n8aVar = null;
                f8a f8aVar = null;
                h8a h8aVar = null;
                j8a j8aVar = null;
                while (parcel.dataPosition() < iR4) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            iL2 = jz9.l(parcel, i4);
                            break;
                        case 2:
                            strC14 = jz9.c(parcel, i4);
                            break;
                        case 3:
                            strC15 = jz9.c(parcel, i4);
                            break;
                        case 4:
                            int iN = jz9.n(parcel, i4);
                            int iDataPosition = parcel.dataPosition();
                            if (iN != 0) {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iN);
                                bArr = bArrCreateByteArray;
                            } else {
                                bArr = null;
                            }
                            break;
                        case 5:
                            pointArr = (Point[]) jz9.e(parcel, i4, Point.CREATOR);
                            break;
                        case 6:
                            iL3 = jz9.l(parcel, i4);
                            break;
                        case 7:
                            l8aVar = (l8a) jz9.b(parcel, i4, l8a.CREATOR);
                            break;
                        case '\b':
                            r8aVar = (r8a) jz9.b(parcel, i4, r8a.CREATOR);
                            break;
                        case '\t':
                            t8aVar = (t8a) jz9.b(parcel, i4, t8a.CREATOR);
                            break;
                        case '\n':
                            c9aVar = (c9a) jz9.b(parcel, i4, c9a.CREATOR);
                            break;
                        case 11:
                            v8aVar = (v8a) jz9.b(parcel, i4, v8a.CREATOR);
                            break;
                        case '\f':
                            n8aVar = (n8a) jz9.b(parcel, i4, n8a.CREATOR);
                            break;
                        case '\r':
                            f8aVar = (f8a) jz9.b(parcel, i4, f8a.CREATOR);
                            break;
                        case 14:
                            h8aVar = (h8a) jz9.b(parcel, i4, h8a.CREATOR);
                            break;
                        case 15:
                            j8aVar = (j8a) jz9.b(parcel, i4, j8a.CREATOR);
                            break;
                        default:
                            jz9.q(parcel, i4);
                            break;
                    }
                }
                jz9.g(parcel, iR4);
                return new e9a(iL2, strC14, strC15, bArr, pointArr, iL3, l8aVar, r8aVar, t8aVar, c9aVar, v8aVar, n8aVar, f8aVar, h8aVar, j8aVar);
            case 4:
                int iR5 = jz9.r(parcel);
                int iL4 = 0;
                int iL5 = 0;
                int iL6 = 0;
                int iL7 = 0;
                int iL8 = 0;
                int iL9 = 0;
                boolean zJ = false;
                String strC16 = null;
                while (parcel.dataPosition() < iR5) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            iL4 = jz9.l(parcel, i5);
                            break;
                        case 2:
                            iL5 = jz9.l(parcel, i5);
                            break;
                        case 3:
                            iL6 = jz9.l(parcel, i5);
                            break;
                        case 4:
                            iL7 = jz9.l(parcel, i5);
                            break;
                        case 5:
                            iL8 = jz9.l(parcel, i5);
                            break;
                        case 6:
                            iL9 = jz9.l(parcel, i5);
                            break;
                        case 7:
                            zJ = jz9.j(parcel, i5);
                            break;
                        case '\b':
                            strC16 = jz9.c(parcel, i5);
                            break;
                        default:
                            jz9.q(parcel, i5);
                            break;
                    }
                }
                jz9.g(parcel, iR5);
                return new d8a(iL4, iL5, iL6, iL7, iL8, iL9, zJ, strC16);
            case 5:
                int iR6 = jz9.r(parcel);
                String strC17 = null;
                String strC18 = null;
                String strC19 = null;
                String strC20 = null;
                String strC21 = null;
                d8a d8aVar = null;
                d8a d8aVar2 = null;
                while (parcel.dataPosition() < iR6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            strC17 = jz9.c(parcel, i6);
                            break;
                        case 2:
                            strC18 = jz9.c(parcel, i6);
                            break;
                        case 3:
                            strC19 = jz9.c(parcel, i6);
                            break;
                        case 4:
                            strC20 = jz9.c(parcel, i6);
                            break;
                        case 5:
                            strC21 = jz9.c(parcel, i6);
                            break;
                        case 6:
                            d8aVar = (d8a) jz9.b(parcel, i6, d8a.CREATOR);
                            break;
                        case 7:
                            d8aVar2 = (d8a) jz9.b(parcel, i6, d8a.CREATOR);
                            break;
                        default:
                            jz9.q(parcel, i6);
                            break;
                    }
                }
                jz9.g(parcel, iR6);
                return new f8a(strC17, strC18, strC19, strC20, strC21, d8aVar, d8aVar2);
            case 6:
                int iR7 = jz9.r(parcel);
                p8a p8aVar = null;
                String strC22 = null;
                String strC23 = null;
                r8a[] r8aVarArr = null;
                l8a[] l8aVarArr = null;
                String[] strArrD3 = null;
                b8a[] b8aVarArr = null;
                while (parcel.dataPosition() < iR7) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            p8aVar = (p8a) jz9.b(parcel, i7, p8a.CREATOR);
                            break;
                        case 2:
                            strC22 = jz9.c(parcel, i7);
                            break;
                        case 3:
                            strC23 = jz9.c(parcel, i7);
                            break;
                        case 4:
                            r8aVarArr = (r8a[]) jz9.e(parcel, i7, r8a.CREATOR);
                            break;
                        case 5:
                            l8aVarArr = (l8a[]) jz9.e(parcel, i7, l8a.CREATOR);
                            break;
                        case 6:
                            strArrD3 = jz9.d(parcel, i7);
                            break;
                        case 7:
                            b8aVarArr = (b8a[]) jz9.e(parcel, i7, b8a.CREATOR);
                            break;
                        default:
                            jz9.q(parcel, i7);
                            break;
                    }
                }
                jz9.g(parcel, iR7);
                return new h8a(p8aVar, strC22, strC23, r8aVarArr, l8aVarArr, strArrD3, b8aVarArr);
            case 7:
                int iR8 = jz9.r(parcel);
                String strC24 = null;
                String strC25 = null;
                String strC26 = null;
                String strC27 = null;
                String strC28 = null;
                String strC29 = null;
                String strC30 = null;
                String strC31 = null;
                String strC32 = null;
                String strC33 = null;
                String strC34 = null;
                String strC35 = null;
                String strC36 = null;
                String strC37 = null;
                while (parcel.dataPosition() < iR8) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            strC24 = jz9.c(parcel, i8);
                            break;
                        case 2:
                            strC25 = jz9.c(parcel, i8);
                            break;
                        case 3:
                            strC26 = jz9.c(parcel, i8);
                            break;
                        case 4:
                            strC27 = jz9.c(parcel, i8);
                            break;
                        case 5:
                            strC28 = jz9.c(parcel, i8);
                            break;
                        case 6:
                            strC29 = jz9.c(parcel, i8);
                            break;
                        case 7:
                            strC30 = jz9.c(parcel, i8);
                            break;
                        case '\b':
                            strC31 = jz9.c(parcel, i8);
                            break;
                        case '\t':
                            strC32 = jz9.c(parcel, i8);
                            break;
                        case '\n':
                            strC33 = jz9.c(parcel, i8);
                            break;
                        case 11:
                            strC34 = jz9.c(parcel, i8);
                            break;
                        case '\f':
                            strC35 = jz9.c(parcel, i8);
                            break;
                        case '\r':
                            strC36 = jz9.c(parcel, i8);
                            break;
                        case 14:
                            strC37 = jz9.c(parcel, i8);
                            break;
                        default:
                            jz9.q(parcel, i8);
                            break;
                    }
                }
                jz9.g(parcel, iR8);
                return new j8a(strC24, strC25, strC26, strC27, strC28, strC29, strC30, strC31, strC32, strC33, strC34, strC35, strC36, strC37);
            case 8:
                int iR9 = jz9.r(parcel);
                String strC38 = null;
                String strC39 = null;
                while (parcel.dataPosition() < iR9) {
                    int i9 = parcel.readInt();
                    char c2 = (char) i9;
                    if (c2 == 1) {
                        iL = jz9.l(parcel, i9);
                    } else if (c2 == 2) {
                        strC7 = jz9.c(parcel, i9);
                    } else if (c2 == 3) {
                        strC38 = jz9.c(parcel, i9);
                    } else if (c2 != 4) {
                        jz9.q(parcel, i9);
                    } else {
                        strC39 = jz9.c(parcel, i9);
                    }
                }
                jz9.g(parcel, iR9);
                return new l8a(iL, strC7, strC38, strC39);
            case 9:
                int iR10 = jz9.r(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < iR10) {
                    int i10 = parcel.readInt();
                    char c3 = (char) i10;
                    if (c3 == 1) {
                        jz9.t(parcel, i10, 8);
                        d = parcel.readDouble();
                    } else if (c3 != 2) {
                        jz9.q(parcel, i10);
                    } else {
                        jz9.t(parcel, i10, 8);
                        d2 = parcel.readDouble();
                    }
                }
                jz9.g(parcel, iR10);
                return new n8a(d, d2);
            case 10:
                int iR11 = jz9.r(parcel);
                String strC40 = null;
                String strC41 = null;
                String strC42 = null;
                String strC43 = null;
                String strC44 = null;
                String strC45 = null;
                String strC46 = null;
                while (parcel.dataPosition() < iR11) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            strC40 = jz9.c(parcel, i11);
                            break;
                        case 2:
                            strC41 = jz9.c(parcel, i11);
                            break;
                        case 3:
                            strC42 = jz9.c(parcel, i11);
                            break;
                        case 4:
                            strC43 = jz9.c(parcel, i11);
                            break;
                        case 5:
                            strC44 = jz9.c(parcel, i11);
                            break;
                        case 6:
                            strC45 = jz9.c(parcel, i11);
                            break;
                        case 7:
                            strC46 = jz9.c(parcel, i11);
                            break;
                        default:
                            jz9.q(parcel, i11);
                            break;
                    }
                }
                jz9.g(parcel, iR11);
                return new p8a(strC40, strC41, strC42, strC43, strC44, strC45, strC46);
            case 11:
                int iR12 = jz9.r(parcel);
                while (parcel.dataPosition() < iR12) {
                    int i12 = parcel.readInt();
                    char c4 = (char) i12;
                    if (c4 == 1) {
                        iL = jz9.l(parcel, i12);
                    } else if (c4 != 2) {
                        jz9.q(parcel, i12);
                    } else {
                        strC6 = jz9.c(parcel, i12);
                    }
                }
                jz9.g(parcel, iR12);
                return new r8a(strC6, iL);
            case 12:
                int iR13 = jz9.r(parcel);
                String strC47 = null;
                while (parcel.dataPosition() < iR13) {
                    int i13 = parcel.readInt();
                    char c5 = (char) i13;
                    if (c5 == 1) {
                        strC5 = jz9.c(parcel, i13);
                    } else if (c5 != 2) {
                        jz9.q(parcel, i13);
                    } else {
                        strC47 = jz9.c(parcel, i13);
                    }
                }
                jz9.g(parcel, iR13);
                return new t8a(strC5, strC47);
            case 13:
                int iR14 = jz9.r(parcel);
                String strC48 = null;
                while (parcel.dataPosition() < iR14) {
                    int i14 = parcel.readInt();
                    char c6 = (char) i14;
                    if (c6 == 1) {
                        strC4 = jz9.c(parcel, i14);
                    } else if (c6 != 2) {
                        jz9.q(parcel, i14);
                    } else {
                        strC48 = jz9.c(parcel, i14);
                    }
                }
                jz9.g(parcel, iR14);
                return new v8a(strC4, strC48);
            case 14:
                int iR15 = jz9.r(parcel);
                String strC49 = null;
                while (parcel.dataPosition() < iR15) {
                    int i15 = parcel.readInt();
                    char c7 = (char) i15;
                    if (c7 == 1) {
                        strC3 = jz9.c(parcel, i15);
                    } else if (c7 == 2) {
                        strC49 = jz9.c(parcel, i15);
                    } else if (c7 != 3) {
                        jz9.q(parcel, i15);
                    } else {
                        iL = jz9.l(parcel, i15);
                    }
                }
                jz9.g(parcel, iR15);
                return new c9a(iL, strC3, strC49);
            default:
                int iR16 = jz9.r(parcel);
                String strC50 = null;
                String strC51 = null;
                String strC52 = null;
                String strC53 = null;
                String strC54 = null;
                String strC55 = null;
                String strC56 = null;
                String strC57 = null;
                String strC58 = null;
                String strC59 = null;
                String strC60 = null;
                String strC61 = null;
                String strC62 = null;
                while (parcel.dataPosition() < iR16) {
                    int i16 = parcel.readInt();
                    String str = strC62;
                    switch ((char) i16) {
                        case 2:
                            strC2 = jz9.c(parcel, i16);
                            break;
                        case 3:
                            strC51 = jz9.c(parcel, i16);
                            break;
                        case 4:
                            strC52 = jz9.c(parcel, i16);
                            break;
                        case 5:
                            strC53 = jz9.c(parcel, i16);
                            break;
                        case 6:
                            strC54 = jz9.c(parcel, i16);
                            break;
                        case 7:
                            strC55 = jz9.c(parcel, i16);
                            break;
                        case '\b':
                            strC56 = jz9.c(parcel, i16);
                            break;
                        case '\t':
                            strC57 = jz9.c(parcel, i16);
                            break;
                        case '\n':
                            strC58 = jz9.c(parcel, i16);
                            break;
                        case 11:
                            strC59 = jz9.c(parcel, i16);
                            break;
                        case '\f':
                            strC60 = jz9.c(parcel, i16);
                            break;
                        case '\r':
                            strC61 = jz9.c(parcel, i16);
                            break;
                        case 14:
                            strC62 = jz9.c(parcel, i16);
                            continue;
                        case 15:
                            strC50 = jz9.c(parcel, i16);
                            break;
                        default:
                            jz9.q(parcel, i16);
                            break;
                    }
                    strC62 = str;
                }
                jz9.g(parcel, iR16);
                pk9 pk9Var = new pk9();
                pk9Var.U = strC2;
                pk9Var.V = strC51;
                pk9Var.W = strC52;
                pk9Var.X = strC53;
                pk9Var.Y = strC54;
                pk9Var.Z = strC55;
                pk9Var.a0 = strC56;
                pk9Var.b0 = strC57;
                pk9Var.c0 = strC58;
                pk9Var.d0 = strC59;
                pk9Var.e0 = strC60;
                pk9Var.f0 = strC61;
                pk9Var.g0 = strC62;
                pk9Var.h0 = strC50;
                return pk9Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rd9[i];
            case 1:
                return new b8a[i];
            case 2:
                return new eh9[i];
            case 3:
                return new e9a[i];
            case 4:
                return new d8a[i];
            case 5:
                return new f8a[i];
            case 6:
                return new h8a[i];
            case 7:
                return new j8a[i];
            case 8:
                return new l8a[i];
            case 9:
                return new n8a[i];
            case 10:
                return new p8a[i];
            case 11:
                return new r8a[i];
            case 12:
                return new t8a[i];
            case 13:
                return new v8a[i];
            case 14:
                return new c9a[i];
            default:
                return new pk9[i];
        }
    }
}
