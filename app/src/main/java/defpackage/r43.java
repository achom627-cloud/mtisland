package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r43 {
    public static final r43 b = new r43();
    public static final r43 c = new r43();
    public static final r43 d = new r43();
    public final ty4 a = new ty4(new t43[16]);

    public static void a(r43 r43Var) {
        r43Var.getClass();
        if (r43Var == b) {
            ev2.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (r43Var == c) {
            ev2.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        ty4 ty4Var = r43Var.a;
        int i = ty4Var.W;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = ty4Var.U;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = (t43) objArr[i2];
            if (!((ku4) obj).U.h0) {
                vv3.b("visitChildren called on an unattached node");
            }
            ty4 ty4Var2 = new ty4(new ku4[16]);
            ku4 ku4Var = ((ku4) obj).U;
            ku4 ku4Var2 = ku4Var.Z;
            if (ku4Var2 == null) {
                x99.a(ty4Var2, ku4Var);
            } else {
                ty4Var2.c(ku4Var2);
            }
            while (true) {
                int i3 = ty4Var2.W;
                if (i3 == 0) {
                    break;
                }
                ku4 ku4VarB = (ku4) ty4Var2.n(i3 - 1);
                if ((ku4VarB.X & 1024) == 0) {
                    x99.a(ty4Var2, ku4VarB);
                } else {
                    while (ku4VarB != null) {
                        if ((ku4VarB.W & 1024) != 0) {
                            ty4 ty4Var3 = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof b53) {
                                    if (((b53) ku4VarB).f1(7)) {
                                        break;
                                    }
                                } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                    int i4 = 0;
                                    for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                        if ((ku4Var3.W & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                ku4VarB = ku4Var3;
                                            } else {
                                                if (ty4Var3 == null) {
                                                    ty4Var3 = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var3.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var3.c(ku4Var3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var3);
                            }
                            break;
                        }
                        ku4VarB = ku4VarB.Z;
                    }
                }
            }
        }
    }
}
