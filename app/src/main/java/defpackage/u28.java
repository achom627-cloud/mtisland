package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u28 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ u28(int i) {
        this.a = i;
    }

    public static void a(sd3 sd3Var, Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        int i2 = sd3Var.U;
        lz9.l(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = sd3Var.V;
        lz9.l(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = sd3Var.W;
        lz9.l(parcel, 3, 4);
        parcel.writeInt(i4);
        lz9.h(parcel, 4, sd3Var.X);
        lz9.f(parcel, 5, sd3Var.Y);
        lz9.j(parcel, 6, sd3Var.Z, i);
        Bundle bundle = sd3Var.a0;
        if (bundle != null) {
            int iM2 = lz9.m(parcel, 7);
            parcel.writeBundle(bundle);
            lz9.n(parcel, iM2);
        }
        lz9.g(parcel, 8, sd3Var.b0, i);
        lz9.j(parcel, 10, sd3Var.c0, i);
        lz9.j(parcel, 11, sd3Var.d0, i);
        boolean z = sd3Var.e0;
        lz9.l(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = sd3Var.f0;
        lz9.l(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = sd3Var.g0;
        lz9.l(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        lz9.h(parcel, 15, sd3Var.h0);
        lz9.n(parcel, iM);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        double d = 0.0d;
        boolean zJ = false;
        int iL = 0;
        int iL2 = 0;
        int iL3 = 0;
        int iL4 = 0;
        int iL5 = 0;
        int iL6 = 0;
        int iL7 = 0;
        int iL8 = 0;
        int iL9 = 0;
        int iL10 = 0;
        int iL11 = 0;
        int iL12 = 0;
        int iL13 = 0;
        int iL14 = 0;
        switch (this.a) {
            case 0:
                int iR = jz9.r(parcel);
                long jM = 0;
                int iL15 = 0;
                String strC = null;
                String strC2 = null;
                String strC3 = null;
                String strC4 = null;
                Uri uri = null;
                String strC5 = null;
                String strC6 = null;
                ArrayList arrayListF = null;
                String strC7 = null;
                String strC8 = null;
                while (parcel.dataPosition() < iR) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 1:
                            iL15 = jz9.l(parcel, i);
                            break;
                        case 2:
                            strC = jz9.c(parcel, i);
                            break;
                        case 3:
                            strC2 = jz9.c(parcel, i);
                            break;
                        case 4:
                            strC3 = jz9.c(parcel, i);
                            break;
                        case 5:
                            strC4 = jz9.c(parcel, i);
                            break;
                        case 6:
                            uri = (Uri) jz9.b(parcel, i, Uri.CREATOR);
                            break;
                        case 7:
                            strC5 = jz9.c(parcel, i);
                            break;
                        case '\b':
                            jM = jz9.m(parcel, i);
                            break;
                        case '\t':
                            strC6 = jz9.c(parcel, i);
                            break;
                        case '\n':
                            arrayListF = jz9.f(parcel, i, Scope.CREATOR);
                            break;
                        case 11:
                            strC7 = jz9.c(parcel, i);
                            break;
                        case '\f':
                            strC8 = jz9.c(parcel, i);
                            break;
                        default:
                            jz9.q(parcel, i);
                            break;
                    }
                }
                jz9.g(parcel, iR);
                return new GoogleSignInAccount(iL15, strC, strC2, strC3, strC4, uri, strC5, jM, strC6, arrayListF, strC7, strC8);
            case 1:
                int iR2 = jz9.r(parcel);
                String strC9 = null;
                String strC10 = null;
                ArrayList arrayListF2 = null;
                while (parcel.dataPosition() < iR2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        arrayListF2 = jz9.f(parcel, i2, my2.CREATOR);
                    } else if (c == 2) {
                        zJ = jz9.j(parcel, i2);
                    } else if (c == 3) {
                        strC9 = jz9.c(parcel, i2);
                    } else if (c != 4) {
                        jz9.q(parcel, i2);
                    } else {
                        strC10 = jz9.c(parcel, i2);
                    }
                }
                jz9.g(parcel, iR2);
                return new cn(arrayListF2, zJ, strC9, strC10);
            case 2:
                int iR3 = jz9.r(parcel);
                boolean zJ2 = false;
                while (parcel.dataPosition() < iR3) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        iL14 = jz9.l(parcel, i3);
                    } else if (c2 != 2) {
                        jz9.q(parcel, i3);
                    } else {
                        zJ2 = jz9.j(parcel, i3);
                    }
                }
                jz9.g(parcel, iR3);
                return new tu4(iL14, zJ2);
            case 3:
                int iR4 = jz9.r(parcel);
                ArrayList<String> arrayList = null;
                String strC11 = null;
                while (parcel.dataPosition() < iR4) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        int iN = jz9.n(parcel, i4);
                        int iDataPosition = parcel.dataPosition();
                        if (iN == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iN);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c3 != 2) {
                        jz9.q(parcel, i4);
                    } else {
                        strC11 = jz9.c(parcel, i4);
                    }
                }
                jz9.g(parcel, iR4);
                return new o38(strC11, arrayList);
            case 4:
                int iR5 = jz9.r(parcel);
                y38 y38Var = null;
                while (parcel.dataPosition() < iR5) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        iL13 = jz9.l(parcel, i5);
                    } else if (c4 != 2) {
                        jz9.q(parcel, i5);
                    } else {
                        y38Var = (y38) jz9.b(parcel, i5, y38.CREATOR);
                    }
                }
                jz9.g(parcel, iR5);
                return new s38(iL13, y38Var);
            case 5:
                int iR6 = jz9.r(parcel);
                a48 a48Var = null;
                nm1 nm1Var = null;
                while (parcel.dataPosition() < iR6) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 1) {
                        iL12 = jz9.l(parcel, i6);
                    } else if (c5 == 2) {
                        nm1Var = (nm1) jz9.b(parcel, i6, nm1.CREATOR);
                    } else if (c5 != 3) {
                        jz9.q(parcel, i6);
                    } else {
                        a48Var = (a48) jz9.b(parcel, i6, a48.CREATOR);
                    }
                }
                jz9.g(parcel, iR6);
                return new t38(iL12, nm1Var, a48Var);
            case 6:
                int iR7 = jz9.r(parcel);
                int iL16 = -1;
                long jM2 = 0;
                long jM3 = 0;
                int iL17 = 0;
                int iL18 = 0;
                int iL19 = 0;
                int iL20 = 0;
                String strC12 = null;
                String strC13 = null;
                while (parcel.dataPosition() < iR7) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            iL17 = jz9.l(parcel, i7);
                            break;
                        case 2:
                            iL18 = jz9.l(parcel, i7);
                            break;
                        case 3:
                            iL19 = jz9.l(parcel, i7);
                            break;
                        case 4:
                            jM2 = jz9.m(parcel, i7);
                            break;
                        case 5:
                            jM3 = jz9.m(parcel, i7);
                            break;
                        case 6:
                            strC12 = jz9.c(parcel, i7);
                            break;
                        case 7:
                            strC13 = jz9.c(parcel, i7);
                            break;
                        case '\b':
                            iL20 = jz9.l(parcel, i7);
                            break;
                        case '\t':
                            iL16 = jz9.l(parcel, i7);
                            break;
                        default:
                            jz9.q(parcel, i7);
                            break;
                    }
                }
                jz9.g(parcel, iR7);
                return new qr4(iL17, iL18, iL19, jM2, jM3, strC12, strC13, iL20, iL16);
            case 7:
                int iR8 = jz9.r(parcel);
                int iL21 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                Account account = null;
                while (parcel.dataPosition() < iR8) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        iL11 = jz9.l(parcel, i8);
                    } else if (c6 == 2) {
                        account = (Account) jz9.b(parcel, i8, Account.CREATOR);
                    } else if (c6 == 3) {
                        iL21 = jz9.l(parcel, i8);
                    } else if (c6 != 4) {
                        jz9.q(parcel, i8);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) jz9.b(parcel, i8, GoogleSignInAccount.CREATOR);
                    }
                }
                jz9.g(parcel, iR8);
                return new y38(iL11, account, iL21, googleSignInAccount);
            case 8:
                int iR9 = jz9.r(parcel);
                int iL22 = 0;
                boolean zJ3 = false;
                boolean zJ4 = false;
                IBinder iBinderK = null;
                nm1 nm1Var2 = null;
                while (parcel.dataPosition() < iR9) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iL22 = jz9.l(parcel, i9);
                    } else if (c7 == 2) {
                        iBinderK = jz9.k(parcel, i9);
                    } else if (c7 == 3) {
                        nm1Var2 = (nm1) jz9.b(parcel, i9, nm1.CREATOR);
                    } else if (c7 == 4) {
                        zJ3 = jz9.j(parcel, i9);
                    } else if (c7 != 5) {
                        jz9.q(parcel, i9);
                    } else {
                        zJ4 = jz9.j(parcel, i9);
                    }
                }
                jz9.g(parcel, iR9);
                return new a48(iL22, iBinderK, nm1Var2, zJ3, zJ4);
            case 9:
                int iR10 = jz9.r(parcel);
                int iL23 = 0;
                int iL24 = 0;
                PendingIntent pendingIntent = null;
                String strC14 = null;
                while (true) {
                    Integer numValueOf = null;
                    while (true) {
                        if (parcel.dataPosition() >= iR10) {
                            jz9.g(parcel, iR10);
                            return new nm1(iL23, iL24, pendingIntent, strC14, numValueOf);
                        }
                        int i10 = parcel.readInt();
                        char c8 = (char) i10;
                        if (c8 == 1) {
                            iL23 = jz9.l(parcel, i10);
                        } else if (c8 == 2) {
                            iL24 = jz9.l(parcel, i10);
                        } else if (c8 == 3) {
                            pendingIntent = (PendingIntent) jz9.b(parcel, i10, PendingIntent.CREATOR);
                        } else if (c8 == 4) {
                            strC14 = jz9.c(parcel, i10);
                        } else if (c8 != 5) {
                            jz9.q(parcel, i10);
                        } else {
                            int iN2 = jz9.n(parcel, i10);
                            if (iN2 == 0) {
                            }
                            if (iN2 != 4) {
                                String hexString = Integer.toHexString(iN2);
                                StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + String.valueOf(4).length() + 19 + String.valueOf(iN2).length() + 4 + 1);
                                sb.append("Expected size ");
                                sb.append(4);
                                sb.append(" got ");
                                sb.append(iN2);
                                throw new ii1(kq5.r(sb, " (0x", hexString, ")"), parcel);
                            }
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                        break;
                    }
                }
                break;
            case 10:
                int iR11 = jz9.r(parcel);
                String strC15 = null;
                String strC16 = null;
                String strC17 = null;
                while (parcel.dataPosition() < iR11) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 2) {
                        iL10 = jz9.l(parcel, i11);
                    } else if (c9 == 3) {
                        strC17 = jz9.c(parcel, i11);
                    } else if (c9 == 4) {
                        strC15 = jz9.c(parcel, i11);
                    } else if (c9 != 5) {
                        jz9.q(parcel, i11);
                    } else {
                        strC16 = jz9.c(parcel, i11);
                    }
                }
                jz9.g(parcel, iR11);
                en9 en9Var = new en9();
                en9Var.U = iL10;
                en9Var.V = strC17;
                en9Var.W = strC15;
                en9Var.X = strC16;
                return en9Var;
            case 11:
                int iR12 = jz9.r(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < iR12) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 2) {
                        jz9.t(parcel, i12, 8);
                        d = parcel.readDouble();
                    } else if (c10 != 3) {
                        jz9.q(parcel, i12);
                    } else {
                        jz9.t(parcel, i12, 8);
                        d2 = parcel.readDouble();
                    }
                }
                jz9.g(parcel, iR12);
                lp9 lp9Var = new lp9();
                lp9Var.U = d;
                lp9Var.V = d2;
                return lp9Var;
            case 12:
                int iR13 = jz9.r(parcel);
                String strC18 = null;
                String strC19 = null;
                String strC20 = null;
                String strC21 = null;
                String strC22 = null;
                String strC23 = null;
                String strC24 = null;
                while (parcel.dataPosition() < iR13) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            strC24 = jz9.c(parcel, i13);
                            break;
                        case 3:
                            strC18 = jz9.c(parcel, i13);
                            break;
                        case 4:
                            strC19 = jz9.c(parcel, i13);
                            break;
                        case 5:
                            strC20 = jz9.c(parcel, i13);
                            break;
                        case 6:
                            strC21 = jz9.c(parcel, i13);
                            break;
                        case 7:
                            strC22 = jz9.c(parcel, i13);
                            break;
                        case '\b':
                            strC23 = jz9.c(parcel, i13);
                            break;
                        default:
                            jz9.q(parcel, i13);
                            break;
                    }
                }
                jz9.g(parcel, iR13);
                rr9 rr9Var = new rr9();
                rr9Var.U = strC24;
                rr9Var.V = strC18;
                rr9Var.W = strC19;
                rr9Var.X = strC20;
                rr9Var.Y = strC21;
                rr9Var.Z = strC22;
                rr9Var.a0 = strC23;
                return rr9Var;
            case 13:
                int iR14 = jz9.r(parcel);
                String strC25 = null;
                while (parcel.dataPosition() < iR14) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 2) {
                        iL9 = jz9.l(parcel, i14);
                    } else if (c11 != 3) {
                        jz9.q(parcel, i14);
                    } else {
                        strC25 = jz9.c(parcel, i14);
                    }
                }
                jz9.g(parcel, iR14);
                yt9 yt9Var = new yt9();
                yt9Var.U = iL9;
                yt9Var.V = strC25;
                return yt9Var;
            case 14:
                int iR15 = jz9.r(parcel);
                String strC26 = null;
                String strC27 = null;
                while (parcel.dataPosition() < iR15) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 2) {
                        strC27 = jz9.c(parcel, i15);
                    } else if (c12 != 3) {
                        jz9.q(parcel, i15);
                    } else {
                        strC26 = jz9.c(parcel, i15);
                    }
                }
                jz9.g(parcel, iR15);
                vv9 vv9Var = new vv9();
                vv9Var.U = strC27;
                vv9Var.V = strC26;
                return vv9Var;
            case 15:
                int iR16 = jz9.r(parcel);
                String strC28 = null;
                String strC29 = null;
                while (parcel.dataPosition() < iR16) {
                    int i16 = parcel.readInt();
                    char c13 = (char) i16;
                    if (c13 == 2) {
                        strC29 = jz9.c(parcel, i16);
                    } else if (c13 != 3) {
                        jz9.q(parcel, i16);
                    } else {
                        strC28 = jz9.c(parcel, i16);
                    }
                }
                jz9.g(parcel, iR16);
                rx9 rx9Var = new rx9();
                rx9Var.U = strC29;
                rx9Var.V = strC28;
                return rx9Var;
            case 16:
                int iR17 = jz9.r(parcel);
                int iL25 = 0;
                boolean zJ5 = false;
                boolean zJ6 = false;
                int iL26 = 0;
                int iL27 = 0;
                while (parcel.dataPosition() < iR17) {
                    int i17 = parcel.readInt();
                    char c14 = (char) i17;
                    if (c14 == 1) {
                        iL25 = jz9.l(parcel, i17);
                    } else if (c14 == 2) {
                        zJ5 = jz9.j(parcel, i17);
                    } else if (c14 == 3) {
                        zJ6 = jz9.j(parcel, i17);
                    } else if (c14 == 4) {
                        iL26 = jz9.l(parcel, i17);
                    } else if (c14 != 5) {
                        jz9.q(parcel, i17);
                    } else {
                        iL27 = jz9.l(parcel, i17);
                    }
                }
                jz9.g(parcel, iR17);
                return new j86(iL25, zJ5, zJ6, iL26, iL27);
            case 17:
                int iR18 = jz9.r(parcel);
                String strC30 = null;
                String strC31 = null;
                while (parcel.dataPosition() < iR18) {
                    int i18 = parcel.readInt();
                    char c15 = (char) i18;
                    if (c15 == 2) {
                        strC31 = jz9.c(parcel, i18);
                    } else if (c15 == 3) {
                        strC30 = jz9.c(parcel, i18);
                    } else if (c15 != 4) {
                        jz9.q(parcel, i18);
                    } else {
                        iL8 = jz9.l(parcel, i18);
                    }
                }
                jz9.g(parcel, iR18);
                wz9 wz9Var = new wz9();
                wz9Var.U = strC31;
                wz9Var.V = strC30;
                wz9Var.W = iL8;
                return wz9Var;
            case 18:
                int iR19 = jz9.r(parcel);
                boolean zJ7 = false;
                while (parcel.dataPosition() < iR19) {
                    int i19 = parcel.readInt();
                    char c16 = (char) i19;
                    if (c16 == 2) {
                        iL7 = jz9.l(parcel, i19);
                    } else if (c16 != 3) {
                        jz9.q(parcel, i19);
                    } else {
                        zJ7 = jz9.j(parcel, i19);
                    }
                }
                jz9.g(parcel, iR19);
                d98 d98Var = new d98();
                d98Var.U = iL7;
                d98Var.V = zJ7;
                return d98Var;
            case 19:
                int iR20 = jz9.r(parcel);
                long jM4 = 0;
                int iL28 = 0;
                int iL29 = 0;
                int iL30 = 0;
                int iL31 = 0;
                while (parcel.dataPosition() < iR20) {
                    int i20 = parcel.readInt();
                    char c17 = (char) i20;
                    if (c17 == 2) {
                        iL28 = jz9.l(parcel, i20);
                    } else if (c17 == 3) {
                        iL29 = jz9.l(parcel, i20);
                    } else if (c17 == 4) {
                        iL30 = jz9.l(parcel, i20);
                    } else if (c17 == 5) {
                        jM4 = jz9.m(parcel, i20);
                    } else if (c17 != 6) {
                        jz9.q(parcel, i20);
                    } else {
                        iL31 = jz9.l(parcel, i20);
                    }
                }
                jz9.g(parcel, iR20);
                return new vd8(iL28, iL29, iL30, iL31, jM4);
            case 20:
                int iR21 = jz9.r(parcel);
                long jM5 = -1;
                int iL32 = 0;
                boolean zJ8 = false;
                String strC32 = null;
                while (parcel.dataPosition() < iR21) {
                    int i21 = parcel.readInt();
                    char c18 = (char) i21;
                    if (c18 == 1) {
                        strC32 = jz9.c(parcel, i21);
                    } else if (c18 == 2) {
                        iL32 = jz9.l(parcel, i21);
                    } else if (c18 == 3) {
                        jM5 = jz9.m(parcel, i21);
                    } else if (c18 != 4) {
                        jz9.q(parcel, i21);
                    } else {
                        zJ8 = jz9.j(parcel, i21);
                    }
                }
                jz9.g(parcel, iR21);
                return new my2(strC32, iL32, jM5, zJ8);
            case 21:
                int iR22 = jz9.r(parcel);
                String strC33 = null;
                while (parcel.dataPosition() < iR22) {
                    int i22 = parcel.readInt();
                    char c19 = (char) i22;
                    if (c19 == 1) {
                        iL6 = jz9.l(parcel, i22);
                    } else if (c19 != 2) {
                        jz9.q(parcel, i22);
                    } else {
                        strC33 = jz9.c(parcel, i22);
                    }
                }
                jz9.g(parcel, iR22);
                return new Scope(strC33, iL6);
            case 22:
                int iR23 = jz9.r(parcel);
                PendingIntent pendingIntent2 = null;
                nm1 nm1Var3 = null;
                String strC34 = null;
                while (parcel.dataPosition() < iR23) {
                    int i23 = parcel.readInt();
                    char c20 = (char) i23;
                    if (c20 == 1) {
                        iL5 = jz9.l(parcel, i23);
                    } else if (c20 == 2) {
                        strC34 = jz9.c(parcel, i23);
                    } else if (c20 == 3) {
                        pendingIntent2 = (PendingIntent) jz9.b(parcel, i23, PendingIntent.CREATOR);
                    } else if (c20 != 4) {
                        jz9.q(parcel, i23);
                    } else {
                        nm1Var3 = (nm1) jz9.b(parcel, i23, nm1.CREATOR);
                    }
                }
                jz9.g(parcel, iR23);
                return new Status(iL5, strC34, pendingIntent2, nm1Var3);
            case 23:
                int iR24 = jz9.r(parcel);
                String[] strArrD = null;
                while (parcel.dataPosition() < iR24) {
                    int i24 = parcel.readInt();
                    char c21 = (char) i24;
                    if (c21 == 2) {
                        iL4 = jz9.l(parcel, i24);
                    } else if (c21 != 3) {
                        jz9.q(parcel, i24);
                    } else {
                        strArrD = jz9.d(parcel, i24);
                    }
                }
                jz9.g(parcel, iR24);
                w69 w69Var = new w69();
                w69Var.U = iL4;
                w69Var.V = strArrD;
                return w69Var;
            case 24:
                int iR25 = jz9.r(parcel);
                Bundle bundle = null;
                my2[] my2VarArr = null;
                rm1 rm1Var = null;
                while (parcel.dataPosition() < iR25) {
                    int i25 = parcel.readInt();
                    char c22 = (char) i25;
                    if (c22 == 1) {
                        int iN3 = jz9.n(parcel, i25);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iN3 == 0) {
                            bundle = null;
                        } else {
                            Bundle bundle2 = parcel.readBundle();
                            parcel.setDataPosition(iDataPosition2 + iN3);
                            bundle = bundle2;
                        }
                    } else if (c22 == 2) {
                        my2VarArr = (my2[]) jz9.e(parcel, i25, my2.CREATOR);
                    } else if (c22 == 3) {
                        iL3 = jz9.l(parcel, i25);
                    } else if (c22 != 4) {
                        jz9.q(parcel, i25);
                    } else {
                        rm1Var = (rm1) jz9.b(parcel, i25, rm1.CREATOR);
                    }
                }
                jz9.g(parcel, iR25);
                ba9 ba9Var = new ba9();
                ba9Var.U = bundle;
                ba9Var.V = my2VarArr;
                ba9Var.W = iL3;
                ba9Var.X = rm1Var;
                return ba9Var;
            case 25:
                int iR26 = jz9.r(parcel);
                boolean zJ9 = false;
                boolean zJ10 = false;
                int iL33 = 0;
                j86 j86Var = null;
                int[] iArr = null;
                while (true) {
                    int[] iArr2 = null;
                    while (true) {
                        if (parcel.dataPosition() >= iR26) {
                            jz9.g(parcel, iR26);
                            return new rm1(j86Var, zJ9, zJ10, iArr, iL33, iArr2);
                        }
                        int i26 = parcel.readInt();
                        switch ((char) i26) {
                            case 1:
                                j86Var = (j86) jz9.b(parcel, i26, j86.CREATOR);
                                break;
                            case 2:
                                zJ9 = jz9.j(parcel, i26);
                                break;
                            case 3:
                                zJ10 = jz9.j(parcel, i26);
                                break;
                            case 4:
                                int iN4 = jz9.n(parcel, i26);
                                int iDataPosition3 = parcel.dataPosition();
                                if (iN4 != 0) {
                                    int[] iArrCreateIntArray = parcel.createIntArray();
                                    parcel.setDataPosition(iDataPosition3 + iN4);
                                    iArr = iArrCreateIntArray;
                                } else {
                                    iArr = null;
                                }
                                break;
                            case 5:
                                iL33 = jz9.l(parcel, i26);
                                break;
                            case 6:
                                int iN5 = jz9.n(parcel, i26);
                                int iDataPosition4 = parcel.dataPosition();
                                if (iN5 != 0) {
                                    int[] iArrCreateIntArray2 = parcel.createIntArray();
                                    parcel.setDataPosition(iDataPosition4 + iN5);
                                    iArr2 = iArrCreateIntArray2;
                                }
                                break;
                            default:
                                jz9.q(parcel, i26);
                                break;
                        }
                    }
                }
                break;
            case 26:
                int iR27 = jz9.r(parcel);
                Bundle bundle3 = new Bundle();
                Scope[] scopeArr = sd3.i0;
                my2[] my2VarArr2 = sd3.j0;
                my2[] my2VarArr3 = my2VarArr2;
                int iL34 = 0;
                int iL35 = 0;
                int iL36 = 0;
                boolean zJ11 = false;
                int iL37 = 0;
                boolean zJ12 = false;
                String strC35 = null;
                IBinder iBinderK2 = null;
                Account account2 = null;
                String strC36 = null;
                while (parcel.dataPosition() < iR27) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            iL34 = jz9.l(parcel, i27);
                            break;
                        case 2:
                            iL35 = jz9.l(parcel, i27);
                            break;
                        case 3:
                            iL36 = jz9.l(parcel, i27);
                            break;
                        case 4:
                            strC35 = jz9.c(parcel, i27);
                            break;
                        case 5:
                            iBinderK2 = jz9.k(parcel, i27);
                            break;
                        case 6:
                            scopeArr = (Scope[]) jz9.e(parcel, i27, Scope.CREATOR);
                            break;
                        case 7:
                            int iN6 = jz9.n(parcel, i27);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iN6 != 0) {
                                Bundle bundle4 = parcel.readBundle();
                                parcel.setDataPosition(iDataPosition5 + iN6);
                                bundle3 = bundle4;
                            } else {
                                bundle3 = null;
                            }
                            break;
                        case '\b':
                            account2 = (Account) jz9.b(parcel, i27, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            jz9.q(parcel, i27);
                            break;
                        case '\n':
                            my2VarArr2 = (my2[]) jz9.e(parcel, i27, my2.CREATOR);
                            break;
                        case 11:
                            my2VarArr3 = (my2[]) jz9.e(parcel, i27, my2.CREATOR);
                            break;
                        case '\f':
                            zJ11 = jz9.j(parcel, i27);
                            break;
                        case '\r':
                            iL37 = jz9.l(parcel, i27);
                            break;
                        case 14:
                            zJ12 = jz9.j(parcel, i27);
                            break;
                        case 15:
                            strC36 = jz9.c(parcel, i27);
                            break;
                    }
                }
                jz9.g(parcel, iR27);
                return new sd3(iL34, iL35, iL36, strC35, iBinderK2, scopeArr, bundle3, account2, my2VarArr2, my2VarArr3, zJ11, iL37, zJ12, strC36);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                int iR28 = jz9.r(parcel);
                long jM6 = -1;
                boolean zJ13 = false;
                int iL38 = 0;
                int iL39 = 0;
                String strC37 = null;
                while (parcel.dataPosition() < iR28) {
                    int i28 = parcel.readInt();
                    char c23 = (char) i28;
                    if (c23 == 1) {
                        zJ13 = jz9.j(parcel, i28);
                    } else if (c23 == 2) {
                        strC37 = jz9.c(parcel, i28);
                    } else if (c23 == 3) {
                        iL38 = jz9.l(parcel, i28);
                    } else if (c23 == 4) {
                        iL39 = jz9.l(parcel, i28);
                    } else if (c23 != 5) {
                        jz9.q(parcel, i28);
                    } else {
                        jM6 = jz9.m(parcel, i28);
                    }
                }
                jz9.g(parcel, iR28);
                return new xv9(zJ13, strC37, iL38, iL39, jM6);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                int iR29 = jz9.r(parcel);
                int iL40 = 0;
                boolean zJ14 = false;
                String strC38 = null;
                String strC39 = null;
                Point[] pointArr = null;
                en9 en9Var2 = null;
                yt9 yt9Var2 = null;
                vv9 vv9Var2 = null;
                wz9 wz9Var2 = null;
                rx9 rx9Var2 = null;
                lp9 lp9Var2 = null;
                rd9 rd9Var = null;
                eh9 eh9Var = null;
                pk9 pk9Var = null;
                byte[] bArrCreateByteArray = null;
                while (parcel.dataPosition() < iR29) {
                    int i29 = parcel.readInt();
                    rx9 rx9Var3 = rx9Var2;
                    switch ((char) i29) {
                        case 2:
                            iL2 = jz9.l(parcel, i29);
                            break;
                        case 3:
                            strC38 = jz9.c(parcel, i29);
                            break;
                        case 4:
                            strC39 = jz9.c(parcel, i29);
                            break;
                        case 5:
                            iL40 = jz9.l(parcel, i29);
                            break;
                        case 6:
                            pointArr = (Point[]) jz9.e(parcel, i29, Point.CREATOR);
                            break;
                        case 7:
                            en9Var2 = (en9) jz9.b(parcel, i29, en9.CREATOR);
                            break;
                        case '\b':
                            yt9Var2 = (yt9) jz9.b(parcel, i29, yt9.CREATOR);
                            break;
                        case '\t':
                            vv9Var2 = (vv9) jz9.b(parcel, i29, vv9.CREATOR);
                            break;
                        case '\n':
                            wz9Var2 = (wz9) jz9.b(parcel, i29, wz9.CREATOR);
                            break;
                        case 11:
                            rx9Var2 = (rx9) jz9.b(parcel, i29, rx9.CREATOR);
                            continue;
                        case '\f':
                            lp9Var2 = (lp9) jz9.b(parcel, i29, lp9.CREATOR);
                            break;
                        case '\r':
                            rd9Var = (rd9) jz9.b(parcel, i29, rd9.CREATOR);
                            break;
                        case 14:
                            eh9Var = (eh9) jz9.b(parcel, i29, eh9.CREATOR);
                            break;
                        case 15:
                            pk9Var = (pk9) jz9.b(parcel, i29, pk9.CREATOR);
                            break;
                        case 16:
                            int iN7 = jz9.n(parcel, i29);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iN7 != 0) {
                                bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition6 + iN7);
                            } else {
                                bArrCreateByteArray = null;
                            }
                            break;
                        case 17:
                            zJ14 = jz9.j(parcel, i29);
                            break;
                        case 18:
                            jz9.t(parcel, i29, 8);
                            d = parcel.readDouble();
                            break;
                        default:
                            jz9.q(parcel, i29);
                            break;
                    }
                    rx9Var2 = rx9Var3;
                }
                jz9.g(parcel, iR29);
                y1a y1aVar = new y1a();
                y1aVar.U = iL2;
                y1aVar.V = strC38;
                y1aVar.i0 = bArrCreateByteArray;
                y1aVar.W = strC39;
                y1aVar.X = iL40;
                y1aVar.Y = pointArr;
                y1aVar.j0 = zJ14;
                y1aVar.k0 = d;
                y1aVar.Z = en9Var2;
                y1aVar.a0 = yt9Var2;
                y1aVar.b0 = vv9Var2;
                y1aVar.c0 = wz9Var2;
                y1aVar.d0 = rx9Var2;
                y1aVar.e0 = lp9Var2;
                y1aVar.f0 = rd9Var;
                y1aVar.g0 = eh9Var;
                y1aVar.h0 = pk9Var;
                return y1aVar;
            default:
                int iR30 = jz9.r(parcel);
                int iL41 = 0;
                int iL42 = 0;
                int iL43 = 0;
                int iL44 = 0;
                int iL45 = 0;
                boolean zJ15 = false;
                String strC40 = null;
                while (parcel.dataPosition() < iR30) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 2:
                            iL = jz9.l(parcel, i30);
                            break;
                        case 3:
                            iL41 = jz9.l(parcel, i30);
                            break;
                        case 4:
                            iL42 = jz9.l(parcel, i30);
                            break;
                        case 5:
                            iL43 = jz9.l(parcel, i30);
                            break;
                        case 6:
                            iL44 = jz9.l(parcel, i30);
                            break;
                        case 7:
                            iL45 = jz9.l(parcel, i30);
                            break;
                        case '\b':
                            zJ15 = jz9.j(parcel, i30);
                            break;
                        case '\t':
                            strC40 = jz9.c(parcel, i30);
                            break;
                        default:
                            jz9.q(parcel, i30);
                            break;
                    }
                }
                jz9.g(parcel, iR30);
                ca9 ca9Var = new ca9();
                ca9Var.U = iL;
                ca9Var.V = iL41;
                ca9Var.W = iL42;
                ca9Var.X = iL43;
                ca9Var.Y = iL44;
                ca9Var.Z = iL45;
                ca9Var.a0 = zJ15;
                ca9Var.b0 = strC40;
                return ca9Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new GoogleSignInAccount[i];
            case 1:
                return new cn[i];
            case 2:
                return new tu4[i];
            case 3:
                return new o38[i];
            case 4:
                return new s38[i];
            case 5:
                return new t38[i];
            case 6:
                return new qr4[i];
            case 7:
                return new y38[i];
            case 8:
                return new a48[i];
            case 9:
                return new nm1[i];
            case 10:
                return new en9[i];
            case 11:
                return new lp9[i];
            case 12:
                return new rr9[i];
            case 13:
                return new yt9[i];
            case 14:
                return new vv9[i];
            case 15:
                return new rx9[i];
            case 16:
                return new j86[i];
            case 17:
                return new wz9[i];
            case 18:
                return new d98[i];
            case 19:
                return new vd8[i];
            case 20:
                return new my2[i];
            case 21:
                return new Scope[i];
            case 22:
                return new Status[i];
            case 23:
                return new w69[i];
            case 24:
                return new ba9[i];
            case 25:
                return new rm1[i];
            case 26:
                return new sd3[i];
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new xv9[i];
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new y1a[i];
            default:
                return new ca9[i];
        }
    }
}
