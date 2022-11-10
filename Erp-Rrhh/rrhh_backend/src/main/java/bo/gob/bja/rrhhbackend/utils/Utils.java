package bo.gob.bja.rrhhbackend.utils;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Objects;

public class Utils {

    public static synchronized  Integer generarCorrelativo(Integer gestion, Integer contadorTipo) {
        Integer cont = contadorTipo == null ? 0 : contadorTipo;
        LocalDate now = LocalDate.now();
        Integer gestionActual = now.getYear();

        if (!Objects.equals(gestion, gestionActual)) {
            cont = 0;
        }

        cont++;

        return cont;
    }

    public static String generarCodigoCorrelativo(String gestion, Integer contador) {
        return gestion + "/" + contador.toString();
    }

    public static byte[] generarByteQRCode (String text, int ancho, int alto) {
        ByteArrayOutputStream outputStream = null;
        QRCodeWriter qrCodeWriter =  new QRCodeWriter();
        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, ancho, alto);
            outputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream, new MatrixToImageConfig(0xFF000000, 0xFFFFFFFF));
        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
        return outputStream.toByteArray();
    }
}
