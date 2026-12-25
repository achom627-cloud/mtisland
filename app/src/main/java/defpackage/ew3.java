package defpackage;

import android.graphics.Bitmap;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ew3 {
    public volatile Bitmap a;
    public volatile th7 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public ew3(Bitmap bitmap) {
        ni9.e(bitmap);
        this.a = bitmap;
        this.c = bitmap.getWidth();
        this.d = bitmap.getHeight();
        b(0);
        this.e = 0;
        this.f = -1;
    }

    public static void b(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        ni9.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
    }

    public final Image.Plane[] a() {
        if (this.b == null) {
            return null;
        }
        return ((Image) this.b.V).getPlanes();
    }

    public ew3(Image image, int i, int i2, int i3) {
        this.b = new th7(13, image);
        this.c = i;
        this.d = i2;
        b(i3);
        this.e = i3;
        this.f = 35;
    }
}
