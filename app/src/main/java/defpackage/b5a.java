package defpackage;

import android.graphics.Bitmap;
import android.media.Image;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b5a {
    public static kt3 a;

    public static final void a(boolean z, x83 x83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-871119038);
        int i2 = i | 6 | (ra3Var.h(x83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            z4a.a(true, x83Var, ra3Var, i2 & 126);
            z = true;
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new py(i, 0, x83Var, z);
        }
    }

    public static ByteBuffer b(ew3 ew3Var) throws it4 {
        int i = ew3Var.f;
        int i2 = 0;
        if (i != -1) {
            if (i == 17) {
                ni9.e(null);
                throw null;
            }
            if (i != 35) {
                if (i != 842094169) {
                    throw new it4("Unsupported image format", 13);
                }
                ni9.e(null);
                throw null;
            }
            Image.Plane[] planeArrA = ew3Var.a();
            ni9.e(planeArrA);
            int i3 = ew3Var.c;
            int i4 = ew3Var.d;
            int i5 = i3 * i4;
            int i6 = i5 / 4;
            byte[] bArr = new byte[i6 + i6 + i5];
            ByteBuffer buffer = planeArrA[1].getBuffer();
            ByteBuffer buffer2 = planeArrA[2].getBuffer();
            int iPosition = buffer2.position();
            int iLimit = buffer.limit();
            buffer2.position(iPosition + 1);
            buffer.limit(iLimit - 1);
            int i7 = (i5 + i5) / 4;
            boolean z = buffer2.remaining() == i7 + (-2) && buffer2.compareTo(buffer) == 0;
            buffer2.position(iPosition);
            buffer.limit(iLimit);
            if (z) {
                planeArrA[0].getBuffer().get(bArr, 0, i5);
                ByteBuffer buffer3 = planeArrA[1].getBuffer();
                planeArrA[2].getBuffer().get(bArr, i5, 1);
                buffer3.get(bArr, i5 + 1, i7 - 1);
            } else {
                d(planeArrA[0], i3, i4, bArr, 0, 1);
                d(planeArrA[1], i3, i4, bArr, i5 + 1, 2);
                d(planeArrA[2], i3, i4, bArr, i5, 2);
            }
            return ByteBuffer.wrap(bArr);
        }
        Bitmap bitmapCopy = ew3Var.a;
        ni9.e(bitmapCopy);
        if (bitmapCopy.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, bitmapCopy.isMutable());
        }
        Bitmap bitmap = bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i8 = width * height;
        int[] iArr = new int[i8];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i8);
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < height) {
            int i12 = i2;
            while (i12 < width) {
                int i13 = iArr[i11];
                int i14 = i13 >> 16;
                int i15 = i13 >> 8;
                int i16 = i13 & 255;
                int i17 = i10 + 1;
                int i18 = i14 & 255;
                int i19 = i15 & 255;
                byteBufferAllocateDirect.put(i10, (byte) Math.min(255, ((((i16 * 25) + ((i19 * 129) + (i18 * 66))) + 128) >> 8) + 16));
                if (i9 % 2 == 0 && i11 % 2 == 0) {
                    int i20 = ((((i18 * 112) - (i19 * 94)) - (i16 * 18)) + 128) >> 8;
                    int i21 = (((((i18 * (-38)) - (i19 * 74)) + (i16 * 112)) + 128) >> 8) + 128;
                    int i22 = i8 + 1;
                    byteBufferAllocateDirect.put(i8, (byte) Math.min(255, i20 + 128));
                    i8 += 2;
                    byteBufferAllocateDirect.put(i22, (byte) Math.min(255, i21));
                }
                i11++;
                i12++;
                i10 = i17;
            }
            i9++;
            i2 = 0;
        }
        return byteBufferAllocateDirect;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SnippetFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.88f, 10.5f);
        bj5Var.i(1.62f, 1.62f);
        bj5Var.o(3.38f);
        bj5Var.i(-3.0f, 0.0f);
        bj5Var.o(-5.0f);
        bj5Var.f(15.88f);
        bj5Var.c();
        bj5Var.j(22.0f, 8.0f);
        bj5Var.o(10.0f);
        bj5Var.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5Var.f(4.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5Var.h(2.01f, 6.0f);
        bj5Var.d(2.01f, 4.9f, 2.9f, 4.0f, 4.0f, 4.0f);
        bj5Var.g(5.17f);
        bj5Var.e(0.53f, 0.0f, 1.04f, 0.21f, 1.41f, 0.59f);
        bj5Var.h(12.0f, 6.0f);
        bj5Var.g(8.0f);
        bj5Var.d(21.1f, 6.0f, 22.0f, 6.9f, 22.0f, 8.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 11.91f);
        bj5Var.e(0.0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f);
        bj5Var.i(-1.91f, -1.91f);
        bj5Var.d(16.61f, 9.11f, 16.35f, 9.0f, 16.09f, 9.0f);
        bj5Var.f(14.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(6.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.i(4.0f, 0.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.n(11.91f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void d(Image.Plane plane, int i, int i2, byte[] bArr, int i3, int i4) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int rowStride = ((plane.getRowStride() + buffer.limit()) - 1) / plane.getRowStride();
        if (rowStride == 0) {
            return;
        }
        int i5 = i / (i2 / rowStride);
        int rowStride2 = 0;
        for (int i6 = 0; i6 < rowStride; i6++) {
            int pixelStride = rowStride2;
            for (int i7 = 0; i7 < i5; i7++) {
                bArr[i3] = buffer.get(pixelStride);
                i3 += i4;
                pixelStride += plane.getPixelStride();
            }
            rowStride2 += plane.getRowStride();
        }
    }
}
