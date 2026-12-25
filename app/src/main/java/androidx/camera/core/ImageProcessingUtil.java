package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import defpackage.cba;
import defpackage.qs3;
import defpackage.ss3;
import defpackage.us3;
import defpackage.xr3;
import defpackage.xs3;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(us3 us3Var) {
        if (!e(us3Var)) {
            cba.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int iC = us3Var.c();
        int iB = us3Var.b();
        int iQ = us3Var.p()[0].q();
        int iQ2 = us3Var.p()[1].q();
        int iQ3 = us3Var.p()[2].q();
        int iR = us3Var.p()[0].r();
        int iR2 = us3Var.p()[1].r();
        if (nativeShiftPixel(us3Var.p()[0].d(), iQ, us3Var.p()[1].d(), iQ2, us3Var.p()[2].d(), iQ3, iR, iR2, iC, iB, iR, iR2, iR2) != 0) {
            cba.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static xr3 b(us3 us3Var, xs3 xs3Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!e(us3Var)) {
            cba.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!d(i)) {
            cba.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = xs3Var.getSurface();
        int iC = us3Var.c();
        int iB = us3Var.b();
        int iQ = us3Var.p()[0].q();
        int iQ2 = us3Var.p()[1].q();
        int iQ3 = us3Var.p()[2].q();
        int iR = us3Var.p()[0].r();
        int iR2 = us3Var.p()[1].r();
        if (nativeConvertAndroid420ToABGR(us3Var.p()[0].d(), iQ, us3Var.p()[1].d(), iQ2, us3Var.p()[2].d(), iQ3, iR, iR2, surface, byteBuffer, iC, iB, z ? iR : 0, z ? iR2 : 0, z ? iR2 : 0, i) != 0) {
            cba.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            cba.b("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "], image count: " + a);
            a = a + 1;
        }
        us3 us3VarF = xs3Var.f();
        if (us3VarF == null) {
            cba.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        xr3 xr3Var = new xr3(us3VarF);
        xr3Var.g(new qs3(us3VarF, us3Var, 0));
        return xr3Var;
    }

    public static void c(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean d(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }

    public static boolean e(us3 us3Var) {
        return us3Var.getFormat() == 35 && us3Var.p().length == 3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    public static xr3 f(us3 us3Var, xs3 xs3Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        xr3 xr3Var;
        if (!e(us3Var)) {
            cba.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!d(i)) {
            cba.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i > 0) {
            int iC = us3Var.c();
            int iB = us3Var.b();
            int iQ = us3Var.p()[0].q();
            int iQ2 = us3Var.p()[1].q();
            int iQ3 = us3Var.p()[2].q();
            int iR = us3Var.p()[1].r();
            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
            if (imageDequeueInputImage == null) {
                xr3Var = null;
            } else {
                xr3Var = null;
                if (nativeRotateYUV(us3Var.p()[0].d(), iQ, us3Var.p()[1].d(), iQ2, us3Var.p()[2].d(), iQ3, iR, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iC, iB, i) == 0) {
                    imageWriter.queueInputImage(imageDequeueInputImage);
                    us3 us3VarF = xs3Var.f();
                    if (us3VarF == null) {
                        cba.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                        return null;
                    }
                    xr3 xr3Var2 = new xr3(us3VarF);
                    xr3Var2.g(new qs3(us3VarF, us3Var, 1));
                    return xr3Var2;
                }
            }
        } else {
            xr3Var = null;
        }
        cba.c("ImageProcessingUtil", "rotate YUV failure");
        return xr3Var;
    }

    public static xr3 g(us3 us3Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i) {
        if (!e(us3Var)) {
            cba.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!d(i)) {
            cba.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i == 0 && us3Var.p().length == 3 && us3Var.p()[1].r() == 2 && nativeGetYUVImageVUOff(us3Var.p()[2].d(), us3Var.p()[1].d()) == -1) {
            return null;
        }
        int i2 = i % 180;
        int iC = i2 == 0 ? us3Var.c() : us3Var.b();
        int iB = i2 == 0 ? us3Var.b() : us3Var.c();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        if (nativeRotateYUV(us3Var.p()[0].d(), us3Var.p()[0].q(), us3Var.p()[1].d(), us3Var.p()[1].q(), us3Var.p()[2].d(), us3Var.p()[2].q(), us3Var.p()[2].r(), byteBuffer4, iC, 1, byteBufferNativeNewDirectByteBuffer, iC, 2, byteBuffer5, iC, 2, byteBuffer, byteBuffer2, byteBuffer3, us3Var.c(), us3Var.b(), i) == 0) {
            return new xr3(new ss3(us3Var, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, iC, iB));
        }
        cba.c("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static void h(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            cba.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i, int i2);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
