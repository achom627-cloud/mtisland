package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g07 implements ImageDecoder.OnHeaderDecodedListener {
    public final /* synthetic */ h40 a;
    public final /* synthetic */ f26 b;

    public g07(h40 h40Var, f26 f26Var) {
        this.a = h40Var;
        this.b = f26Var;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        final h40 h40Var = this.a;
        sd5 sd5Var = h40Var.b;
        gt6 gt6Var = sd5Var.b;
        kb6 kb6Var = sd5Var.c;
        yx2 yx2Var = et3.b;
        long jA = h99.a(width, height, gt6Var, kb6Var, (gt6) gx9.c(sd5Var, yx2Var));
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        if (width > 0 && height > 0 && (width != i || height != i2)) {
            double dB = h99.b(width, height, i, i2, sd5Var.c, (gt6) gx9.c(sd5Var, yx2Var));
            boolean z = dB < 1.0d;
            this.b.U = z;
            if (z || sd5Var.d == rr5.U) {
                imageDecoder.setTargetSize(ln4.h(((double) width) * dB), ln4.h(dB * ((double) height)));
            }
        }
        imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: d07
            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return ((Boolean) gx9.c(h40Var.b, ft3.f)).booleanValue();
            }
        });
        imageDecoder.setAllocator(ft3.a(sd5Var) == Bitmap.Config.HARDWARE ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!((Boolean) gx9.c(sd5Var, ft3.h)).booleanValue() ? 1 : 0);
        yx2 yx2Var2 = ft3.c;
        if (((ColorSpace) gx9.c(sd5Var, yx2Var2)) != null) {
            imageDecoder.setTargetColorSpace((ColorSpace) gx9.c(sd5Var, yx2Var2));
        }
        imageDecoder.setUnpremultipliedRequired(!((Boolean) gx9.c(sd5Var, ft3.d)).booleanValue());
    }
}
