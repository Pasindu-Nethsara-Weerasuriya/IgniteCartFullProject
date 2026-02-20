package model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.xml.bind.DatatypeConverter;

public class PayHere {

    public static String generateMD5(String input) {

        try {

            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            return DatatypeConverter.printHexBinary(messageDigest).toUpperCase();

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException(e);

        }

    }

}
