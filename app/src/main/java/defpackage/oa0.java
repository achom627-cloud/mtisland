package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oa0 implements cz2 {
    public final /* synthetic */ int a;
    public final sd5 b;
    public final Object c;

    public /* synthetic */ oa0(Object obj, sd5 sd5Var, int i) {
        this.a = i;
        this.c = obj;
        this.b = sd5Var;
    }

    @Override // defpackage.cz2
    public final Object a(fs2 fs2Var) {
        int i = this.a;
        nv1 nv1Var = nv1.V;
        Object obj = this.c;
        sd5 sd5Var = this.b;
        switch (i) {
            case 0:
                c90 c90Var = new c90();
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                c90Var.write(bArr, 0, bArr.length);
                return new lx6(new mx6(c90Var, sd5Var.f, null), null, nv1Var);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return new lx6(new mx6(new k06(new ta0(byteBuffer)), sd5Var.f, new ua0(byteBuffer)), null, nv1Var);
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = ar7.a;
                boolean z = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof xr7);
                if (z) {
                    bitmapDrawable = new BitmapDrawable(sd5Var.a.getResources(), jf9.b(bitmapDrawable, ft3.a(sd5Var), sd5Var.b, sd5Var.c, (gt6) gx9.c(sd5Var, et3.b), sd5Var.d == rr5.V));
                }
                return new hs3(j5a.e(bitmapDrawable), z, nv1Var);
        }
    }
}
