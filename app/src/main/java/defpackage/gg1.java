package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gg1 implements x83 {
    public final /* synthetic */ int U;

    public /* synthetic */ gg1(int i) {
        this.U = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        switch (this.U) {
            case 0:
                i07 i07Var = hg1.a;
                return Boolean.TRUE;
            case 1:
                long jC = hw4.c(4284612846L);
                long jC2 = hw4.c(4281794739L);
                long jC3 = hw4.c(4278442694L);
                long jC4 = hw4.c(4278290310L);
                long j = ef1.e;
                long jC5 = hw4.c(4289724448L);
                long j2 = ef1.b;
                return new og1(jC, jC2, jC3, jC4, j, j, jC5, j, j2, j2, j2, j);
            case 2:
                return mm7.a;
            case 3:
                return new u64(2);
            case 4:
                i07 i07Var2 = hl1.a;
                return null;
            case 5:
                i07 i07Var3 = ol1.a;
                return null;
            case 6:
                return new nl1();
            case 7:
                i07 i07Var4 = ol1.a;
                return Boolean.FALSE;
            case 8:
                i07 i07Var5 = ol1.a;
                return Boolean.TRUE;
            case 9:
                ol1.e("LocalAutofillTree");
                throw null;
            case 10:
                ol1.e("LocalAutofillManager");
                throw null;
            case 11:
                ol1.e("LocalClipboardManager");
                throw null;
            case 12:
                ol1.e("LocalClipboard");
                throw null;
            case 13:
                ol1.e("LocalGraphicsContext");
                throw null;
            case 14:
                ol1.e("LocalDensity");
                throw null;
            case 15:
                ol1.e("LocalFocusManager");
                throw null;
            case 16:
                ol1.e("LocalFontFamilyResolver");
                throw null;
            case 17:
                ol1.e("LocalFontLoader");
                throw null;
            case 18:
                ol1.e("LocalHapticFeedback");
                throw null;
            case 19:
                ol1.e("LocalInputManager");
                throw null;
            case 20:
                ol1.e("LocalLayoutDirection");
                throw null;
            case 21:
                ol1.e("LocalProvidableLocaleList");
                throw null;
            case 22:
                ol1.e("LocalTextToolbar");
                throw null;
            case 23:
                ol1.e("LocalUriHandler");
                throw null;
            case 24:
                ol1.e("LocalViewConfiguration");
                throw null;
            case 25:
                ol1.e("LocalWindowInfo");
                throw null;
            case 26:
                al1.b("Unexpected call to default provider");
                throw new ii1();
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new LinkedHashMap();
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return m54.a("io.ktor.client.plugins.SaveBody");
            default:
                float f = hi2.a;
                return Boolean.TRUE;
        }
    }
}
