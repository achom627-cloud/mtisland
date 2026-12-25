package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mt implements bz2 {
    public final /* synthetic */ int a;

    public /* synthetic */ mt(int i) {
        this.a = i;
    }

    @Override // defpackage.bz2
    public final cz2 a(Object obj, sd5 sd5Var, w06 w06Var) {
        int i = 0;
        int i2 = 1;
        int i3 = 2;
        switch (this.a) {
            case 0:
                ko7 ko7Var = (ko7) obj;
                Bitmap.Config[] configArr = ar7.a;
                if (oz3.d(ko7Var.c, "file") && oz3.d(df1.H(w58.e(ko7Var)), "android_asset")) {
                    return new nt(ko7Var, sd5Var, i);
                }
                return null;
            case 1:
                return new i40((Bitmap) obj);
            case 2:
                return new oa0((byte[]) obj, sd5Var, i);
            case 3:
                return new oa0((ByteBuffer) obj, sd5Var, i2);
            case 4:
                ko7 ko7Var2 = (ko7) obj;
                if (oz3.d(ko7Var2.c, "content")) {
                    return new nt(ko7Var2, sd5Var, i2);
                }
                return null;
            case 5:
                ko7 ko7Var3 = (ko7) obj;
                if (oz3.d(ko7Var3.c, "data")) {
                    return new nt(ko7Var3, sd5Var, i3);
                }
                return null;
            case 6:
                return new oa0((Drawable) obj, sd5Var, i3);
            case 7:
                ko7 ko7Var4 = (ko7) obj;
                String str = ko7Var4.c;
                if ((str != null && !str.equals("file")) || ko7Var4.e == null) {
                    return null;
                }
                Bitmap.Config[] configArr2 = ar7.a;
                if (oz3.d(ko7Var4.c, "file") && oz3.d(df1.H(w58.e(ko7Var4)), "android_asset")) {
                    return null;
                }
                return new nt(ko7Var4, sd5Var, 3);
            case 8:
                ko7 ko7Var5 = (ko7) obj;
                if (oz3.d(ko7Var5.c, "jar:file")) {
                    return new nt(ko7Var5, sd5Var, 4);
                }
                return null;
            default:
                ko7 ko7Var6 = (ko7) obj;
                if (oz3.d(ko7Var6.c, "android.resource")) {
                    return new nt(ko7Var6, sd5Var, 5);
                }
                return null;
        }
    }
}
