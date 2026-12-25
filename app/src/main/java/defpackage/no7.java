package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6(with = po7.class)
public final class no7 implements Serializable {
    public static final mo7 Companion = new mo7();
    public final String U;
    public final int V;
    public final String W;
    public final String X;
    public final boolean Y;
    public final String Z;
    public final cl7 a0;
    public final cl7 b0;
    public final g77 c0;
    public final g77 d0;
    public final g77 e0;
    public final g77 f0;
    public final g77 g0;

    public no7(cl7 cl7Var, String str, int i, ArrayList arrayList, bi5 bi5Var, String str2, String str3, String str4, boolean z, String str5) {
        str.getClass();
        bi5Var.getClass();
        str2.getClass();
        this.U = str;
        this.V = i;
        this.W = str3;
        this.X = str4;
        this.Y = z;
        this.Z = str5;
        if (i < 0 || i >= 65536) {
            ev2.g(kq5.n("Port must be between 0 and 65535, or 0 if not set. Provided: ", i));
            throw null;
        }
        this.a0 = cl7Var;
        this.b0 = cl7Var == null ? cl7.W : cl7Var;
        this.c0 = new g77(new ga5(27, arrayList, this));
        final int i2 = 0;
        this.d0 = new g77(new x83(this) { // from class: lo7
            public final /* synthetic */ no7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                no7 no7Var = this.V;
                switch (i3) {
                    case 0:
                        String str6 = no7Var.Z;
                        int iD = r27.D(str6, '?', 0, 6) + 1;
                        if (iD == 0) {
                            return "";
                        }
                        int iD2 = r27.D(str6, '#', iD, 4);
                        return iD2 == -1 ? str6.substring(iD) : str6.substring(iD, iD2);
                    case 1:
                        String str7 = no7Var.Z;
                        String str8 = no7Var.W;
                        if (str8 == null) {
                            return null;
                        }
                        if (str8.length() == 0) {
                            return "";
                        }
                        int length = no7Var.b0.U.length() + 3;
                        return str7.substring(length, r27.F(str7, new char[]{':', '@'}, length, false));
                    case 2:
                        String str9 = no7Var.Z;
                        String str10 = no7Var.X;
                        if (str10 == null) {
                            return null;
                        }
                        return str10.length() == 0 ? "" : str9.substring(r27.D(str9, ':', no7Var.b0.U.length() + 3, 4) + 1, r27.D(str9, '@', 0, 6));
                    default:
                        String str11 = no7Var.Z;
                        int iD3 = r27.D(str11, '#', 0, 6) + 1;
                        return iD3 == 0 ? "" : str11.substring(iD3);
                }
            }
        });
        final int i3 = 1;
        this.e0 = new g77(new x83(this) { // from class: lo7
            public final /* synthetic */ no7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                no7 no7Var = this.V;
                switch (i4) {
                    case 0:
                        String str6 = no7Var.Z;
                        int iD = r27.D(str6, '?', 0, 6) + 1;
                        if (iD == 0) {
                            return "";
                        }
                        int iD2 = r27.D(str6, '#', iD, 4);
                        return iD2 == -1 ? str6.substring(iD) : str6.substring(iD, iD2);
                    case 1:
                        String str7 = no7Var.Z;
                        String str8 = no7Var.W;
                        if (str8 == null) {
                            return null;
                        }
                        if (str8.length() == 0) {
                            return "";
                        }
                        int length = no7Var.b0.U.length() + 3;
                        return str7.substring(length, r27.F(str7, new char[]{':', '@'}, length, false));
                    case 2:
                        String str9 = no7Var.Z;
                        String str10 = no7Var.X;
                        if (str10 == null) {
                            return null;
                        }
                        return str10.length() == 0 ? "" : str9.substring(r27.D(str9, ':', no7Var.b0.U.length() + 3, 4) + 1, r27.D(str9, '@', 0, 6));
                    default:
                        String str11 = no7Var.Z;
                        int iD3 = r27.D(str11, '#', 0, 6) + 1;
                        return iD3 == 0 ? "" : str11.substring(iD3);
                }
            }
        });
        final int i4 = 2;
        this.f0 = new g77(new x83(this) { // from class: lo7
            public final /* synthetic */ no7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i5 = i4;
                no7 no7Var = this.V;
                switch (i5) {
                    case 0:
                        String str6 = no7Var.Z;
                        int iD = r27.D(str6, '?', 0, 6) + 1;
                        if (iD == 0) {
                            return "";
                        }
                        int iD2 = r27.D(str6, '#', iD, 4);
                        return iD2 == -1 ? str6.substring(iD) : str6.substring(iD, iD2);
                    case 1:
                        String str7 = no7Var.Z;
                        String str8 = no7Var.W;
                        if (str8 == null) {
                            return null;
                        }
                        if (str8.length() == 0) {
                            return "";
                        }
                        int length = no7Var.b0.U.length() + 3;
                        return str7.substring(length, r27.F(str7, new char[]{':', '@'}, length, false));
                    case 2:
                        String str9 = no7Var.Z;
                        String str10 = no7Var.X;
                        if (str10 == null) {
                            return null;
                        }
                        return str10.length() == 0 ? "" : str9.substring(r27.D(str9, ':', no7Var.b0.U.length() + 3, 4) + 1, r27.D(str9, '@', 0, 6));
                    default:
                        String str11 = no7Var.Z;
                        int iD3 = r27.D(str11, '#', 0, 6) + 1;
                        return iD3 == 0 ? "" : str11.substring(iD3);
                }
            }
        });
        final int i5 = 3;
        this.g0 = new g77(new x83(this) { // from class: lo7
            public final /* synthetic */ no7 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i6 = i5;
                no7 no7Var = this.V;
                switch (i6) {
                    case 0:
                        String str6 = no7Var.Z;
                        int iD = r27.D(str6, '?', 0, 6) + 1;
                        if (iD == 0) {
                            return "";
                        }
                        int iD2 = r27.D(str6, '#', iD, 4);
                        return iD2 == -1 ? str6.substring(iD) : str6.substring(iD, iD2);
                    case 1:
                        String str7 = no7Var.Z;
                        String str8 = no7Var.W;
                        if (str8 == null) {
                            return null;
                        }
                        if (str8.length() == 0) {
                            return "";
                        }
                        int length = no7Var.b0.U.length() + 3;
                        return str7.substring(length, r27.F(str7, new char[]{':', '@'}, length, false));
                    case 2:
                        String str9 = no7Var.Z;
                        String str10 = no7Var.X;
                        if (str10 == null) {
                            return null;
                        }
                        return str10.length() == 0 ? "" : str9.substring(r27.D(str9, ':', no7Var.b0.U.length() + 3, 4) + 1, r27.D(str9, '@', 0, 6));
                    default:
                        String str11 = no7Var.Z;
                        int iD3 = r27.D(str11, '#', 0, 6) + 1;
                        return iD3 == 0 ? "" : str11.substring(iD3);
                }
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || no7.class != obj.getClass()) {
            return false;
        }
        return this.Z.equals(((no7) obj).Z);
    }

    public final int hashCode() {
        return this.Z.hashCode();
    }

    public final String toString() {
        return this.Z;
    }
}
